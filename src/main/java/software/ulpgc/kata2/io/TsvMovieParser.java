package software.ulpgc.kata2.io;

import software.ulpgc.kata2.model.Movie;

public class TsvMovieParser implements MovieParser {
    @Override
    public Movie parse(String s) {
        return parse(s.split("\t"));
    }

    private Movie parse (String[] split) {
        return new Movie(split[2], toInt(split[7]));
    }

    private int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
