package com.ss.android.ugc.aweme.services.social.closefriends;

/* loaded from: classes24.dex */
public final class IMomentCameraFragmentKt {
    public static final String cameraModeMobValue(NowRecordConfig nowRecordConfig) {
        if (nowRecordConfig != null && nowRecordConfig.getCameraMode() >= 0) {
            return String.valueOf(nowRecordConfig.getCameraMode());
        }
        return "";
    }
}
