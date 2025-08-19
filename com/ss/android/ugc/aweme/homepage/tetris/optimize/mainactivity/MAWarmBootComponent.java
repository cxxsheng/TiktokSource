package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.AbstractC673860QOn;
import X.C039G;
import X.C0O4K;
import X.C0QLV;
import X.C1289910jYw;
import X.C1289920jYx;
import X.C673850QOm;
import X.InterfaceC1017790cU2;
import Y.AConsumerS185S0000000_27;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.view.KeyEventDispatcher;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes21.dex */
public final class MAWarmBootComponent extends BaseComponent<Object> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(6);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_RESUME, false, "beforeSuperOnResume"));
        arrayList.add(new C0O4K(103, 0, State.BEFORE_SUPER_ON_PAUSE, false, "beforeSuperOnPause"));
        arrayList.add(new C0O4K(104, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(105, 0, State.BEFORE_SUPER_ON_DESTROY, false, "beforeSuperOnDestroy"));
        arrayList.add(new C0O4K(106, 0, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAWarmBootComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        int i2;
        InterfaceC1017790cU2 inflater;
        AbstractC673860QOn abstractC673860QOn;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (bundle != null && bundle.getBoolean("savedInstanceState_exist", false)) {
                z2 = true;
            } else {
                z2 = false;
            }
            WarmBootLogger.LIZIZ = SystemClock.uptimeMillis();
            C1289910jYw.LIZJ = false;
            if (z2) {
                if (C1289910jYw.LIZ) {
                    i2 = 5;
                } else {
                    i2 = 4;
                }
            } else if (C1289910jYw.LIZ) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            C1289910jYw.LIZ(i2);
            C1289910jYw.LIZ = false;
            KeyEventDispatcher.Component activity = getActivity();
            if (C1289920jYx.LIZ) {
                if (activity != null && (activity instanceof C0QLV) && (inflater = ((C0QLV) activity).getInflater()) != null && (inflater instanceof AbstractC673860QOn) && (abstractC673860QOn = (AbstractC673860QOn) inflater) != null) {
                    C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d0888, 2);
                    c673850QOmLJ.LIZIZ();
                    return;
                }
                return;
            }
            C1289920jYx.LIZ = true;
            return;
        }
        if (i == 102) {
            if (C1289910jYw.LIZJ) {
                C1289910jYw.LIZJ = false;
                C1289910jYw.LIZ(3);
                return;
            }
            return;
        }
        if (i == 103) {
            WarmBootLogger.LIZ = false;
            if (!C1289910jYw.LIZIZ) {
                C1289910jYw.LIZIZ = true;
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS185S0000000_27(0));
                return;
            }
            return;
        }
        if (i == 104) {
            WarmBootLogger.LIZ = false;
            return;
        }
        if (i == 105) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                WarmBootLogger.LIZ = true;
                WarmBootLogger.LIZIZ = 0L;
                WarmBootLogger.LIZ().clear();
                WarmBootLogger.LIZIZ().clear();
                return;
            }
            return;
        }
        if (i == 106 && bundle != null && !bundle.getBoolean("onWindowFocusChanged_hasFocus")) {
            WarmBootLogger.LIZ = false;
        }
    }
}
