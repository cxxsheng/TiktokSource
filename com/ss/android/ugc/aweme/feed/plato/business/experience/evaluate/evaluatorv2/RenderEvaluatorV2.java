package com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.evaluatorv2;

import X.C1690690tzM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class RenderEvaluatorV2 implements IContentEvaluatorV2 {
    public static RenderEvaluatorV2 LIZIZ() {
        return new RenderEvaluatorV2();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final boolean handle(String scene, String name) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.equals(name, "prerender_state", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.bean.IContentEvaluatorV2
    public final float LIZ(Aweme aweme, String scene, String paramsName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        C1690690tzM.LIZJ().getClass();
        return DPlayerFeedUtilsKt.LJI().getPlayState().LJ(aweme.getAid());
    }
}
