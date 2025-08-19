package com.bytedance.feedbackerlib;

import X.C0UGL;
import X.C0UOB;
import X.C0UOC;
import android.app.Application;

/* loaded from: classes13.dex */
public class Feedbacker {

    public interface IFeedbackCommonInfo {
        String getALogFilesDir();

        int getAid();

        String getAppId();

        String getChannel();

        String getDid();

        C0UOB getOnFeedbackClickListener();

        C0UOC getOnMediasUploadFailedListener();

        String getUpdateVersionCode();

        String getUserId();
    }

    public static String getLarkSSOEmail() {
        return "";
    }

    public static void hideFeedbackFloatWindow() {
    }

    public static void init(Application application) {
    }

    public static void init(Application application, boolean z) {
    }

    public static void onScreenOrientationChanged() {
    }

    public static void setIFeedbackCommonInfo(IFeedbackCommonInfo iFeedbackCommonInfo) {
    }

    public static void showFeedbackFloatWindow() {
    }

    public static void switchToBoeDomain() {
    }

    public static void switchToOnlineDomain() {
    }

    public static synchronized void registerLarkSSOCallback(C0UGL c0ugl) {
    }

    public static synchronized void unregisterLarkSSOCallback(C0UGL c0ugl) {
    }
}
