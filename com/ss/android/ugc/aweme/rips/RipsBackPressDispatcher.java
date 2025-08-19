package com.ss.android.ugc.aweme.rips;

import X.C0XNK;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RipsBackPressDispatcher extends OnBackPressedCallback {
    public final Lazy LIZ;
    public final List<Function0<Boolean>> LIZIZ;
    public final List<Function0<Unit>> LIZJ;

    public final boolean LIZ() {
        Iterator<Function0<Boolean>> it = this.LIZIZ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().invoke().booleanValue()) {
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void handleOnBackPressed() {
        if (!LIZ()) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            Runnable runnable = (Runnable) this.LIZ.getValue();
            if (runnable != null) {
                runnable.run();
            }
        }
        try {
            C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.RipsBackPressDispatcher", "com_ss_android_ugc_aweme_rips_RipsBackPressDispatcher_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipsBackPressDispatcher(FragmentActivity fragmentActivity) {
        super(true);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(fragmentActivity, 392));
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }
}
