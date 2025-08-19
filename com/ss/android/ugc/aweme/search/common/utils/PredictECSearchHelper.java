package com.ss.android.ugc.aweme.search.common.utils;

/* loaded from: classes50.dex */
public final class PredictECSearchHelper {
    public static String LIZ;
    public static String LIZIZ;
    public static long LIZLLL;
    public static final PredictECSearchHelper INSTANCE = new PredictECSearchHelper();
    public static int LIZJ = 999;

    public final String getKeyword() {
        return LIZIZ;
    }

    public final String getPredictId() {
        return LIZ;
    }

    public final long getPredictTime() {
        return LIZLLL;
    }

    public final int getTrigger() {
        return LIZJ;
    }

    public final void reset() {
        LIZ = null;
        LIZIZ = null;
        LIZJ = 999;
        LIZLLL = 0L;
    }

    public final void setKeyword(String str) {
        LIZIZ = str;
    }

    public final void setPredictId(String str) {
        LIZ = str;
    }

    public final void setPredictTime(long j) {
        LIZLLL = j;
    }

    public final void setTrigger(int i) {
        LIZJ = i;
    }
}
