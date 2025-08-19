package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C1181504d0;
import X.C1754270vdu;
import X.C1860610yPQ;
import X.C504990JkU;
import X.InterfaceC2247141Cqb;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import Y.ACallableS399S0100000_12;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UserActiveRefreshTask implements InterfaceC504900JkL, InterfaceC2247141Cqb {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;
    public final SessionListUserActiveViewModel d;
    public boolean e;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        this.d.Yk1();
        C1754270vdu.LIZ().getProxy().unregisterAppStateCallback(this);
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        if (this.e) {
            Collection<SessionInteract> collectionValues = this.c.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (obj instanceof IMSessionInteract) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IMSessionInteract iMSessionInteract = (IMSessionInteract) it.next();
                C1860610yPQ.LIZ.getClass();
                C1860610yPQ.LIZIZ(iMSessionInteract);
                arrayList2.add(Unit.INSTANCE);
            }
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        this.d.Zk1().observe(this.b, new C1181504d0(new ALambdaS896S0100000_12(this, 459)));
        this.e = true;
        Collection<SessionInteract> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IMSessionInteract iMSessionInteract = (IMSessionInteract) it.next();
            C1860610yPQ.LIZ.getClass();
            C1860610yPQ.LIZIZ(iMSessionInteract);
            arrayList2.add(Unit.INSTANCE);
        }
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        SessionListUserActiveViewModel sessionListUserActiveViewModel = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : readOnlySortedSessionList) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        sessionListUserActiveViewModel.gl1(arrayList);
    }

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
        this.e = !z;
        if (z) {
            C1860610yPQ.LIZ.getClass();
            ((ConcurrentHashMap) C1860610yPQ.LIZLLL).clear();
            ImTask.callInBackground("OnlineSayHelloHelper", new ACallableS399S0100000_12(this, 24));
            return;
        }
        Collection<SessionInteract> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IMSessionInteract iMSessionInteract = (IMSessionInteract) it.next();
            C1860610yPQ.LIZ.getClass();
            C1860610yPQ.LIZIZ(iMSessionInteract);
            arrayList2.add(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }

    public UserActiveRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
        this.d = C504990JkU.LIZ(activity);
    }
}
