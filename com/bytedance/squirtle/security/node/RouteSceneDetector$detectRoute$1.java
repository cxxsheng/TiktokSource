package com.bytedance.squirtle.security.node;

import X.C02G4;
import X.C1233800i6R;
import X.C1235350i8w;
import X.C1235360i8x;
import X.C1235460i97;
import X.C1235590i9K;
import X.C1235810i9g;
import X.C530501vI;
import Y.ACallableS414S0100000_27;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.route.impl.RulerEngineExecute;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.SFWModuleName;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RouteSceneDetector$detectRoute$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1235360i8x a;
    public final /* synthetic */ C1235360i8x b;
    public final /* synthetic */ C02G4 c;

    public RouteSceneDetector$detectRoute$1(C1235360i8x c1235360i8x, C1235360i8x c1235360i8x2, C02G4 c02g4) {
        this.a = c1235360i8x;
        this.b = c1235360i8x2;
        this.c = c02g4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        C1235460i97 c1235460i97;
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        if (SFWManager.LJFF) {
            C1235810i9g c1235810i9g = C1235590i9K.LIZ;
            C1235360i8x c1235360i8x = this.a;
            C1235360i8x c1235360i8x2 = this.b;
            if (c1235360i8x2 != null && (c1235460i97 = c1235360i8x2.LJI) != null) {
                i = c1235460i97.LIZIZ;
            } else {
                i = -100;
            }
            String value = SFWModuleName.ROUTE_TRACE.getValue();
            RulerEngineExecute rulerEngineExecute = C1235590i9K.LJFF;
            if (rulerEngineExecute == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulerEngineExecute");
            }
            rulerEngineExecute.getClass();
            C02G4 c02g4 = c1235360i8x.LJIILL;
            if (c02g4 != null || (c02g4 = c1235360i8x.LJIILJJIL) != null) {
                Map<String, ?> mapLIZ = rulerEngineExecute.LIZ(i, c02g4, c1235360i8x);
                C530501vI c530501vI = SFWManager.LJ;
                if (c530501vI == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkControl");
                }
                List<String> listEmptyList = c530501vI.LIZ().get(value);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
                    Iterator<T> it = listEmptyList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (SecRulerAdapter.LIZJ.LIZ((String) it.next(), mapLIZ)) {
                            C1233800i6R c1233800i6R2 = SFWManager.LIZ;
                            ACallableS414S0100000_27 aCallableS414S0100000_27LJII = SFWManager.LJII(SFWModuleName.ROUTE_TRACE);
                            if (aCallableS414S0100000_27LJII != null) {
                                this.a.LJJ = ThreadUtils.LJ.submit(aCallableS414S0100000_27LJII);
                            }
                        }
                    }
                }
            }
            ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 72);
            C1233800i6R c1233800i6R3 = SFWManager.LIZ;
            SFWModuleName sFWModuleName = SFWModuleName.ROUTE_TRACE;
            if (SFWManager.LJI(sFWModuleName, aLambdaS858S0100000_27)) {
                C1235350i8w c1235350i8w = SFWLogTrace.LIZ;
                SFWLogTrace.LIZLLL(sFWModuleName.getValue());
            }
        }
    }
}
