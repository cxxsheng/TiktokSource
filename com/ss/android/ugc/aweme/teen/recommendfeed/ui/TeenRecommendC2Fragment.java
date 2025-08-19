package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.C02HC;
import X.C0XUE;
import X.C1239470iFa;
import X.C1300120jpP;
import X.C1304530jwW;
import X.C1304540jwX;
import X.C1304650jwi;
import X.C1305070jxO;
import X.C1305260jxh;
import X.C1305280jxj;
import X.C1305310jxm;
import X.C1313470kAw;
import X.C1361805En;
import X.C2207421BKv;
import X.InterfaceC1305120jxT;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2FeedStatus;
import com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.event.TeenRequestRefreshFeedEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendC2Fragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2.TeenRecommendC2Card;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenRecommendC2Fragment extends TeenAmeBaseFragment {
    public C2Feed j;
    public C2207421BKv k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12996m;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS165S0100000_28 f12997t;
    public final C1305280jxj u;
    public boolean v;
    public boolean w;
    public Map<Integer, View> g = new LinkedHashMap();
    public boolean h = true;
    public final C1305260jxh n = new InterfaceC1305120jxT() { // from class: X.0jxh
        @Override // X.InterfaceC1305120jxT
        public final void S2(boolean z) {
            C2Feed c2Feed;
            C2FeedStatus status;
            MutableStateFlow<Boolean> feedAtTop;
            StaggeredGridLayoutManager staggeredGridLayoutManager;
            RecyclerView recyclerView;
            TeenRecommendC2Fragment teenRecommendC2Fragment = this.a;
            if (teenRecommendC2Fragment.h) {
                teenRecommendC2Fragment.h = false;
                if (!TeenLaunchSessionManager.LIZ.isChangeEnterTeenMode()) {
                    teenRecommendC2Fragment.AV().LIZJ(true);
                } else {
                    teenRecommendC2Fragment.AV().LIZ(true, false);
                }
            }
            if (z) {
                TeenRecommendC2Fragment teenRecommendC2Fragment2 = this.a;
                if (teenRecommendC2Fragment2.l) {
                    teenRecommendC2Fragment2.CV();
                }
                TeenRecommendC2Fragment teenRecommendC2Fragment3 = this.a;
                if (teenRecommendC2Fragment3.f12996m) {
                    teenRecommendC2Fragment3.doRefresh(false, true);
                    this.a.f12996m = false;
                }
                TeenRecommendC2Fragment teenRecommendC2Fragment4 = this.a;
                C1305280jxj c1305280jxj = teenRecommendC2Fragment4.u;
                if (c1305280jxj.LIZIZ != c1305280jxj.LIZ) {
                    C2Feed c2Feed2 = teenRecommendC2Fragment4.j;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        staggeredGridLayoutManager.scrollToPositionWithOffset(this.a.u.LIZIZ, 0);
                    }
                    TeenRecommendC2Fragment teenRecommendC2Fragment5 = this.a;
                    if (teenRecommendC2Fragment5.u.LIZIZ > 1 && (c2Feed = teenRecommendC2Fragment5.j) != null && (status = c2Feed.getStatus()) != null && (feedAtTop = status.getFeedAtTop()) != null) {
                        feedAtTop.setValue(Boolean.FALSE);
                    }
                }
                C1305280jxj c1305280jxj2 = this.a.u;
                c1305280jxj2.LIZ = 0;
                c1305280jxj2.LIZIZ = 0;
            }
            if (z) {
                C1304380jwH.LIZ = SystemClock.elapsedRealtime();
                return;
            }
            if (C1304380jwH.LIZ == 0) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - C1304380jwH.LIZ;
            C1304380jwH.LIZ = 0L;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "teen_homepage_square");
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_square_stay_time", mapBuilder);
        }
    };

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/recommendfeed/ui/TeenRecommendC2Fragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenRecommendC2Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public final TeenRecommendFeedPresenter AV() {
        return (TeenRecommendFeedPresenter) this.o.getValue();
    }

    public final C1304650jwi BV() {
        return (C1304650jwi) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AV().onDestroy();
    }

    public final void CV() {
        C1304530jwW c1304530jwW;
        String str;
        this.w = true;
        this.l = false;
        C1304540jwX c1304540jwX = (C1304540jwX) this.s.getValue();
        List listSplit$default = null;
        if (c1304540jwX != null) {
            c1304540jwX.a = c1304540jwX.b;
            c1304540jwX.b = null;
        }
        C1304540jwX c1304540jwX2 = (C1304540jwX) this.s.getValue();
        if (c1304540jwX2 != null && (c1304530jwW = c1304540jwX2.a) != null && (str = c1304530jwW.LIZ) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        C02HC.LIZIZ(listSplit$default);
        doRefresh(true, false);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<InterfaceC1305120jxT> list;
        super.onDestroyView();
        BV().i.removeObserver(this.f12997t);
        C1305260jxh c1305260jxh = this.n;
        if (c1305260jxh != null && (list = this.f) != null) {
            ((ArrayList) list).remove(c1305260jxh);
        }
        ((LinkedHashMap) this.g).clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0jxh] */
    public TeenRecommendC2Fragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 865));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 870));
        this.q = C0XUE.LIZJ(HomePageTabActivityVM.class, new ALambdaS859S0100000_28(this, 866));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 867));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 868));
        this.f12997t = new AObjectS165S0100000_28(this, 209);
        this.u = new C1305280jxj(0);
    }

    public final void initView() {
        LiveData<String> repeatClickTab;
        if (this.v) {
            return;
        }
        this.v = true;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0E0F1A");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000E0F1A");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF");
        if (TiktokSkinHelper.isNightMode()) {
            _$_findCachedViewById(R.id._0ye_res_0x7f0aaf50).setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            _$_findCachedViewById(R.id._0yf_res_0x7f0aaf51).setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2}));
        } else {
            _$_findCachedViewById(R.id._0ye_res_0x7f0aaf50).setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
            _$_findCachedViewById(R.id._0yf_res_0x7f0aaf51).setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4}));
        }
        UiExtKt.LJ(_$_findCachedViewById(R.id._009_res_0x7f0aafc1), AFLambdaS386S0000000_28.get$arr$(194));
        C2Feed c2FeedWithConfig = C2Feed.Companion.withConfig((ViewGroup) _$_findCachedViewById(R.id.cwr), new ALambdaS930S0100000_46(this, 761));
        c2FeedWithConfig.addCard(new TeenRecommendC2Card(BV(), this.u));
        c2FeedWithConfig.LJJI(new ILoadListener() { // from class: X.0jxk
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onLoadMoreFooterShow() {
                ILoadListener.DefaultImpls.onLoadMoreFooterShow(this);
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onRefresh() {
                this.LIZ.doRefresh(false, false);
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onLoadMore() {
                this.LIZ.AV().loadMore(true);
            }
        }, C2Feed.LoadMoreOrRefresh.Refresh, false, false);
        this.j = c2FeedWithConfig;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z6s), new ACListenerS40S0100000_2(this, 4185));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z6t), new ACListenerS40S0100000_2(this, 4186));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass6(null), 3, null);
        MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.r.getValue();
        if (mainPageDataViewModel != null && (repeatClickTab = mainPageDataViewModel.getRepeatClickTab()) != null) {
            repeatClickTab.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 208));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("is_from_recreated", true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeContentPreferenceChangedEvent(TeenRequestRefreshFeedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.d) {
            doRefresh(false, true);
            this.f12996m = false;
        } else {
            this.f12996m = true;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendC2Fragment$initView$6", f = "TeenRecommendC2Fragment.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendC2Fragment$initView$6, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TeenRecommendC2Fragment.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C2FeedStatus status;
            MutableStateFlow<Boolean> feedAtTop;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C2Feed c2Feed = TeenRecommendC2Fragment.this.j;
                if (c2Feed != null && (status = c2Feed.getStatus()) != null && (feedAtTop = status.getFeedAtTop()) != null) {
                    final TeenRecommendC2Fragment teenRecommendC2Fragment = TeenRecommendC2Fragment.this;
                    FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0jxi
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            MutableLiveData<Boolean> recommendSwitchBubbleShowEvent;
                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                            HomePageTabActivityVM homePageTabActivityVM = (HomePageTabActivityVM) teenRecommendC2Fragment.q.getValue();
                            if (homePageTabActivityVM != null && (recommendSwitchBubbleShowEvent = homePageTabActivityVM.getRecommendSwitchBubbleShowEvent()) != null && Intrinsics.areEqual(recommendSwitchBubbleShowEvent.getValue(), Boolean.TRUE)) {
                                C2207421BKv c2207421BKv = teenRecommendC2Fragment.k;
                                if (c2207421BKv != null) {
                                    c2207421BKv.LIZLLL();
                                }
                            } else if (zBooleanValue) {
                                C2207421BKv c2207421BKv2 = teenRecommendC2Fragment.k;
                                if (c2207421BKv2 != null) {
                                    c2207421BKv2.LIZJ();
                                }
                            } else {
                                C2207421BKv c2207421BKv3 = teenRecommendC2Fragment.k;
                                if (c2207421BKv3 != null) {
                                    c2207421BKv3.LIZLLL();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (feedAtTop.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeCollecAwemetEvent(C1305070jxO event) {
        List<C2Model> listEmptyList;
        Aweme aweme;
        String aid;
        String aid2;
        long collectCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(event, "event");
        C2Feed c2Feed = this.j;
        if (c2Feed == null || (listEmptyList = c2Feed.getMDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : listEmptyList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2Model c2Model = (C2Model) obj;
            if ((c2Model instanceof C1313470kAw) && (aid = (aweme = ((C1313470kAw) c2Model).a).getAid()) != null && aid.length() != 0) {
                String aid3 = aweme.getAid();
                Aweme aweme2 = event.LIZ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid3, aid2)) {
                    Aweme aweme3 = event.LIZ;
                    if (aweme3 != null) {
                        i = aweme3.teenCollectStatus;
                    }
                    aweme.teenCollectStatus = i;
                    AwemeStatistics statistics2 = aweme.getStatistics();
                    if (statistics2 != null) {
                        Aweme aweme4 = event.LIZ;
                        if (aweme4 != null && (statistics = aweme4.getStatistics()) != null) {
                            collectCount = statistics.getCollectCount();
                        } else {
                            collectCount = 0;
                        }
                        statistics2.setCollectCount(collectCount);
                        return;
                    }
                    return;
                }
            }
            i2 = i3;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeDislikeAwemeEvent(C1305310jxm event) {
        List<C2Model> listEmptyList;
        Aweme aweme;
        String aid;
        String aid2;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        List<C2Model> mDataList;
        Intrinsics.checkNotNullParameter(event, "event");
        C2Feed c2Feed = this.j;
        if (c2Feed == null || (listEmptyList = c2Feed.getMDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (Object obj : listEmptyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2Model c2Model = (C2Model) obj;
            if ((c2Model instanceof C1313470kAw) && (aid = (aweme = ((C1313470kAw) c2Model).a).getAid()) != null && aid.length() != 0) {
                String aid3 = aweme.getAid();
                Aweme aweme2 = event.LIZ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid3, aid2)) {
                    C2Feed c2Feed2 = this.j;
                    if (c2Feed2 != null && (mDataList = c2Feed2.getMDataList()) != null) {
                        mDataList.remove(i);
                    }
                    C2Feed c2Feed3 = this.j;
                    if (c2Feed3 != null && (recyclerView = c2Feed3.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRemoved(i);
                        return;
                    }
                    return;
                }
            }
            i = i2;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        List<C2Model> listEmptyList;
        String uid;
        User author;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(event, "event");
        C2Feed c2Feed = this.j;
        if (c2Feed == null || (listEmptyList = c2Feed.getMDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (Object obj : listEmptyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2Model c2Model = (C2Model) obj;
            if (c2Model instanceof C1313470kAw) {
                Aweme aweme = ((C1313470kAw) c2Model).a;
                if (event.getUid().length() > 0) {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        uid = author2.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid, event.getUid()) && (author = aweme.getAuthor()) != null) {
                        author.setMinorBlockStatus(event.getBlock() ? 1 : 0);
                        author.setMinorSubscribeStatus(event.getSubscribe() ? 1 : 0);
                        C2Feed c2Feed2 = this.j;
                        if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyItemChanged(i);
                        }
                    }
                }
            }
            i = i2;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeDiggChangeEvent(DiggChangeEvent event) {
        List<C2Model> listEmptyList;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(event, "event");
        C2Feed c2Feed = this.j;
        if (c2Feed == null || (listEmptyList = c2Feed.getMDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (Object obj : listEmptyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2Model c2Model = (C2Model) obj;
            if (c2Model instanceof C1313470kAw) {
                Aweme aweme = ((C1313470kAw) c2Model).a;
                Aweme aweme2 = event.getAweme();
                if (Intrinsics.areEqual(aweme, aweme2) && this.d) {
                    return;
                }
                if (Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                    aweme.setUserDigg(aweme2.getUserDigg());
                    AwemeStatistics statistics = aweme2.getStatistics();
                    if (statistics != null) {
                        long diggCount = statistics.getDiggCount();
                        AwemeStatistics statistics2 = aweme.getStatistics();
                        if (statistics2 != null) {
                            statistics2.setDiggCount(diggCount);
                        }
                    }
                    C2Feed c2Feed2 = this.j;
                    if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemChanged(i);
                        return;
                    }
                    return;
                }
            }
            i = i2;
        }
    }

    public final void doRefresh(boolean z, boolean z2) {
        MainPageDataViewModel mainPageDataViewModel;
        if ((z || z2) && (mainPageDataViewModel = (MainPageDataViewModel) this.r.getValue()) != null) {
            mainPageDataViewModel.visibleTopLeftBallAnimate(true);
        }
        AV().LIZ(true, z);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> recommendSwitchBubbleShowEvent;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "<this>");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSession teenLaunchSessionLIZLLL = TeenLaunchSessionManager.LIZLLL(j);
            if (TeenLaunchMobOpt.INSTANCE.isEnable() && ((teenLaunchSessionLIZLLL == null || teenLaunchSessionLIZLLL.LIZIZ() == null) && !Intrinsics.areEqual(HomePageTabActivityVM.Companion.getLatestRecommendIsC2(), Boolean.FALSE) && teenLaunchSessionLIZLLL != null)) {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", "recommend_c2");
            }
            TeenLaunchSessionManager.LJFF(j, "section_fragment_teen_recommend_c2_view_created");
        }
        super.onViewCreated(view, bundle);
        boolean z = C1239470iFa.LIZ;
        C1239470iFa.LIZJ(new ALambdaS859S0100000_28(this, 869));
        AV().onViewCreated(view);
        BV().d.observe(getViewLifecycleOwner(), new C1361805En(new ALambdaS912S0100000_28(this, 557)));
        BV().e.observe(getViewLifecycleOwner(), new C1361805En(new ALambdaS912S0100000_28(this, 558)));
        BV().o.observe(getViewLifecycleOwner(), new C1361805En(new ALambdaS912S0100000_28(this, 559)));
        BV().l.observe(getViewLifecycleOwner(), new C1361805En(new ALambdaS501S0200000_28(bundle, this, 96)));
        HomePageTabActivityVM homePageTabActivityVM = (HomePageTabActivityVM) this.q.getValue();
        if (homePageTabActivityVM != null && (recommendSwitchBubbleShowEvent = homePageTabActivityVM.getRecommendSwitchBubbleShowEvent()) != null) {
            recommendSwitchBubbleShowEvent.observe(getViewLifecycleOwner(), new C1361805En(new ALambdaS912S0100000_28(this, 560)));
        }
        BV().i.observeForever(this.f12997t);
        uV(this.n);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            long j2 = C1300120jpP.LIZ(activity2).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LIZIZ(j2, "section_fragment_teen_recommend_c2_view_created");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (TeenColdLaunchPreloadExp.LIZ().LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3649, viewGroup, false);
        }
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class));
        if (iTeenHomepageService != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = iTeenHomepageService.LIZIZ(fragmentActivityRequireActivity, R.layout.__res_0x7f0d3649, "TeenRecommendFeedNitaView");
            if (viewLIZIZ != null) {
                return viewLIZIZ;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3649, viewGroup, false);
    }
}
