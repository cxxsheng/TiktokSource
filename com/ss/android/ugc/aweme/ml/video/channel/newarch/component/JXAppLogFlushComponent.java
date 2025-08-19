package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C03RJ;
import X.C1B8J;
import X.C1I4Y;
import X.C958503i8;
import X.RunnableC2381411I4a;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.JXAppLogFlushComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class JXAppLogFlushComponent extends C1B8J {
    public boolean d;
    public final TransmitHandler f;
    public final C1I4Y g;
    public final long b = ((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getInterval();
    public boolean c = true;
    public final RunnableC2381411I4a e = new Runnable() { // from class: X.1I4a
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            JXAppLogFlushComponent jXAppLogFlushComponent = this.a;
            jXAppLogFlushComponent.c = true;
            if (jXAppLogFlushComponent.d) {
                jXAppLogFlushComponent.d = false;
                jXAppLogFlushComponent.c = false;
                jXAppLogFlushComponent.f.postDelayed(jXAppLogFlushComponent.e, jXAppLogFlushComponent.b);
                AppLog.flush();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1I4a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1I4Y] */
    public JXAppLogFlushComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JXAppLogFlushComponent_<init>_handler");
        this.f = transmitHandler;
        this.g = new C03RJ() { // from class: X.1I4Y
            @Override // X.C03RJ
            public void onEvent(String event) {
                List listLIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                if (((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getEnable() && (listLIZ = C03WU.LIZ()) != null && listLIZ.contains(event)) {
                    final JXAppLogFlushComponent jXAppLogFlushComponent = this.LIZ;
                    jXAppLogFlushComponent.f.post(new Runnable() { // from class: X.1I4Z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            JXAppLogFlushComponent jXAppLogFlushComponent2 = jXAppLogFlushComponent;
                            if (jXAppLogFlushComponent2.c) {
                                jXAppLogFlushComponent2.c = false;
                                jXAppLogFlushComponent2.f.postDelayed(jXAppLogFlushComponent2.e, jXAppLogFlushComponent2.b);
                                AppLog.flush();
                                return;
                            }
                            jXAppLogFlushComponent2.d = true;
                        }
                    });
                }
            }
        };
    }

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        if (z) {
            CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList = C958503i8.LIZ;
            C958503i8.LIZ(this.g);
        } else {
            CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList2 = C958503i8.LIZ;
            C958503i8.LIZJ(this.g);
        }
    }
}
