package com.ss.android.ugc.aweme.profile.model;

/* loaded from: classes33.dex */
public class CardEntryEditWrapModel {
    public CardEntry cardEntry;
    public String hintText;
    public int indexInModule;
    public boolean isLightStyle;
    public int moduleCount;
    public int type;

    public final CardEntry LIZ() {
        return this.cardEntry;
    }

    public final String LIZIZ() {
        return this.hintText;
    }

    public final int LIZJ() {
        return this.indexInModule;
    }

    public final int LIZLLL() {
        return this.moduleCount;
    }

    public final int LJ() {
        return this.type;
    }

    public final boolean LJFF() {
        return this.isLightStyle;
    }

    public final void LJI(int i) {
        this.type = i;
    }

    public CardEntryEditWrapModel(String str, int i) {
        this.hintText = str;
        this.type = i;
    }

    public CardEntryEditWrapModel(CardEntry cardEntry, int i, int i2, int i3) {
        this.cardEntry = cardEntry;
        this.type = i;
        this.indexInModule = i2;
        this.moduleCount = i3;
    }
}
