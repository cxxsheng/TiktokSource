package com.ss.android.ugc.aweme.trends.ui;

import X.C085A;
import X.C0G0D;
import X.C0NQ8;
import X.C1075010dyK;
import X.C1315180kDh;
import X.C1332420kfV;
import X.C1332480kfb;
import X.C1334870kjS;
import X.C1335010kjg;
import X.C1335380kkH;
import X.C1335410kkK;
import X.C1335550kkY;
import X.C1336170klY;
import X.C1337940koP;
import X.C2234501CQz;
import X.C2263631Dc6;
import X.C284690Az2;
import X.InterfaceC1017920cUF;
import X.InterfaceC1335140kjt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.common.ui.HeaderGridLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.trends.ab.DetailPageActivityResourceOpt;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.ab.TrendsPageDiggCountExperiment;
import com.ss.android.ugc.aweme.trends.adapter.TrendsDetailRVAdapter;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailTitlePresenter;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailBottomController;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailDownloadHelper;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailAwemeMonitor;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicCollectViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicPlayerViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TrendsDetailFragment extends ChainLifecycleFragment {
    public static final /* synthetic */ int s = 0;
    public TrendsDetailActivityPageData e;
    public TrendsDetailTitlePresenter f;
    public C1335380kkH g;
    public TrendsDetailMusicCollectViewModel h;
    public TrendsDetailViewModel j;
    public TrendsDetailAwemeViewModel k;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f13651m;
    public RecyclerView n;
    public boolean p;
    public boolean q;
    public boolean d = true;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(698));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(697));
    public long r = -1;

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/trends/ui/TrendsDetailFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TrendsDetailFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final ViewModelProvider vV() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new ViewModelProvider(fragmentActivityRequireActivity);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.r = System.currentTimeMillis();
        if (this.d && NetworkUtils.isNetworkAvailable(requireContext())) {
            wV();
        }
        this.d = false;
    }

    public final void wV() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        new TrendsDetailAwemeMonitor(fragmentActivityRequireActivity, this.e, vV()).LIZ();
        TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = this.k;
        if (trendsDetailAwemeViewModel != null) {
            trendsDetailAwemeViewModel.cl1(false);
        }
    }

    public final LifecycleOwner getLifecycleOwner() {
        C1337940koP c1337940koP = C1337940koP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TrendsDetailFragment.kt#getLifecycleOwner], tools detail, mStatusView, requireActivity()=");
        sb.append(requireActivity());
        ToolsLogUtil.d(c1337940koP, StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String awemeId;
        super.onPause();
        TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = this.h;
        if (trendsDetailMusicCollectViewModel != null) {
            trendsDetailMusicCollectViewModel.Zk1(TrendsDetailMusicCollectBubbleDismissEvent.Pause);
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        long j = this.r;
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.e;
        if (j != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
            if (iAVMobServiceLIZIZ != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
                if (trendsDetailActivityPageData != null) {
                    awemeId = trendsDetailActivityPageData.getAwemeId();
                } else {
                    awemeId = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
                eventMapBuilderNewBuilder.appendParam("is_trends_page", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                iAVMobServiceLIZIZ.onEventV3("stay_time", eventMapBuilderNewBuilder.builder());
            }
        }
        this.r = -1L;
    }

    @Subscribe
    public final void observeCollectEvent(C1335410kkK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1335380kkH c1335380kkH = this.g;
        if (c1335380kkH != null) {
            c1335380kkH.LIZIZ(event.LIZIZ);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = this.h;
        if (trendsDetailMusicCollectViewModel != null) {
            trendsDetailMusicCollectViewModel.Zk1(TrendsDetailMusicCollectBubbleDismissEvent.Scroll);
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null) {
            Boolean boolValueOf = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/music/detail/?", false, 2, (Object) null)) {
                EventBusWrapper.cancelEventDelivery(event);
                DmtStatusView dmtStatusView = this.f13651m;
                if (dmtStatusView != null) {
                    boolValueOf = Boolean.valueOf(dmtStatusView.showOnRefresh(false));
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    TrendsDetailViewModel trendsDetailViewModel = this.j;
                    if (trendsDetailViewModel != null) {
                        trendsDetailViewModel.bl1(this.e);
                    }
                    wV();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof ViewModelStoreOwner) {
            ViewModelProvider viewModelProviderVV = vV();
            viewModelProviderVV.get(TrendsDetailMusicPlayerViewModel.class);
            this.h = (TrendsDetailMusicCollectViewModel) viewModelProviderVV.get(TrendsDetailMusicCollectViewModel.class);
            this.j = (TrendsDetailViewModel) viewModelProviderVV.get(TrendsDetailViewModel.class);
            this.k = (TrendsDetailAwemeViewModel) viewModelProviderVV.get(TrendsDetailAwemeViewModel.class);
        }
    }

    public final void xV(TrendsInfo trendsInfo) {
        String str;
        Bundle originBundle;
        if (trendsInfo.id > 0) {
            String trendsPassThroughJson = null;
            if (1 != 0 && (str = trendsInfo.trackPassThrough) != null) {
                FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(this.e);
                if (followShotDetailParamLIZ != null) {
                    trendsPassThroughJson = followShotDetailParamLIZ.getTrendsPassThroughJson();
                }
                if (TextUtils.equals(str, trendsPassThroughJson)) {
                    return;
                }
                TrendsDetailActivityPageData trendsDetailActivityPageData = this.e;
                FollowShotDetailParam followShotDetailParam = new FollowShotDetailParam(str);
                if (trendsDetailActivityPageData != null && (originBundle = trendsDetailActivityPageData.getOriginBundle()) != null) {
                    originBundle.putSerializable("follow_shot_detail_param", followShotDetailParam);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        MusicModel musicModel;
        String musicId;
        String mid;
        boolean z;
        MutableLiveData<TrendsDetail> mutableLiveData;
        TrendsDetail value;
        List<TrendsInfo> trendsInfos;
        TrendsInfo trendsInfo;
        List<Music> list;
        String musicId2;
        MusicModel musicModel2;
        TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = this.h;
        if (trendsDetailMusicCollectViewModel != null) {
            TrendsDetailViewModel trendsDetailViewModel = this.j;
            Music music = null;
            if (trendsDetailViewModel != null && (mutableLiveData = trendsDetailViewModel.b) != null && (value = mutableLiveData.getValue()) != null && (trendsInfos = value.getTrendsInfos()) != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos)) != null && (list = trendsInfo.trendsMusicInfo) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String mid2 = ((Music) next).getMid();
                    if (c1335550kkY != null && (musicModel2 = c1335550kkY.LIZIZ) != null) {
                        musicId2 = musicModel2.getMusicId();
                    } else {
                        musicId2 = null;
                    }
                    if (Intrinsics.areEqual(mid2, musicId2)) {
                        music = next;
                        break;
                    }
                }
                music = music;
            }
            if (c1335550kkY != null && (musicModel = c1335550kkY.LIZIZ) != null && (musicId = musicModel.getMusicId()) != null && music != null && (mid = music.getMid()) != null && Intrinsics.areEqual(mid, musicId)) {
                boolean z2 = false;
                if (c1335550kkY.LIZIZ.getCollectionType() == MusicModel.CollectionType.COLLECTED) {
                    music.setCollectStatus(1);
                } else {
                    music.setCollectStatus(0);
                }
                if (c1335550kkY.LIZ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (trendsDetailMusicCollectViewModel.b.containsKey(mid) && !Intrinsics.areEqual(((LinkedHashMap) trendsDetailMusicCollectViewModel.b).get(mid), Boolean.valueOf(z))) {
                    if (music.getCollectStatus() == 1) {
                        z2 = true;
                    }
                    trendsDetailMusicCollectViewModel.b.put(mid, Boolean.valueOf(Intrinsics.areEqual(Boolean.valueOf(z2), Boolean.TRUE)));
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String awemeId;
        Aweme aweme;
        List<String> urlList;
        List<String> urlList2;
        List<String> urlList3;
        JSONObject jSONObjectOptJSONObject;
        UrlModel urlModel;
        Boolean boolValueOf;
        FlashMobInfoStruct flashMobInfoStruct;
        String str;
        String str2;
        Long lValueOf;
        Long lValueOf2;
        String strLIZJ;
        String strLJ;
        String strLIZLLL;
        String strLIZIZ;
        String strLJI;
        String str3;
        String str4;
        String authorUid;
        String aid;
        String str5;
        Object objValueOf;
        String songId;
        IAVMobService iAVMobServiceLIZIZ;
        String requestId;
        Music music;
        Music music2;
        MatchedSongStruct matchedSongStructValid;
        MusicDiversion musicDiversion;
        String str6;
        Object objValueOf2;
        String str7;
        String str8;
        String str9;
        InteractStickerStruct flashMobSticker;
        MutableLiveData<TrendsDetail> mutableLiveData;
        DmtStatusView dmtStatusView;
        TrendsDetailViewModel trendsDetailViewModel;
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<TrendsDetailNetworkState> mutableLiveData2;
        MutableLiveData<TrendsAwemeList> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1337940koP c1337940koP = C1337940koP.LIZIZ;
        ToolsLogUtil.d(c1337940koP, "TrendsDetailFragment onViewCreated");
        TrendsDetailDownloadHelper trendsDetailDownloadHelper = new TrendsDetailDownloadHelper();
        trendsDetailDownloadHelper.LIZ = (ReuseMobParamModel) this.l.getValue();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        TrendsDetailBottomController trendsDetailBottomController = new TrendsDetailBottomController(fragmentActivityRequireActivity, this.e, vV(), trendsDetailDownloadHelper);
        ToolsLogUtil.d(c1337940koP, "[TrendsDetailFragment.kt initViews] tools detail, mStatusView初始化");
        this.f13651m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aed);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(requireContext());
        builder.LIZLLL(R.drawable.__res_0x7f081850);
        builder.LJ(dimensionPixelSize, dimensionPixelSize);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        if (ABManager.getInstance().getBooleanValue(true, "enable_retry_on_music_detail_load_failed", 31744, false)) {
            builder.LIZ(ButtonStyle.BORDER, "重试", new ACListenerS63S0100000_26(this, 74));
        }
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView2 = this.f13651m;
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._06__res_0x7f0ab0b2).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.BGPrimary));
        DmtStatusView dmtStatusView3 = this.f13651m;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.BGPrimary));
        }
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._07b_res_0x7f0ab0b7);
        this.n = recyclerView;
        String str10 = null;
        if (recyclerView != null) {
            final Context context = recyclerView.getContext();
            TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = this.k;
            if (trendsDetailAwemeViewModel != null && (mutableLiveData3 = trendsDetailAwemeViewModel.e) != null) {
                mutableLiveData3.observe(getLifecycleOwner(), new C284690Az2(new ALambdaS912S0100000_28(this, 623)));
            }
            TrendsDetailAwemeViewModel trendsDetailAwemeViewModel2 = this.k;
            if (trendsDetailAwemeViewModel2 != null && (mutableLiveData2 = trendsDetailAwemeViewModel2.f) != null) {
                mutableLiveData2.observe(getLifecycleOwner(), new C284690Az2(new ALambdaS501S0200000_28(this, recyclerView, 104)));
            }
            TrendsDetailActivityPageData trendsDetailActivityPageData = this.e;
            Intrinsics.checkNotNull(trendsDetailActivityPageData);
            recyclerView.setAdapter(new TrendsDetailRVAdapter(new C1075010dyK(trendsDetailActivityPageData, this)));
            recyclerView.setLayoutManager(new HeaderGridLayoutManager(context, recyclerView, this) { // from class: com.ss.android.ugc.aweme.trends.ui.TrendsDetailFragment$initRecyclerView$3
                public final /* synthetic */ RecyclerView c;
                public final /* synthetic */ TrendsDetailFragment d;

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    TrendsDetailAwemeViewModel trendsDetailAwemeViewModel3;
                    MutableLiveData<TrendsAwemeList> mutableLiveData4;
                    TrendsDetailViewModel trendsDetailViewModel2;
                    MutableLiveData<TrendsDetail> mutableLiveData5;
                    TrendsDetail value;
                    List<TrendsInfo> trendsInfos;
                    if (!super.canScrollVertically()) {
                        return false;
                    }
                    RecyclerView.Adapter adapter = this.c.getAdapter();
                    Integer numValueOf = null;
                    if (adapter != null) {
                        numValueOf = Integer.valueOf(adapter.getItemCount());
                    }
                    if (C0G0D.LJI(numValueOf) <= 3 || (trendsDetailAwemeViewModel3 = this.d.k) == null || (mutableLiveData4 = trendsDetailAwemeViewModel3.e) == null || mutableLiveData4.getValue() == null || (trendsDetailViewModel2 = this.d.j) == null || (mutableLiveData5 = trendsDetailViewModel2.b) == null || (value = mutableLiveData5.getValue()) == null || (trendsInfos = value.getTrendsInfos()) == null || trendsInfos.isEmpty()) {
                        return false;
                    }
                    return true;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                    Boolean boolValueOf2;
                    Intrinsics.checkNotNullParameter(recycler, "recycler");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onLayoutChildren(recycler, state);
                    TrendsDetailViewModel trendsDetailViewModel2 = this.d.j;
                    Boolean boolValueOf3 = null;
                    if (trendsDetailViewModel2 != null) {
                        boolValueOf2 = Boolean.valueOf(trendsDetailViewModel2.l);
                    } else {
                        boolValueOf2 = null;
                    }
                    if (!C0G0D.LIZLLL(boolValueOf2)) {
                        TrendsDetailFragment trendsDetailFragment = this.d;
                        if (trendsDetailFragment.p) {
                            TrendsDetailViewModel trendsDetailViewModel3 = trendsDetailFragment.j;
                            if (trendsDetailViewModel3 != null) {
                                trendsDetailViewModel3.l = true;
                            }
                            ((IAVMonitorService) trendsDetailFragment.o.getValue()).provideAVPerformance().step("trends_detail_page", "list_render");
                            TrendsDetailViewModel trendsDetailViewModel4 = this.d.j;
                            if (trendsDetailViewModel4 != null) {
                                boolValueOf3 = Boolean.valueOf(trendsDetailViewModel4.k);
                            }
                            if (C0G0D.LIZLLL(boolValueOf3)) {
                                ((IAVMonitorService) this.d.o.getValue()).provideAVPerformance().end("trends_detail_page", "first_list_render");
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, 3);
                    this.c = recyclerView;
                    this.d = this;
                    Intrinsics.checkNotNull(context);
                    setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0kjP
                        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                        public final int getSpanSize(int i) {
                            RecyclerView.Adapter adapter = recyclerView.getAdapter();
                            if (adapter != null && adapter.getItemViewType(i) == TrendsDetailRVAdapter.Type.ITEM_TYPE_NORMAL.ordinal()) {
                                return 1;
                            }
                            return 3;
                        }
                    });
                }
            });
            recyclerView.addItemDecoration(new C0NQ8((int) C085A.LIZ(1.5f)));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TC
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view2) == 0) {
                        outRect.set(0, (int) context.getResources().getDimension(R.dimen.__res_0x7f070adc), 0, 0);
                    }
                }
            }, 0);
            if (C1332480kfb.LIZ.LJ() && !C1334870kjS.LIZ()) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TD
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getChildLayoutPosition(view2) == 1) {
                            outRect.set(0, (int) context.getResources().getDimension(R.dimen.__res_0x7f070ade), 0, 0);
                        }
                    }
                }, 1);
            }
            recyclerView.setItemAnimator(null);
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0kjs
                public int a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    int iComputeVerticalScrollOffset;
                    int i3;
                    HeaderGridLayoutManager headerGridLayoutManager;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, i, i2);
                    if (i2 == 0) {
                        iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                    } else {
                        iComputeVerticalScrollOffset = this.a + i2;
                    }
                    boolean z = false;
                    this.a = RangesKt___RangesKt.coerceAtLeast(iComputeVerticalScrollOffset, 0);
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if ((layoutManager instanceof HeaderGridLayoutManager) && (headerGridLayoutManager = (HeaderGridLayoutManager) layoutManager) != null) {
                        i3 = headerGridLayoutManager.a.get(0, 0);
                    } else {
                        i3 = 0;
                    }
                    float f = 1.0f;
                    float fCoerceIn = RangesKt___RangesKt.coerceIn((this.a * 1.0f) / i3, 0.0f, 1.0f);
                    if (0.0f == fCoerceIn) {
                        return;
                    }
                    TrendsDetailTitlePresenter trendsDetailTitlePresenter = this.b.f;
                    if (trendsDetailTitlePresenter != null) {
                        C1335160kjv c1335160kjv = C1332480kfb.LIZ;
                        if (!c1335160kjv.LJ() || C1334870kjS.LIZ()) {
                            if (C1334870kjS.LIZ() && c1335160kjv.LJ()) {
                                DmtTextView dmtTextView = trendsDetailTitlePresenter.LJIIIIZZ;
                                if (dmtTextView != null) {
                                    dmtTextView.setAlpha(Math.max(0.0f, 1 - (3 * fCoerceIn)));
                                }
                            } else {
                                float f2 = fCoerceIn * fCoerceIn * fCoerceIn;
                                if (f2 < 0.0f) {
                                    f = 0.0f;
                                } else if (f2 <= 1.0f) {
                                    f = f2;
                                }
                                View view2 = trendsDetailTitlePresenter.LJFF;
                                if (view2 != null) {
                                    view2.setAlpha(fCoerceIn);
                                }
                                if (f == 0.0f) {
                                    ViewGroup viewGroup = trendsDetailTitlePresenter.LJI;
                                    if (viewGroup != null) {
                                        viewGroup.setVisibility(8);
                                    }
                                } else {
                                    ViewGroup viewGroup2 = trendsDetailTitlePresenter.LJI;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setVisibility(0);
                                    }
                                }
                                ViewGroup viewGroup3 = trendsDetailTitlePresenter.LJI;
                                if (viewGroup3 != null) {
                                    viewGroup3.setAlpha(f);
                                }
                            }
                            SmartImageView smartImageView = trendsDetailTitlePresenter.LJIIJ;
                            if (smartImageView != null) {
                                smartImageView.setAlpha(1 - fCoerceIn);
                                if (smartImageView.getAlpha() >= 0.5f) {
                                    z = true;
                                }
                                smartImageView.setClickable(z);
                            }
                            ToolsLogUtil.d(C1337940koP.LIZIZ, "[TrendsDetailTitlePresenter.kt onTitleAlphaChange] tools detail, 设置头部返回栏背景 alpha=" + fCoerceIn);
                        }
                    }
                    TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = this.b.h;
                    if (trendsDetailMusicCollectViewModel != null) {
                        trendsDetailMusicCollectViewModel.Zk1(TrendsDetailMusicCollectBubbleDismissEvent.Scroll);
                    }
                }
            });
            C1315180kDh.LIZ(recyclerView, new InterfaceC1017920cUF() { // from class: X.0kiJ
                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                }

                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    TrendsDetailAwemeViewModel trendsDetailAwemeViewModel3 = this.a.k;
                    if (trendsDetailAwemeViewModel3 != null) {
                        trendsDetailAwemeViewModel3.cl1(true);
                    }
                }

                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    TrendsAwemeList value;
                    List<FlashMobItem> items;
                    MutableLiveData<TrendsAwemeList> mutableLiveData4;
                    TrendsDetailAwemeViewModel trendsDetailAwemeViewModel3 = this.a.k;
                    Boolean boolValueOf2 = null;
                    if (trendsDetailAwemeViewModel3 != null && (mutableLiveData4 = trendsDetailAwemeViewModel3.e) != null) {
                        value = mutableLiveData4.getValue();
                        if (value != null) {
                            items = value.getItems();
                        }
                        if (items == null && !items.isEmpty()) {
                            if (value != null) {
                                boolValueOf2 = Boolean.valueOf(value.isHasMore());
                            }
                            if (!C0G0D.LIZLLL(boolValueOf2)) {
                                return false;
                            }
                            return true;
                        }
                    }
                    value = null;
                    items = null;
                    return items == null ? false : false;
                }
            });
        }
        TrendsDetailActivityPageData trendsDetailActivityPageData2 = this.e;
        if (trendsDetailActivityPageData2 != null) {
            awemeId = trendsDetailActivityPageData2.getAwemeId();
        } else {
            awemeId = null;
        }
        this.g = new C1335380kkH(view, trendsDetailBottomController, awemeId, this.e, vV(), (FragmentActivity) getLifecycleOwner());
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        TrendsDetailActivityPageData trendsDetailActivityPageData3 = this.e;
        Intrinsics.checkNotNull(trendsDetailActivityPageData3);
        TrendsDetailTitlePresenter trendsDetailTitlePresenter = new TrendsDetailTitlePresenter(fragmentActivityRequireActivity2, trendsDetailActivityPageData3, vV(), trendsDetailBottomController, (FragmentActivity) getLifecycleOwner());
        this.f = trendsDetailTitlePresenter;
        trendsDetailTitlePresenter.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0o9_res_0x7f0aadc9);
        trendsDetailTitlePresenter.LJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qy_res_0x7f0aae0e);
        trendsDetailTitlePresenter.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dm);
        trendsDetailTitlePresenter.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        trendsDetailTitlePresenter.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
        if (DetailPageActivityResourceOpt.LIZ()) {
            trendsDetailTitlePresenter.LJIIJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l6);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn), new ACListenerS40S0100000_2(trendsDetailTitlePresenter, 4353));
        trendsDetailTitlePresenter.LIZJ(trendsDetailTitlePresenter.LIZIZ.getTrendsInfo(), true);
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera() && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFontScaleMode()) {
            ViewGroup viewGroup = trendsDetailTitlePresenter.LJI;
            if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                layoutParams.height = (int) UIUtils.dip2Px(view.getContext(), 44.0f);
            }
            ViewGroup viewGroup2 = trendsDetailTitlePresenter.LJI;
            if (viewGroup2 != null) {
                IMExtKt.LJIILL(viewGroup2, 0);
            }
        }
        TrendsDetailActivityPageData trendsDetailActivityPageData4 = this.e;
        if (trendsDetailActivityPageData4 != null) {
            aweme = trendsDetailActivityPageData4.getAweme();
        } else {
            aweme = null;
        }
        if (aweme == null) {
            TrendsDetailViewModel trendsDetailViewModel2 = this.j;
            if (trendsDetailViewModel2 != null) {
                trendsDetailViewModel2.c.setValue(null);
            }
        } else {
            Music music3 = aweme.getMusic();
            if (music3 != null && music3.getMusicStatus() == 1) {
                Music music4 = aweme.getMusic();
                if (music4 != null) {
                    String extra = music4.getExtra();
                    if (extra != null && (!StringsKt__StringsKt.isBlank(extra)) && (jSONObjectOptJSONObject = new JSONObject(extra).optJSONObject("diversion_music_detail_preload")) != null) {
                        Long lValueOf3 = Long.valueOf(jSONObjectOptJSONObject.optLong("luna_song_id"));
                        if (lValueOf3.longValue() != 0) {
                            long jLongValue = lValueOf3.longValue();
                            MusicDiversion musicDiversion2 = music4.musicDiversion;
                            if (musicDiversion2 == null) {
                                musicDiversion2 = new MusicDiversion();
                            }
                            musicDiversion2.setLunaSongId(String.valueOf(jLongValue));
                            musicDiversion2.setMediaType(jSONObjectOptJSONObject.optString("media_type"));
                            musicDiversion2.setMvMetaSongId(jSONObjectOptJSONObject.optString("mv_meta_song_id"));
                            musicDiversion2.setSameMusic(jSONObjectOptJSONObject.optBoolean("is_same"));
                            musicDiversion2.setDiversionDataShowInHead(jSONObjectOptJSONObject.optBoolean("show_head"));
                            musicDiversion2.setScene(jSONObjectOptJSONObject.optInt(Scene.SCENE_SERVICE));
                            musicDiversion2.setTitle(jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE));
                            String strOptString = jSONObjectOptJSONObject.optString("cover_medium");
                            if (strOptString != null) {
                                try {
                                    urlModel = (UrlModel) JsonParseUtils.LIZJ(strOptString, UrlModel.class);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ut.tre1", "fil1divi", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                musicDiversion2.setCoverMedium(urlModel);
                                music4.musicDiversion = musicDiversion2;
                            } else {
                                urlModel = null;
                                musicDiversion2.setCoverMedium(urlModel);
                                music4.musicDiversion = musicDiversion2;
                            }
                        }
                    }
                    UrlModel coverThumb = music4.getCoverThumb();
                    if (coverThumb != null && (urlList = coverThumb.getUrlList()) != null) {
                        UrlModel coverLarge = music4.getCoverLarge();
                        if (coverLarge != null && ((urlList3 = coverLarge.getUrlList()) == null || urlList3.isEmpty())) {
                            coverLarge.setUrlList(urlList);
                        }
                        UrlModel coverMedium = music4.getCoverMedium();
                        if (coverMedium != null && ((urlList2 = coverMedium.getUrlList()) == null || urlList2.isEmpty())) {
                            coverMedium.setUrlList(urlList);
                        }
                    }
                    TrendsDetailViewModel trendsDetailViewModel3 = this.j;
                    if (trendsDetailViewModel3 != null) {
                        trendsDetailViewModel3.c.setValue(new C1335010kjg(music4, aweme.unifiedMusicGroup, 2));
                    }
                }
            } else {
                TrendsDetailViewModel trendsDetailViewModel4 = this.j;
                if (trendsDetailViewModel4 != null) {
                    trendsDetailViewModel4.c.setValue(null);
                }
            }
        }
        DmtStatusView dmtStatusView4 = this.f13651m;
        if (dmtStatusView4 != null) {
            boolValueOf = Boolean.valueOf(dmtStatusView4.showOnRefresh(false));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && (trendsDetailViewModel = this.j) != null) {
            trendsDetailViewModel.bl1(this.e);
        }
        if (NetworkUtils.isNetworkAvailable(requireContext()) && (dmtStatusView = this.f13651m) != null) {
            dmtStatusView.reset(false);
        }
        TrendsDetailViewModel trendsDetailViewModel5 = this.j;
        if (trendsDetailViewModel5 != null && (mutableLiveData = trendsDetailViewModel5.b) != null) {
            mutableLiveData.observe(getLifecycleOwner(), new C284690Az2(new ALambdaS251S0300000_28(this, trendsDetailDownloadHelper, view, 29)));
        }
        if (TrendsPageDiggCountExperiment.LIZ()) {
            getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0AxR
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    RecyclerView recyclerView2;
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (C276490Alo.LIZ[event.ordinal()] == 1 && (recyclerView2 = this.a.n) != null) {
                        recyclerView2.setAdapter(null);
                    }
                }
            });
        }
        EventBusWrapper.register(this);
        TrendsDetailActivityPageData trendsDetailActivityPageData5 = this.e;
        if (trendsDetailActivityPageData5 != null) {
            Lazy lazy = TrendsDetailMobUtils.LIZ;
            Aweme aweme2 = trendsDetailActivityPageData5.getAweme();
            if (aweme2 != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme2)) != null) {
                flashMobInfoStruct = flashMobSticker.flashMobInfo;
            } else {
                flashMobInfoStruct = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            TrendsInfo trendsInfo = trendsDetailActivityPageData5.getTrendsInfo();
            String str11 = "";
            if ((trendsInfo == null || (str = trendsInfo.flashMobId) == null) && (flashMobInfoStruct == null || (str = flashMobInfoStruct.id) == null)) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str);
            TrendsInfo trendsInfo2 = trendsDetailActivityPageData5.getTrendsInfo();
            if ((trendsInfo2 == null || (str2 = trendsInfo2.flashMobTitle) == null) && (flashMobInfoStruct == null || (str2 = flashMobInfoStruct.text) == null)) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("flash_mob_title", str2);
            Map<String, String> mobParam = trendsDetailActivityPageData5.getMobParam();
            if (mobParam != null && (str9 = mobParam.get("impr_id")) != null) {
                eventMapBuilderNewBuilder.appendParam("impr_id", str9);
            }
            TrendsInfo trendsInfo3 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo3 != null) {
                Long lValueOf4 = Long.valueOf(trendsInfo3.id);
                if (lValueOf4.longValue() != 0) {
                    eventMapBuilderNewBuilder.appendParam("trends_id", lValueOf4.longValue());
                }
            }
            TrendsInfo trendsInfo4 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo4 != null) {
                Long lValueOf5 = Long.valueOf(trendsInfo4.id);
                if (lValueOf5.longValue() != 0) {
                    lValueOf5.longValue();
                    TrendsInfo trendsInfo5 = trendsDetailActivityPageData5.getTrendsInfo();
                    if (trendsInfo5 != null) {
                        str7 = trendsInfo5.title;
                    } else {
                        str7 = null;
                    }
                    TrendsInfo trendsInfo6 = trendsDetailActivityPageData5.getTrendsInfo();
                    if (trendsInfo6 != null) {
                        str8 = trendsInfo6.flashMobTitle;
                    } else {
                        str8 = null;
                    }
                    if (str7 == null) {
                        if (str8 == null) {
                            str7 = "拍同款挑战";
                        } else {
                            str7 = str8;
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("trends_name", str7);
                }
            }
            TrendsInfo trendsInfo7 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo7 != null) {
                Long lValueOf6 = Long.valueOf(trendsInfo7.ugId);
                if (lValueOf6.longValue() != 0) {
                    eventMapBuilderNewBuilder.appendParam("ugid", lValueOf6.longValue());
                }
            }
            TrendsInfo trendsInfo8 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo8 != null) {
                lValueOf = Long.valueOf(trendsInfo8.majorUgId);
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("major_ug_id", lValueOf);
            TrendsInfo trendsInfo9 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo9 != null) {
                lValueOf2 = Long.valueOf(trendsInfo9.minorUgId);
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("minor_ug_id", lValueOf2);
            if (aweme2 != null) {
                String str12 = aweme2.duetOriginItemId;
                if (str12 != null && str12.length() > 0) {
                    eventMapBuilderNewBuilder.appendParam("duet_group_id", aweme2.getAid());
                    eventMapBuilderNewBuilder.appendParam("duet_original_group_id", aweme2.duetOriginItemId);
                }
                String stickerIDs = aweme2.getStickerIDs();
                if (stickerIDs != null && stickerIDs.length() > 0) {
                    eventMapBuilderNewBuilder.appendParam("prop_id", stickerIDs);
                    AwemeAigcStruct awemeAigcStruct = aweme2.aigcInfo;
                    if (awemeAigcStruct != null) {
                        objValueOf2 = Integer.valueOf(awemeAigcStruct.isStickerAigc);
                    } else {
                        objValueOf2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_sticker_aigc", objValueOf2);
                }
                strLIZJ = AwemeUtilKt.LIZJ(aweme2);
            } else {
                strLIZJ = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_id", strLIZJ);
            if (aweme2 != null) {
                strLJ = AwemeUtilKt.LJ(aweme2);
            } else {
                strLJ = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_type", strLJ);
            if (aweme2 != null) {
                strLIZLLL = AwemeUtilKt.LIZLLL(aweme2);
            } else {
                strLIZLLL = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_provider", strLIZLLL);
            if (aweme2 != null) {
                strLIZIZ = AwemeUtilKt.LIZIZ(aweme2);
            } else {
                strLIZIZ = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("mv_ability", strLIZIZ);
            Map<String, String> mobParam2 = trendsDetailActivityPageData5.getMobParam();
            if (mobParam2 != null && (str6 = mobParam2.get("is_cover_change")) != null) {
                eventMapBuilderNewBuilder.appendParam("is_cover_change", str6);
            }
            TrendsInfo trendsInfo10 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo10 == null) {
                strLJI = "music_id";
            } else {
                strLJI = TrendsDetailMobUtils.LJI(trendsInfo10);
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", strLJI);
            eventMapBuilderNewBuilder.appendParam("music_type", TrendsDetailMobUtils.LIZLLL(aweme2));
            Map<String, String> mobParam3 = trendsDetailActivityPageData5.getMobParam();
            if (mobParam3 == null || (str3 = mobParam3.get("enter_from")) == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            Map<String, String> mobParam4 = trendsDetailActivityPageData5.getMobParam();
            if (mobParam4 == null || (str4 = mobParam4.get("enter_method")) == null) {
                str4 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str4);
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Map<String, String> mobParam5 = trendsDetailActivityPageData5.getMobParam();
            if (mobParam5 == null || (str5 = mobParam5.get("impr_id")) == null) {
                str5 = "";
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", str5);
            TrendsInfo trendsInfo11 = trendsDetailActivityPageData5.getTrendsInfo();
            if (trendsInfo11 == null) {
                objValueOf = "";
            } else {
                objValueOf = Long.valueOf(trendsInfo11.musicId);
            }
            eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
            if (aweme2 == null || (((music = aweme2.getMusic()) == null || (musicDiversion = music.musicDiversion) == null || (songId = musicDiversion.getLunaSongId()) == null) && ((music2 = aweme2.getMusic()) == null || (matchedSongStructValid = music2.getMatchedSongStructValid()) == null || (songId = matchedSongStructValid.getSongId()) == null))) {
                songId = "";
            }
            eventMapBuilderNewBuilder.appendParam("meta_song_id", songId);
            if (aweme2 != null && (requestId = aweme2.getRequestId()) != null) {
                str11 = requestId;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", str11);
            if (aweme2 != null) {
                eventMapBuilderNewBuilder.appendParam("item_sucai_type", AwemeMaterialUtil.LIZIZ(aweme2));
            }
            IAVMobService iAVMobServiceLIZIZ2 = TrendsDetailMobUtils.LIZIZ();
            if (iAVMobServiceLIZIZ2 != null) {
                iAVMobServiceLIZIZ2.onEventV3("enter_trends_page", eventMapBuilderNewBuilder.builder());
            }
            Map<String, String> mobParam6 = trendsDetailActivityPageData5.getMobParam();
            if (mobParam6 != null) {
                str10 = mobParam6.get("enter_method");
            }
            if (Intrinsics.areEqual(str10, "copylink") && (iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ()) != null) {
                iAVMobServiceLIZIZ.onEventV3("enter_flash_mob_detail", eventMapBuilderNewBuilder.builder());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int iHashCode;
        String str;
        String str2;
        String strValueOf;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        TrendsDetailActivityPageData trendsDetailActivityPageData = new TrendsDetailActivityPageData();
        trendsDetailActivityPageData.bindData(arguments);
        TrendsInfo trendsInfo = trendsDetailActivityPageData.getTrendsInfo();
        String str5 = null;
        if (trendsInfo != null) {
            TrendsInfo trendsInfo2 = trendsDetailActivityPageData.getTrendsInfo();
            if (trendsInfo2 != null) {
                str = trendsInfo2.title;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                TrendsInfo trendsInfo3 = trendsDetailActivityPageData.getTrendsInfo();
                if (trendsInfo3 != null) {
                    str4 = trendsInfo3.title;
                } else {
                    str4 = null;
                }
                strValueOf = String.valueOf(str4);
            } else {
                TrendsInfo trendsInfo4 = trendsDetailActivityPageData.getTrendsInfo();
                if (trendsInfo4 != null) {
                    str2 = trendsInfo4.flashMobTitle;
                } else {
                    str2 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str2)) {
                    TrendsInfo trendsInfo5 = trendsDetailActivityPageData.getTrendsInfo();
                    if (trendsInfo5 != null) {
                        str3 = trendsInfo5.flashMobTitle;
                    } else {
                        str3 = null;
                    }
                    strValueOf = String.valueOf(str3);
                } else {
                    strValueOf = "拍同款挑战";
                }
            }
            trendsInfo.title = strValueOf;
            xV(trendsInfo);
        }
        Context context = getContext();
        if (context != null) {
            iHashCode = context.hashCode();
        } else {
            iHashCode = 0;
        }
        trendsDetailActivityPageData.setActivityId(Integer.valueOf(iHashCode));
        InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(trendsDetailActivityPageData.getActivityId());
        if (interfaceC1335140kjtLIZIZ != null) {
            interfaceC1335140kjtLIZIZ.setAwemeId(trendsDetailActivityPageData.getAwemeId());
            Map<String, String> mobParam = trendsDetailActivityPageData.getMobParam();
            if (mobParam != null) {
                str5 = mobParam.get("enter_from");
            }
            interfaceC1335140kjtLIZIZ.setEnterFrom(str5);
        }
        this.e = trendsDetailActivityPageData;
        TrendsDetailAwemeViewModel trendsDetailAwemeViewModel = this.k;
        if (trendsDetailAwemeViewModel != null) {
            trendsDetailAwemeViewModel.b = trendsDetailActivityPageData;
        }
        if (TrendsDetailAndInflaterSwitch.LIZ()) {
            return C2234501CQz.LIZIZ(getContext(), R.layout.__res_0x7f0d377d, viewGroup, false, -1);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d377d, viewGroup, false);
    }
}
