package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("music_cover_opt_style")
/* loaded from: classes.dex */
public final class MusicCoverOptStyle {
    public static final MusicCoverOptStyle INSTANCE = new MusicCoverOptStyle();

    @Group("默认, 下发null, 不异化")
    public static final MusicCoverOptStyleModel DEFAULT = new MusicCoverOptStyleModel();

    public final MusicCoverOptStyleModel get() {
        ABManager aBManager = ABManager.getInstance();
        MusicCoverOptStyleModel musicCoverOptStyleModel = DEFAULT;
        MusicCoverOptStyleModel musicCoverOptStyleModel2 = (MusicCoverOptStyleModel) aBManager.getValueSafely(true, "music_cover_opt_style", 31744, MusicCoverOptStyleModel.class, musicCoverOptStyleModel);
        if (musicCoverOptStyleModel2 != null) {
            return musicCoverOptStyleModel2;
        }
        return musicCoverOptStyleModel;
    }
}
