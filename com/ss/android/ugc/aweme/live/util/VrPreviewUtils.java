package com.ss.android.ugc.aweme.live.util;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes16.dex */
public final class VrPreviewUtils {
    static {
        new VrPreviewUtils();
    }

    @JvmStatic
    public static final boolean LIZIZ(Room room) {
        if (room == null || !room.isVrRoom()) {
            return false;
        }
        if (!LIZ(room) && VRGyroStatusExperiment.INSTANCE.getVrGyroStatus() == 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(Room room) {
        ILiveService liveService;
        EpisodeExtraInfo episodeComponentData;
        List<VSCameraInfo> list;
        if (room == null) {
            return false;
        }
        if (!room.isMergeVSRoom() && ((!room.isMediaRoom() || (episodeComponentData = room.getEpisodeComponentData()) == null || (list = episodeComponentData.cameraInfos) == null || !(!list.isEmpty())) && ((liveService = TTLiveService.getLiveService()) == null || !liveService.isMergeVSMediaRoom(room)))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r2 != null) goto L20;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getGyroInitialStatusForRoom(com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            boolean r0 = LIZ(r6)
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L46
            if (r6 == 0) goto L3a
            boolean r0 = r6.isVrRoom()
            if (r0 == r4) goto L39
            if (r6 == 0) goto L3a
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r6.getEpisodeComponentData()
            if (r0 == 0) goto L48
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r0.cameraInfos
            if (r0 == 0) goto L48
            java.util.Iterator r3 = r0.iterator()
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r1
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r0 = r1.streamUrl
            if (r0 == 0) goto L3b
            int r0 = r0.getVrType()
            if (r0 != r4) goto L3b
        L37:
            if (r2 == 0) goto L46
        L39:
            r5 = 0
        L3a:
            return r5
        L3b:
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r0 = r1.streamUrl
            if (r0 == 0) goto L20
            int r0 = r0.getVrType()
            if (r0 != r5) goto L20
            goto L37
        L46:
            if (r6 == 0) goto L3a
        L48:
            boolean r0 = r6.isVrRoom()
            if (r0 != r4) goto L3a
            com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment r0 = com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment.INSTANCE
            int r5 = r0.getVrGyroStatus()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.util.VrPreviewUtils.getGyroInitialStatusForRoom(com.bytedance.android.livesdkapi.depend.model.live.Room):int");
    }
}
