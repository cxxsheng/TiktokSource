package com.ss.android.ugc.aweme.commercialize.feed.loki.bridges;

import X.C1567810qnA;
import X.C1569060qpB;
import X.InterfaceC1520890pZU;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiXBridgeMethodFinderImpl implements InterfaceC1520890pZU {
    public C1567810qnA LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 315));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 703));

    @Override // X.InterfaceC1520890pZU
    public final void LIZ(Object obj) {
        if (obj instanceof C1567810qnA) {
            this.LIZ = (C1567810qnA) obj;
        } else {
            if (!(obj instanceof C1569060qpB)) {
                return;
            }
            final C1569060qpB c1569060qpB = (C1569060qpB) obj;
            this.LIZ = new C1567810qnA(c1569060qpB) { // from class: X.0qpC
                public final C1569060qpB LJIIIZ;
                public Context LJIIJ;
                public ILokiBus LJIIJJI;
                public Aweme LJIIL;
                public InterfaceC21510018zv LJIILIIL;

                @Override // X.C1569040qp9
                public final Fragment LIZLLL() {
                    return this.LJIIIZ.LIZJ;
                }

                @Override // X.C1567810qnA
                public final InterfaceC1564960qiZ LJIIJ() {
                    return this.LJIIIZ.LJFF;
                }

                @Override // X.C1567810qnA
                public final C21615119bm LJIIJJI() {
                    return this.LJIIIZ.LJ;
                }

                @Override // X.C1569040qp9
                public final Aweme LIZIZ() {
                    Aweme aweme = this.LJIIL;
                    if (aweme == null) {
                        return this.LJIIIZ.LIZLLL;
                    }
                    return aweme;
                }

                @Override // X.C1569040qp9
                public final Context LIZJ() {
                    Context context = this.LJIIJ;
                    if (context == null) {
                        return this.LJIIIZ.LIZIZ;
                    }
                    return context;
                }

                @Override // X.C1569040qp9
                public final InterfaceC21510018zv LJ() {
                    InterfaceC21510018zv interfaceC21510018zv = this.LJIILIIL;
                    if (interfaceC21510018zv == null) {
                        return this.LJIIIZ.LJII;
                    }
                    return interfaceC21510018zv;
                }

                @Override // X.C1569040qp9
                public final ILokiBus LJFF() {
                    ILokiBus iLokiBus = this.LJIIJJI;
                    if (iLokiBus == null) {
                        return this.LJIIIZ.LJI;
                    }
                    return iLokiBus;
                }

                @Override // X.C1569040qp9
                public final void LJI(Aweme aweme) {
                    this.LJIIL = aweme;
                }

                @Override // X.C1569040qp9
                public final void LJII(Context context) {
                    this.LJIIJ = context;
                }

                @Override // X.C1569040qp9
                public final void LJIIIIZZ(InterfaceC21510018zv interfaceC21510018zv) {
                    this.LJIILIIL = interfaceC21510018zv;
                }

                @Override // X.C1569040qp9
                public final void LJIIIZ(ILokiBus iLokiBus) {
                    this.LJIIJJI = iLokiBus;
                }

                {
                    Intrinsics.checkNotNullParameter(c1569060qpB, "factory");
                    this.LJIIIZ = c1569060qpB;
                }
            };
        }
    }

    @Override // X.InterfaceC1520890pZU
    public final IDLXBridgeMethod LIZIZ(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            IDLXBridgeMethod iDLXBridgeMethodFindMethod = ((MethodFinder) it.next()).findMethod("", methodName);
            if (iDLXBridgeMethodFindMethod != null) {
                return iDLXBridgeMethodFindMethod;
            }
        }
        return null;
    }
}
