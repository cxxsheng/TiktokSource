package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$7 extends AdaptedFunctionReference implements Function3<Float, String, Integer, Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$7(Object obj) {
        super(3, obj, CoverSelectorOperateUIComponent.class, "updateRecommendCover", "updateRecommendCover(FLjava/lang/String;IZ)V", 0);
    }

    public final void invoke(float f, String p1, int i) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = CoverSelectorOperateUIComponent.z;
        coverSelectorOperateUIComponent.F0(p1, (long) (coverSelectorOperateUIComponent.f13252m * f), false, false, true, i, new CoverSelectorOperateUIComponent$updateRecommendCover$1(p1, coverSelectorOperateUIComponent, f, false));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Float f, String str, Integer num) {
        invoke(f.floatValue(), str, num.intValue());
        return Unit.INSTANCE;
    }
}
