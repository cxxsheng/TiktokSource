package com.ss.android.ad.splash.unit.resource;

import X.C18XR;
import X.C18XZ;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21363818cL;
import X.InterfaceC21342018Xf;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class ComplianceStyleResourceManager {
    public static final Lazy<ComplianceStyleResourceManager> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(108));

    public static void LIZ(C21363818cL c21363818cL, long j) {
        boolean zLIZ;
        if (c21363818cL != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(c21363818cL.LJJII);
            arrayList.addAll(c21363818cL.LJJIII);
            arrayList.addAll(c21363818cL.LJJIIJ);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                InterfaceC21342018Xf interfaceC21342018Xf = (InterfaceC21342018Xf) next;
                if (interfaceC21342018Xf instanceof C21342218Xh) {
                    zLIZ = C18XR.LIZ((C21342218Xh) interfaceC21342018Xf);
                } else if (interfaceC21342018Xf instanceof C21342518Xk) {
                    C21342518Xk c21342518Xk = (C21342518Xk) interfaceC21342018Xf;
                    if (c21342518Xk != null && c21342518Xk.LIZJ()) {
                        arrayList2.add(next);
                    }
                } else if (interfaceC21342018Xf instanceof C21342618Xl) {
                    zLIZ = ((C21342618Xl) interfaceC21342018Xf).LIZIZ();
                }
                if (zLIZ) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C18XZ.LIZ((InterfaceC21342018Xf) it2.next(), j);
            }
        }
    }
}
