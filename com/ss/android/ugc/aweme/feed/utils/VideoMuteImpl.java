package com.ss.android.ugc.aweme.feed.utils;

import X.C1683800toF;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.simplayer.IVideoMute;

/* loaded from: classes28.dex */
public final class VideoMuteImpl implements IVideoMute {
    @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoMute
    public boolean isMuteVideo(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            return C1683800toF.LIZIZ(awemeById);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoMute
    public boolean isVideoMute(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            return C1683800toF.LIZ(awemeById);
        }
        return false;
    }
}
