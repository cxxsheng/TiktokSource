package com.ss.android.ugc.aweme.sticker.download;

import X.C0RUE;
import X.C0RUG;
import X.C0RUH;
import X.C0RUI;
import X.C700730RTw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.download.ResourceDownloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ResourceDownloadManager<Param, Target> {
    public final C0RUI<Param, Target> LIZ;
    public final C0RUH<Param, Target> LIZIZ;
    public final C0RUG<Param, Target> LIZJ;
    public final Queue<Param> LIZLLL;
    public Param LJ;
    public final TransmitHandler LJFF;
    public final Lazy LJI;
    public final C0RUE LJII;

    public final void LIZ() {
        if (this.LIZLLL.isEmpty()) {
            LIZIZ(new ALambdaS847S0100000_16(this, 819));
            return;
        }
        Param param = (Param) ((LinkedList) this.LIZLLL).poll();
        this.LJ = param;
        if (param == null) {
            LIZ();
            return;
        }
        C0RUI<Param, Target> c0rui = this.LIZ;
        Intrinsics.checkNotNull(param);
        try {
            c0rui.LIZ(param, c0rui.LIZ.nextTaskID()).LIZ(this.LJII);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.do.res39", "orunexta", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(new ALambdaS541S0200000_16((ResourceDownloadManager) this, e, (Exception) 90));
        }
    }

    public final void LIZIZ(final Function0<? extends Object> function0) {
        if (Intrinsics.areEqual(this.LJI.getValue(), ThreadMethodProxy.currentThread())) {
            try {
                function0.invoke();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.do.res39", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        this.LJFF.post(new Runnable(this) { // from class: X.0RUF
            public CallbackRunnable _d_p;
            public final /* synthetic */ ResourceDownloadManager<Param, Target> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object obj = this.a;
                Function0<Object> function02 = function0;
                obj.getClass();
                try {
                    function02.invoke();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.do.res39", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public ResourceDownloadManager(C700730RTw execTask, C0RUH listener, C0RUG onTaskExecListener) {
        Intrinsics.checkNotNullParameter(execTask, "execTask");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(onTaskExecListener, "onTaskExecListener");
        this.LIZ = execTask;
        this.LIZIZ = listener;
        this.LIZJ = onTaskExecListener;
        this.LIZLLL = new LinkedList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ResourceDownloadManager_<init>_mMainHandler");
        this.LJFF = transmitHandler;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(265));
        this.LJII = new C0RUE(this);
    }
}
