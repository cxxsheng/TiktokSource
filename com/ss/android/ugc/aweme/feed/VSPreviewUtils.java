package com.ss.android.ugc.aweme.feed;

import X.C907960Zct;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;

/* loaded from: classes51.dex */
public final class VSPreviewUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Function3 LIZIZ() {
        return AFLambdaS470S0000000_5.get$arr$(6);
    }

    public static String LIZ(Room room) {
        String title;
        EpisodeExtraInfo episodeExtraInfo;
        VSCameraInfo vSCameraInfo;
        String title2;
        String title3;
        EpisodeExtraInfo episodeExtraInfo2 = null;
        if (room != null) {
            episodeExtraInfo2 = room.episodeExtra;
        }
        if (episodeExtraInfo2 == null) {
            if (room == null || (title3 = room.getTitle()) == null) {
                return "";
            }
            return title3;
        }
        if (C907960Zct.LIZLLL(room) && (episodeExtraInfo = room.episodeExtra) != null && (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) != null && (title2 = vSCameraInfo.getTitle()) != null && title2.length() != 0) {
            return title2;
        }
        EpisodeMod episodeMod = episodeExtraInfo2.mod;
        if (episodeMod == null || episodeMod.episodeStage != 3) {
            String str = episodeExtraInfo2.previewBottomText;
            if (str != null && str.length() > 0) {
                title = episodeExtraInfo2.previewBottomText;
                if (title == null) {
                    return "";
                }
            } else if (room == null || (title = room.getTitle()) == null) {
                return "";
            }
            return title;
        }
        return "";
    }
}
