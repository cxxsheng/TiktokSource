package com.ss.android.ugc.aweme.teen.discovery.ui;

import X.C04EY;
import X.C09ET;
import X.C1017930cUG;
import X.C1295300jhd;
import X.C1307020k0X;
import X.C1307050k0a;
import X.C1307140k0j;
import X.C1316104yi;
import X.InterfaceC1017920cUF;
import X.InterfaceC1306350jzS;
import X.InterfaceC1307000k0V;
import X.InterfaceC1307010k0W;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapGridLayoutManager;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.discovery.adapter.DiscoverAdapter;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.homepage.api.BottomTabController;
import com.ss.android.ugc.aweme.teen.homepage.api.OnTabSelectedChange;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class DiscoverOtherFragment extends TeenAmeBaseFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, OnTabSelectedChange, InterfaceC1307000k0V, InterfaceC1306350jzS, InterfaceC1307010k0W {
    public static final /* synthetic */ int D = 0;
    public final Lazy A;
    public final Lazy B;
    public Channel C;
    public RecyclerView h;
    public DmtStatusView j;
    public DiscoverAdapter k;
    public C1307050k0a l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12956m;
    public boolean n;
    public boolean o;
    public boolean p;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12957t;
    public boolean u;
    public boolean v;
    public boolean w;
    public List<GeneralCard> x;
    public Channel y;
    public String z;
    public Map<Integer, View> g = new LinkedHashMap();
    public String q = "";
    public String r = "";
    public int s = 2;

    @Override // X.InterfaceC1306350jzS
    public final boolean VI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/discovery/ui/DiscoverOtherFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DiscoverOtherFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1306350jzS
    public final boolean qk() {
        return false;
    }

    @Override // X.InterfaceC1306350jzS
    public final RecyclerView getRecyclerView() {
        return this.h;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.p;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.InterfaceC1306350jzS
    public final FragmentActivity getActivityContext() {
        return getActivity();
    }

    @Override // X.InterfaceC1306350jzS
    public final String getEnterMethod() {
        if (!this.f12956m && !this.n) {
            return this.r;
        }
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.u = false;
        this.v = false;
        this.g.clear();
    }

    public DiscoverOtherFragment() {
        new ArrayList();
        this.z = BottomTabController.INSTANCE.getCurrentTabID();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 786));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 787));
    }

    @Override // X.InterfaceC1306350jzS
    public final Map<String, String> LLIIZ() {
        String channelId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Channel channel = this.y;
        String channelName = null;
        if (channel != null) {
            channelId = channel.getChannelId();
        } else {
            channelId = null;
        }
        eventMapBuilderNewBuilder.appendParam("channel_id", channelId);
        eventMapBuilderNewBuilder.appendParam("event_page", "explore");
        Channel channel2 = this.y;
        if (channel2 != null) {
            channelName = channel2.getChannelName();
        }
        eventMapBuilderNewBuilder.appendParam("channel_title", channelName);
        eventMapBuilderNewBuilder.appendParam("enter_from", "explore");
        eventMapBuilderNewBuilder.appendParam("previous_page", "explore");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC1306350jzS
    public final boolean isPageVisible() {
        String channelId;
        if (isResumed()) {
            Channel channel = this.C;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.y;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2) && Intrinsics.areEqual(this.z, "TEEN_TAB_DISCOVER") && isVisible()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (this.p) {
            C1307140k0j.LIZ("slide_up");
            DiscoverAdapter discoverAdapter = this.k;
            C1307050k0a c1307050k0a = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.showLoadMoreLoading();
            DiscoverAdapter discoverAdapter2 = this.k;
            if (discoverAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter2 = null;
            }
            discoverAdapter2.setShowFooter(true);
            Channel channel = this.y;
            if (channel != null) {
                C1307050k0a c1307050k0a2 = this.l;
                if (c1307050k0a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                } else {
                    c1307050k0a = c1307050k0a2;
                }
                c1307050k0a.Yk1(channel);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String channelId;
        DiscoverAdapter discoverAdapter;
        super.onPause();
        if (this.k != null && Intrinsics.areEqual(this.z, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.C;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.y;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2) && (discoverAdapter = this.k) != null) {
                discoverAdapter.LJIILJJIL(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String channelId;
        super.onResume();
        if (Intrinsics.areEqual(this.z, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.C;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.y;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2)) {
                DiscoverAdapter discoverAdapter = this.k;
                if (discoverAdapter != null && !this.n) {
                    discoverAdapter.LJIILJJIL(true);
                }
                this.n = false;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo teenAlbumInfo = event.LIZ;
        DiscoverAdapter discoverAdapter = this.k;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.LLLLZLL(teenAlbumInfo);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecentWatchEvent(TeenAlbumRecentEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo info = event.getInfo();
        DiscoverAdapter discoverAdapter = this.k;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.LLLLZLL(info);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.s73));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73)) != null) {
                this.g.put(Integer.valueOf(R.id.s73), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.p = z;
        if (!z) {
            DiscoverAdapter discoverAdapter = this.k;
            DiscoverAdapter discoverAdapter2 = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.o = null;
            DiscoverAdapter discoverAdapter3 = this.k;
            if (discoverAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter3 = null;
            }
            discoverAdapter3.setShowFooter(true);
            DiscoverAdapter discoverAdapter4 = this.k;
            if (discoverAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                discoverAdapter2 = discoverAdapter4;
            }
            discoverAdapter2.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("channel");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.discovery.model.Channel");
        this.y = (Channel) serializable;
        Bundle arguments2 = getArguments();
        boolean z = false;
        if ((arguments2 != null && arguments2.getBoolean("is_from_schema")) || this.o) {
            z = true;
        }
        this.f12956m = z;
        this.C = this.y;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void receiveOtherChannel(C1307020k0X c1307020k0X) {
        Channel channel;
        if ((this.f12956m || this.n || this.o) && (channel = this.y) != null) {
            C1307050k0a c1307050k0a = this.l;
            if (c1307050k0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a = null;
            }
            c1307050k0a.Zk1(channel, true, false);
            this.u = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        Channel channel;
        super.setUserVisibleHint(z);
        if (z) {
            this.f12957t = true;
            if (C1295300jhd.LIZ() && getUserVisibleHint() && this.v && !this.u && Intrinsics.areEqual(getEnterMethod(), this.r) && (channel = this.y) != null) {
                C1307050k0a c1307050k0a = this.l;
                if (c1307050k0a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                    c1307050k0a = null;
                }
                c1307050k0a.Zk1(channel, true, false);
                this.u = true;
                return;
            }
            return;
        }
        this.f12957t = false;
    }

    public final void zV(boolean z) {
        C1307050k0a c1307050k0a = null;
        DmtStatusView dmtStatusView = null;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtStatusView dmtStatusView2 = this.j;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError(false);
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.A.getValue();
            if (mainPageDataViewModel != null) {
                mainPageDataViewModel.refreshTabEnd("TEEN_TAB_DISCOVER");
            }
            ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setRefreshing(false);
            return;
        }
        Channel channel = this.y;
        if (channel != null) {
            C1307050k0a c1307050k0a2 = this.l;
            if (c1307050k0a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            } else {
                c1307050k0a = c1307050k0a2;
            }
            c1307050k0a.Zk1(channel, z, false);
        }
    }

    @Override // X.InterfaceC1307010k0W
    public final void TA(Channel currentChannel) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(currentChannel, "currentChannel");
        if (this.d && isViewValid()) {
            MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.A.getValue();
            if (mainPageDataViewModel != null) {
                mainPageDataViewModel.refreshTab("TEEN_TAB_DISCOVER");
            }
            RecyclerView recyclerView2 = this.h;
            if (recyclerView2 != null && recyclerView2.getChildCount() > 0 && (recyclerView = this.h) != null) {
                recyclerView.scrollToPosition(0);
            }
            C1307050k0a c1307050k0a = this.l;
            if (c1307050k0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a = null;
            }
            if (Intrinsics.areEqual(c1307050k0a.a.getValue(), Boolean.FALSE) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(_$_findCachedViewById(R.id.s73)) == 0) {
                if (!((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).isRefreshing()) {
                    ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setRefreshing(true);
                }
                C1307140k0j.LIZ("click_bottom_icon");
                zV(false);
                return;
            }
            return;
        }
        MainPageDataViewModel mainPageDataViewModel2 = (MainPageDataViewModel) this.A.getValue();
        if (mainPageDataViewModel2 == null) {
            return;
        }
        mainPageDataViewModel2.refreshTabEnd("TEEN_TAB_DISCOVER");
    }

    @Override // X.InterfaceC1307000k0V
    public final void d8(Channel channel, Channel channel2) {
        String channelId;
        String channelId2;
        String channelId3;
        String channelId4;
        String channelId5;
        String channelId6;
        String string;
        this.f12956m = false;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("is_from_schema") && channel != null) {
            this.f12956m = true;
            this.o = true;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("is_from_schema");
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("enter_method")) != null && string.length() > 0 && this.q.length() == 0) {
            this.q = string;
        }
        if (channel2 != null) {
            this.C = channel2;
        }
        if (this.k == null) {
            return;
        }
        DiscoverAdapter discoverAdapter = null;
        if (channel != null) {
            channelId = channel.getChannelId();
        } else {
            channelId = null;
        }
        if (channel2 != null) {
            channelId2 = channel2.getChannelId();
        } else {
            channelId2 = null;
        }
        if (Intrinsics.areEqual(channelId, channelId2)) {
            return;
        }
        if (channel != null) {
            channelId3 = channel.getChannelId();
        } else {
            channelId3 = null;
        }
        Channel channel3 = this.y;
        if (channel3 != null) {
            channelId4 = channel3.getChannelId();
        } else {
            channelId4 = null;
        }
        if (Intrinsics.areEqual(channelId3, channelId4)) {
            DiscoverAdapter discoverAdapter2 = this.k;
            if (discoverAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                discoverAdapter = discoverAdapter2;
            }
            discoverAdapter.LJIILJJIL(false);
            return;
        }
        if (channel2 != null) {
            channelId5 = channel2.getChannelId();
        } else {
            channelId5 = null;
        }
        Channel channel4 = this.y;
        if (channel4 != null) {
            channelId6 = channel4.getChannelId();
        } else {
            channelId6 = null;
        }
        if (Intrinsics.areEqual(channelId5, channelId6) && !this.n) {
            DiscoverAdapter discoverAdapter3 = this.k;
            if (discoverAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                discoverAdapter = discoverAdapter3;
            }
            discoverAdapter.LJIILJJIL(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.OnTabSelectedChange
    public final void onTabSelectedChange(String previousTabID, String currentTabID) {
        String channelId;
        String channelId2;
        String channelId3;
        String channelId4;
        Intrinsics.checkNotNullParameter(previousTabID, "previousTabID");
        Intrinsics.checkNotNullParameter(currentTabID, "currentTabID");
        this.z = currentTabID;
        this.f12956m = false;
        if (Intrinsics.areEqual(previousTabID, currentTabID) || this.k == null) {
            return;
        }
        DiscoverAdapter discoverAdapter = null;
        if (Intrinsics.areEqual(previousTabID, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.C;
            if (channel != null) {
                channelId3 = channel.getChannelId();
            } else {
                channelId3 = null;
            }
            Channel channel2 = this.y;
            if (channel2 != null) {
                channelId4 = channel2.getChannelId();
            } else {
                channelId4 = null;
            }
            if (Intrinsics.areEqual(channelId3, channelId4)) {
                DiscoverAdapter discoverAdapter2 = this.k;
                if (discoverAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    discoverAdapter = discoverAdapter2;
                }
                discoverAdapter.LJIILJJIL(false);
                return;
            }
        }
        if (Intrinsics.areEqual(currentTabID, "TEEN_TAB_DISCOVER")) {
            Channel channel3 = this.C;
            if (channel3 != null) {
                channelId = channel3.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel4 = this.y;
            if (channel4 != null) {
                channelId2 = channel4.getChannelId();
            } else {
                channelId2 = null;
            }
            if (Intrinsics.areEqual(channelId, channelId2) && BottomTabController.INSTANCE.getChangeTabWithoutJumpOtherChannel()) {
                DiscoverAdapter discoverAdapter3 = this.k;
                if (discoverAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    discoverAdapter = discoverAdapter3;
                }
                discoverAdapter.LJIILJJIL(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        RecyclerView.LayoutManager teenWrapStaggeredGridLayoutManager;
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView.ItemAnimator itemAnimator2;
        TeenDiscoveryFragment teenDiscoveryFragment;
        Channel channel;
        RecyclerView.ItemAnimator itemAnimator3;
        SimpleItemAnimator simpleItemAnimator;
        SimpleItemAnimator simpleItemAnimator2;
        LiveData<Integer> screenOrientation;
        Integer value;
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1307050k0a c1307050k0a = (C1307050k0a) ViewModelProviders.of(this).get(C1307050k0a.class);
        this.l = c1307050k0a;
        Channel channel2 = null;
        if (c1307050k0a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a = null;
        }
        c1307050k0a.e.observe(this, new AObjectS165S0100000_28(this, 157));
        C1307050k0a c1307050k0a2 = this.l;
        if (c1307050k0a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a2 = null;
        }
        c1307050k0a2.g.observe(this, new AObjectS165S0100000_28(this, 158));
        C1307050k0a c1307050k0a3 = this.l;
        if (c1307050k0a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a3 = null;
        }
        c1307050k0a3.c.observe(this, new AObjectS165S0100000_28(this, 159));
        C1307050k0a c1307050k0a4 = this.l;
        if (c1307050k0a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a4 = null;
        }
        c1307050k0a4.d.observe(this, new AObjectS165S0100000_28(this, 161));
        C1307050k0a c1307050k0a5 = this.l;
        if (c1307050k0a5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a5 = null;
        }
        c1307050k0a5.a.observe(this, new AObjectS165S0100000_28(this, 163));
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = (ScrollSwitchViewModel) this.B.getValue()) != null && (screenOrientation2 = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation2.observe(this, new C1316104yi(new ALambdaS912S0100000_28(this, 455)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f76);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f118841);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118843, new ACListenerS40S0100000_2(this, 4140));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder2.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
        builder2.LIZ.LJIIZILJ = true;
        builder2.title(R.string.__res_0x7f11883d);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
        Context context2 = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C04EY c04ey = new C04EY(context2);
        c04ey.setImageResource(R.drawable.__res_0x7f085d67);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.LJIIIZ(c04ey);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vq4);
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel2 = (ScrollSwitchViewModel) this.B.getValue();
            if (scrollSwitchViewModel2 != null && (screenOrientation = scrollSwitchViewModel2.getScreenOrientation()) != null && (value = screenOrientation.getValue()) != null && value.intValue() == 1) {
                i = 3;
            } else {
                i = 4;
            }
        } else {
            i = 2;
        }
        this.s = i;
        if (C1295300jhd.LIZ()) {
            teenWrapStaggeredGridLayoutManager = new TeenWrapGridLayoutManager(getActivity(), this.s, true);
        } else {
            teenWrapStaggeredGridLayoutManager = new TeenWrapStaggeredGridLayoutManager(this.s);
        }
        this.k = new DiscoverAdapter(getActivity(), this);
        GridLayoutManager.SpanSizeLookup spanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: X.0k0h
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                DiscoverAdapter discoverAdapter = this.LIZ.k;
                if (discoverAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    discoverAdapter = null;
                }
                int itemViewType = discoverAdapter.getItemViewType(i2);
                if (itemViewType != 4) {
                    if (itemViewType != 99) {
                        return 1;
                    }
                    return this.LIZ.s;
                }
                return this.LIZ.s;
            }
        };
        DiscoverAdapter discoverAdapter = this.k;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.p = spanSizeLookup;
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(teenWrapStaggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            DiscoverAdapter discoverAdapter2 = this.k;
            if (discoverAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter2 = null;
            }
            recyclerView2.setAdapter(discoverAdapter2);
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 != null) {
            recyclerView3.setOnFlingListener(new C1017930cUG(recyclerView3, this));
        }
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS18S0100000_28(this, 8));
        }
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS18S0100000_28(this, 9));
        }
        RecyclerView recyclerView6 = this.h;
        if (recyclerView6 != null) {
            itemAnimator = recyclerView6.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if ((itemAnimator instanceof DefaultItemAnimator) && (simpleItemAnimator2 = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator2.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView7 = this.h;
        if (recyclerView7 != null) {
            itemAnimator2 = recyclerView7.getItemAnimator();
        } else {
            itemAnimator2 = null;
        }
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView8 = this.h;
        if (recyclerView8 != null && (itemAnimator3 = recyclerView8.getItemAnimator()) != null) {
            itemAnimator3.setChangeDuration(0L);
        }
        DiscoverAdapter discoverAdapter3 = this.k;
        if (discoverAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter3 = null;
        }
        discoverAdapter3.o = this;
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0k0e
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C1307050k0a c1307050k0a6 = this.a.l;
                if (c1307050k0a6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                    c1307050k0a6 = null;
                }
                if (Intrinsics.areEqual(c1307050k0a6.a.getValue(), Boolean.FALSE)) {
                    C1307140k0j.LIZ("slide_down");
                    this.a.zV(false);
                }
            }
        });
        DmtStatusView dmtStatusView2 = this.j;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        this.v = true;
        if (!C1295300jhd.LIZ() && (channel = this.y) != null) {
            C1307050k0a c1307050k0a6 = this.l;
            if (c1307050k0a6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a6 = null;
            }
            c1307050k0a6.Zk1(channel, true, false);
        }
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof TeenDiscoveryFragment) && (teenDiscoveryFragment = (TeenDiscoveryFragment) parentFragment) != null) {
            channel2 = teenDiscoveryFragment.A;
        }
        this.C = channel2;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3615, viewGroup, false);
    }
}
