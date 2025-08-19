package com.ss.android.ugc.aweme.tools.infini.guide;

import com.bytedance.keva.Keva;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniUserGuideUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniUserGuideUIComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniUserGuideUIComponent.class, "slideEffectVisibleChanged", "slideEffectVisibleChanged(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniUserGuideUIComponent infiniUserGuideUIComponent = (InfiniUserGuideUIComponent) this.receiver;
        if (z) {
            if (infiniUserGuideUIComponent.k == null) {
                infiniUserGuideUIComponent.k = Keva.getRepo(infiniUserGuideUIComponent.e);
            }
            Keva keva = infiniUserGuideUIComponent.k;
            if (keva != null) {
                keva.storeBoolean(infiniUserGuideUIComponent.f, true);
            }
        }
        infiniUserGuideUIComponent.rR0().setValue(Boolean.valueOf(z));
    }
}
