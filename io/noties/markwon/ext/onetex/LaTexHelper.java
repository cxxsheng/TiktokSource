package io.noties.markwon.ext.onetex;

import X.InterfaceC2220391BoY;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.edu.onetex.OneTeXInitializer;
import com.edu.onetex.latex.LaTeXEngine;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes43.dex */
public final class LaTexHelper implements InterfaceC2220391BoY {
    public static final /* synthetic */ KProperty[] LIZ;
    public static volatile InterfaceC2220391BoY LIZIZ;
    public static final Lazy LIZJ;
    public static final LaTexHelper LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LaTexHelper.class), "executor", "getExecutor$markwon_ext_onetex_release()Ljava/util/concurrent/ThreadPoolExecutor;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new LaTexHelper();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(299));
    }

    @Override // X.InterfaceC2220391BoY
    public final void LIZ(String str) {
        InterfaceC2220391BoY interfaceC2220391BoY = LIZIZ;
        if (interfaceC2220391BoY != null) {
            interfaceC2220391BoY.LIZ(str);
        }
    }

    @Override // X.InterfaceC2220391BoY
    public final void LIZIZ(long j) {
        InterfaceC2220391BoY interfaceC2220391BoY = LIZIZ;
        if (interfaceC2220391BoY != null) {
            interfaceC2220391BoY.LIZIZ(j);
        }
    }

    @Override // X.InterfaceC2220391BoY
    public final void LIZJ(String str) {
        InterfaceC2220391BoY interfaceC2220391BoY = LIZIZ;
        if (interfaceC2220391BoY != null) {
            interfaceC2220391BoY.LIZJ(str);
        }
    }

    public final void LIZLLL(Context context) {
        Context applicationContext;
        Context context2 = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (applicationContext instanceof Application) {
            context2 = applicationContext;
        }
        Application application = (Application) context2;
        if (application != null) {
            LaTeXEngine laTeXEngine = LaTeXEngine.INSTANCE;
            if (laTeXEngine.isInitialized()) {
                return;
            }
            synchronized (this) {
                if (laTeXEngine.isInitialized()) {
                    return;
                }
                try {
                    OneTeXInitializer.init(application);
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
