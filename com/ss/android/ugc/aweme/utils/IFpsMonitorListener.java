package com.ss.android.ugc.aweme.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface IFpsMonitorListener {

    public static final class DefaultImpls {
        public static void onDropFrameCount(IFpsMonitorListener iFpsMonitorListener, float f) {
        }

        public static void onPreStart(IFpsMonitorListener iFpsMonitorListener, String type, boolean z) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public static void onPreStop(IFpsMonitorListener iFpsMonitorListener, String type) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public static void onSampleDismiss(IFpsMonitorListener iFpsMonitorListener, String type) {
            Intrinsics.checkNotNullParameter(type, "type");
        }
    }

    void onDropFrameCount(float f);

    void onPreStart(String str, boolean z);

    void onPreStop(String str);

    void onSampleDismiss(String str);

    void onStart(String str);

    void onStop(String str);
}
