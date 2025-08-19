package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import X.C708970Rki;
import X.InterfaceC691960QyN;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$8(Object obj) {
        super(0, obj, C1826230xVy.class, "clickClear", "clickClear()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        c1826230xVy.F0().mobTabClick("none", "none");
        c1826230xVy.v = null;
        if (c1826230xVy.A0().getCurrentEffect() != null) {
            c1826230xVy.A0().stickerChanges().clickSticker(null);
            InterfaceC691960QyN interfaceC691960QyNO0 = c1826230xVy.O0();
            if (interfaceC691960QyNO0 != null) {
                interfaceC691960QyNO0.LJFF(C708970Rki.LIZ(RequestSource.UI_CLICK, null, null, 6));
            }
        }
    }
}
