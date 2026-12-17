import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class SaveToJson {

    public void saveToJsonEhdokas(ArrayList<Ehdokas> data) throws IOException {
        new ObjectMapper()
            .writerWithDefaultPrettyPrinter()
            .writeValue(new File("ehdokkaat.json"), data);
    }
}
