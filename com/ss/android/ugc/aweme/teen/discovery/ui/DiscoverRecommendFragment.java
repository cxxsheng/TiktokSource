package com.ss.android.ugc.aweme.teen.discovery.ui;

import X.AbstractC1307960k23;
import X.C04EY;
import X.C09ET;
import X.C0G0D;
import X.C1017930cUG;
import X.C1295300jhd;
import X.C1305620jyH;
import X.C1307020k0X;
import X.C1307030k0Y;
import X.C1307050k0a;
import X.C1307100k0f;
import X.C1307140k0j;
import X.C1316204yj;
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
import com.ss.android.ugc.aweme.teen.TeenBlockItem;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapGridLayoutManager;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.discovery.adapter.DiscoverAdapter;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverRecommendFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.BottomTabController;
import com.ss.android.ugc.aweme.teen.homepage.api.OnTabSelectedChange;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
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
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class DiscoverRecommendFragment extends TeenAmeBaseFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, OnTabSelectedChange, InterfaceC1307000k0V, InterfaceC1306350jzS, InterfaceC1307010k0W {
    public static C1307030k0Y A;
    public static TeenBlockItem B;
    public RecyclerView h;
    public DiscoverAdapter j;
    public boolean k;
    public List<GeneralCard> l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f12958m;
    public Channel n;
    public C1307050k0a o;
    public boolean r;
    public boolean s;
    public final Lazy w;
    public final Lazy x;
    public final C1307100k0f y;
    public Channel z;
    public Map<Integer, View> g = new LinkedHashMap();
    public String p = BottomTabController.INSTANCE.getCurrentTabID();
    public boolean q = true;

    /* renamed from: t, reason: collision with root package name */
    public String f12959t = "";
    public String u = "";
    public int v = 2;

    @Override // X.InterfaceC1306350jzS
    public final boolean VI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/discovery/ui/DiscoverRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DiscoverRecommendFragment";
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
        return this.k;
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
        if (!this.r && !this.s) {
            return this.u;
        }
        return this.f12959t;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.y);
        this.g.clear();
    }

    public final MainPageDataViewModel zV() {
        return (MainPageDataViewModel) this.w.getValue();
    }

    @Override // X.InterfaceC1306350jzS
    public final Map<String, String> LLIIZ() {
        String channelId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Channel channel = this.n;
        String channelName = null;
        if (channel != null) {
            channelId = channel.getChannelId();
        } else {
            channelId = null;
        }
        eventMapBuilderNewBuilder.appendParam("channel_id", channelId);
        eventMapBuilderNewBuilder.appendParam("event_page", "explore");
        eventMapBuilderNewBuilder.appendParam("enter_from", "explore");
        Channel channel2 = this.n;
        if (channel2 != null) {
            channelName = channel2.getChannelName();
        }
        eventMapBuilderNewBuilder.appendParam("channel_title", channelName);
        eventMapBuilderNewBuilder.appendParam("previous_page", "explore");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC1306350jzS
    public final boolean isPageVisible() {
        String channelId;
        if (isResumed()) {
            Channel channel = this.z;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.n;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2) && Intrinsics.areEqual(this.p, "TEEN_TAB_DISCOVER") && isVisible()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (this.k) {
            C1307140k0j.LIZ("slide_up");
            DiscoverAdapter discoverAdapter = this.j;
            C1307050k0a c1307050k0a = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.showLoadMoreLoading();
            DiscoverAdapter discoverAdapter2 = this.j;
            if (discoverAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter2 = null;
            }
            discoverAdapter2.setShowFooter(true);
            C1307050k0a c1307050k0a2 = this.o;
            if (c1307050k0a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            } else {
                c1307050k0a = c1307050k0a2;
            }
            Channel channel = this.n;
            Intrinsics.checkNotNull(channel);
            c1307050k0a.Yk1(channel);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String channelId;
        DiscoverAdapter discoverAdapter;
        super.onPause();
        if (Intrinsics.areEqual(this.p, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.z;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.n;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2) && (discoverAdapter = this.j) != null) {
                discoverAdapter.LJIILJJIL(false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0k0f] */
    public DiscoverRecommendFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 788));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 789));
        this.y = new AbstractC1307960k23() { // from class: X.0k0f
            @Override // X.AbstractC1307960k23
            public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                MainPageDataViewModel mainPageDataViewModelZV;
                Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                if (oldUserSelf.getAge() != newUserSelf.getAge() && newUserSelf.getAge() >= 0) {
                    DiscoverRecommendFragment discoverRecommendFragment = this.LIZ;
                    if (discoverRecommendFragment.n != null && (mainPageDataViewModelZV = discoverRecommendFragment.zV()) != null) {
                        mainPageDataViewModelZV.hasHotContent(false);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String channelId;
        super.onResume();
        if (Intrinsics.areEqual(this.p, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.z;
            String channelId2 = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel2 = this.n;
            if (channel2 != null) {
                channelId2 = channel2.getChannelId();
            }
            if (Intrinsics.areEqual(channelId, channelId2)) {
                DiscoverAdapter discoverAdapter = this.j;
                if (discoverAdapter != null && !this.s) {
                    discoverAdapter.LJIILJJIL(true);
                }
                this.s = false;
            }
        }
        if (Intrinsics.areEqual(this.p, "TEEN_TAB_DISCOVER") && this.q) {
            this.q = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo teenAlbumInfo = event.LIZ;
        DiscoverAdapter discoverAdapter = this.j;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.LLLLZLL(teenAlbumInfo);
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
        this.k = z;
        if (!z) {
            DiscoverAdapter discoverAdapter = this.j;
            DiscoverAdapter discoverAdapter2 = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.o = null;
            DiscoverAdapter discoverAdapter3 = this.j;
            if (discoverAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter3 = null;
            }
            discoverAdapter3.setShowFooter(true);
            DiscoverAdapter discoverAdapter4 = this.j;
            if (discoverAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                discoverAdapter2 = discoverAdapter4;
            }
            discoverAdapter2.LLLLLLLLLL();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void receiveChannel(C1307020k0X c1307020k0X) {
        Channel channel = this.n;
        C1307030k0Y c1307030k0Y = null;
        if (channel != null) {
            C1307050k0a c1307050k0a = this.o;
            if (c1307050k0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a = null;
            }
            c1307050k0a.Zk1(channel, true, true);
        }
        C1307030k0Y c1307030k0Y2 = A;
        if (c1307030k0Y2 != null) {
            c1307030k0Y = c1307030k0Y2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("recentWatchViewModel");
        }
        c1307030k0Y.Yk1();
    }

    public final void AV(boolean z) {
        C1307030k0Y c1307030k0Y = null;
        DmtStatusView dmtStatusView = null;
        C1307050k0a c1307050k0a = null;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtStatusView dmtStatusView2 = this.f12958m;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError(false);
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            MainPageDataViewModel mainPageDataViewModelZV = zV();
            if (mainPageDataViewModelZV != null) {
                mainPageDataViewModelZV.refreshTabEnd("TEEN_TAB_DISCOVER");
            }
            ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setRefreshing(false);
            return;
        }
        Channel channel = this.n;
        if (channel != null) {
            if (z) {
                C1307050k0a c1307050k0a2 = this.o;
                if (c1307050k0a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                } else {
                    c1307050k0a = c1307050k0a2;
                }
                c1307050k0a.Zk1(channel, false, true);
                return;
            }
            C1307050k0a c1307050k0a3 = this.o;
            if (c1307050k0a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a3 = null;
            }
            c1307050k0a3.Zk1(channel, true, true);
            C1307030k0Y c1307030k0Y2 = A;
            if (c1307030k0Y2 != null) {
                c1307030k0Y = c1307030k0Y2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("recentWatchViewModel");
            }
            c1307030k0Y.Yk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        boolean z;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("channel");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.discovery.model.Channel");
        this.n = (Channel) serializable;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("is_from_schema");
        } else {
            z = false;
        }
        this.r = z;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("enter_method")) != null && string.length() > 0 && this.f12959t.length() == 0) {
            this.f12959t = string;
        }
    }

    @Override // X.InterfaceC1307010k0W
    public final void TA(Channel currentChannel) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(currentChannel, "currentChannel");
        if (this.d && isViewValid()) {
            RecyclerView recyclerView2 = this.h;
            if (recyclerView2 != null && recyclerView2.getChildCount() > 0 && (recyclerView = this.h) != null) {
                recyclerView.scrollToPosition(0);
            }
            C1307050k0a c1307050k0a = this.o;
            if (c1307050k0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                c1307050k0a = null;
            }
            if (Intrinsics.areEqual(c1307050k0a.a.getValue(), Boolean.FALSE) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(_$_findCachedViewById(R.id.s73)) == 0) {
                MainPageDataViewModel mainPageDataViewModelZV = zV();
                if (mainPageDataViewModelZV != null) {
                    mainPageDataViewModelZV.refreshTab("TEEN_TAB_DISCOVER");
                }
                if (!((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).isRefreshing()) {
                    ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setRefreshing(true);
                }
                C1307140k0j.LIZ("click_bottom_icon");
                AV(true);
                MainPageDataViewModel mainPageDataViewModelZV2 = zV();
                if (mainPageDataViewModelZV2 != null) {
                    mainPageDataViewModelZV2.hasHotContent(false);
                    return;
                }
                return;
            }
            return;
        }
        MainPageDataViewModel mainPageDataViewModelZV3 = zV();
        if (mainPageDataViewModelZV3 == null) {
            return;
        }
        mainPageDataViewModelZV3.refreshTabEnd("TEEN_TAB_DISCOVER");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecentWatchEvent(TeenAlbumRecentEvent event) {
        DiscoverAdapter discoverAdapter;
        TeenAlbumInfo teenAlbumInfo;
        List<TeenAlbumInfo> albums;
        String albumId;
        TeenAlbumInfo teenAlbumInfo2;
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo info = event.getInfo();
        if (info != null) {
            if (B == null) {
                B = new TeenBlockItem("", "", new ArrayList());
            }
            TeenBlockItem teenBlockItem = B;
            if (teenBlockItem != null) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    discoverAdapter = null;
                    if (i2 >= C0G0D.LIZIZ(teenBlockItem.getAlbums()).size()) {
                        break;
                    }
                    String albumId2 = info.getAlbumId();
                    List<TeenAlbumInfo> albums2 = teenBlockItem.getAlbums();
                    if (albums2 != null && (teenAlbumInfo2 = albums2.get(i2)) != null) {
                        albumId = teenAlbumInfo2.getAlbumId();
                    } else {
                        albumId = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(albumId2, albumId, false, 2, null)) {
                        List<TeenAlbumInfo> albums3 = teenBlockItem.getAlbums();
                        if (albums3 != null) {
                            albums3.remove(i2);
                        }
                        List<TeenAlbumInfo> albums4 = teenBlockItem.getAlbums();
                        if (albums4 != null) {
                            albums4.add(0, info);
                        }
                    } else {
                        i2++;
                    }
                }
                if (i2 == C0G0D.LIZIZ(teenBlockItem.getAlbums()).size() && (albums = teenBlockItem.getAlbums()) != null) {
                    albums.add(0, info);
                }
                ArrayList arrayList = new ArrayList();
                if (C0G0D.LIZIZ(teenBlockItem.getAlbums()).size() <= 10) {
                    arrayList.addAll(C0G0D.LIZIZ(teenBlockItem.getAlbums()));
                } else {
                    do {
                        List<TeenAlbumInfo> albums5 = teenBlockItem.getAlbums();
                        if (albums5 != null && (teenAlbumInfo = albums5.get(i)) != null) {
                            arrayList.add(teenAlbumInfo);
                        }
                        i++;
                    } while (i < 10);
                }
                DiscoverAdapter discoverAdapter2 = this.j;
                if (discoverAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    discoverAdapter2 = null;
                }
                discoverAdapter2.LLLLZIL(new TeenBlockItem("recent_history", "最近观看", arrayList));
                DiscoverAdapter discoverAdapter3 = this.j;
                if (discoverAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    discoverAdapter = discoverAdapter3;
                }
                discoverAdapter.LLLLZLL(info);
            }
        }
    }

    @Override // X.InterfaceC1307000k0V
    public final void d8(Channel channel, Channel channel2) {
        String channelId;
        String channelId2;
        String channelId3;
        String channelId4;
        String channelId5;
        String channelId6;
        if (channel2 != null) {
            this.z = channel2;
        }
        if (this.j == null) {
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
        Channel channel3 = this.n;
        if (channel3 != null) {
            channelId4 = channel3.getChannelId();
        } else {
            channelId4 = null;
        }
        if (Intrinsics.areEqual(channelId3, channelId4)) {
            DiscoverAdapter discoverAdapter2 = this.j;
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
        Channel channel4 = this.n;
        if (channel4 != null) {
            channelId6 = channel4.getChannelId();
        } else {
            channelId6 = null;
        }
        if (Intrinsics.areEqual(channelId5, channelId6) && !this.s) {
            DiscoverAdapter discoverAdapter3 = this.j;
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
        this.p = currentTabID;
        this.r = false;
        if (Intrinsics.areEqual(previousTabID, currentTabID) || this.j == null) {
            return;
        }
        DiscoverAdapter discoverAdapter = null;
        if (Intrinsics.areEqual(previousTabID, "TEEN_TAB_DISCOVER")) {
            Channel channel = this.z;
            if (channel != null) {
                channelId3 = channel.getChannelId();
            } else {
                channelId3 = null;
            }
            Channel channel2 = this.n;
            if (channel2 != null) {
                channelId4 = channel2.getChannelId();
            } else {
                channelId4 = null;
            }
            if (Intrinsics.areEqual(channelId3, channelId4)) {
                DiscoverAdapter discoverAdapter2 = this.j;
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
            Channel channel3 = this.z;
            if (channel3 != null) {
                channelId = channel3.getChannelId();
            } else {
                channelId = null;
            }
            Channel channel4 = this.n;
            if (channel4 != null) {
                channelId2 = channel4.getChannelId();
            } else {
                channelId2 = null;
            }
            if (Intrinsics.areEqual(channelId, channelId2) && BottomTabController.INSTANCE.getChangeTabWithoutJumpOtherChannel()) {
                DiscoverAdapter discoverAdapter3 = this.j;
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
        Channel channel;
        int i;
        RecyclerView.LayoutManager teenWrapStaggeredGridLayoutManager;
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView.ItemAnimator itemAnimator2;
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        RecyclerView.ItemAnimator itemAnimator3;
        SimpleItemAnimator simpleItemAnimator;
        SimpleItemAnimator simpleItemAnimator2;
        LiveData<Integer> screenOrientation2;
        Integer value;
        TeenDiscoveryFragment teenDiscoveryFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment parentFragment = getParentFragment();
        C1307050k0a c1307050k0a = null;
        if ((parentFragment instanceof TeenDiscoveryFragment) && (teenDiscoveryFragment = (TeenDiscoveryFragment) parentFragment) != null) {
            channel = teenDiscoveryFragment.A;
        } else {
            channel = null;
        }
        this.z = channel;
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f76);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f12958m = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f118841);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118843, new ACListenerS40S0100000_2(this, 4142));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtStatusView.getContext());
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
        c04ey.setImageResource(R.drawable.__res_0x7f085d68);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.LJIIIZ(c04ey);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        DmtStatusView dmtStatusView2 = this.f12958m;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vq4);
        this.j = new DiscoverAdapter(getActivity(), this);
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel2 = (ScrollSwitchViewModel) this.x.getValue();
            if (scrollSwitchViewModel2 != null && (screenOrientation2 = scrollSwitchViewModel2.getScreenOrientation()) != null && (value = screenOrientation2.getValue()) != null && value.intValue() == 1) {
                i = 3;
            } else {
                i = 4;
            }
        } else {
            i = 2;
        }
        this.v = i;
        if (C1295300jhd.LIZ()) {
            teenWrapStaggeredGridLayoutManager = new TeenWrapGridLayoutManager(getActivity(), this.v, true);
        } else {
            teenWrapStaggeredGridLayoutManager = new TeenWrapStaggeredGridLayoutManager(this.v);
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(teenWrapStaggeredGridLayoutManager);
        }
        GridLayoutManager.SpanSizeLookup spanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: X.0k0i
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                DiscoverAdapter discoverAdapter = this.LIZ.j;
                if (discoverAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    discoverAdapter = null;
                }
                int itemViewType = discoverAdapter.getItemViewType(i2);
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        if (itemViewType != 99) {
                            return 1;
                        }
                        return this.LIZ.v;
                    }
                    return this.LIZ.v;
                }
                return this.LIZ.v;
            }
        };
        DiscoverAdapter discoverAdapter = this.j;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.p = spanSizeLookup;
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            DiscoverAdapter discoverAdapter2 = this.j;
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
            recyclerView4.addOnScrollListener(new ASListenerS18S0100000_28(this, 10));
        }
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 != null) {
            itemAnimator = recyclerView5.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if ((itemAnimator instanceof DefaultItemAnimator) && (simpleItemAnimator2 = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator2.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView6 = this.h;
        if (recyclerView6 != null) {
            itemAnimator2 = recyclerView6.getItemAnimator();
        } else {
            itemAnimator2 = null;
        }
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView7 = this.h;
        if (recyclerView7 != null && (itemAnimator3 = recyclerView7.getItemAnimator()) != null) {
            itemAnimator3.setChangeDuration(0L);
        }
        DiscoverAdapter discoverAdapter3 = this.j;
        if (discoverAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter3 = null;
        }
        discoverAdapter3.o = this;
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0k0d
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C1307050k0a c1307050k0a2 = this.a.o;
                if (c1307050k0a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                    c1307050k0a2 = null;
                }
                if (Intrinsics.areEqual(c1307050k0a2.a.getValue(), Boolean.FALSE)) {
                    C1307140k0j.LIZ("slide_down");
                    this.a.AV(true);
                    MainPageDataViewModel mainPageDataViewModelZV = this.a.zV();
                    if (mainPageDataViewModelZV != null) {
                        mainPageDataViewModelZV.hasHotContent(false);
                    }
                }
            }
        });
        C1307030k0Y c1307030k0Y = (C1307030k0Y) ViewModelProviders.of(this).get(C1307030k0Y.class);
        Intrinsics.checkNotNullParameter(c1307030k0Y, "<set-?>");
        A = c1307030k0Y;
        c1307030k0Y.e.observe(this, new AObjectS165S0100000_28(this, 169));
        C1307050k0a c1307050k0a2 = (C1307050k0a) ViewModelProviders.of(this).get(C1307050k0a.class);
        this.o = c1307050k0a2;
        if (c1307050k0a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a2 = null;
        }
        c1307050k0a2.c.observe(this, new AObjectS165S0100000_28(this, 164));
        C1307050k0a c1307050k0a3 = this.o;
        if (c1307050k0a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a3 = null;
        }
        c1307050k0a3.e.observe(this, new AObjectS165S0100000_28(this, 165));
        C1307050k0a c1307050k0a4 = this.o;
        if (c1307050k0a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a4 = null;
        }
        c1307050k0a4.g.observe(this, new AObjectS165S0100000_28(this, 166));
        C1307050k0a c1307050k0a5 = this.o;
        if (c1307050k0a5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            c1307050k0a5 = null;
        }
        c1307050k0a5.d.observe(this, new AObjectS165S0100000_28(this, 167));
        C1307050k0a c1307050k0a6 = this.o;
        if (c1307050k0a6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
        } else {
            c1307050k0a = c1307050k0a6;
        }
        c1307050k0a.a.observe(this, new AObjectS165S0100000_28(this, 168));
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = (ScrollSwitchViewModel) this.x.getValue()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(this, new C1316204yj(new ALambdaS912S0100000_28(this, 456)));
        }
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.y);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3617, viewGroup, false);
    }
}
