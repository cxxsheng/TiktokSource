package com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom;

import X.AbstractC21647719h2;
import X.AnonymousClass1415;
import X.C039G;
import X.C0O4K;
import X.C565630M0g;
import Y.AObjectS183S0100000_48;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowFeedRedPointViewProxy;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BottomFollowTabRedPointComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(4);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "BottomFollowTabRedPointComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FragmentActivity fragmentActivity;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            return;
        }
        if (i == 102) {
            FollowRedPointHelper followRedPointHelper = FollowRedPointHelper.LIZ;
            Fragment fragment = getFragment();
            Intrinsics.checkNotNull(fragment);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(activity, "activity");
            FollowRedPointHelper.LJIILJJIL = fragment;
            FollowRedPointHelper.LJIILL = activity;
            FollowRedPointHelper.LIZLLL = TabChangeServiceImpl.LIZJ().LIZ(activity);
            FollowFeedRedPointViewProxy followFeedRedPointViewProxy = new FollowFeedRedPointViewProxy(FollowRedPointHelper.LJIILJJIL, activity, (Handler) FollowRedPointHelper.LJIIJ.getValue());
            Fragment fragment2 = followFeedRedPointViewProxy.LIZ;
            if (fragment2 != null) {
                ((LiveData) followFeedRedPointViewProxy.LIZJ.getValue()).observe(fragment2, new AObjectS183S0100000_48(followFeedRedPointViewProxy, 32));
            }
            FollowRedPointHelper.LJIIL = followFeedRedPointViewProxy;
            EventBusWrapper.register(followRedPointHelper);
            AccountService.LIZLLL().addLoginOrLogoutListener(FollowRedPointHelper.LJIIJJI);
            Fragment fragment3 = FollowRedPointHelper.LJIILJJIL;
            if (fragment3 != null && (fragmentActivity = FollowRedPointHelper.LJIILL) != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                if (abstractC21647719h2LIZ != null) {
                    FollowRedPointHelper.LJ = abstractC21647719h2LIZ;
                    abstractC21647719h2LIZ.Cl1(fragment3, FollowRedPointHelper.LJFF);
                    abstractC21647719h2LIZ.ql1(fragment3, FollowRedPointHelper.LJI);
                }
            }
            if (AnonymousClass1415.LIZ()) {
                FollowRedPointHelper.LIZIZ = false;
                FollowTabNoticeEvent followTabNoticeEvent = FollowRedPointHelper.LIZJ;
                if (followTabNoticeEvent != null) {
                    followRedPointHelper.onFollowTabNoticeEvent(followTabNoticeEvent);
                    FollowRedPointHelper.LIZJ = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 103) {
            if (AnonymousClass1415.LIZ()) {
                FollowRedPointHelper followRedPointHelper2 = FollowRedPointHelper.LIZ;
                FollowRedPointHelper.LIZ();
                return;
            }
            return;
        }
        if (i == 104) {
            EventBusWrapper.unregister(FollowRedPointHelper.LIZ);
            AccountService.LIZLLL().removeLoginOrLogoutListener(FollowRedPointHelper.LJIIJJI);
            FollowRedPointHelper.LJIILJJIL = null;
            FollowRedPointHelper.LJIILL = null;
            AbstractC21647719h2 abstractC21647719h2 = FollowRedPointHelper.LJ;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Fl1(FollowRedPointHelper.LJFF);
            }
            FollowRedPointHelper.LIZLLL();
            FollowRedPointHelper.LIZIZ = true;
            FollowRedPointHelper.LJIILJJIL = null;
            FollowRedPointHelper.LJIILL = null;
            FollowRedPointHelper.LJIIL = null;
        }
    }
}
