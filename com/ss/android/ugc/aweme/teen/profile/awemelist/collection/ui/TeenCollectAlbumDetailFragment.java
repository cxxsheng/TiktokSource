package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui;

import X.AbstractC1306360jzT;
import X.C09ET;
import X.C1017930cUG;
import X.C1295300jhd;
import X.C1305130jxU;
import X.C1316804yp;
import X.C2258008mF;
import X.InterfaceC1017920cUF;
import X.InterfaceC1304990jxG;
import X.InterfaceC1306350jzS;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapGridLayoutManager;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectDetailAlbumAdapter;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.model.TeenCollectAlbumViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class TeenCollectAlbumDetailFragment extends TeenAmeBaseFragment implements InterfaceC1017920cUF, InterfaceC1306350jzS, InterfaceC1512505pI {
    public TeenCollectDetailAlbumAdapter g;
    public TeenCollectAlbumViewModel h;
    public DmtStatusView k;
    public DmtStatusView.Builder l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f12987m;
    public boolean n;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 850));
    public int o = 2;

    @Override // X.InterfaceC1306350jzS
    public final boolean VI() {
        return false;
    }

    @Override // X.InterfaceC1306350jzS
    public final String getEnterMethod() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/collection/ui/TeenCollectAlbumDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenCollectAlbumDetailFragment";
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
        return this.f12987m;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.n;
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
    public final boolean isPageVisible() {
        if (isResumed() && isVisible()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
        if (teenCollectDetailAlbumAdapter != null) {
            teenCollectDetailAlbumAdapter.LJIILJJIL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
        if (teenCollectDetailAlbumAdapter != null) {
            teenCollectDetailAlbumAdapter.LJIILJJIL(true);
        }
    }

    @Override // X.InterfaceC1306350jzS
    public final Map<String, String> LLIIZ() {
        String string;
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("event_page", "");
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_position");
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", string2);
        eventMapBuilderNewBuilder.appendParam("previous_page", "favourite_album_detail");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (this.n) {
            TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
            if (teenCollectDetailAlbumAdapter != null) {
                teenCollectDetailAlbumAdapter.showLoadMoreLoading();
            }
            TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter2 = this.g;
            if (teenCollectDetailAlbumAdapter2 != null) {
                teenCollectDetailAlbumAdapter2.setShowFooter(true);
            }
            TeenCollectAlbumViewModel teenCollectAlbumViewModel = this.h;
            if (teenCollectAlbumViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                teenCollectAlbumViewModel = null;
            }
            teenCollectAlbumViewModel.Yk1();
        }
    }

    public final void tryRefreshList() {
        if (!isViewValid()) {
            return;
        }
        TeenCollectAlbumViewModel teenCollectAlbumViewModel = null;
        DmtStatusView dmtStatusView = null;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            DmtStatusView dmtStatusView2 = this.k;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError();
            return;
        }
        DmtStatusView dmtStatusView3 = this.k;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.showLoading();
        TeenCollectAlbumViewModel teenCollectAlbumViewModel2 = this.h;
        if (teenCollectAlbumViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
        } else {
            teenCollectAlbumViewModel = teenCollectAlbumViewModel2;
        }
        teenCollectAlbumViewModel.Zk1();
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.n = z;
        if (!z) {
            TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
            if (teenCollectDetailAlbumAdapter != null) {
                teenCollectDetailAlbumAdapter.o = null;
                teenCollectDetailAlbumAdapter.setShowFooter(true);
            }
            TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter2 = this.g;
            if (teenCollectDetailAlbumAdapter2 != null) {
                teenCollectDetailAlbumAdapter2.LLLLLLLLLL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecentWatchEvent(TeenAlbumRecentEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo albumInfo = event.getInfo();
        TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
        if (teenCollectDetailAlbumAdapter != null) {
            Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
            int size = ((ArrayList) teenCollectDetailAlbumAdapter.w).size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                if (Intrinsics.areEqual(((TeenAlbumInfo) ((ArrayList) teenCollectDetailAlbumAdapter.w).get(i2)).getAlbumId(), albumInfo.getAlbumId())) {
                    ((ArrayList) teenCollectDetailAlbumAdapter.w).set(i2, albumInfo);
                    i = i2;
                }
            }
            if (i >= 0 && i < ((ArrayList) teenCollectDetailAlbumAdapter.w).size()) {
                Iterator<AbstractC1306360jzT> it = teenCollectDetailAlbumAdapter.x.iterator();
                while (it.hasNext()) {
                    AbstractC1306360jzT next = it.next();
                    if (next.getAdapterPosition() == i && (next instanceof InterfaceC1304990jxG)) {
                        ((InterfaceC1304990jxG) next).p(albumInfo);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        List arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo teenAlbumInfo = event.LIZ;
        TeenCollectAlbumViewModel teenCollectAlbumViewModel = this.h;
        TeenCollectAlbumViewModel teenCollectAlbumViewModel2 = null;
        if (teenCollectAlbumViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            teenCollectAlbumViewModel = null;
        }
        C1305130jxU<TeenAlbumInfo> value = teenCollectAlbumViewModel.g.getValue();
        if (value == null || (arrayList = value.LIZIZ) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((TeenAlbumInfo) it.next()).getAlbumId(), teenAlbumInfo.getAlbumId())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        Integer collectStatus = teenAlbumInfo.getCollectStatus();
        if (collectStatus != null && collectStatus.intValue() == 1 && !z) {
            arrayList.add(0, teenAlbumInfo);
            TeenCollectAlbumViewModel teenCollectAlbumViewModel3 = this.h;
            if (teenCollectAlbumViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            } else {
                teenCollectAlbumViewModel2 = teenCollectAlbumViewModel3;
            }
            teenCollectAlbumViewModel2.al1(new C1305130jxU<>(0, arrayList, (Integer) 0, 8));
            return;
        }
        Integer collectStatus2 = teenAlbumInfo.getCollectStatus();
        if (collectStatus2 == null || collectStatus2.intValue() != 0 || !z) {
            return;
        }
        arrayList.remove(i);
        TeenCollectAlbumViewModel teenCollectAlbumViewModel4 = this.h;
        if (teenCollectAlbumViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
        } else {
            teenCollectAlbumViewModel2 = teenCollectAlbumViewModel4;
        }
        teenCollectAlbumViewModel2.al1(new C1305130jxU<>(0, arrayList, Integer.valueOf(i), 8));
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        RecyclerView.LayoutManager teenWrapStaggeredGridLayoutManager;
        RecyclerView.ItemAnimator itemAnimator;
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView.ItemAnimator itemAnimator2;
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        RecyclerView.ItemAnimator itemAnimator3;
        SimpleItemAnimator simpleItemAnimator2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z26);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.l = DmtStatusView.Builder.createDefaultBuilder(getContext());
        TeenCollectAlbumViewModel teenCollectAlbumViewModel = null;
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getActivity(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF("暂无内容");
        builder.LIZJ("记得收藏喜欢的内容");
        dmtDefaultView.setStatus(builder.build());
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 4165));
        DmtStatusView.Builder builder2 = this.l;
        if (builder2 != null) {
            builder2.setEmptyView(dmtDefaultView);
        }
        DmtStatusView.Builder builder3 = this.l;
        if (builder3 != null) {
            builder3.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        }
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder4 = this.l;
        if (builder4 != null) {
            builder4.useDefaultLoadingView();
        } else {
            builder4 = null;
        }
        dmtStatusView.setBuilder(builder4);
        DmtStatusView dmtStatusView2 = this.k;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        if (C1295300jhd.LIZ()) {
            if (getResources().getConfiguration().orientation == 1) {
                i = 3;
            } else {
                i = 4;
            }
        } else {
            i = 2;
        }
        this.o = i;
        this.f12987m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z25);
        this.g = new TeenCollectDetailAlbumAdapter(this);
        if (C1295300jhd.LIZ()) {
            teenWrapStaggeredGridLayoutManager = new TeenWrapGridLayoutManager(getActivity(), this.o);
        } else {
            teenWrapStaggeredGridLayoutManager = new TeenWrapStaggeredGridLayoutManager(this.o);
        }
        RecyclerView recyclerView = this.f12987m;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(teenWrapStaggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = this.f12987m;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.g);
        }
        RecyclerView recyclerView3 = this.f12987m;
        if (recyclerView3 != null) {
            recyclerView3.setOnFlingListener(new C1017930cUG(recyclerView3, this));
        }
        RecyclerView recyclerView4 = this.f12987m;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0jzf
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView5, int i2) {
                    TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter;
                    Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                    super.onScrollStateChanged(recyclerView5, i2);
                    if (i2 == 0) {
                        RecyclerView.Adapter adapter = recyclerView5.getAdapter();
                        if ((adapter instanceof TeenCollectDetailAlbumAdapter) && (teenCollectDetailAlbumAdapter = (TeenCollectDetailAlbumAdapter) adapter) != null) {
                            teenCollectDetailAlbumAdapter.LLLLLZIL();
                        }
                    }
                }
            });
        }
        RecyclerView recyclerView5 = this.f12987m;
        if (recyclerView5 != null) {
            itemAnimator = recyclerView5.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        if (itemAnimator instanceof DefaultItemAnimator) {
            simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
        } else {
            simpleItemAnimator = null;
        }
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView6 = this.f12987m;
        if (recyclerView6 != null) {
            itemAnimator2 = recyclerView6.getItemAnimator();
        } else {
            itemAnimator2 = null;
        }
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator2 = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator2.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView7 = this.f12987m;
        if (recyclerView7 != null && (itemAnimator3 = recyclerView7.getItemAnimator()) != null) {
            itemAnimator3.setChangeDuration(0L);
        }
        TeenCollectDetailAlbumAdapter teenCollectDetailAlbumAdapter = this.g;
        if (teenCollectDetailAlbumAdapter != null) {
            teenCollectDetailAlbumAdapter.o = this;
        }
        TeenCollectAlbumViewModel teenCollectAlbumViewModel2 = (TeenCollectAlbumViewModel) ViewModelProviders.of(this).get(TeenCollectAlbumViewModel.class);
        this.h = teenCollectAlbumViewModel2;
        if (teenCollectAlbumViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            teenCollectAlbumViewModel2 = null;
        }
        MutableLiveData<Integer> mutableLiveData = teenCollectAlbumViewModel2.a;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new AObjectS165S0100000_28(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        TeenCollectAlbumViewModel teenCollectAlbumViewModel3 = this.h;
        if (teenCollectAlbumViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            teenCollectAlbumViewModel3 = null;
        }
        teenCollectAlbumViewModel3.g.observe(this, new C1316804yp(new ALambdaS912S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        TeenCollectAlbumViewModel teenCollectAlbumViewModel4 = this.h;
        if (teenCollectAlbumViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
            teenCollectAlbumViewModel4 = null;
        }
        teenCollectAlbumViewModel4.c.observe(this, new AObjectS165S0100000_28(this, 201));
        TeenCollectAlbumViewModel teenCollectAlbumViewModel5 = this.h;
        if (teenCollectAlbumViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
        } else {
            teenCollectAlbumViewModel = teenCollectAlbumViewModel5;
        }
        teenCollectAlbumViewModel.b.observe(this, new AObjectS165S0100000_28(this, 202));
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = (ScrollSwitchViewModel) this.j.getValue()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(this, new C1316804yp(new ALambdaS912S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
        }
        tryRefreshList();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36b1, viewGroup, false);
    }
}
