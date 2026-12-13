package com.example.moviebuddy;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class SpringAiMovieService implements MovieService {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/movie-info.st")
    private Resource moviePromptTemplate;

    public SpringAiMovieService(@Qualifier("ollamaChatModel") OllamaChatModel chatModel) {
        this.chatClient = ChatClient.builder(chatModel)
                .defaultSystem("Kamu adalah Movie Buddy, asisten pakar perfilman yang ramah dan informatif.")
                .build();
    }

    @Override
    public Answer askQuestion(Question question) {
        var answerText = chatClient.prompt()
                .user(question.question())
                .call()
                .content();
        return new Answer(answerText);
    }

    @Override
    public MovieDetails getMovieDetails(Question question) {
        return chatClient.prompt()
                .user(userSpec -> userSpec
                        .text(moviePromptTemplate)
                        .param("question", question.question()))
                .call()
                .entity(MovieDetails.class);
    }
}