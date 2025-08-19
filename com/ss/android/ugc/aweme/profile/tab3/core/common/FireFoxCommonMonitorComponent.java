package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C039G;
import X.C0O4K;
import X.C19275810Mn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C1DZZ;
import X.C2263411Dbk;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263061DbB;
import X.InterfaceC2263621Dc5;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBugMonitorSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FireFoxCommonMonitorComponent extends AbsTabComponent implements InterfaceC2263621Dc5 {
    public static final /* synthetic */ Collection g;
    public final Lazy e = LazyKt__LazyJVMKt.lazy((FireFoxCommonMonitorComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonMonitorComponent$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FireFoxCommonMonitorComponent$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 482));

    static {
        ArrayList arrayList = new ArrayList(7);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.LOAD_FULL_USER, false, "onLoadFullUser"));
        arrayList.add(new C0O4K(102, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(105, 100, TabPageState.CLEAR_DATA, false, "onClearData"));
        arrayList.add(new C0O4K(106, 0, TabPageState.ON_PARENT_DESTROY_VIEW, false, "onParentDetroyView"));
        arrayList.add(new C0O4K(107, 0, TabPageState.ON_PARENT_STOP, false, "onParentStop"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxCommonMonitorComponent";
    }

    public final boolean LJIIIZ() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            return interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f  */
    @Override // X.InterfaceC2263621Dc5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gz0() {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonMonitorComponent.gz0():void");
    }

    public final void SD0(String from) {
        String strLJJJJLL;
        User user;
        int iLJJJ;
        User user2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!ProfileBugMonitorSettings.LIZ()) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        String uid = null;
        if (interfaceC2262671DaY != null) {
            strLJJJJLL = interfaceC2262671DaY.LJJJJLL();
        } else {
            strLJJJJLL = null;
        }
        if (LJIIIZ()) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this.b);
            if (c19290610SfLIZJ != null && (user2 = c19290610SfLIZJ.LJIIIIZZ) != null) {
                uid = user2.getUid();
            }
        } else {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ != null && (user = c19290610SfLIZ.LJIIIIZZ) != null) {
                uid = user.getUid();
            }
        }
        boolean zLJIIIZ = LJIIIZ();
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null) {
            iLJJJ = interfaceC2262671DaY2.LJJJ();
        } else {
            iLJJJ = 0;
        }
        final C2263411Dbk c2263411Dbk = new C2263411Dbk(uid, strLJJJJLL, from, zLJIIIZ, iLJJJ);
        ((Handler) this.e.getValue()).postDelayed(new Runnable() { // from class: X.1Dbn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2263401Dbj.LIZ(c2263411Dbk);
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        InterfaceC2262881Dat interfaceC2262881Dat;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (C1DZZ.LIZ(this) && (interfaceC2262881Dat = (InterfaceC2262881Dat) LIZJ(InterfaceC2262881Dat.class)) != null) {
            interfaceC2262881Dat.Ci1((InterfaceC2263061DbB) this.f.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C19275810Mn c19275810Mn;
        Boolean bool;
        if (i == 101) {
            SD0("loadFullUser");
            return;
        }
        if (i == 102) {
            if ((c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null && (bool = c19275810Mn.LIZ) != null && bool.booleanValue()) {
                SD0("setUserVisibleHint");
                return;
            }
            return;
        }
        if (i == 103) {
            SD0("onResume");
            return;
        }
        if (i == 104) {
            QmiHandler.removeCallbacksAndMessages2((Handler) this.e.getValue(), null);
            return;
        }
        if (i == 105) {
            gz0();
        } else if (i == 106) {
            gz0();
        } else if (i == 107) {
            gz0();
        }
    }
}
