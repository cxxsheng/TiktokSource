package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

/* loaded from: classes34.dex */
public final class PreviewCleanScreenUtils {
    public static final PreviewCleanScreenUtils INSTANCE = new PreviewCleanScreenUtils();
    public static long enterRoomId;
    public static boolean ignoreExitBtnAnimFrequencyLimit;
    public static long initHashCode;
    public static volatile boolean isPreviewCleanScreenEnter;
    public static boolean isPreviewLandscapeEnterForVS;

    public final long getEnterRoomId() {
        return enterRoomId;
    }

    public final boolean getIgnoreExitBtnAnimFrequencyLimit() {
        return ignoreExitBtnAnimFrequencyLimit;
    }

    public final long getInitHashCode() {
        return initHashCode;
    }

    public final boolean isPreviewCleanScreenEnter() {
        return isPreviewCleanScreenEnter;
    }

    public final boolean isPreviewLandscapeEnterForVS() {
        return isPreviewLandscapeEnterForVS;
    }

    public final void setEnterRoomId(long j) {
        enterRoomId = j;
    }

    public final void setIgnoreExitBtnAnimFrequencyLimit(boolean z) {
        ignoreExitBtnAnimFrequencyLimit = z;
    }

    public final void setInitHashCode(long j) {
        initHashCode = j;
    }

    public final void setPreviewCleanScreenEnter(boolean z) {
        isPreviewCleanScreenEnter = z;
    }

    public final void setPreviewLandscapeEnterForVS(boolean z) {
        isPreviewLandscapeEnterForVS = z;
    }

    public final void init(long j, long j2) {
        isPreviewCleanScreenEnter = true;
        initHashCode = j;
        enterRoomId = j2;
        isPreviewLandscapeEnterForVS = true;
    }

    public final void clear(long j, boolean z) {
        if (j == initHashCode || j == 0) {
            isPreviewCleanScreenEnter = false;
            initHashCode = 0L;
            enterRoomId = 0L;
            if (!z) {
                isPreviewLandscapeEnterForVS = false;
            }
        }
    }
}
