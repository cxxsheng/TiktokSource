package com.lynx.tasm.fontface;

import android.util.Pair;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes21.dex */
public class FontFaceGroup {
    public List<Pair<TypefaceCache.TypefaceListener, Integer>> mListeners = new ArrayList();
    public Set<FontFace> mFontFaces = new HashSet();

    public Set<FontFace> getFontFaces() {
        return this.mFontFaces;
    }

    public List<Pair<TypefaceCache.TypefaceListener, Integer>> getListeners() {
        return this.mListeners;
    }

    public void addFontFace(FontFace fontFace) {
        this.mFontFaces.add(fontFace);
    }

    public void addListener(Pair<TypefaceCache.TypefaceListener, Integer> pair) {
        if (pair == null) {
            return;
        }
        this.mListeners.add(pair);
    }

    public boolean isSameFontFace(FontFace fontFace) {
        if (this.mFontFaces.contains(fontFace)) {
            return true;
        }
        Iterator<FontFace> it = this.mFontFaces.iterator();
        while (it.hasNext()) {
            if (it.next().isSameFontFace(fontFace)) {
                return true;
            }
        }
        return false;
    }
}
