package com.helloworld;

import com.indvd00m.ascii.render.Render;
import com.indvd00m.ascii.render.api.ICanvas;
import com.indvd00m.ascii.render.api.IContextBuilder;
import com.indvd00m.ascii.render.api.IRender;
import com.indvd00m.ascii.render.elements.Text;

import java.util.HashMap;
import java.util.Map;

public class HelloWorld {
    
    // Map to store greetings in different languages
    private static final Map<String, String> greetings = new HashMap<>();
    
    static {
        greetings.put("hungarian", "Szia");
        greetings.put("english", "Hello");
        greetings.put("spanish", "Hola");
        greetings.put("french", "Bonjour");
        greetings.put("german", "Hallo");
    }
    
    public static void main(String[] args) {
        String name;
        String language = "hungarian"; // Default language
        
        // Parse command line arguments
        if (args.length == 0) {
            System.err.println("Error: Please provide your name as an argument.");
            System.err.println("Usage: java -jar hello-world.jar <name> [language]");
            System.exit(1);
            return;
        }
        
        name = args[0];
        
        // Check if language is specified
        if (args.length >= 2) {
            language = args[1].toLowerCase();
        }
        
        // Check if the language is supported
        if (!greetings.containsKey(language)) {
            System.err.println("Error: Unknown language '" + args[1] + "'.");
            System.err.println("Supported languages: hungarian, english, spanish, french, german");
            System.exit(1);
            return;
        }
        
        // Get the greeting for the specified language
        String greeting = greetings.get(language);
        String message = greeting + ", " + name + "!";
        
        // Use ASCIIRender to display the greeting
        renderGreeting(message);
    }
    
    private static void renderGreeting(String message) {
        // Create ASCII art rendering
        IRender render = new Render();
        IContextBuilder builder = render.newBuilder();
        
        // Set canvas size based on message length
        int width = Math.max(60, message.length() + 10);
        int height = 10;
        
        builder.width(width).height(height);
        builder.element(new Text(message, 2, 3));
        
        ICanvas canvas = render.render(builder.build());
        String renderedText = canvas.getText();
        
        System.out.println(renderedText);
    }
}
