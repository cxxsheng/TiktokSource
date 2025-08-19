package com.dragon.reader.lib.parserlevel.model;

import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;

/* loaded from: classes43.dex */
public class RawData {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final IDragonParagraph.Type LIZLLL;
    public CharSequence text;

    public RawData(CharSequence charSequence, IDragonParagraph.Type type) {
        this(-1, charSequence, type, 0);
    }

    public RawData(int i, CharSequence charSequence, IDragonParagraph.Type type) {
        this(i, charSequence, type, 0);
    }

    public RawData(int i, CharSequence charSequence, IDragonParagraph.Type type, int i2) {
        this.LIZ = i;
        this.LIZIZ = -1;
        this.LIZJ = -1;
        this.text = charSequence;
        this.LIZLLL = type;
    }
}
