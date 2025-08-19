package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user;

import X.C039G;
import X.C0O4K;
import X.C140Q;
import X.C140S;
import X.C140W;
import X.C19288310Ri;
import X.C19348710g6;
import X.C19471010zp;
import X.C1DZD;
import X.C202369140e;
import X.C2261411DWm;
import X.InterfaceC19307810Yv;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.user.PostUnWatchComponent;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostUnWatchComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection g;
    public C2261411DWm e;
    public final C202369140e f = new C140W<String>() { // from class: X.140e
        @Override // X.C140W
        public final void LJJIII(String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
        }

        @Override // X.C140W
        public final void LJJIL(String uid, Collection<C19470910zo<String>> items) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(items, "items");
        }

        @Override // X.C140W
        public final void LJJJJL(IUnwatchStateMachine.WatchedScene scene, String uid) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(uid, "uid");
        }

        @Override // X.C140W
        public final void LJJLIIIJLJLI(String uid, Collection<C19470910zo<String>> items) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(items, "items");
        }

        @Override // X.C140W
        public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, final C19470910zo<String> item) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(item, "item");
            final PostUnWatchComponent postUnWatchComponent = this.a;
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.1DYv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1DZD c1dzdPy;
                    PostAwemeAdapter awemeAdapter;
                    List<T> list;
                    String aid;
                    C2261411DWm c2261411DWm;
                    Set<String> value;
                    Set<String> mutableSet;
                    InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) postUnWatchComponent.LIZJ(InterfaceC19307810Yv.class);
                    if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (awemeAdapter = c1dzdPy.getAwemeAdapter()) != null && awemeAdapter.mItems != null && awemeAdapter != null && (list = awemeAdapter.mItems) != 0) {
                        C19470910zo<String> c19470910zo = item;
                        PostUnWatchComponent postUnWatchComponent2 = postUnWatchComponent;
                        String str = c19470910zo.LIZ;
                        if (str != null) {
                            C2261691DXo.LIZ.getClass();
                            Integer numLJIIIIZZ = C2261691DXo.LJIIIIZZ(str, list);
                            if (numLJIIIIZZ != null) {
                                awemeAdapter.notifyItemChanged(numLJIIIIZZ.intValue());
                                Aweme aweme = (Aweme) list.get(numLJIIIIZZ.intValue());
                                if (aweme != null && (aid = aweme.getAid()) != null && (c2261411DWm = postUnWatchComponent2.e) != null && (value = c2261411DWm.a.getValue()) != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(value)) != null) {
                                    mutableSet.add(aid);
                                    c2261411DWm.a.setValue(mutableSet);
                                }
                            }
                        }
                    }
                }
            });
        }
    };

    static {
        ArrayList arrayList = new ArrayList(3);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostUnWatchComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZD c1dzdPy;
        String enterFrom;
        LiveData<LifecycleOwner> viewLifecycleOwnerLiveData;
        boolean z2;
        LifecycleOwner value;
        IFollowingListUnreadService iFollowingListUnreadServiceLJIJI;
        if (i == 101) {
            FragmentActivity fragmentActivityLIZLLL = LIZLLL();
            if (fragmentActivityLIZLLL != null) {
                this.e = (C2261411DWm) ViewModelProviders.of(fragmentActivityLIZLLL).get(C2261411DWm.class);
                return;
            }
            return;
        }
        if (i == 102) {
            InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
            IUnwatchStateMachine iUnwatchStateMachine = null;
            if (interfaceC19307810Yv != null) {
                c1dzdPy = interfaceC19307810Yv.py();
            } else {
                c1dzdPy = null;
            }
            C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this.b);
            if (c1dzdPy != null) {
                enterFrom = c1dzdPy.getEnterFrom();
                c1dzdPy.hc();
                viewLifecycleOwnerLiveData = c1dzdPy.getViewLifecycleOwnerLiveData();
            } else {
                enterFrom = null;
                viewLifecycleOwnerLiveData = null;
            }
            boolean z3 = true;
            if (c19348710g6LIZJ != null && (iFollowingListUnreadServiceLJIJI = C19471010zp.LIZIZ.LJIJI()) != null && iFollowingListUnreadServiceLJIJI.shouldShowProfilePostLabel(Boolean.FALSE, enterFrom, c19348710g6LIZJ.LJLJLJ)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!Intrinsics.areEqual("frequently_visited_user_page", enterFrom) && !Intrinsics.areEqual("personal_center", enterFrom)) {
                z3 = false;
            }
            C2261411DWm c2261411DWm = this.e;
            if (c2261411DWm != null) {
                c2261411DWm.b = z2;
                c2261411DWm.c = z3;
            }
            if (z2) {
                iUnwatchStateMachine = C140Q.b;
            } else if (z3) {
                iUnwatchStateMachine = C140S.b;
            }
            if (viewLifecycleOwnerLiveData != null && (value = viewLifecycleOwnerLiveData.getValue()) != null && iUnwatchStateMachine != null) {
                iUnwatchStateMachine.LIZJ(this.f);
                iUnwatchStateMachine.LIZ(value, this.f);
            }
        }
    }
}
