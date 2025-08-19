package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import X.C13QU;
import X.C20055213Sh;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class DownloadEvaluatorV2 implements IContentEvaluatorV2 {
    public static DownloadEvaluatorV2 LIZIZ() {
        return new DownloadEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final boolean handle(String scene, String name) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.equals(name, "download_progress", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final float LIZ(Aweme aweme, String scene, String paramsName) {
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        ICacheManager.LIZ.getClass();
        ICacheManager iCacheManagerLIZ = C13QU.LIZ();
        Video video = aweme.getVideo();
        if (video != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        return iCacheManagerLIZ.LIZLLL(C20055213Sh.LJIIJJI(playAddr), ICacheManager.CacheMode.FromDisk).LIZLLL();
    }
}
