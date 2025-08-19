package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class ServerScoreEvaluator implements IContentEvaluator {
    public static ServerScoreEvaluator LIZJ() {
        return new ServerScoreEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZ() {
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZIZ(Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        double dOptDouble = 0.0d;
        if (extraInfoJson != null) {
            dOptDouble = extraInfoJson.optDouble("cache_score", 0.0d);
        }
        return (int) dOptDouble;
    }
}
