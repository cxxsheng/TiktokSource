package com.ss.android.ugc.aweme.legoImp.task.scalpel.launch;

import X.C01IA;
import X.C01IJ;
import X.InterfaceC1274610jAG;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.launch.AppContextManagerIniter;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.ScalpelSLowLaunchInitHelper;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.ScalpelSlowLaunchConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SimpleLaunchConfig implements InterfaceC1274610jAG {
    public final Application LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1274610jAG
    public final void LJ() {
    }

    @Override // X.InterfaceC1274610jAG
    public final boolean LIZ() {
        return ((Boolean) this.LIZJ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1274610jAG
    public final boolean LJIIIIZZ() {
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1274610jAG
    public final boolean LIZIZ() {
        C01IJ c01ij = (C01IJ) this.LIZIZ.getValue();
        if (c01ij != null) {
            return c01ij.LJFF();
        }
        return false;
    }

    @Override // X.InterfaceC1274610jAG
    public final int LIZJ() {
        C01IJ c01ij = (C01IJ) this.LIZIZ.getValue();
        if (c01ij != null) {
            return c01ij.LJ();
        }
        return 3;
    }

    @Override // X.InterfaceC1274610jAG
    public final long LIZLLL() {
        C01IJ c01ij = (C01IJ) this.LIZIZ.getValue();
        if (c01ij != null) {
            return c01ij.LIZIZ();
        }
        return PageSessionHandleDelay.DEFAULT;
    }

    @Override // X.InterfaceC1274610jAG
    public final long LJFF() {
        C01IJ c01ij = (C01IJ) this.LIZIZ.getValue();
        if (c01ij != null) {
            return c01ij.LIZ();
        }
        return 4000L;
    }

    @Override // X.InterfaceC1274610jAG
    public final boolean LJI() {
        C01IJ c01ij = (C01IJ) this.LIZIZ.getValue();
        if (c01ij != null) {
            return c01ij.LIZJ();
        }
        return false;
    }

    @Override // X.InterfaceC1274610jAG
    public final void LJII() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimpleLaunchConfig_initScalpelSlowLaunch");
        transmitHandler.post(new Runnable() { // from class: X.0iD5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = ScalpelSLowLaunchInitHelper.LIZ;
                ScalpelSLowLaunchInitHelper.LIZ(new ScalpelSlowLaunchConfig());
            }
        });
    }

    public SimpleLaunchConfig(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((SimpleLaunchConfig$launchAutoStartConfig$2) new Function0<C01IJ>() { // from class: com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.SimpleLaunchConfig$launchAutoStartConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01IJ invoke() {
                return C01IA.LIZIZ();
            }
        });
        this.LIZJ = LazyKt__LazyJVMKt.lazy((SimpleLaunchConfig$jarvisIsOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.SimpleLaunchConfig$jarvisIsOpen$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                boolean z2 = true;
                if (AppContextManager.INSTANCE.getUpdateVersionCode() % 10000 == 9900) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Keva.getRepo("ab_repo_cold_boot").getBoolean("jarvis_enable_ab", false) && z) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        });
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.SimpleLaunchConfig$slowLaunchIsOpen$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean zIsMainProcess = ProcessUtils.isMainProcess(this.this$0.LIZ);
                boolean z = false;
                boolean z2 = AppContextManagerIniter.LIZ().getBoolean("slow_launch_monitor", false);
                if (zIsMainProcess && z2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
