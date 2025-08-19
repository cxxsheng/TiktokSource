package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class CacheScoreEvaluatorV2 implements IContentEvaluatorV2 {
    public static CacheScoreEvaluatorV2 LIZIZ() {
        return new CacheScoreEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final boolean handle(String scene, String name) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.equals(name, "cache_score", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final float LIZ(Aweme aweme, String scene, String paramsName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        if (extraInfoJson != null) {
            return (float) extraInfoJson.optDouble("cache_score", 0.0d);
        }
        return 0.0f;
    }
}
