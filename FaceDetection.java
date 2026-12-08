// FaceDetection.java
// Programa simples e independente para detectar rostos em uma imagem usando OpenCV.

import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

public class FaceDetection {
    public static void main(String[] args) {
        // Carrega a biblioteca nativa do OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        // Caminho do classificador Haar Cascade (ajuste se necessário)
        String cascadePath = "haarcascade_frontalface_default.xml";
        CascadeClassifier faceDetector = new CascadeClassifier(cascadePath);

        if (faceDetector.empty()) {
            System.err.println("Erro: não foi possível carregar o arquivo de cascade: " + cascadePath);
            return;
        }

        // Caminho da imagem de entrada (coloque sua imagem aqui)
        String imagePath = "foto_teste.jpg";
        Mat image = Imgcodecs.imread(imagePath);

        if (image.empty()) {
            System.err.println("Erro: não foi possível abrir a imagem " + imagePath);
            return;
        }

        // Converte para escala de cinza (melhora a detecção)
        Mat gray = new Mat();
        Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);
        Imgproc.equalizeHist(gray, gray);

        // Detecta as faces
        MatOfRect faces = new MatOfRect();
        faceDetector.detectMultiScale(gray, faces, 1.1, 3, 0,
                new Size(30, 30), new Size());

        // Mostra o número de rostos detectados
        System.out.println("Faces detectadas: " + faces.toArray().length);

        // Desenha retângulos ao redor das faces
        for (Rect face : faces.toArray()) {
            Imgproc.rectangle(
                    image,
                    new Point(face.x, face.y),
                    new Point(face.x + face.width, face.y + face.height),
                    new Scalar(0, 255, 0),
                    2
            );
        }

        // Salva a imagem com os retângulos desenhados
        String outputPath = "resultado.jpg";
        Imgcodecs.imwrite(outputPath, image);

        System.out.println("Imagem processada salva em: " + outputPath);
    }
}