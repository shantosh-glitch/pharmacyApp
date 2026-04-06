javac -cp "lib\*" -d bin src\pharmacy\*.java 
java --module-path "C:\Users\Shantosh\Documents\openjfx-21.0.10_windows-x64_bin-sdk\javafx-sdk-21.0.10\lib" --add-modules javafx.controls,javafx.fxml,javafx.graphics -cp "bin;lib\*" pharmacy.App 
