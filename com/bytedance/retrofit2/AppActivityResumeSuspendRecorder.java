package com.bytedance.retrofit2;

/* loaded from: classes41.dex */
public class AppActivityResumeSuspendRecorder {
    public static volatile long sAppActivityResumeState;
    public static volatile boolean sAppActivityResumed;

    public static long GetAppActivityResumeState() {
        return sAppActivityResumeState;
    }

    public static void OnAppActivitySuspend() {
        if (sAppActivityResumed) {
            sAppActivityResumed = false;
            sAppActivityResumeState++;
        }
    }

    public static void OnAppActiviyResume() {
        if (!sAppActivityResumed) {
            sAppActivityResumed = true;
            sAppActivityResumeState++;
        }
    }
}
