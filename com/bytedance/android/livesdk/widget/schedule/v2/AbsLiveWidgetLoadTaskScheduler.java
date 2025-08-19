package com.bytedance.android.livesdk.widget.schedule.v2;

import X.C069W;
import X.C069X;
import X.C1544805uV;
import X.C1GQ4;
import X.C1GQ6;
import X.C1GQA;
import X.C1GQC;
import X.C1GQD;
import X.C1GQE;
import X.InterfaceC1144304Sw;
import X.InterfaceC2336181GQb;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class AbsLiveWidgetLoadTaskScheduler implements ILiveWidgetLoadTaskScheduler {
    public final C069X LIZ;
    public final InterfaceC1144304Sw<C1544805uV> LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public DataCenter LJIIIIZZ;
    public boolean LJIIIZ;
    public final C069W LJIIJ;
    public boolean LJIIJJI;
    public final C069W LJIIL;
    public boolean LJIILIIL;
    public final C069W LJIILJJIL;
    public boolean LJIILL;
    public final C069W LJIILLIIL;
    public boolean LJIIZILJ;
    public final C069W LJIJ;
    public final C1GQC LJIJI;
    public final C1GQD LJIJJ;
    public final C1GQE LJIJJLI;

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onAllWidgetLoaded() {
        this.LJI = true;
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onP1WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onP2WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onContinueShow() {
        if (this.LIZ.checkCanLoad() && (!this.LJII)) {
            C1544805uV c1544805uV = this.LIZIZ.get();
            if (!this.LIZLLL) {
                this.LIZ.onRoomEnterSuccess(c1544805uV.LIZ);
            }
            this.LJ = true;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onDirectCompleteShow() {
        if (this.LIZ.checkCanLoad() && (!this.LJII)) {
            this.LIZ.onRoomEnterSuccess(this.LIZIZ.get().LIZ);
            this.LJ = true;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onPartShow() {
        if (this.LIZ.checkCanLoad() && (!this.LJII)) {
            C1544805uV c1544805uV = this.LIZIZ.get();
            boolean z = c1544805uV.LIZIZ;
            this.LIZLLL = z;
            if (z) {
                this.LIZ.onRoomEnterSuccess(c1544805uV.LIZ);
                this.LJ = true;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void onDestroy() {
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        this.LJIIIIZZ = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIIJ);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIIL);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIILJJIL);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIILLIIL);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIJ);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void setData(DataCenter dataCenter) {
        this.LJIIIIZZ = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP0WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZJ(this.LJIJI, task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP1WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZJ(this.LJIJJ, task, widgetVisibilityControl);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void scheduleP2WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        LIZJ(this.LJIJJLI, task, widgetVisibilityControl);
    }

    public AbsLiveWidgetLoadTaskScheduler(C069X widgetLoadStep, InterfaceC1144304Sw<C1544805uV> interactionRoomSupplier) {
        Intrinsics.checkNotNullParameter(widgetLoadStep, "widgetLoadStep");
        Intrinsics.checkNotNullParameter(interactionRoomSupplier, "interactionRoomSupplier");
        this.LIZ = widgetLoadStep;
        this.LIZIZ = interactionRoomSupplier;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler$sHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AbsLiveWidgetLoadTaskScheduler$sHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZLLL = true;
        this.LJIIJ = new C069W(this, new ALambdaS940S0100000_3(this, 20));
        this.LJIIL = new C069W(this, new ALambdaS940S0100000_3(this, 18));
        this.LJIILJJIL = new C069W(this, new ALambdaS940S0100000_3(this, 21));
        this.LJIILLIIL = new C069W(this, new ALambdaS940S0100000_3(this, 22));
        this.LJIJ = new C069W(this, new ALambdaS940S0100000_3(this, 19));
        this.LJIJI = new C1GQC(AFLambdaS299S0000000_3.get$arr$(393));
        this.LJIJJ = new C1GQD(AFLambdaS299S0000000_3.get$arr$(394));
        this.LJIJJLI = new C1GQE(AFLambdaS299S0000000_3.get$arr$(395));
    }

    public final void LIZJ(C1GQ4 c1gq4, C1GQ6 c1gq6, final IWidgetVisibilityControl iWidgetVisibilityControl) {
        if (!(!this.LJII)) {
            return;
        }
        c1gq6.LIZ(new InterfaceC2336181GQb<C1GQ6>() { // from class: X.1GQH
            @Override // X.InterfaceC2336181GQb
            public final void LIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZJ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetInVisible();
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZLLL(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                iWidgetVisibilityControl.setWidgetVisible();
            }
        });
        c1gq6.b.LIZLLL.transition(C1GQA.LIZ, null);
        c1gq6.LIZIZ(true);
    }
}
