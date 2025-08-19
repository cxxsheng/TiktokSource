package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluator;

import X.C03TO;
import X.C19948612uf;
import X.C585902Ac;
import X.C586002Ad;
import X.C587702Au;
import X.C595102Dq;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreSceneEvaluatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ContentScoreEvaluator implements IContentEvaluator {
    public static ContentScoreEvaluator LIZJ() {
        return new ContentScoreEvaluator();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZ() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluator
    public final int LIZIZ(Aweme aweme, String scene) throws JSONException {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C587702Au[] c587702AuArrLIZ = ((C586002Ad) ContentScoreSceneEvaluatorConfig.LIZIZ.getValue()).LIZ().get(scene);
        if (c587702AuArrLIZ == null || c587702AuArrLIZ.length == 0) {
            c587702AuArrLIZ = ((C585902Ac) FeedEvaluateConfig.LIZIZ.getValue()).LIZ();
        }
        int iLIZLLL = 0;
        float fFloatValue = 0.0f;
        for (C587702Au c587702Au : c587702AuArrLIZ) {
            if (c587702Au.LIZLLL() >= 0) {
                C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(c587702Au.LIZJ());
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("awemeId", aweme.getAid());
                jSONObject.putOpt("type", c587702Au.LJ());
                jSONObject.putOpt("awemeObj", aweme);
                if (c19948612ufLJIIL == null || (numberValueOf = c19948612ufLJIIL.LJII(c587702Au.LIZ(), 0, jSONObject)) == null) {
                    numberValueOf = Float.valueOf(0.0f);
                }
                fFloatValue += numberValueOf.floatValue() * c587702Au.LIZLLL();
                iLIZLLL += c587702Au.LIZLLL();
            }
        }
        return Math.min(100, C03TO.LIZ(MathKt__MathJVMKt.roundToInt((fFloatValue / iLIZLLL) * 100), ((C585902Ac) FeedEvaluateConfig.LIZIZ.getValue()).LIZIZ()));
    }
}
