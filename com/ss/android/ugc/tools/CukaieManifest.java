package com.ss.android.ugc.tools;

import X.C0GCT;
import X.C1257840ijD;
import X.InterfaceC1377350lpy;
import X.InterfaceC2313291Fa0;
import X.InterfaceC699930RQu;
import android.app.Application;
import com.google.gson.Gson;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class CukaieManifest {
    public static final CukaieManifest LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final C1257840ijD LIZLLL;
    public static final C1257840ijD LJ;
    public static final C1257840ijD LJFF;
    public static final C1257840ijD LJI;
    public static final C1257840ijD LJII;
    public static final C1257840ijD LJIIIIZZ;
    public static final C1257840ijD LJIIIZ;
    public static final C1257840ijD LJIIJ;

    public final InterfaceC2313291Fa0 LIZIZ() {
        return (InterfaceC2313291Fa0) LJIIIZ.getValue(this, LIZIZ[7]);
    }

    public static final Application LIZ() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return (Application) LIZJ.getValue(cukaieManifest, LIZIZ[0]);
    }

    public static final boolean LIZJ() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return ((Boolean) LIZLLL.getValue(cukaieManifest, LIZIZ[1])).booleanValue();
    }

    public static final C0GCT LIZLLL() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return (C0GCT) LJI.getValue(cukaieManifest, LIZIZ[4]);
    }

    public static final Gson LJ() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return (Gson) LJ.getValue(cukaieManifest, LIZIZ[2]);
    }

    public static final InterfaceC699930RQu LJFF() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return (InterfaceC699930RQu) LJIIIIZZ.getValue(cukaieManifest, LIZIZ[6]);
    }

    public static final InterfaceC1377350lpy LJI() {
        CukaieManifest cukaieManifest = LIZ;
        cukaieManifest.getClass();
        return (InterfaceC1377350lpy) LJFF.getValue(cukaieManifest, LIZIZ[3]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CukaieManifest.class, "backendContext", "getBackendContext()Landroid/app/Application;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendDebug", "getBackendDebug()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendGson", "getBackendGson()Lcom/google/gson/Gson;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendMob", "getBackendMob()Lcom/ss/android/ugc/tools/mob/IMob;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendFileProvider", "getBackendFileProvider()Lcom/ss/android/ugc/tools/disk/ICTFileProvider;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendMonitor", "getBackendMonitor()Lcom/ss/android/ugc/tools/monitor/IMonitor;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(CukaieManifest.class, "backendLogger", "getBackendLogger()Lcom/ss/android/ugc/tools/utils/IToolsLogger;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(CukaieManifest.class, "appLaunchHandler", "getAppLaunchHandler()Lcom/ss/android/ugc/tools/launcher/IAppLaunchHandler;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(CukaieManifest.class, "logLaunchHandler", "getLogLaunchHandler()Lcom/ss/android/ugc/tools/launcher/ILogLaunchHandler;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
        LIZ = new CukaieManifest();
        LIZJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(699));
        LIZLLL = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(700));
        LJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(702));
        LJFF = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(703));
        LJI = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(701));
        LJII = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(704));
        LJIIIIZZ = new C1257840ijD(AFLambdaS314S0000000_16.get$arr$(862));
        LJIIIZ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(698));
        LJIIJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(705));
    }
}
