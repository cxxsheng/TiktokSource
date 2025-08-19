package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.C013X;
import X.C505160Jkl;
import X.C505310Jl0;
import X.C515860K4v;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import X.InterfaceC505010JkW;
import X.InterfaceC505020JkX;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPublicGroupExperienceOptExp;
import com.ss.android.ugc.aweme.im.live.IMChatProxy;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveStateRefreshTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;
    public final InterfaceC505010JkW d;
    public final InterfaceC505020JkX e;
    public Set<String> f;

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
        InterfaceC505010JkW interfaceC505010JkW = this.d;
        if (interfaceC505010JkW != null) {
            interfaceC505010JkW.clearCache();
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        LiveData liveData;
        LiveData liveData2;
        if (C013X.LIZIZ.LIZ()) {
            InterfaceC505010JkW interfaceC505010JkW = this.d;
            if (interfaceC505010JkW != null && (liveData2 = (LiveData) ((IMLiveStatusRepository) interfaceC505010JkW).g.getValue()) != null) {
                liveData2.observe(this.b, new C505310Jl0(new ALambdaS896S0100000_12(this, 454)));
                return;
            }
            return;
        }
        InterfaceC505010JkW interfaceC505010JkW2 = this.d;
        if (interfaceC505010JkW2 == null || (liveData = (LiveData) ((IMLiveStatusRepository) interfaceC505010JkW2).f.getValue()) == null) {
            return;
        }
        liveData.observe(this.b, new C505310Jl0(new ALambdaS896S0100000_12(this, 455)));
    }

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
        InterfaceC505020JkX interfaceC505020JkX = this.e;
        if (interfaceC505020JkX != null) {
            boolean z2 = !z;
            IMChatProxy iMChatProxy = (IMChatProxy) interfaceC505020JkX;
            C515860K4v c515860K4v = (C515860K4v) ABManager.getInstance().getValueSafely(true, "im_list_fetch_live_status_opt", 31744, C515860K4v.class, C505160Jkl.LIZ);
            if (c515860K4v != null && c515860K4v.LIZIZ()) {
                if (z2) {
                    iMChatProxy.LIZ().tr("sessionListVisible");
                    iMChatProxy.LIZ().l41(false);
                } else {
                    iMChatProxy.LIZ().Ix();
                }
            }
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        InterfaceC505020JkX interfaceC505020JkX;
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
        if (!ImPublicGroupExperienceOptExp.LIZ() && (interfaceC505020JkX = this.e) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : readOnlySortedSessionList) {
                if (obj instanceof IMSessionInteract) {
                    arrayList.add(obj);
                }
            }
            ((IMChatProxy) interfaceC505020JkX).LIZIZ(arrayList, null);
        }
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        InterfaceC505020JkX interfaceC505020JkX;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
        if (ImPublicGroupExperienceOptExp.LIZ() && (interfaceC505020JkX = this.e) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : allSessionList) {
                if (obj instanceof IMSessionInteract) {
                    arrayList2.add(obj);
                }
            }
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof IMSessionInteract) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            ((IMChatProxy) interfaceC505020JkX).LIZIZ(arrayList2, arrayList);
        }
    }

    public LiveStateRefreshTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
        this.d = LiveOuterService.LLLLLLIL().LLJLLL(activity);
        this.e = LiveOuterService.LLLLLLIL().LLLLILI(activity);
        this.f = SetsKt__SetsKt.emptySet();
    }
}
