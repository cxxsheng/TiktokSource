package com.ss.android.ugc.aweme.shortvideo.model;

/* loaded from: classes9.dex */
public final class SocialAVETParameterManager {
    public static final SocialAVETParameterManager INSTANCE = new SocialAVETParameterManager();
    public static int isTodayInPast;

    public static int LIZ() {
        return isTodayInPast;
    }

    public static void LIZIZ(int i) {
        isTodayInPast = i;
    }
}
