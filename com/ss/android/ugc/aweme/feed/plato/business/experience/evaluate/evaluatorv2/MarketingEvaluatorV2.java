package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class MarketingEvaluatorV2 implements IContentEvaluatorV2 {
    public static MarketingEvaluatorV2 LIZIZ() {
        return new MarketingEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final boolean handle(String scene, String name) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.equals(name, "marketing_score", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final float LIZ(Aweme aweme, String scene, String paramsName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        if (extraInfoJson != null) {
            return (float) extraInfoJson.optDouble("static_commerce_survey_is_com", 0.0d);
        }
        return 0.0f;
    }
}
