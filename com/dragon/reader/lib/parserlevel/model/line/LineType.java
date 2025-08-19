package com.dragon.reader.lib.parserlevel.model.line;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes47.dex */
public enum LineType {
    P("p"),
    H1("h1"),
    H2("h2"),
    H3("h3"),
    H4("h4"),
    H5("h5"),
    H6("h6"),
    IMG("img", "image"),
    QUOTE("quote"),
    IMG_DESC("pictureDesc", "pictureTitle"),
    KEYWORD_AD("tt_keyword_ad");

    public static final Companion Companion = new Companion();
    public static final Map<String, LineType> tagToLineType;
    public final String[] tag;

    @JvmStatic
    public static final boolean isTitle(LineType lineType) {
        return Companion.isTitle(lineType);
    }

    public final String[] getTag() {
        return this.tag;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (LineType lineType : values()) {
            for (String str : lineType.tag) {
                linkedHashMap.put(str, lineType);
            }
        }
        tagToLineType = linkedHashMap;
    }

    public static final class Companion {
        public final LineType valueOfEx(String str) {
            LineType lineType = LineType.tagToLineType.get(str);
            if (lineType == null) {
                return LineType.P;
            }
            return lineType;
        }

        @JvmStatic
        public final boolean isTitle(LineType lineType) {
            if (lineType != LineType.H1 && lineType != LineType.H2 && lineType != LineType.H3 && lineType != LineType.H4 && lineType != LineType.H5 && lineType != LineType.H6) {
                return false;
            }
            return true;
        }
    }

    LineType(String... strArr) {
        this.tag = strArr;
    }
}
