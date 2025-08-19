package com.ss.android.ugc.aweme.tools.infini.effect.slide;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniSlideSlipBottomStickerComponent$slideSlipStickerSourceManager$2$2$1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
    public InfiniSlideSlipBottomStickerComponent$slideSlipStickerSourceManager$2$2$1(Object obj) {
        super(1, obj, EffectFilterRegistry.class, "filter", "filter(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Effect p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((EffectFilterRegistry) this.receiver).LIZ(p0));
    }
}
