package com.googlecode.mp4parser.srt;

import O.O;
import com.googlecode.mp4parser.authoring.tracks.TextTrackImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* loaded from: classes3.dex */
public class SrtParser {
    public static long parse(String str) throws NumberFormatException {
        return (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[0].trim()) * 60 * 60 * 1000) + (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[1].trim()) * 60 * 1000) + (Long.parseLong(str.split(Constants.COLON_SEPARATOR)[2].split(Constants.ACCEPT_TIME_SEPARATOR_SP)[0].trim()) * 1000) + Long.parseLong(str.split(Constants.COLON_SEPARATOR)[2].split(Constants.ACCEPT_TIME_SEPARATOR_SP)[1].trim());
    }

    public static TextTrackImpl parse(InputStream inputStream) throws IOException, NumberFormatException {
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(inputStream, "UTF-8"));
        TextTrackImpl textTrackImpl = new TextTrackImpl();
        while (lineNumberReader.readLine() != null) {
            String line = lineNumberReader.readLine();
            String strC = "";
            while (true) {
                String line2 = lineNumberReader.readLine();
                if (line2 == null || line2.trim().equals("")) {
                    break;
                }
                strC = O.C(String.valueOf(strC), line2, "\n");
            }
            textTrackImpl.getSubs().add(new TextTrackImpl.Line(parse(line.split("-->")[0]), parse(line.split("-->")[1]), strC));
        }
        return textTrackImpl;
    }
}
