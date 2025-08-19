package com.ss.android.ugc.aweme.poi.bean;

/* loaded from: classes32.dex */
public final class PreloadConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final Switch LIZJ;
    public final long LIZLLL;

    /* loaded from: classes26.dex */
    public enum Switch {
        OFF,
        ONLY_PRE_REQUEST,
        ONLY_PRE_LOAD,
        RRE_REQUEST_AND_RENDER
    }

    public PreloadConfig(String str, String str2, Switch r3, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = r3;
        this.LIZLLL = j;
    }
}
