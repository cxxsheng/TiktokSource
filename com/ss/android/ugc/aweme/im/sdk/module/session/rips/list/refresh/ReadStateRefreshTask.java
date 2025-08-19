package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C1723450uqC;
import X.C20433614qh;
import X.C873003Mn;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ReadStateRefreshTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;
    public final RipsSessionListMsgReadStateViewModel d;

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
    public final void onCreate() {
        this.d.k.observe(this.b, new C873003Mn(new ALambdaS896S0100000_12(this, 457)));
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = this.d;
        ripsSessionListMsgReadStateViewModel.a.clear();
        ripsSessionListMsgReadStateViewModel.b.clear();
        ripsSessionListMsgReadStateViewModel.l = false;
        ripsSessionListMsgReadStateViewModel.c.clear();
        IMLog.i("SessionListMsgState", "clear ConversationMemoryCache");
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJ().LJIILL();
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModel = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : readOnlySortedSessionList) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IMSessionInteract) it.next()).LJIJI());
        }
        ripsSessionListMsgReadStateViewModel.cl1(arrayList2);
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }

    public ReadStateRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1(activity);
        Intrinsics.checkNotNullExpressionValue(ripsSessionListMsgReadStateViewModelYk1, "get(...)");
        this.d = ripsSessionListMsgReadStateViewModelYk1;
    }
}
