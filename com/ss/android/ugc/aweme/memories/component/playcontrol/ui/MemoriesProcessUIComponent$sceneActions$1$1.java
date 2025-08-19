package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import X.C0U93;
import X.C1373260ljN;
import X.C1373290ljQ;
import X.C1373400ljb;
import X.C1373420ljd;
import X.C1373480ljj;
import X.C768780Tyz;
import X.InterfaceC1373240ljL;
import X.InterfaceC767530Twy;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesProcessUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MemoriesProcessUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, MemoriesProcessUIComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        C0U93 c0u93D81;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93D812;
        C0U93 c0u93LIZIZ2;
        MemoriesProcessUIComponent memoriesProcessUIComponent = (MemoriesProcessUIComponent) this.receiver;
        memoriesProcessUIComponent.getClass();
        if (z) {
            memoriesProcessUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(119));
            memoriesProcessUIComponent.s0().mj(C1373480ljj.LIZIZ);
            InterfaceC767530Twy interfaceC767530TwyT0 = memoriesProcessUIComponent.t0();
            if (interfaceC767530TwyT0 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyT0)) != null) {
                c0u93LIZIZ2.LJFF(new C1373260ljN(InterfaceC1373240ljL.class), UIAreaManagerReason.Empty);
            }
            InterfaceC767530Twy interfaceC767530TwyT02 = memoriesProcessUIComponent.t0();
            if (interfaceC767530TwyT02 != null && (c0u93D812 = interfaceC767530TwyT02.D81(UIAreaGroupName.EDITOR_PUBLISH)) != null) {
                c0u93D812.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.Empty);
                return;
            }
            return;
        }
        memoriesProcessUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(120));
        memoriesProcessUIComponent.s0().rW(C1373480ljj.LIZIZ);
        InterfaceC767530Twy interfaceC767530TwyT03 = memoriesProcessUIComponent.t0();
        if (interfaceC767530TwyT03 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyT03)) != null) {
            c0u93LIZIZ.LJFF(new C1373400ljb(InterfaceC1373240ljL.class, null), UIAreaManagerReason.Empty);
        }
        InterfaceC767530Twy interfaceC767530TwyT04 = memoriesProcessUIComponent.t0();
        if (interfaceC767530TwyT04 == null || (c0u93D81 = interfaceC767530TwyT04.D81(UIAreaGroupName.EDITOR_PUBLISH)) == null) {
            return;
        }
        c0u93D81.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.Empty);
    }
}
