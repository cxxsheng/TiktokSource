package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import X.C1690690tzM;
import X.C585902Ac;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RenderEvaluator implements IContentEvaluator {
    public static RenderEvaluator LIZJ() {
        return new RenderEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZ() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1690690tzM.LIZJ().getClass();
        Integer num = ((C585902Ac) FeedEvaluateConfig.LIZIZ.getValue()).LIZLLL().get(Integer.valueOf(DPlayerFeedUtilsKt.LJI().getPlayState().LJ(aweme.getAid())));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
