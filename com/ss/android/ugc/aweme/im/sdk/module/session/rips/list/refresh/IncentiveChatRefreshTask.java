package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C1855070yGU;
import X.C505300Jkz;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IncentiveChatRefreshTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final List<SessionInteract> c;
    public final Lazy d;

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
    }

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        ((ArrayList) this.c).clear();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
    }

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        c1855070yGU.LJI().LJJIIJZLJL().observe(this.b, new C505300Jkz(new ALambdaS896S0100000_12(this, 451)));
        c1855070yGU.LJI().LJ().observe(this.b, new C505300Jkz(new ALambdaS896S0100000_12(this, 452)));
        c1855070yGU.LJI().LJJIJIIJIL().observe(this.b, new C505300Jkz(new ALambdaS896S0100000_12(this, 453)));
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(readOnlySortedSessionList);
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }

    public IncentiveChatRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(951));
    }
}
