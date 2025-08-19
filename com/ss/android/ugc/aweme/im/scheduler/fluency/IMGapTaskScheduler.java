package com.ss.android.ugc.aweme.im.scheduler.fluency;

import X.C1738100vDp;
import X.C2029907qY;
import X.ChoreographerFrameCallbackC2334971GLk;
import X.InterfaceC2334881GLb;
import X.InterfaceC2334911GLe;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class IMGapTaskScheduler implements InterfaceC2334881GLb, Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC2334911GLe a;
    public volatile boolean b;
    public final LinkedBlockingDeque<TaskNode> c;
    public final AtomicBoolean d;
    public long e;
    public final Lazy f;
    public final Lazy g;

    public final ChoreographerFrameCallbackC2334971GLk LIZLLL() {
        return (ChoreographerFrameCallbackC2334971GLk) this.g.getValue();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.set(false);
        while (true) {
            if (this.e - SystemClock.uptimeMillis() <= ((C2029907qY) IMGapTaskSchedulerSettings.LIZIZ.getValue()).LIZ()) {
                IMLog2.LIZ(IMModuleTag.FLUENCY, "gap timeout wait next frame", null);
                break;
            }
            TaskNode taskNodePoll = this.c.poll();
            if (taskNodePoll == null) {
                break;
            } else if (!taskNodePoll.LIZLLL) {
                taskNodePoll.doResume();
                C1738100vDp.LIZ = true;
            }
        }
        Choreographer.getInstance().postFrameCallback(LIZLLL());
    }

    @Override // X.InterfaceC2334881GLb
    public final void LIZJ(Map<String, ? extends Object> env) {
        Intrinsics.checkNotNullParameter(env, "env");
    }

    public IMGapTaskScheduler(InterfaceC2334911GLe taskPool) {
        Intrinsics.checkNotNullParameter(taskPool, "taskPool");
        this.a = taskPool;
        this.c = new LinkedBlockingDeque<>();
        this.d = new AtomicBoolean(false);
        this.f = LazyKt__LazyJVMKt.lazy((IMGapTaskScheduler$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.scheduler.fluency.IMGapTaskScheduler$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "IMGapTaskScheduler$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 249));
    }

    @Override // X.InterfaceC2334881GLb
    public final void LIZ(int i) {
        if (i == 2) {
            this.b = true;
            QmiHandler.removeCallbacks2((Handler) this.f.getValue(), this);
            this.d.set(false);
            Choreographer.getInstance().removeFrameCallback(LIZLLL());
            return;
        }
        this.b = false;
        Choreographer.getInstance().removeFrameCallback(LIZLLL());
        Choreographer.getInstance().postFrameCallback(LIZLLL());
    }

    @Override // X.InterfaceC2334881GLb
    public final boolean LIZIZ(TaskNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.a.LIZLLL(node);
        this.c.add(node);
        Choreographer.getInstance().removeFrameCallback(LIZLLL());
        Choreographer.getInstance().postFrameCallback(LIZLLL());
        return true;
    }
}
