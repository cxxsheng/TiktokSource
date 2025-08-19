package io.noties.markwon.html.jsoup.parser;

import X.C2048907tc;
import java.util.ArrayList;

/* loaded from: classes47.dex */
public class ParseErrorList extends ArrayList<C2048907tc> {
    public final int maxSize;

    public int getMaxSize() {
        return this.maxSize;
    }

    public static ParseErrorList noTracking() {
        return new ParseErrorList(0, 0);
    }

    public boolean canAddError() {
        if (size() < this.maxSize) {
            return true;
        }
        return false;
    }

    public static ParseErrorList tracking(int i) {
        return new ParseErrorList(16, i);
    }

    public ParseErrorList(int i, int i2) {
        super(i);
        this.maxSize = i2;
    }
}
