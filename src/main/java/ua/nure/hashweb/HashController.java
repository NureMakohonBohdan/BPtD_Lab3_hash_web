package ua.nure.hashweb;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
public class HashController {

    @PostMapping(value = "/hash", produces = MediaType.TEXT_HTML_VALUE)
    public String calculateHash(@RequestParam("file") MultipartFile file) throws IOException {
        byte[] data = file.getBytes();

        int h8 = SimpleHasher.hash8(data);
        int h4 = SimpleHasher.hash4(data);
        int h2 = SimpleHasher.hash2(data);

        return """
                <!DOCTYPE html>
                <html lang="uk">
                <head>
                    <meta charset="UTF-8">
                    <title>Результат хешування</title>
                    <style>
                        * {
                            box-sizing: border-box;
                        }
                        body {
                            margin: 0;
                            min-height: 100vh;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
                            background: #f3f4f6;
                        }
                        .card {
                            background: #ffffff;
                            padding: 24px 32px;
                            border-radius: 16px;
                            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
                            max-width: 480px;
                            width: 100%%;
                        }
                        h2 {
                            margin-top: 0;
                            margin-bottom: 16px;
                            font-size: 22px;
                            text-align: center;
                        }
                        p {
                            margin: 6px 0;
                            font-size: 14px;
                        }
                        a {
                            display: inline-block;
                            margin-top: 16px;
                            text-decoration: none;
                            color: #2563eb;
                            font-weight: 600;
                        }
                        a:hover {
                            color: #1d4ed8;
                        }
                    </style>
                </head>
                <body>
                <div class="card">
                    <h2>Результат хешування</h2>
                    <p><strong>Файл:</strong> %s</p>
                    <p><strong>Розмір:</strong> %d байт</p>
                    <p><strong>8-бітний хеш:</strong> %d</p>
                    <p><strong>4-бітний хеш:</strong> %d</p>
                    <p><strong>2-бітний хеш:</strong> %d</p>
                    <a href="/">← Назад</a>
                </div>
                </body>
                </html>
                """.formatted(
                file.getOriginalFilename(),
                data.length,
                h8, h4, h2
        );
    }

}
