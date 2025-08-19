package com.lynx.tasm.fontface;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public class FontFace {
    public String fontFamily;
    public StyledTypeface mStyledTypeface;
    public List<Pair<TYPE, String>> src = new ArrayList();

    public enum TYPE {
        URL,
        LOCAL
    }

    public List<Pair<TYPE, String>> getSrc() {
        return this.src;
    }

    public StyledTypeface getTypeface() {
        return this.mStyledTypeface;
    }

    public void setFontFamily(String str) {
        this.fontFamily = str;
    }

    public void setStyledTypeface(StyledTypeface styledTypeface) {
        this.mStyledTypeface = styledTypeface;
    }

    public void addLocal(String str) {
        this.src.add(new Pair<>(TYPE.LOCAL, str));
    }

    public void addUrl(String str) {
        this.src.add(new Pair<>(TYPE.URL, str));
    }

    public boolean isSameFontFace(FontFace fontFace) {
        if (this == fontFace) {
            return true;
        }
        for (Pair<TYPE, String> pair : this.src) {
            Iterator<Pair<TYPE, String>> it = fontFace.src.iterator();
            while (it.hasNext()) {
                if (pair.equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
