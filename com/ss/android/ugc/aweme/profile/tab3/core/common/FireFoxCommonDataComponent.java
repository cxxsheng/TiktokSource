package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.AbstractC1328450kZ6;
import X.C01AV;
import X.C0LQA;
import X.C0LQC;
import X.C0LQE;
import X.C0LQF;
import X.C0LQG;
import X.C2262591DaQ;
import X.C2262861Dar;
import X.C2263921DcZ;
import X.C547110LRa;
import X.C547370LSa;
import X.C565660M0j;
import X.InterfaceC2262671DaY;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class FireFoxCommonDataComponent extends AbsTabComponent implements C0LQE {
    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxCommonDataComponent";
    }

    public final void LJIIIZ() {
        long j;
        int iLJJJIL;
        C0LQF c0lqf;
        String strLJJJJLL;
        C0LQG c0lqgLJJJJJL;
        if (!C01AV.LIZ) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            j = c0lqgLJJJJJL.LJFF;
        } else {
            j = -1;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null) {
            iLJJJIL = interfaceC2262671DaY2.LJJJIL();
        } else {
            iLJJJIL = -1;
        }
        C565660M0j c565660M0jLJ = LJ();
        if (c565660M0jLJ != null && (c0lqf = (C0LQF) c565660M0jLJ.LIZIZ(C0LQF.class)) != null) {
            TriggerType triggerType = TriggerType.FAV_REQUEST;
            InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
            if (interfaceC2262671DaY3 != null) {
                strLJJJJLL = interfaceC2262671DaY3.LJJJJLL();
            } else {
                strLJJJJLL = null;
            }
            c0lqf.oi0(new C547110LRa(triggerType, new C547370LSa(strLJJJJLL, j, iLJJJIL)));
        }
    }

    @Override // X.C0LQE
    public final void fg1(C2262861Dar callback) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fragment fragment = this.b;
        if (fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0LQC(CoroutineExceptionHandler.Key, lifecycleScope, callback, this)), null, new FireFoxCommonDataComponent$doRealRefreshRequestOpt$2(this, callback, null), 2, null);
    }

    @Override // X.C0LQE
    public final void sc1(C2262591DaQ callback) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fragment fragment = this.b;
        if (fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0LQA(CoroutineExceptionHandler.Key, lifecycleScope, callback, this)), null, new FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2(this, callback, null), 2, null);
    }

    public final void LJIIJ(Throwable th, boolean z) {
        long j;
        Boolean boolValueOf;
        String strLJJJJLL;
        int size;
        C0LQF c0lqf;
        AbstractC1328450kZ6 adapter;
        List<T> list;
        C0LQG c0lqgLJJJJJL;
        C0LQG c0lqgLJJJJJL2;
        if (!C01AV.LIZ) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY.LJJJJJL()) != null) {
            j = c0lqgLJJJJJL2.LJFF;
        } else {
            j = -1;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL = interfaceC2262671DaY2.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
        } else {
            boolValueOf = null;
        }
        InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
        if (interfaceC2262671DaY3 == null || (strLJJJJLL = interfaceC2262671DaY3.LJJJJLL()) == null) {
            strLJJJJLL = "";
        }
        InterfaceC2262671DaY interfaceC2262671DaY4 = this.d;
        if (interfaceC2262671DaY4 != null && (adapter = interfaceC2262671DaY4.getAdapter()) != null && (list = adapter.mItems) != 0) {
            size = list.size();
        } else {
            size = -1;
        }
        C565660M0j c565660M0jLJ = LJ();
        if (c565660M0jLJ != null && (c0lqf = (C0LQF) c565660M0jLJ.LIZIZ(C0LQF.class)) != null) {
            c0lqf.oi0(new C547110LRa(TriggerType.FAV_RESPONSE, new C2263921DcZ(z, j, boolValueOf, size, strLJJJJLL, th)));
        }
    }
}
