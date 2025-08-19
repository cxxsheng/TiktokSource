package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C1181404cz;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPublicGroupExperienceOptExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OwnerLiveStateRefreshTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;
    public final RipsSessionListLiveViewModel d;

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
        this.d.b.observe(this.b, new C1181404cz(new ALambdaS896S0100000_12(this, 456)));
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        RipsSessionListLiveViewModel ripsSessionListLiveViewModel = this.d;
        ripsSessionListLiveViewModel.a.clear();
        ripsSessionListLiveViewModel.c.clear();
        ripsSessionListLiveViewModel.e.clear();
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        if (!ImPublicGroupExperienceOptExp.LIZ()) {
            this.d.Zk1(readOnlySortedSessionList, null);
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
        if (ImPublicGroupExperienceOptExp.LIZ()) {
            List<Long> list2 = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.TAB_UPDATE_REFRESH_LIVE_STATE_TASK, new ALambdaS286S0300000_12(this, (OwnerLiveStateRefreshTask) allSessionList, list, (List<? extends SessionInteract>) 19), null);
        }
    }

    public OwnerLiveStateRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
        Intrinsics.checkNotNull(activity);
        this.d = (RipsSessionListLiveViewModel) ViewModelProviders.of(activity).get(RipsSessionListLiveViewModel.class);
    }
}
