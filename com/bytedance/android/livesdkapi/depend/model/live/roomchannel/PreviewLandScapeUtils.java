package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

/* loaded from: classes23.dex */
public final class PreviewLandScapeUtils {
    public static final PreviewLandScapeUtils INSTANCE = new PreviewLandScapeUtils();
    public static long enterRoomId;
    public static long initHashCode;
    public static volatile boolean isPreviewLandScapeEnter;
    public static boolean isPreviewLandscapeEnterForVS;
    public static boolean landscapePlayMob;
    public static boolean liveDurationMob;

    public final long getEnterRoomId() {
        return enterRoomId;
    }

    public final long getInitHashCode() {
        return initHashCode;
    }

    public final boolean getLandscapePlayMob() {
        return landscapePlayMob;
    }

    public final boolean getLiveDurationMob() {
        return liveDurationMob;
    }

    public final boolean isPreviewLandScapeEnter() {
        return isPreviewLandScapeEnter;
    }

    public final boolean isPreviewLandscapeEnterForVS() {
        return isPreviewLandscapeEnterForVS;
    }

    public final void setEnterRoomId(long j) {
        enterRoomId = j;
    }

    public final void setInitHashCode(long j) {
        initHashCode = j;
    }

    public final void setLandscapePlayMob(boolean z) {
        landscapePlayMob = z;
    }

    public final void setLiveDurationMob(boolean z) {
        liveDurationMob = z;
    }

    public final void setPreviewLandScapeEnter(boolean z) {
        isPreviewLandScapeEnter = z;
    }

    public final void setPreviewLandscapeEnterForVS(boolean z) {
        isPreviewLandscapeEnterForVS = z;
    }

    public final void init(long j, long j2) {
        isPreviewLandScapeEnter = true;
        landscapePlayMob = true;
        liveDurationMob = true;
        initHashCode = j;
        enterRoomId = j2;
        isPreviewLandscapeEnterForVS = true;
    }

    public final void clear(long j, boolean z) {
        if (j == initHashCode || j == 0) {
            isPreviewLandScapeEnter = false;
            landscapePlayMob = false;
            liveDurationMob = false;
            initHashCode = 0L;
            enterRoomId = 0L;
            if (!z) {
                isPreviewLandscapeEnterForVS = false;
            }
        }
    }
}
