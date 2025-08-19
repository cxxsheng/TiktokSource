package com.ttnet.org.chromium.base.metrics;

/* loaded from: classes50.dex */
public final class StatisticsRecorderAndroid {

    public interface Natives {
        String toJson(int i);
    }

    public static String toJson(int i) {
        return StatisticsRecorderAndroidJni.get().toJson(i);
    }
}
