package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import java.util.List;

/* loaded from: classes34.dex */
public final class RoomKt {
    public static final boolean LIZ(IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        if (iRoom == null || (episodeComponentData = iRoom.getEpisodeComponentData()) == null || (cameraInfos = episodeComponentData.getCameraInfos()) == null || !(!cameraInfos.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean isValid(IRoom iRoom) {
        if (iRoom != null && iRoom.getId() > 0 && iRoom.getOwner() != null) {
            return true;
        }
        return false;
    }
}
