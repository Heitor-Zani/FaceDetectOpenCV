
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;


public class FaceDetection {
    public static void main(String[] args) {
        nu.pattern.OpenCV.loadLocally();

        String cascadePath = "haarcascade_frontalface_default.xml";
        CascadeClassifier faceDetector = new CascadeClassifier(cascadePath);

        if (faceDetector.empty()) {
            System.err.println("Erro: não foi possível carregar o arquivo de cascade: " + cascadePath);
            return;
        }

        String imagePath = "foto_teste.jpg";
        Mat image = Imgcodecs.imread(imagePath);

        if (image.empty()) {
            System.err.println("Erro: não foi possível abrir a imagem " + imagePath);
            return;
        }

        Mat gray = new Mat();
        Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);

        int minFaceSize = (int) (gray.cols() * 0.20);

        MatOfRect faces = new MatOfRect();
        faceDetector.detectMultiScale(
            gray,
            faces,
            1.05,
            3,
            0,
            new Size(minFaceSize, minFaceSize), // Escala automaticamente com a foto
            new Size()
        );

        System.out.println("Faces detectadas: " + faces.toArray().length);

        for (org.opencv.core.Rect face : faces.toArray()) {
    Imgproc.rectangle(
            image,
            new Point(face.x, face.y),
            new Point(face.x + face.width, face.y + face.height),
            new Scalar(0, 255, 0),
            2
    );
}

        String outputPath = "resultado.jpg";
        Imgcodecs.imwrite(outputPath, image);

        System.out.println("Imagem processada salva em: " + outputPath);
    }
}
