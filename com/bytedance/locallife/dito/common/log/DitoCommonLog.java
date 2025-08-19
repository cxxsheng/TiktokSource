package com.bytedance.locallife.dito.common.log;

import X.C1912610zlI;
import X.C1912680zlP;
import X.InterfaceC1912420zkz;
import X.InterfaceC1916400zrP;
import com.bytedance.locallife.dito.Dito;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoCommonLog implements InterfaceC1916400zrP {
    public static final DitoCommonLog LIZ = new DitoCommonLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(233));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(232));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1916400zrP
    public final void d(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 3 >= LIZ()) {
            Dito dito = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI != null) {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                ((C1912610zlI) interfaceC1912420zkzLJI).LIZ(tag, string);
            }
        }
    }

    @Override // X.InterfaceC1916400zrP
    public final void e(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 6 >= LIZ()) {
            Dito dito = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI != null) {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                ((C1912610zlI) interfaceC1912420zkzLJI).LIZIZ(tag, string);
                return;
            }
            return;
        }
        if (obj == null) {
            return;
        }
        obj.toString();
    }

    @Override // X.InterfaceC1916400zrP
    public final void i(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 4 >= LIZ()) {
            Dito dito = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI != null) {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                ((C1912610zlI) interfaceC1912420zkzLJI).LIZJ(tag, string);
            }
        }
    }

    @Override // X.InterfaceC1916400zrP
    public final void w(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 5 >= LIZ()) {
            Dito dito = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI != null) {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                ((C1912610zlI) interfaceC1912420zkzLJI).LIZLLL(tag, string);
            }
        }
    }
}
