package com.ss.android.ugc.aweme.teen.search.fragment;

import X.C1311250k7M;
import X.C1315180kDh;
import X.C2200508cy;
import X.InterfaceC1017920cUF;
import X.InterfaceC1310990k6w;
import X.InterfaceC1512505pI;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS165S0100000_28;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultUserFragment;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenSearchResultUserFragment extends TeenSearchResultAbsFragment {
    public static final /* synthetic */ int r = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13008m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 905));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 906));
    public RecyclerView o;
    public DmtStatusView p;
    public C2200508cy q;

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d36de;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchResultUserFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSearchResultUserFragment";
    }

    @Override // X.InterfaceC1311010k6y
    public final String getSubScene() {
        return "UserList";
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initPresenter() {
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final RecyclerView getRecyclerView() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final TeenSearchViewModel AV() {
        return CV();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final TeenSearchViewModel CV() {
        return (TeenSearchViewModel) this.f13008m.getValue();
    }

    public final C1311250k7M EV() {
        return (C1311250k7M) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initViewModel() {
        EventBusWrapper.register(this);
        CV().g.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 222));
        EV().f.observe(this, new AObjectS165S0100000_28(this, 223));
        EV().e.observe(this, new AObjectS165S0100000_28(this, 224));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void refreshData() {
        this.l = true;
        C1311250k7M c1311250k7MEV = EV();
        TeenSearchRequestParam teenSearchRequestParam = this.g;
        HashMap<String, String> mobMap = zV();
        c1311250k7MEV.getClass();
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        c1311250k7MEV.Zk1(true, teenSearchRequestParam, mobMap);
        C2200508cy c2200508cy = this.q;
        if (c2200508cy != null) {
            c2200508cy.y = this.g;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2200508cy c2200508cy = this.q;
        if (c2200508cy != null) {
            Collection collection = c2200508cy.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            User user = null;
            int i = 0;
            int i2 = -1;
            for (Object obj : collection) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                User user2 = (User) obj;
                if (Intrinsics.areEqual(user2.getUid(), event.getUid())) {
                    i2 = i;
                    user = user2;
                }
                i = i3;
            }
            if (user != null) {
                if (ModelExtKt.LJII(user) != event.getBlock()) {
                    if (event.getBlock()) {
                        user.setMinorBlockStatus(1);
                    } else {
                        user.setMinorBlockStatus(0);
                    }
                }
                if (ModelExtKt.LJIIIZ(user) != event.getSubscribe()) {
                    if (event.getSubscribe()) {
                        user.setMinorSubscribedCount(user.getMinorSubscribedCount() + 1);
                        user.setMinorSubscribeStatus(1);
                    } else {
                        user.setMinorSubscribedCount(user.getMinorSubscribedCount() - 1);
                        user.setMinorSubscribeStatus(0);
                    }
                    if (user.getMinorSubscribedCount() < 0) {
                        user.setMinorSubscribedCount(0);
                    }
                }
                c2200508cy.notifyItemChanged(i2, Boolean.TRUE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void BV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        if (context == null) {
            return;
        }
        RecyclerView rv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5d);
        this.o = rv;
        C2200508cy c2200508cy = new C2200508cy(this);
        c2200508cy.o = new InterfaceC1512505pI() { // from class: X.0k6s
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C1311250k7M c1311250k7MEV = this.a.EV();
                TeenSearchResultUserFragment teenSearchResultUserFragment = this.a;
                TeenSearchRequestParam teenSearchRequestParam = teenSearchResultUserFragment.g;
                HashMap<String, String> mobMap = teenSearchResultUserFragment.zV();
                c1311250k7MEV.getClass();
                Intrinsics.checkNotNullParameter(mobMap, "mobMap");
                c1311250k7MEV.Zk1(false, teenSearchRequestParam, mobMap);
            }
        };
        this.q = c2200508cy;
        if (rv != null) {
            rv.setLayoutManager(new LinearLayoutManager(context));
            rv.setItemAnimator(null);
            rv.setAdapter(this.q);
        }
        C1315180kDh.LIZ(rv, new InterfaceC1017920cUF() { // from class: X.0k6j
            @Override // X.InterfaceC1017920cUF
            public final boolean hasMore() {
                return this.a.EV().c;
            }

            @Override // X.InterfaceC1017920cUF
            public final void preload() {
                C1311250k7M c1311250k7MEV = this.a.EV();
                TeenSearchResultUserFragment teenSearchResultUserFragment = this.a;
                TeenSearchRequestParam teenSearchRequestParam = teenSearchResultUserFragment.g;
                HashMap<String, String> mobMap = teenSearchResultUserFragment.zV();
                c1311250k7MEV.getClass();
                Intrinsics.checkNotNullParameter(mobMap, "mobMap");
                c1311250k7MEV.Zk1(false, teenSearchRequestParam, mobMap);
            }

            @Override // X.InterfaceC1017920cUF
            public final void handleHasMore(boolean z) {
                C2200508cy c2200508cy2 = this.a.q;
                if (c2200508cy2 != null) {
                    c2200508cy2.LLLLLLLLLL();
                }
            }
        });
        Intrinsics.checkNotNull(rv);
        InterfaceC1310990k6w interfaceC1310990k6w = new InterfaceC1310990k6w() { // from class: X.0k6r
            @Override // X.InterfaceC1310990k6w
            public final boolean hasMore() {
                return this.LIZ.EV().c;
            }

            @Override // X.InterfaceC1310990k6w
            public final void onLoadMore() {
                C1311250k7M c1311250k7MEV = this.LIZ.EV();
                TeenSearchResultUserFragment teenSearchResultUserFragment = this.LIZ;
                TeenSearchRequestParam teenSearchRequestParam = teenSearchResultUserFragment.g;
                HashMap<String, String> mobMap = teenSearchResultUserFragment.zV();
                c1311250k7MEV.getClass();
                Intrinsics.checkNotNullParameter(mobMap, "mobMap");
                c1311250k7MEV.Zk1(false, teenSearchRequestParam, mobMap);
            }
        };
        Intrinsics.checkNotNullParameter(rv, "rv");
        rv.addOnScrollListener(new ASListenerS18S0100000_28(interfaceC1310990k6w, 14));
        this.p = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z57);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 904));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS41S0100000_3(this, 430));
        builderCreateDefaultBuilder.setEmptyViewStatus(((DmtDefaultStatus.Builder) lazy.getValue()).build());
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }
}
