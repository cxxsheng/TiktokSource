package com.bytedance.android.livesdkapi.room.handler.enterroom;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface ILiveEnterRoomCallback {

    public static final class DefaultImpls {
        public static void onBeforeEnterRoom(ILiveEnterRoomCallback iLiveEnterRoomCallback, ILivePreviewBusinessSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
        }
    }

    ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession iLivePreviewBusinessSession);

    void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession);
}
