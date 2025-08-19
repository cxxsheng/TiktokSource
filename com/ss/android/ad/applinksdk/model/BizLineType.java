package com.ss.android.ad.applinksdk.model;

/* loaded from: classes35.dex */
public enum BizLineType {
    AD(1),
    GAME(2),
    STAR_MAP(3),
    DEFAULT(-1);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    BizLineType(int i) {
        this.code = i;
    }
}
