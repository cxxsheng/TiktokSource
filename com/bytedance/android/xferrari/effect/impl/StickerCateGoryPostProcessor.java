package com.bytedance.android.xferrari.effect.impl;

import X.C0G77;
import X.C407810Fs8;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class StickerCateGoryPostProcessor extends C407810Fs8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerCateGoryPostProcessor(C0G77 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(configure, "configure");
    }

    @Override // X.C407810Fs8, X.InterfaceC413960G4x
    public final void LIZIZ(List<EffectCategoryModel> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(18));
        CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(19));
        super.LIZIZ(origin);
    }
}
