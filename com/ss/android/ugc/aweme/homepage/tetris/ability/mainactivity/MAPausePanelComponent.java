package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C03ND;
import X.C0O4K;
import X.C788130Up6;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MAPausePanelComponent extends BaseComponent<ViewModel> implements C03ND {
    public static final /* synthetic */ Collection c;
    public boolean a = true;
    public long b;

    static {
        ArrayList arrayList = new ArrayList(3);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_RESUME, false, "beforeSuperOnResume"));
        arrayList.add(new C0O4K(103, 0, State.BEFORE_SUPER_ON_PAUSE, false, "beforeSuperOnPause"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPausePanelComponent";
    }

    @Override // X.C03ND
    public final boolean isPaused() {
        if (!this.a && SystemClock.uptimeMillis() >= this.b + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C03ND.class, this, activity);
            Intent intent = getActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "extra_splash_data");
            if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && !TextUtils.isEmpty(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("splash_open_url_extra"))) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "MAPausePanelComponent_onCreate");
                transmitHandler.postDelayed(new Runnable() { // from class: X.03Dc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b = SystemClock.uptimeMillis();
                    }
                }, 200L);
                return;
            }
            return;
        }
        if (i == 102) {
            this.a = false;
        } else if (i == 103) {
            this.a = true;
        }
    }
}
