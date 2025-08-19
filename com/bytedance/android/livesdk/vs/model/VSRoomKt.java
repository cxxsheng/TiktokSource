package com.bytedance.android.livesdk.vs.model;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSRoomKt {
    public static final boolean isMergeVSLive(IRoom iRoom) {
        BaseEpisodeMod episodeMod;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        IEpisodeExtraInfo episodeExtra = iRoom.getEpisodeExtra();
        if (episodeExtra == null || (episodeMod = episodeExtra.getEpisodeMod()) == null || episodeMod.episodeStage != 1) {
            return false;
        }
        return true;
    }

    public static final boolean isVrRoom(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        if (iRoom.getVRType() == 1 || iRoom.getVRType() == 2) {
            return true;
        }
        return false;
    }
}
