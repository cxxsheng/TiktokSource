package com.ss.android.ugc.aweme.sticker.generic.model;

/* loaded from: classes31.dex */
public abstract class GenericEffectPanelModel {
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public String LJII;

    public boolean LIZ() {
        return false;
    }

    public String getEffectId() {
        return this.LIZIZ;
    }

    public String getName() {
        return this.LJ;
    }

    public GenericEffectPanelModel(String str, String str2, Integer num, String str3, String str4, String str5, int i) {
        String str6;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            str6 = "";
        } else {
            str6 = null;
        }
        str3 = (i & 128) != 0 ? "" : str3;
        str4 = (i & 256) != 0 ? null : str4;
        str5 = (i & 512) != 0 ? null : str5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str6;
        this.LIZLLL = num;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = null;
    }
}
