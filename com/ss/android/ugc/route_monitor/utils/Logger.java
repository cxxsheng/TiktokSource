package com.ss.android.ugc.route_monitor.utils;

import X.C1250900iY1;
import X.C1255330ifA;
import X.InterfaceC1253360ibz;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class Logger implements InterfaceC1253360ibz {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C1255330ifA LIZIZ;
    public static final Logger LIZJ;

    public final boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue(this, LIZ[0])).booleanValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Logger.class), "isDebug", "isDebug$route_monitor_release()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZJ = new Logger();
        LIZIZ = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1439));
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean LIZ(Throwable th) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if (interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.LIZ(th)) {
            return true;
        }
        if (!LIZIZ()) {
            return false;
        }
        th.getMessage();
        return true;
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean i(String str, String str2) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if ((interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.i(str, str2)) || LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean e(String str, String str2) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if ((interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.e(str, str2)) || LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean w(String str, String str2) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if ((interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.w(str, str2)) || LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean e(String str, String str2, Throwable th) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if ((interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.e(str, str2, th)) || LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1253360ibz
    public final boolean w(String str, String str2, Throwable th) {
        InterfaceC1253360ibz interfaceC1253360ibzLJIIJJI = C1250900iY1.LIZ().LJIIJJI();
        if ((interfaceC1253360ibzLJIIJJI != null && interfaceC1253360ibzLJIIJJI.w(str, str2, th)) || LIZIZ()) {
            return true;
        }
        return false;
    }
}
