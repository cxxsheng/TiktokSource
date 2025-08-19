package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1284600jQN;
import X.C1285200jRL;
import X.C1286050jSi;
import X.C171400eT;
import X.C819780Vz3;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.homepage.tetris.util.NewVersionUtil;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAJankComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public boolean a;

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_WINDOW_FOCUS_CHANGED_END, false, "onWindowFocusChangedEnd"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAJankComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        int i2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101 && bundle != null && bundle.getBoolean("onWindowFocusChanged_hasFocus") && Lego.INSTANCE.isColdBoot()) {
            boolean z2 = JankDataManager.LJFF;
            final JankDataManager jankDataManagerLIZ = C819780Vz3.LIZ();
            jankDataManagerLIZ.getClass();
            if (JankDataManager.LJFF && ((!C171400eT.LIZ || ApmDelegate.getInstance().getLogTypeSwitch("jankData")) && !jankDataManagerLIZ.LIZ && !jankDataManagerLIZ.LIZIZ)) {
                jankDataManagerLIZ.LIZ = true;
                if (!Intrinsics.areEqual(JankDataManager.LJII, JankDataManager.LIZ())) {
                    JankDataManager.LJII = JankDataManager.LIZ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(JankDataManager.LJIIJ);
                if (((Number) jankDataManagerLIZ.LIZLLL.getValue()).longValue() > 0) {
                    jankDataManagerLIZ.LJ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0Uix
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                jankDataManagerLIZ.LJ = null;
                                jankDataManagerLIZ.LIZIZ();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mon.JankDataManager$markStopInternal$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, ((Number) jankDataManagerLIZ.LIZLLL.getValue()).longValue(), TimeUnit.MILLISECONDS);
                }
            }
            if (!this.a) {
                if (((Boolean) NewVersionUtil.LIZ.getValue()).booleanValue()) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                if (C1284600jQN.LIZIZ) {
                    C1285200jRL.LIZIZ();
                }
                C1286050jSi c1286050jSi = C1284600jQN.LIZ;
                if (c1286050jSi != null) {
                    c1286050jSi.LIZIZ(i2, 30000L, "com.ss.android.ugc.aweme.main.MainActivity");
                }
                this.a = true;
            }
        }
    }
}
