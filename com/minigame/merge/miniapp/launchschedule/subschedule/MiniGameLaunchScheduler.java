package com.minigame.merge.miniapp.launchschedule.subschedule;

import X.C484670Iso;
import X.InterfaceC482100Iof;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.DependLaunchTask;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameLaunchScheduler implements InterfaceC482100Iof {
    public final C484670Iso LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final AbsentValue<MiniAppFileDao> LJ;

    @Override // X.InterfaceC482100Iof
    public final String getLaunchType() {
        return "micro_game";
    }

    public final LaunchScheduler LIZ() {
        return (LaunchScheduler) this.LIZIZ.getValue();
    }

    public final LoadStateManager LIZIZ() {
        return (LoadStateManager) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC482100Iof
    public final Chain<MiniAppFileDao> waitMetaResult() {
        return Chain.Companion.create().waitIfAbsent(this.LJ);
    }

    public MiniGameLaunchScheduler(C484670Iso mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        this.LIZ = mApp;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 421));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 423));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 422));
        this.LJ = new AbsentValue<>();
        LIZ().postRun(new DependLaunchTask() { // from class: X.0IWx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ().enableHotRestartReady();
            }

            {
                super("restart_ready", "tmg_first_paint");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    @Override // X.InterfaceC482100Iof
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleStartLaunch(com.bytedance.bdp.bdpbase.schema.SchemaInfo r10, com.tt.miniapp.container.LaunchData r11) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler.handleStartLaunch(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.tt.miniapp.container.LaunchData):void");
    }
}
