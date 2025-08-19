package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.C0U93;
import X.C1373030lj0;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C733600SjL;
import X.C733610SjM;
import X.C768780Tyz;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC767530Twy;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniPlayControlComponentV3$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniPlayControlComponentV3$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniPlayControlComponentV3.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        C0U93 c0u93LIZLLL;
        C0U93 c0u93LIZLLL2;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        List<BaseSticker> listLJLLI;
        InfiniPlayControlComponentV3 infiniPlayControlComponentV3 = (InfiniPlayControlComponentV3) this.receiver;
        infiniPlayControlComponentV3.getClass();
        if (z) {
            CreativeMonitorExperiment.LJII("play_bar_move", new ALambdaS893S0100000_9(infiniPlayControlComponentV3, 982));
            infiniPlayControlComponentV3.setState(AFLambdaS387S0000000_29.get$arr$(336));
            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) infiniPlayControlComponentV3.k.getValue(infiniPlayControlComponentV3, InfiniPlayControlComponentV3.v[8]);
            if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && (listLJLLI = interfaceC733950SjuInvoke.LJLLI()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJLLI) {
                    if (obj instanceof C733610SjM) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C733600SjL c733600SjL = (C733600SjL) it.next();
                    if (c733600SjL.LJLJI()) {
                        c733600SjL.LJLIIL();
                        c733600SjL.L0.hideBubble();
                    }
                }
            }
            infiniPlayControlComponentV3.t0().mj(C1373030lj0.LIZIZ);
            InterfaceC767530Twy interfaceC767530TwyU0 = infiniPlayControlComponentV3.u0();
            if (interfaceC767530TwyU0 != null && (c0u93LIZLLL2 = C768780Tyz.LIZLLL(interfaceC767530TwyU0)) != null) {
                c0u93LIZLLL2.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.PreviewProgressTouchNeedSkipSelf);
                return;
            }
            return;
        }
        infiniPlayControlComponentV3.setState(new ALambdaS913S0100000_29(infiniPlayControlComponentV3, 956));
        infiniPlayControlComponentV3.t0().rW(C1373030lj0.LIZIZ);
        InterfaceC767530Twy interfaceC767530TwyU02 = infiniPlayControlComponentV3.u0();
        if (interfaceC767530TwyU02 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyU02)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.PreviewProgressTouchNeedSkipSelf);
        }
    }
}
