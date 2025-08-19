package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C432300GqX;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniStickerPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<ProviderEffect, Unit> {
    public InfiniStickerPanelComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniStickerPanelComponent.class, "requestSelectEffect2", "requestSelectEffect2(Lcom/ss/android/ugc/effectmanager/effect/model/ProviderEffect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ProviderEffect providerEffect) {
        invoke2(providerEffect);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ProviderEffect p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniStickerPanelComponent infiniStickerPanelComponent = (InfiniStickerPanelComponent) this.receiver;
        infiniStickerPanelComponent.getClass();
        infiniStickerPanelComponent.e4(new C432300GqX().apply(p0), p0.getExtra(), null);
    }
}
