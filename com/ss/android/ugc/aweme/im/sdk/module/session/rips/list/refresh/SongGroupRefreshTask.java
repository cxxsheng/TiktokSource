package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C504980JkT;
import X.C873103Mo;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SongGroupRefreshTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;
    public final IMSongGroupLiveViewModel d;

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        ((LiveData) this.d.c.getValue()).observe(this.b, new C873103Mo(new ALambdaS896S0100000_12(this, 458)));
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        IMSongGroupLiveViewModel iMSongGroupLiveViewModel = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : readOnlySortedSessionList) {
            if (obj instanceof GroupSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IMSessionInteract) it.next()).LJIJI());
        }
        iMSongGroupLiveViewModel.al1(arrayList2);
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }

    public SongGroupRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
        int i = IMSongGroupLiveViewModel.d;
        this.d = C504980JkT.LIZ(activity);
    }
}
