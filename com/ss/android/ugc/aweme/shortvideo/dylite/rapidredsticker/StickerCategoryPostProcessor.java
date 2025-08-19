package com.ss.android.ugc.aweme.shortvideo.dylite.rapidredsticker;

import X.C0G77;
import X.C407810Fs8;
import X.C701400RWl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class StickerCategoryPostProcessor extends C407810Fs8 {
    public final ShortVideoContext LIZJ;

    @Override // X.C407810Fs8, X.InterfaceC413960G4x
    public final void LIZIZ(List<EffectCategoryModel> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!C701400RWl.LIZIZ(this.LIZJ)) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(348));
        }
        super.LIZIZ(origin);
        CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(349));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerCategoryPostProcessor(ShortVideoContext shortVideoContext, C0G77 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZJ = shortVideoContext;
    }
}
