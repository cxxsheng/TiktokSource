package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import X.C03A5;
import X.C20047313Pg;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoSharpnessEvaluator implements IContentEvaluator {
    public static VideoSharpnessEvaluator LIZJ() {
        return new VideoSharpnessEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZ() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        switch (C03A5.LIZ[C20047313Pg.LIZ(aweme).ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return 0;
        }
    }
}
