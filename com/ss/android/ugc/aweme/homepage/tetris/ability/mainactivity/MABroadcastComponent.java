package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C459630HtW;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MABroadcastComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public C459630HtW a;
    public volatile boolean b;

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MABroadcastComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            this.a = new C459630HtW();
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS841S0100000_10 aLambdaS841S0100000_10 = new ALambdaS841S0100000_10(this, 116);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("broadcast_component", aLambdaS841S0100000_10, true);
            return;
        }
        if (i == 102) {
            if (this.a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBroadCastRegister");
            }
            if (getActivity().getApplication() != null && this.b) {
                C459630HtW c459630HtW = this.a;
                if (c459630HtW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBroadCastRegister");
                    c459630HtW = null;
                }
                Application application = getActivity().getApplication();
                synchronized (c459630HtW) {
                    if (application != null) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(application, c459630HtW);
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai37", "unreg", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                        ((ArrayList) c459630HtW.a).clear();
                    }
                }
                this.b = false;
            }
        }
    }
}
