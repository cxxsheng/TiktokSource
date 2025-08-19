package com.ss.android.ugc.aweme.commercialize.service;

import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.AlphaVideoPlayable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import java.util.List;

/* loaded from: classes36.dex */
public final class AdFeedVideoShrinkImpl implements IAdFeedVideoShrink {
    public static volatile AdFeedVideoShrinkImpl LIZ;

    public static AdFeedVideoShrinkImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (AdFeedVideoShrinkImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdFeedVideoShrinkImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdFeedVideoShrink LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeedVideoShrink.class, false);
        if (serviceFromMap != null) {
            return (IAdFeedVideoShrink) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdFeedVideoShrink
    public final boolean LIZIZ(Aweme aweme) {
        String meta;
        if (aweme == null) {
            return false;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            meta = video.getMeta();
        } else {
            meta = null;
        }
        if (TextUtils.isEmpty(meta)) {
            return false;
        }
        return MetaInfo.from(meta).isNakedEye3D();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdFeedVideoShrink
    public final boolean LIZ(Aweme aweme) {
        FeedAdPreloadData feedAdPreloadData;
        List<AlphaVideoPlayable> alphaVideoResource;
        if (aweme == null) {
            return false;
        }
        if (LIZIZ(aweme)) {
            return true;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) == null || (alphaVideoResource = feedAdPreloadData.getAlphaVideoResource()) == null || alphaVideoResource.size() <= 0) {
            return false;
        }
        return true;
    }
}
