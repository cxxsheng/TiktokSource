package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import X.C700310RSg;
import X.C708970Rki;
import X.C709000Rkl;
import X.InterfaceC691960QyN;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$5 extends FunctionReferenceImpl implements Function1<C709000Rkl<GenericEffectPanelModel>, Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$5(Object obj) {
        super(1, obj, C1826230xVy.class, "unSelectEffect", "unSelectEffect(Lcom/ss/android/ugc/aweme/sticker/view/internal/viewmodels/StickerSelectRequest;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709000Rkl<GenericEffectPanelModel> c709000Rkl) {
        invoke2(c709000Rkl);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709000Rkl<GenericEffectPanelModel> p0) {
        C700310RSg c700310RSgLIZLLL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.getClass();
        Effect effect = GenericEffectPanelModelKt.getEffect(p0.LIZ);
        if (effect != null && (c700310RSgLIZLLL = C708970Rki.LIZLLL(effect, p0.LIZIZ, RequestSource.UI_CLICK, p0.LJI)) != null) {
            c1826230xVy.v = null;
            InterfaceC691960QyN interfaceC691960QyNO0 = c1826230xVy.O0();
            if (interfaceC691960QyNO0 != null) {
                interfaceC691960QyNO0.LJFF(c700310RSgLIZLLL);
            }
        }
    }
}
