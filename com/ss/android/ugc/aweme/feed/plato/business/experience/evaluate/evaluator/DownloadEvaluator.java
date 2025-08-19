package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import X.C03TO;
import X.C13QU;
import X.C20055213Sh;
import X.C585902Ac;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class DownloadEvaluator implements IContentEvaluator {
    public static DownloadEvaluator LIZJ() {
        return new DownloadEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZ() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZIZ(Aweme aweme, String scene) {
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ICacheManager.LIZ.getClass();
        ICacheManager iCacheManagerLIZ = C13QU.LIZ();
        Video video = aweme.getVideo();
        if (video != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        return Math.min(100, C03TO.LIZ(MathKt__MathJVMKt.roundToInt(iCacheManagerLIZ.LIZLLL(C20055213Sh.LJIIJJI(playAddr), ICacheManager.CacheMode.FromDisk).LIZLLL() * 100), ((C585902Ac) FeedEvaluateConfig.LIZIZ.getValue()).LIZJ()));
    }
}
