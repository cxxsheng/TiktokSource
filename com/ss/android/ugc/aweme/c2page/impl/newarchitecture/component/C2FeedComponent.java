package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C098S;
import X.C0G0D;
import X.C0ME3;
import X.C0ME9;
import X.C0MES;
import X.C1230320i0p;
import X.C1918790zvG;
import X.C1919400zwF;
import X.C1ADY;
import X.C1B7U;
import X.C1B83;
import X.C1B8F;
import X.C1B8I;
import X.C1B8J;
import X.C1B8K;
import X.C1B8M;
import X.C1B8O;
import X.C1B8S;
import X.C1B8T;
import X.C1B8U;
import X.C1B8W;
import X.C1B94;
import X.C1BCB;
import X.C1BCC;
import X.C20207613vL;
import X.C21627819dp;
import X.C2203011B3w;
import X.C2204421B9h;
import X.C2204931BBg;
import X.C2205981BFh;
import X.C2208721BPv;
import X.C489701oi;
import X.C507820Jp3;
import X.C569100MDp;
import X.C618660O8f;
import X.C782170UfU;
import X.InterfaceC1231840i3H;
import X.InterfaceC2204071B7y;
import X.InterfaceC2205021BBp;
import X.InterfaceC2287851Ea4;
import X.InterfaceC551120Lch;
import X.InterfaceC986380bfN;
import Y.ACallableS110S0200000_13;
import Y.ASListenerS32S0100000_46;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseCard;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.PreloadAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2InterceptLoadingFixSettings;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2RecFocusOpt;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.support.SupportOldArcComponent;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecPlayablePhotosHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendDynamicHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendPlayableHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.RecommendC2LiveContainer;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecLiveAdCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecPhotosAdCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecVideoAdCard;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.c2recommend.helper.StringIntMap;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2FeedComponent extends C1B8J implements InterfaceC1231840i3H {
    public ViewGroup b;
    public DoubleBallSwipeRefreshLayout c;
    public PageStyleConfig f;
    public C1B8F g;
    public CardConfig h;
    public C2FeedArguments k;
    public C2Feed q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8809t;
    public boolean v;
    public String w;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 227));
    public C2205981BFh e = new C2205981BFh();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 226));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 225));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 81));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8808m = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(37));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 29));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 224));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 82));
    public float r = -1.0f;
    public final Function1<C2Card, Unit> s = AFLambdaS405S0000000_46.get$arr$(86);
    public boolean u = true;
    public boolean x = true;
    public int y = -1;
    public final C1B8I z = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1B8I
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "C2FeedComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            String secUid;
            C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.a.l.getValue();
            if (user == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            c2FeedCommonCacheManager.LJIILL(secUid);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            ((C2FeedCommonCacheManager) this.a.l.getValue()).LJIILL("");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.a.l.getValue();
            String secUid = newUser.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            c2FeedCommonCacheManager.LJIILL(secUid);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.a.l.getValue();
            String secUid = newUser.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            c2FeedCommonCacheManager.LJIILL(secUid);
        }
    };

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final InterfaceC2204071B7y LJJIIZI() {
        return (InterfaceC2204071B7y) this.o.getValue();
    }

    public final C1B83 LJJIJ() {
        return (C1B83) this.n.getValue();
    }

    public final MobComponent LJJIJIIJI() {
        return (MobComponent) this.j.getValue();
    }

    public final C2204931BBg LJJIJIIJIL() {
        return (C2204931BBg) this.i.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        AccountProxyService.userService().removeUserChangeListener(this.z);
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C21627819dp c21627819dp = C21627819dp.LIZ;
        String eventType = LJIILIIL().getScene().getValue();
        c21627819dp.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringIntMap stringIntMap = C21627819dp.LIZLLL;
        int iMin = Math.min(stringIntMap.LIZ(eventType) + 1, 2);
        if (stringIntMap.LIZ(eventType) != iMin) {
            stringIntMap.LIZ.put(eventType, Integer.valueOf(iMin));
            C21627819dp.LIZJ.LIZIZ(c21627819dp, C21627819dp.LIZIZ[0], stringIntMap.toString());
        }
        HashMap<String, Integer> map = C21627819dp.LJFF;
        map.put(eventType, Integer.valueOf(C0G0D.LJI(map.get(eventType)) + 1));
        AccountProxyService.userService().addUserChangeListener(this.z);
    }

    public final void LJJIIJZLJL() {
        C2ComposerImpl c2ComposerImpl;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI;
        SmartRefreshLayout smartRefreshLayout;
        C2FeedConfig c2FeedConfig;
        C2FeedConfig c2FeedConfig2;
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        Boolean boolValueOf = null;
        if ((c0me3LJIILIIL instanceof C2ComposerImpl) && (c2ComposerImpl = (C2ComposerImpl) c0me3LJIILIIL) != null && (c2FeedAbsFlowLJI = c2ComposerImpl.LJI()) != null) {
            InitFetchAction initFetchAction = c2FeedAbsFlowLJI.z;
            int[] iArr = C569100MDp.LIZ;
            int i = iArr[initFetchAction.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LJIILIIL().vl0().Hm0(MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", "enter_auto")));
                }
            } else {
                InitFetchAction initFetchAction2 = c2FeedAbsFlowLJI.z;
                if (!NetworkUtils.isNetworkAvailable(LJIILIIL().getContext())) {
                    DmtToast.makeNeutralToast(LJIILIIL().getContext(), "网络错误").show();
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.c;
                    if (doubleBallSwipeRefreshLayout != null) {
                        doubleBallSwipeRefreshLayout.setRefreshing(false);
                    }
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.p40("HOME", false);
                    }
                    C2Feed c2Feed = this.q;
                    if (c2Feed != null) {
                        c2Feed.doLoadError(false);
                    }
                } else {
                    int i2 = iArr[initFetchAction2.ordinal()];
                    String str = ProfileManager.VERSION;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            this.v = true;
                            this.u = false;
                            if (LJJIJ().getEnable()) {
                                C2Feed c2Feed2 = this.q;
                                if (c2Feed2 != null && (c2FeedConfig2 = c2Feed2.b) != null) {
                                    boolValueOf = Boolean.valueOf(c2FeedConfig2.LIZ);
                                }
                                if (C098S.LIZ(boolValueOf)) {
                                    C2Feed c2Feed3 = this.q;
                                    if (c2Feed3 != null && (c2FeedConfig = c2Feed3.b) != null) {
                                        c2FeedConfig.setEnablePullToRefresh(true);
                                    }
                                    C2Feed c2Feed4 = this.q;
                                    if (c2Feed4 != null && (smartRefreshLayout = c2Feed4.f) != null) {
                                        smartRefreshLayout.setEnableRefresh(true);
                                    }
                                }
                                LJJIJIL("enter_auto", false, true);
                            } else {
                                LJIILIIL().vl0().qU(MapsKt__MapsKt.hashMapOf(TuplesKt.to("use_fast_refresh", Boolean.FALSE), TuplesKt.to("req_from", "enter_auto")));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Function0 function0 = (Function0) LJIILIIL().LIZIZ("isInPreviewState");
                                if (function0 != null) {
                                    if (!Intrinsics.areEqual(function0.invoke(), Boolean.TRUE)) {
                                        str = "0";
                                    }
                                    linkedHashMap.put("is_from_home_view", str);
                                }
                                C2208721BPv.LJIIIIZZ(null, "cache_auto_refresh", LJIILIIL().getScene().getValue(), "cache_auto_refresh", linkedHashMap);
                            }
                        }
                    } else {
                        this.u = true;
                        LJIILIIL().vl0().qU(MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", "enter_auto")));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Function0 function02 = (Function0) LJIILIIL().LIZIZ("isInPreviewState");
                        if (function02 != null) {
                            if (!Intrinsics.areEqual(function02.invoke(), Boolean.TRUE)) {
                                str = "0";
                            }
                            linkedHashMap2.put("is_from_home_view", str);
                        }
                        C2208721BPv.LJIIIIZZ(null, "cache_auto_refresh", LJIILIIL().getScene().getValue(), "cache_auto_refresh", linkedHashMap2);
                    }
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.c;
                    if (doubleBallSwipeRefreshLayout2 != null) {
                        doubleBallSwipeRefreshLayout2.setRefreshing(true);
                    }
                    LJJIJIIJI().h.LIZJ = System.currentTimeMillis();
                }
            }
            C2Feed c2Feed5 = this.q;
            if (c2Feed5 != null) {
                c2Feed5.u = true;
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        OScrollStateHelper oScrollStateHelper;
        C2Feed c2Feed = this.q;
        if (c2Feed != null && (oScrollStateHelper = c2Feed.o) != null) {
            Fragment owner = LJIILIIL().getFragment();
            Intrinsics.checkNotNullParameter(owner, "owner");
            oScrollStateHelper.x.onPause(owner);
        }
    }

    @Override // X.C1B8J
    public final void LJIILJJIL(C2FeedArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        PageConfig pageConfig = arguments.LIZ;
        this.f = pageConfig.LIZ;
        this.g = pageConfig.LIZIZ;
        this.h = arguments.LIZIZ;
        this.k = arguments;
    }

    public final void LJJIJL(final C2Feed c2Feed) {
        GridLayoutManager gridLayoutManager;
        RecyclerView recyclerView = c2Feed.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1B7l
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    AbsCard absCardLIZIZ = c2Feed.f11457m.LIZIZ(c2Feed.n.getItemViewType(i));
                    if ((absCardLIZIZ instanceof C1B8K) || (absCardLIZIZ instanceof C0MES) || ((absCardLIZIZ instanceof C2FeedBaseCard) && ((C2FeedBaseCard) absCardLIZIZ).i)) {
                        return c2Feed.b.LJJIJLIJ;
                    }
                    return 1;
                }
            });
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        OScrollStateHelper oScrollStateHelper;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null) {
            ((C782170UfU) ViewModelProviders.of(activity).get(C782170UfU.class)).a.setValue(Boolean.FALSE);
        }
        C2Feed c2Feed = this.q;
        if (c2Feed != null && (oScrollStateHelper = c2Feed.o) != null) {
            Fragment owner = LJIILIIL().getFragment();
            Intrinsics.checkNotNullParameter(owner, "owner");
            oScrollStateHelper.x.onResume(owner);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        ViewGroup doubleBallSwipeRefreshLayout;
        RecyclerView recyclerView;
        C2ComposerImpl c2ComposerImpl;
        MutableLiveData<? extends FlowAwemeSet> mutableLiveDataOl1;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        FpsRecyclerView fpsRecyclerView;
        Context context;
        C2Feed c2Feed;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2;
        SmartRefreshLayout smartRefreshLayout3;
        C2FeedConfig c2FeedConfig;
        C2Feed c2Feed2;
        InterfaceC2287851Ea4 interfaceC2287851Ea4Invoke;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwr);
        PageStyleConfig pageStyleConfig = this.f;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI = null;
        if (pageStyleConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
            pageStyleConfig = null;
        }
        if (pageStyleConfig.LJFF.LIZLLL) {
            Intrinsics.checkNotNull(viewGroup);
            doubleBallSwipeRefreshLayout = new DoubleBallSwipeRefreshLayout(viewGroup.getContext(), null);
            doubleBallSwipeRefreshLayout.setId(R.id.czu);
            SceneContextHookUtil.setViewInvokePoint(doubleBallSwipeRefreshLayout, "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent.getDefaultC2Container()");
            viewGroup.addView(doubleBallSwipeRefreshLayout, new ViewGroup.LayoutParams(-1, -1));
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwr);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            doubleBallSwipeRefreshLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        this.b = doubleBallSwipeRefreshLayout;
        C1B8F c1b8f = this.g;
        if (c1b8f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
            c1b8f = null;
        }
        if (c1b8f.LIZJ.LIZ) {
            C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.l.getValue();
            KProperty<Object>[] kPropertyArr = C2FeedCommonCacheManager.LJIIJ;
            c2FeedCommonCacheManager.getClass();
            Task.callInBackground(new ACallableS110S0200000_13(null, c2FeedCommonCacheManager, 15));
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2FeedParentView");
            viewGroup2 = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
        this.c = doubleBallSwipeRefreshLayout3;
        SwipeRefreshLayout.OnRefreshListener onRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1B82
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                Boolean boolValueOf;
                C2FeedConfig c2FeedConfig2;
                if (C098S.LIZ(Boolean.valueOf(this.a.LJJIJ().getEnable()))) {
                    C2Feed c2Feed3 = this.a.q;
                    if (c2Feed3 != null && (c2FeedConfig2 = c2Feed3.b) != null) {
                        boolValueOf = Boolean.valueOf(c2FeedConfig2.LIZ);
                    } else {
                        boolValueOf = null;
                    }
                    if (C098S.LIZ(boolValueOf)) {
                        this.a.LJIILIIL().M70(new C1B8M(false, "feed_refresh", 12), IDispatcher.EventType.NONE);
                    }
                }
                C2208721BPv.LJII(null, "pull_down", this.a.LJIILIIL().getScene().getValue(), "slide");
            }
        };
        if (doubleBallSwipeRefreshLayout3 != null) {
            doubleBallSwipeRefreshLayout3.setOnRefreshListener(onRefreshListener);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.c;
        if (doubleBallSwipeRefreshLayout4 != null) {
            doubleBallSwipeRefreshLayout4.setOnSwipeChangeListener(this.e);
        }
        C1B8J c1b8jN20 = LJIILIIL().N20(Reflection.getOrCreateKotlinClass(SupportOldArcComponent.class));
        C2205981BFh swipeChangeListenerWrapper = this.e;
        c1b8jN20.getClass();
        Intrinsics.checkNotNullParameter(swipeChangeListenerWrapper, "swipeChangeListenerWrapper");
        C2ViewHelper.LIZ.getClass();
        final int iLJII = C2ViewHelper.LJII(null);
        final int iLJFF = C2ViewHelper.LJFF();
        int iLJ = C2ViewHelper.LJ();
        PageStyleConfig pageStyleConfig2 = this.f;
        if (pageStyleConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
            pageStyleConfig2 = null;
        }
        if (pageStyleConfig2.LJIIJ) {
            C2Scene scene = LJIILIIL().getScene();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (StringsKt__StringsJVMKt.startsWith$default(scene.getValue(), "homepage_", false, 2, null) && (doubleBallSwipeRefreshLayout2 = this.c) != null) {
                doubleBallSwipeRefreshLayout2.setPadding(0, iLJII + iLJFF, 0, iLJ);
            }
        }
        C2Feed c2Feed3 = C2Feed.Companion.withConfig(viewGroup2, new Function1<C2FeedConfig, Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent$initFeed$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent$initFeed$2$3, reason: invalid class name */
            public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Integer, Float> {
                public AnonymousClass3(Object obj) {
                    super(1, obj, C2FeedComponent.class, "getSkeletonRatio", "getSkeletonRatio(I)F", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Float invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Float invoke(int i) {
                    float fLIZ;
                    PageStyleConfig pageStyleConfig = ((C2FeedComponent) this.receiver).f;
                    if (pageStyleConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                        pageStyleConfig = null;
                    }
                    if (pageStyleConfig.LJI.LIZIZ == LayoutConfig.Alignment.GRID) {
                        C2ViewHelper.LIZ.getClass();
                        fLIZ = C2ViewHelper.LIZ();
                    } else {
                        C1B7U.LIZ.getClass();
                        if (i != 1 && i != 4) {
                            if (i != 5) {
                                fLIZ = 1.3333334f;
                            } else {
                                fLIZ = 1.0f;
                            }
                        } else {
                            fLIZ = 0.75f;
                        }
                    }
                    return Float.valueOf(fLIZ);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2FeedConfig c2FeedConfig2) {
                LifecycleOwner fragment;
                int i;
                int iLIZ;
                C1B94 c1b94;
                boolean z;
                C2FeedConfig withConfig = c2FeedConfig2;
                Intrinsics.checkNotNullParameter(withConfig, "$this$withConfig");
                withConfig.LJIIJJI = true;
                Lazy lazy = DCPadHelper.LIZ;
                C1B8F c1b8f2 = this.this$0.g;
                PageStyleConfig pageStyleConfig3 = null;
                if (c1b8f2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                    c1b8f2 = null;
                }
                int i2 = c1b8f2.LIZIZ.LIZIZ;
                if (DCPadHelper.LIZLLL()) {
                    i2 = 30;
                } else if (((Boolean) DCPadHelper.LIZIZ.getValue()).booleanValue()) {
                    i2 = 18;
                }
                withConfig.LJI = i2;
                PageStyleConfig pageStyleConfig4 = this.this$0.f;
                if (pageStyleConfig4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig4 = null;
                }
                withConfig.setPadding(pageStyleConfig4.LIZ.LIZ);
                PageStyleConfig pageStyleConfig5 = this.this$0.f;
                if (pageStyleConfig5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig5 = null;
                }
                withConfig.setPaddingOnTop(pageStyleConfig5.LIZ.LIZIZ);
                PageStyleConfig pageStyleConfig6 = this.this$0.f;
                if (pageStyleConfig6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig6 = null;
                }
                withConfig.LJJIJIL = pageStyleConfig6.LIZ.LIZJ;
                PageStyleConfig pageStyleConfig7 = this.this$0.f;
                if (pageStyleConfig7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig7 = null;
                }
                int i3 = C1ADY.LIZ[pageStyleConfig7.LIZJ.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            withConfig.LJIIL = false;
                            withConfig.setEnableLoadingView(false);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        withConfig.LJIIL = false;
                        withConfig.setEnableLoadingView(true);
                    }
                } else {
                    withConfig.LJIIL = true;
                    withConfig.setEnableLoadingView(false);
                }
                PageStyleConfig pageStyleConfig8 = this.this$0.f;
                if (pageStyleConfig8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig8 = null;
                }
                withConfig.setEnablePullToRefresh(pageStyleConfig8.LIZLLL);
                withConfig.LJIJI = this.this$0.LJIILIIL().getArguments().LIZIZ.LJIJ;
                withConfig.LJIJJ = this.this$0.LJIILIIL().getArguments().LIZIZ.LJIJI;
                withConfig.setEnableDmtEmptyView(true);
                withConfig.setEnableDmtErrorView(true);
                withConfig.setEnableEmptyView(false);
                withConfig.setEnableErrorView(false);
                withConfig.setEnablePreloadMore(true);
                if (this.this$0.LJJIJ().LJ()) {
                    withConfig.LIZIZ = 52.0f;
                }
                withConfig.LJFF = true;
                withConfig.setEnableErrorView(false);
                withConfig.LJIIJ = false;
                PageStyleConfig pageStyleConfig9 = this.this$0.f;
                if (pageStyleConfig9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                    pageStyleConfig9 = null;
                }
                if (pageStyleConfig9.LJ) {
                    fragment = this.this$0.LJIILIIL();
                } else {
                    fragment = this.this$0.LJIILIIL().getFragment();
                }
                withConfig.LJJJI = fragment;
                withConfig.LJFF = true;
                String value = this.this$0.LJIILIIL().getScene().getValue();
                Intrinsics.checkNotNullParameter(value, "<set-?>");
                withConfig.LJJJ = value;
                if (this.this$0.LJJIIZI().getEnable()) {
                    boolean enable = this.this$0.LJJIIZI().getEnable();
                    int iLIZLLL = this.this$0.LJJIIZI().LIZLLL();
                    int iLJIJI = this.this$0.LJJIIZI().LJIJI();
                    boolean zLJIIZILJ = this.this$0.LJJIIZI().LJIIZILJ();
                    long jLJIIIIZZ = this.this$0.LJJIIZI().LJIIIIZZ();
                    boolean zLJFF = this.this$0.LJJIIZI().LJFF();
                    int iLJIJ = this.this$0.LJJIIZI().LJIJ();
                    boolean zLJIILJJIL = this.this$0.LJJIIZI().LJIILJJIL();
                    C1919400zwF c1919400zwF = new C1919400zwF(this.this$0.LJJIIZI().LJIJJLI(), this.this$0.LJJIIZI().LJIIJ(), this.this$0.LJJIIZI().LIZJ(), this.this$0.LJJIIZI().LJII(), this.this$0.LJJIIZI().LJIJJ());
                    boolean zLJIIIZ = this.this$0.LJJIIZI().LJIIIZ();
                    long jLJIILIIL = this.this$0.LJJIIZI().LJIILIIL();
                    String strLJIIL = this.this$0.LJJIIZI().LJIIL();
                    this.this$0.LJJIIZI().LJIL();
                    withConfig.LJJJLIIL = new C20207613vL(enable, iLIZLLL, iLJIJI, zLJIIZILJ, jLJIIIIZZ, zLJFF, iLJIJ, 0L, zLJIILJJIL, c1919400zwF, zLJIIIZ, jLJIILIIL, new C1918790zvG(strLJIIL, null), this.this$0.LJJIIZI().LJIILL(), this.this$0.LJJIIZI().LIZ(), this.this$0.LJJIIZI().LJIIJJI());
                    C2FeedArguments c2FeedArguments = this.this$0.k;
                    if (c2FeedArguments == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        c2FeedArguments = null;
                    }
                    if (c2FeedArguments.LIZ.LIZIZ.LIZIZ.LIZJ && C2NitaPreloadContextOpt.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    withConfig.LJJLIIIJJI = z;
                }
                withConfig.LJJJLIIL = (C20207613vL) C489701oi.LIZIZ(this.this$0.LJIILIIL().getScene().getValue(), C20207613vL.class, "preload_config", withConfig.LJJJLIIL);
                C2FeedArguments c2FeedArguments2 = this.this$0.k;
                if (c2FeedArguments2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    c2FeedArguments2 = null;
                }
                if (c2FeedArguments2.LIZ.LIZ.LJI.LIZIZ == LayoutConfig.Alignment.GRID) {
                    i = 1;
                } else {
                    i = 0;
                }
                withConfig.setLayoutManagerType(i);
                C2FeedArguments c2FeedArguments3 = this.this$0.k;
                if (c2FeedArguments3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    c2FeedArguments3 = null;
                }
                if (c2FeedArguments3.LIZ.LIZ.LIZIZ) {
                    iLIZ = DCPadHelper.LIZ(this.this$0.LJIILIIL().getContext());
                } else {
                    C2FeedArguments c2FeedArguments4 = this.this$0.k;
                    if (c2FeedArguments4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        c2FeedArguments4 = null;
                    }
                    iLIZ = c2FeedArguments4.LIZ.LIZ.LJI.LIZ;
                }
                withConfig.LJJIJLIJ = iLIZ;
                withConfig.LJJII = -((iLJII + iLJFF) / 2);
                withConfig.LJJLIIIJLJLI = new ALambdaS982S0100000_46(this.this$0, 56);
                withConfig.setDmtRefreshClickListener(new ALambdaS897S0100000_13(this.this$0, 81));
                withConfig.LJIILLIIL = new AnonymousClass3(this.this$0);
                withConfig.LJIJ = true;
                if (((Boolean) C2RecFocusOpt.LIZ.getValue()).booleanValue()) {
                    c1b94 = new C1B94() { // from class: X.1B90
                        @Override // X.C1B94
                        public final C2204291B8u LIZIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards) {
                            Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
                            Intrinsics.checkNotNullParameter(focusParent, "focusParent");
                            Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
                            return null;
                        }

                        @Override // X.C1B94
                        public final C2204291B8u LIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards, CardContextState state) {
                            Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
                            Intrinsics.checkNotNullParameter(focusParent, "focusParent");
                            Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Rect rectLIZ = focusParent.LIZ();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : focusableCards) {
                                Rect rectLIZ2 = ((C2204291B8u) obj).LIZ();
                                int i4 = rectLIZ2.bottom;
                                int i5 = rectLIZ2.top;
                                int i6 = (i4 - i5) / 2;
                                if (i4 - rectLIZ.top > i6 && rectLIZ.bottom - i5 > i6) {
                                    arrayList.add(obj);
                                }
                            }
                            int i7 = (focusParent.LIZ().bottom - focusParent.LIZ().top) / 3;
                            Iterator it = arrayList.iterator();
                            C2204291B8u c2204291B8u = null;
                            int i8 = UserPublishActiveness.INVALID_VALUE;
                            while (it.hasNext()) {
                                C2204291B8u c2204291B8u2 = (C2204291B8u) it.next();
                                Rect rectLIZ3 = c2204291B8u2.LIZ();
                                int i9 = rectLIZ3.top;
                                int iAbs = Math.abs((i9 + ((rectLIZ3.bottom - i9) / 2)) - i7);
                                if (iAbs < i8) {
                                    if (c2204291B8u == null || rectLIZ3.left < c2204291B8u.LIZ().left) {
                                        c2204291B8u = c2204291B8u2;
                                    }
                                    i8 = iAbs;
                                }
                            }
                            return c2204291B8u;
                        }
                    };
                } else {
                    c1b94 = new C1B94() { // from class: X.1B8z
                        public C2204291B8u LIZ;

                        @Override // X.C1B94
                        public final C2204291B8u LIZIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards) {
                            Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
                            Intrinsics.checkNotNullParameter(focusParent, "focusParent");
                            Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
                            return null;
                        }

                        @Override // X.C1B94
                        public final C2204291B8u LIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards, CardContextState state) {
                            C2204291B8u c2204291B8u;
                            OScrollStateHelper.ScrollDirection scrollDirection;
                            C2204291B8u c2204291B8u2;
                            Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
                            Intrinsics.checkNotNullParameter(focusParent, "focusParent");
                            Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Rect rectLIZ = focusParent.LIZ();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : focusableCards) {
                                Rect rectLIZ2 = ((C2204291B8u) obj).LIZ();
                                int i4 = rectLIZ2.bottom;
                                int i5 = rectLIZ2.top;
                                int i6 = (i4 - i5) / 2;
                                if (i4 - rectLIZ.top > i6 && rectLIZ.bottom - i5 > i6) {
                                    arrayList.add(obj);
                                }
                            }
                            OScrollStateHelper.ScrollDirection scrollDirection2 = state.LIZLLL;
                            CardContextState.TriggerReason triggerReason = state.LIZIZ;
                            CardContextState.TriggerReason triggerReason2 = CardContextState.TriggerReason.LIFECYCLE;
                            if (triggerReason == triggerReason2 && scrollDirection2 == OScrollStateHelper.ScrollDirection.NONE && (c2204291B8u2 = this.LIZ) != null && CollectionsKt___CollectionsKt.contains(arrayList, c2204291B8u2)) {
                                c2204291B8u = this.LIZ;
                            } else {
                                OScrollStateHelper.ScrollDirection scrollDirection3 = OScrollStateHelper.ScrollDirection.BOTTOM;
                                c2204291B8u = null;
                                int i7 = UserPublishActiveness.INVALID_VALUE;
                                if (scrollDirection2 == scrollDirection3 || (scrollDirection2 == (scrollDirection = OScrollStateHelper.ScrollDirection.NONE) && state.LIZIZ == triggerReason2)) {
                                    Iterator it = arrayList.iterator();
                                    int i8 = Integer.MIN_VALUE;
                                    while (it.hasNext()) {
                                        C2204291B8u c2204291B8u3 = (C2204291B8u) it.next();
                                        Rect rectLIZ3 = c2204291B8u3.LIZ();
                                        int i9 = rectLIZ3.top;
                                        if (i9 > i8 || (i9 == i8 && rectLIZ3.left < i7)) {
                                            i7 = rectLIZ3.left;
                                            c2204291B8u = c2204291B8u3;
                                            i8 = i9;
                                        }
                                    }
                                } else if (scrollDirection2 == scrollDirection || scrollDirection2 == OScrollStateHelper.ScrollDirection.TOP) {
                                    Iterator it2 = arrayList.iterator();
                                    int i10 = UserPublishActiveness.INVALID_VALUE;
                                    while (it2.hasNext()) {
                                        C2204291B8u c2204291B8u4 = (C2204291B8u) it2.next();
                                        Rect rectLIZ4 = c2204291B8u4.LIZ();
                                        int i11 = rectLIZ4.top;
                                        if (i11 < i7 || (i11 == i7 && rectLIZ4.left < i10)) {
                                            i10 = rectLIZ4.left;
                                            c2204291B8u = c2204291B8u4;
                                            i7 = i11;
                                        }
                                    }
                                }
                            }
                            this.LIZ = c2204291B8u;
                            return c2204291B8u;
                        }
                    };
                }
                withConfig.LJJJJ = c1b94;
                withConfig.LJJJJI = false;
                withConfig.LJJJJIZL = true;
                withConfig.LJJLIIIIJ = true;
                PageStyleConfig pageStyleConfig10 = this.this$0.f;
                if (pageStyleConfig10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
                } else {
                    pageStyleConfig3 = pageStyleConfig10;
                }
                pageStyleConfig3.LJIIIIZZ.invoke(withConfig);
                return Unit.INSTANCE;
            }
        });
        LJIILIIL().M70(new C1B8O(c2Feed3), IDispatcher.EventType.NONE);
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B8U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(c2Feed3, 98));
        SupportOldArcComponent supportOldArcComponent = (SupportOldArcComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(SupportOldArcComponent.class));
        supportOldArcComponent.getClass();
        Intrinsics.checkNotNullParameter(c2Feed3, "c2Feed");
        supportOldArcComponent.d = c2Feed3;
        LJJIJL(c2Feed3);
        this.q = c2Feed3;
        PageStyleConfig pageStyleConfig3 = this.f;
        if (pageStyleConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageStyleConfig");
            pageStyleConfig3 = null;
        }
        Function1<C0ME3, InterfaceC2287851Ea4> function1 = pageStyleConfig3.LJII;
        if (function1 != null && (interfaceC2287851Ea4Invoke = function1.invoke(LJIILIIL())) != null) {
            c2Feed3.LJJII(interfaceC2287851Ea4Invoke);
        }
        c2Feed3.u = false;
        final InterfaceC2205021BBp interfaceC2205021BBp = (InterfaceC2205021BBp) this.d.getValue();
        CardConfig cardConfig = this.h;
        if (cardConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
            cardConfig = null;
        }
        Set<String> set = cardConfig.LIZ;
        CardConfig cardConfig2 = this.h;
        if (cardConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
            cardConfig2 = null;
        }
        boolean z = cardConfig2.LJIILL;
        ArrayList arrayList = new ArrayList();
        if (set.contains("common_lynx")) {
            arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(NitaOptAB.OPEN_ALL)));
        }
        if (set.contains("static_video")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(128)));
            } else {
                arrayList.add(new C1BCC(interfaceC2205021BBp, LJJIJIIJIL()));
            }
        }
        if (set.contains("playable_video")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(129)));
            } else {
                final C2204931BBg c2204931BBgLJJIJIIJIL = LJJIJIIJIL();
                arrayList.add(new C2RecBaseCard(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL) { // from class: X.1BCD
                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W
                    public final String LJIIZILJ() {
                        return "0";
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getMobCardName() {
                        return "C2RecommendPlayableCard";
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final boolean getNeedShowQuestionnaire() {
                        return true;
                    }

                    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        C1BCI c1bciLIZIZ;
                        C1B9D c1b9d;
                        Aweme aweme = null;
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
                            aweme = c1b9d.b;
                        }
                        if (!C21629519e6.LJJLIIJ(aweme) || (c1bciLIZIZ = ((C1BCH) this.h.getPageConfig().LIZIZ(this.h)).LIZIZ()) == null || !c1bciLIZIZ.LIZLLL || aweme == null || !C1BCM.LJI(aweme)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onCreateCard(View itemView) throws Throwable {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        super.onCreateCard(itemView);
                        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw__res_0x7f0a1739);
                        if (viewGroup3 != null) {
                            Context context2 = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            RadiusLayout radiusLayout = new RadiusLayout(context2, null, 6, 0);
                            radiusLayout.setId(R.id.cz6);
                            SceneContextHookUtil.setViewInvokePoint(radiusLayout, "com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendPlayableCard.onCreateCard()");
                            float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            radiusLayout.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
                            viewGroup3.addView(radiusLayout, 0, new FrameLayout.LayoutParams(-1, -1));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL);
                        Intrinsics.checkNotNullParameter(interfaceC2205021BBp, "c2Context");
                        Intrinsics.checkNotNullParameter(c2204931BBgLJJIJIIJIL, "c2CardConfiguration");
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
                    public final C2RecommendHolder LJIL(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new C2RecommendPlayableHolder(itemView, card, this.i, this.h);
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                        C1B9D c1b9d;
                        Aweme aweme;
                        View view2;
                        super.onBindData(c2Model, c2ItemViewHolder);
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && c2ItemViewHolder != null && (view2 = c2ItemViewHolder.getView(R.id.cw__res_0x7f0a1739)) != null) {
                            C552300Leb.LIZLLL(view2, (int) (LJ(aweme) * this.j));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
                    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
                        C2RecommendPlayableHolder c2RecommendPlayableHolder;
                        FragmentActivity fragmentActivity;
                        long currentPosition;
                        C1689490txQ playInfo;
                        C1689490txQ playInfo2;
                        Aweme aweme;
                        C1B9D c1b9d;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        super.onClick(c2Model, holder);
                        Aweme aweme2 = null;
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
                            aweme2 = c1b9d.b;
                        }
                        if (this.i.LJIIJ != null) {
                            if (aweme2 != null) {
                                C2Scene scene2 = this.h.getScene();
                                Integer num = holder.c;
                                if (num != null) {
                                    num.intValue();
                                }
                                C2204431B9i c2204431B9i = new C2204431B9i(scene2, aweme2, holder.itemView);
                                Function1<C2204431B9i, Unit> function12 = this.i.LJIIJ;
                                if (function12 != null) {
                                    function12.invoke(c2204431B9i);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if ((holder instanceof C2RecommendPlayableHolder) && (c2RecommendPlayableHolder = (C2RecommendPlayableHolder) holder) != null) {
                            Context context2 = c2RecommendPlayableHolder.itemView.getContext();
                            if (!com.ss.android.common.util.NetworkUtils.isNetworkAvailable(context2)) {
                                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
                                return;
                            }
                            if (c2RecommendPlayableHolder.getAweme() == null || !(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null) {
                                return;
                            }
                            View view2 = c2RecommendPlayableHolder.getView(R.id.cw__res_0x7f0a1738);
                            if (C1231890i3M.LIZ(c2RecommendPlayableHolder.getAweme()) != null && (aweme = c2RecommendPlayableHolder.getAweme()) != null) {
                                aweme.appendMobParam("current_position", String.valueOf(c2RecommendPlayableHolder.LLZLLIL() + 1));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onClick cardPlayable: ");
                            sb.append(c2RecommendPlayableHolder.D);
                            sb.append("， currentPosition : ");
                            C09DR c09drW2 = c2RecommendPlayableHolder.w2();
                            long currentPosition2 = 0;
                            if (c09drW2 != null && (playInfo2 = c09drW2.getPlayInfo()) != null) {
                                currentPosition = playInfo2.getCurrentPosition();
                            } else {
                                currentPosition = 0;
                            }
                            sb.append(currentPosition / 1000);
                            StringBuilderCache.release(sb);
                            Aweme aweme3 = c2RecommendPlayableHolder.getAweme();
                            if (c2RecommendPlayableHolder.D) {
                                C09DR c09drW22 = c2RecommendPlayableHolder.w2();
                                if (c09drW22 != null && (playInfo = c09drW22.getPlayInfo()) != null) {
                                    currentPosition2 = playInfo.getCurrentPosition();
                                }
                            } else {
                                currentPosition2 = 1;
                            }
                            RouterUtils.LIZLLL(fragmentActivity, aweme3, view2, Long.valueOf(currentPosition2));
                        }
                    }
                });
            }
        }
        if (set.contains("static_photo")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(130)));
            } else {
                arrayList.add(new C1BCB(interfaceC2205021BBp, LJJIJIIJIL()));
            }
        }
        if (set.contains("playable_photos")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(131)));
            } else {
                final C2204931BBg c2204931BBgLJJIJIIJIL2 = LJJIJIIJIL();
                arrayList.add(new C1BCB(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL2) { // from class: X.1BCF
                    @Override // X.C1BCB
                    public final int LJJII(C2ItemViewHolder holder) {
                        C2RecPlayablePhotosHolder c2RecPlayablePhotosHolder;
                        CommonHorizonView commonHorizonView;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if ((holder instanceof C2RecPlayablePhotosHolder) && (c2RecPlayablePhotosHolder = (C2RecPlayablePhotosHolder) holder) != null && (commonHorizonView = c2RecPlayablePhotosHolder.x) != null) {
                            return commonHorizonView.getCurrentPosition();
                        }
                        return 0;
                    }

                    @Override // X.C1BCB, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        C1B9D c1b9d;
                        Aweme aweme;
                        C1BCI c1bciLIZIZ;
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && aweme.getAwemeType() == 68) {
                            if ((!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) && (c1bciLIZIZ = ((C1BCH) this.h.getPageConfig().LIZIZ(this.h)).LIZIZ()) != null && c1bciLIZIZ.LJI && aweme != null && C1BCM.LJI(aweme)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL2);
                        Intrinsics.checkNotNullParameter(interfaceC2205021BBp, "c2Context");
                        Intrinsics.checkNotNullParameter(c2204931BBgLJJIJIIJIL2, "c2CardConfiguration");
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
                    public final C2RecommendHolder LJIL(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new C2RecPlayablePhotosHolder(itemView, card, this.i, this.h);
                    }

                    @Override // X.C1BCB, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) throws Throwable {
                        C1B9D c1b9d;
                        Aweme aweme;
                        View view2 = null;
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
                            if (c2ItemViewHolder != null) {
                                view2 = c2ItemViewHolder.getView(R.id.cw__res_0x7f0a1739);
                            }
                            LJJIFFI();
                            if (view2 != null) {
                                C552300Leb.LIZLLL(view2, (int) (LJ(aweme) * this.j));
                            }
                            super.onBindData(c2Model, c2ItemViewHolder);
                        }
                    }
                });
            }
        }
        if (set.contains("playable_live")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(132)));
            } else {
                final C2204931BBg c2204931BBgLJJIJIIJIL3 = LJJIJIIJIL();
                arrayList.add(new C2204421B9h(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL3) { // from class: X.1B9g
                    @Override // X.C2204421B9h, X.C1B9W
                    public final C2226908hE LJIIIZ(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        return null;
                    }

                    @Override // X.C2204421B9h
                    public final int LJJII() {
                        return R.layout.__res_0x7f0d111c;
                    }

                    @Override // X.C2204421B9h, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getMobCardName() {
                        return "C2RecLiveDynamicCard";
                    }

                    @Override // X.C2204421B9h, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onCreateCard(View itemView) throws Throwable {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        super.onCreateCard(itemView);
                        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw__res_0x7f0a1739);
                        if (viewGroup3 != null) {
                            Context context2 = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            RecommendC2LiveContainer recommendC2LiveContainer = new RecommendC2LiveContainer(context2);
                            recommendC2LiveContainer.setId(R.id.cxl);
                            SceneContextHookUtil.setViewInvokePoint(recommendC2LiveContainer, "com.ss.android.ugc.aweme.c2page.impl.ui.C2RecLiveDynamicCard.onCreateCard()");
                            float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            recommendC2LiveContainer.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
                            viewGroup3.addView(recommendC2LiveContainer, 0, new FrameLayout.LayoutParams(-1, -1));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC2205021BBp, c2204931BBgLJJIJIIJIL3);
                        Intrinsics.checkNotNullParameter(interfaceC2205021BBp, "c2Context");
                        Intrinsics.checkNotNullParameter(c2204931BBgLJJIJIIJIL3, "c2CardConfiguration");
                    }

                    @Override // X.C2204421B9h, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard
                    public final C2RecommendHolder LJIL(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new C2RecommendDynamicHolder(itemView, card, this.i, this.h);
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                        C1B9D c1b9d;
                        Aweme aweme;
                        View view2;
                        super.onBindData(c2Model, c2ItemViewHolder);
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && c2ItemViewHolder != null && (view2 = c2ItemViewHolder.getView(R.id.cw__res_0x7f0a1739)) != null) {
                            C552300Leb.LIZLLL(view2, (int) (LJ(aweme) * this.j));
                        }
                    }
                });
            }
        } else if (set.contains("static_live")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(133)));
            } else {
                arrayList.add(new C2204421B9h(interfaceC2205021BBp, LJJIJIIJIL()));
            }
        }
        if (set.contains("ad")) {
            if (z) {
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(134)));
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(135)));
                arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(125)));
            } else {
                arrayList.add(new C2RecVideoAdCard(interfaceC2205021BBp, LJJIJIIJIL()));
                arrayList.add(new C2RecPhotosAdCard(interfaceC2205021BBp, LJJIJIIJIL()));
                arrayList.add(new C2RecLiveAdCard(interfaceC2205021BBp, LJJIJIIJIL()));
            }
        }
        if (set.contains("long_article")) {
            arrayList.add(new C2FeedBaseCard(LJIILIIL(), AFLambdaS344S0000000_46.get$arr$(126)));
        }
        CardConfig cardConfig3 = this.h;
        if (cardConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
            cardConfig3 = null;
        }
        if ((!cardConfig3.LJIIIIZZ.isEmpty()) && (c2Feed2 = this.q) != null) {
            CardConfig cardConfig4 = this.h;
            if (cardConfig4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
                cardConfig4 = null;
            }
            List<AbsCard> cards = cardConfig4.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(cards, "cards");
            Iterator<T> it = cards.iterator();
            while (it.hasNext()) {
                c2Feed2.addCard((AbsCard) it.next());
            }
        }
        CardConfig cardConfig5 = this.h;
        if (cardConfig5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
            cardConfig5 = null;
        }
        if (!cardConfig5.LJIIIZ.isEmpty()) {
            CardConfig cardConfig6 = this.h;
            if (cardConfig6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardConfig");
                cardConfig6 = null;
            }
            Iterator<T> it2 = cardConfig6.LJIIIZ.iterator();
            while (it2.hasNext()) {
                Function0 function0 = (Function0) it2.next();
                if (function0.invoke() instanceof C0MES) {
                    C2Feed c2Feed4 = this.q;
                    if (c2Feed4 != null) {
                        c2Feed4.addCard(new C1B8K(LJIILIIL(), function0, this.s));
                    }
                } else {
                    C2Feed c2Feed5 = this.q;
                    if (c2Feed5 != null) {
                        c2Feed5.addCard(new C2FeedBaseCard(LJIILIIL(), function0, this.s));
                    }
                }
            }
        }
        C2Feed c2Feed6 = this.q;
        if (c2Feed6 != null) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                c2Feed6.addCard((AbsCard) it3.next());
            }
        }
        if (LJJIJ().getEnable() && (context = LJIILIIL().getContext()) != null) {
            C2Feed c2Feed7 = this.q;
            if (c2Feed7 != null && (c2FeedConfig = c2Feed7.b) != null) {
                C618660O8f c618660O8f = new C618660O8f(context, c2FeedConfig);
                c618660O8f.setCanVibrator(LJJIJ().LJIILLIIL());
                SmartRefreshLayout smartRefreshLayout4 = c2Feed7.f;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.LIZ(c618660O8f);
                }
            }
            if (LJJIJ().LJI()) {
                C2Feed c2Feed8 = this.q;
                if (c2Feed8 != null && (smartRefreshLayout3 = c2Feed8.f) != null) {
                    smartRefreshLayout3.V1 = 0.8f;
                }
            } else if (LJJIJ().LIZIZ() && (c2Feed = this.q) != null && (smartRefreshLayout = c2Feed.f) != null) {
                smartRefreshLayout.V1 = 0.66f;
            }
            C2Feed c2Feed9 = this.q;
            if (c2Feed9 != null && (smartRefreshLayout2 = c2Feed9.f) != null) {
                smartRefreshLayout2.f = 0;
            }
        }
        C2Feed c2Feed10 = this.q;
        if (c2Feed10 != null) {
            c2Feed10.LJJI(new ILoadListener() { // from class: X.1B8H
                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onLoadMoreFooterShow() {
                    this.LIZ.LJIILIIL().M70(new C1230310i0o(0), IDispatcher.EventType.NONE);
                    this.LIZ.LJJIJIIJI().h.LIZLLL = System.currentTimeMillis();
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onRefresh() {
                    C1B4T c1b4tVl0 = this.LIZ.LJIILIIL().vl0();
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("use_fast_refresh", Boolean.valueOf(this.LIZ.u));
                    C2FeedComponent c2FeedComponent = this.LIZ;
                    String str = c2FeedComponent.w;
                    if (str == null) {
                        C1B8F c1b8f2 = c2FeedComponent.g;
                        if (c1b8f2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                            c1b8f2 = null;
                        }
                        if (c1b8f2.LIZ.LIZ == FirstFetchMode.ON_VIEW_CREATED && this.LIZ.LJIILIIL().vl0().mV() == 0) {
                            str = "enter_auto";
                        } else {
                            str = "feed_refresh";
                        }
                    }
                    pairArr[1] = TuplesKt.to("req_from", str);
                    c1b4tVl0.qU(MapsKt__MapsKt.hashMapOf(pairArr));
                    this.LIZ.LJJIJIIJI().h.LIZJ = System.currentTimeMillis();
                    C2FeedComponent c2FeedComponent2 = this.LIZ;
                    c2FeedComponent2.u = true;
                    c2FeedComponent2.w = null;
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onLoadMore() {
                    C2FeedConfig c2FeedConfig2;
                    SmartRefreshLayout smartRefreshLayout5;
                    C2FeedComponent c2FeedComponent = this.LIZ;
                    if (c2FeedComponent.v) {
                        Lazy lazy = C2InterceptLoadingFixSettings.LIZ;
                        if (((Boolean) C2InterceptLoadingFixSettings.LIZ.getValue()).booleanValue()) {
                            C2Feed c2Feed11 = this.LIZ.q;
                            if (c2Feed11 != null) {
                                c2Feed11.LJIIIZ();
                            }
                        } else {
                            C2Feed c2Feed12 = this.LIZ.q;
                            if (c2Feed12 != null && (smartRefreshLayout5 = c2Feed12.f) != null) {
                                smartRefreshLayout5.finishLoadMore();
                            }
                        }
                        this.LIZ.v = false;
                        return;
                    }
                    C1B8F c1b8f2 = c2FeedComponent.g;
                    C1B8F c1b8f3 = null;
                    if (c1b8f2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                        c1b8f2 = null;
                    }
                    if (c1b8f2.LJIIIIZZ) {
                        C2FeedComponent c2FeedComponent2 = this.LIZ;
                        if (c2FeedComponent2.x) {
                            C1B8F c1b8f4 = c2FeedComponent2.g;
                            if (c1b8f4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                                c1b8f4 = null;
                            }
                            c2FeedComponent2.y = c1b8f4.LIZIZ.LIZIZ;
                            C2Feed c2Feed13 = this.LIZ.q;
                            if (c2Feed13 != null) {
                                c2Feed13.LJIIIZ();
                            }
                            C1B8F c1b8f5 = this.LIZ.g;
                            if (c1b8f5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pageAbilityConfig");
                            } else {
                                c1b8f3 = c1b8f5;
                            }
                            c1b8f3.LIZIZ.LIZIZ = 0;
                            C2FeedComponent c2FeedComponent3 = this.LIZ;
                            C2Feed c2Feed14 = c2FeedComponent3.q;
                            if (c2Feed14 != null && (c2FeedConfig2 = c2Feed14.b) != null) {
                                c2FeedConfig2.LJI = 0;
                            }
                            c2FeedComponent3.x = false;
                            return;
                        }
                    }
                    this.LIZ.LJIILIIL().vl0().Hm0(MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", "feed_loadmore")));
                }
            }, C2Feed.LoadMoreOrRefresh.Refresh, false, false);
        }
        Object value = this.d.getValue();
        if (value != null && C1B8W.LIZ == null) {
            C1B8W.LIZ = new WeakReference<>(value);
        }
        C2Feed c2Feed11 = this.q;
        if (c2Feed11 != null) {
            recyclerView = c2Feed11.getRecyclerView();
        } else {
            recyclerView = null;
        }
        if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
            fpsRecyclerView.LJJ(new InterfaceC986380bfN() { // from class: X.1B8V
                @Override // X.InterfaceC986380bfN
                public final void onTouch(MotionEvent motionEvent) {
                    int scaledTouchSlop;
                    List<String> list;
                    String str;
                    RecyclerView recyclerView4;
                    Context context2;
                    int action = motionEvent.getAction();
                    boolean z2 = false;
                    if (action != 1) {
                        if (action == 2) {
                            C2FeedComponent c2FeedComponent = this.LIZ;
                            if (c2FeedComponent.r == -1.0f) {
                                c2FeedComponent.r = motionEvent.getRawY();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (this.LIZ.r == -1.0f) {
                        return;
                    }
                    float rawY = motionEvent.getRawY();
                    C2FeedComponent c2FeedComponent2 = this.LIZ;
                    float f = rawY - c2FeedComponent2.r;
                    C2Feed c2Feed12 = c2FeedComponent2.q;
                    if (c2Feed12 != null && (recyclerView4 = c2Feed12.getRecyclerView()) != null && (context2 = recyclerView4.getContext()) != null) {
                        scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
                    } else {
                        scaledTouchSlop = 8;
                    }
                    if (Math.abs(f) > scaledTouchSlop) {
                        C1BBY ctx = C1BBR.LJII(this.LIZ);
                        C1B63 c1b63 = this.LIZ.LJIILIIL().getViewContext().LIZ;
                        if (c1b63 == null || (list = c1b63.LJIIIZ()) == null) {
                            list = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (f < 0.0f) {
                            z2 = true;
                        }
                        Intrinsics.checkNotNullParameter(ctx, "ctx");
                        Intrinsics.checkNotNullParameter(list, "list");
                        if (Intrinsics.areEqual(ctx.getEventType(), C2Scene.HOMEPAGE_SQUARE.getValue())) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                            C1BBR.LIZIZ(eventMapBuilderNewBuilder, ctx);
                            eventMapBuilderNewBuilder.appendParam("gid_list", list);
                            C1BBR.LIZLLL(eventMapBuilderNewBuilder, ctx);
                            if (z2) {
                                str = "up";
                            } else {
                                str = "down";
                            }
                            eventMapBuilderNewBuilder.appendParam("slide_direction", str);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_slide_direction", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2RecommendMobSlideDirection", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;Ljava/util/List;Z)V", ProfileManager.VERSION);
                        }
                    }
                    this.LIZ.r = -1.0f;
                }
            });
        }
        C2Feed c2Feed12 = this.q;
        if (c2Feed12 != null && (recyclerView3 = c2Feed12.getRecyclerView()) != null) {
            recyclerView3.addOnScrollListener(new ASListenerS32S0100000_46(this, 2));
        }
        C2Feed c2Feed13 = this.q;
        if (c2Feed13 != null && (recyclerView2 = c2Feed13.getRecyclerView()) != null) {
            recyclerView2.setItemAnimator(null);
        }
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        if ((c0me3LJIILIIL2 instanceof C2ComposerImpl) && (c2ComposerImpl = (C2ComposerImpl) c0me3LJIILIIL2) != null && (c2FeedAbsFlowLJI = c2ComposerImpl.LJI()) != null && (mutableLiveDataOl1 = c2FeedAbsFlowLJI.ol1()) != null) {
            mutableLiveDataOl1.observe(LJIILIIL().getFragment(), new C507820Jp3(new ALambdaS518S0200000_46((C2FeedAbsFlow) c2FeedAbsFlowLJI, (C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet>) this, (C2FeedComponent) 21)));
        }
        LJIILIIL().y31().LJII(new ALambdaS897S0100000_13(this, 79));
        LJIILIIL().y31().LJIIIZ(new ALambdaS236S0300000_13(this, (C2FeedComponent) c2FeedAbsFlowLJI, (C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet>) view, (View) 7));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C0ME9.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 80));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C1B8T.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 99));
        C0ME3 c0me3LJIILIIL5 = LJIILIIL();
        c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C1B8S.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 100));
        C0ME3 c0me3LJIILIIL6 = LJIILIIL();
        c0me3LJIILIIL6.WE0(Reflection.getOrCreateKotlinClass(C2203011B3w.class), c0me3LJIILIIL6.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 101));
        C0ME3 c0me3LJIILIIL7 = LJIILIIL();
        c0me3LJIILIIL7.WE0(Reflection.getOrCreateKotlinClass(C1B8M.class), c0me3LJIILIIL7.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 102));
        C0ME3 c0me3LJIILIIL8 = LJIILIIL();
        c0me3LJIILIIL8.WE0(Reflection.getOrCreateKotlinClass(PreloadAction.class), c0me3LJIILIIL8.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 103));
        LJIILIIL().M70(new C1230320i0p(System.currentTimeMillis() - jCurrentTimeMillis, arrayList), IDispatcher.EventType.STICKY_CONSUMED_ONCE);
    }

    public final void LJJIJIL(String str, boolean z, boolean z2) {
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2;
        C2Feed c2Feed;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView2;
        this.w = str;
        C2Feed c2Feed2 = this.q;
        if (c2Feed2 != null && (smartRefreshLayout2 = c2Feed2.f) != null && smartRefreshLayout2.LJIIJJI(0.0f, 0, 300, false)) {
            if (!z) {
                C2208721BPv.LJII(null, "pull_down", LJIILIIL().getScene().getValue(), "slide");
            }
            C2Feed c2Feed3 = this.q;
            if (c2Feed3 != null && (recyclerView2 = c2Feed3.getRecyclerView()) != null) {
                recyclerView2.stopScroll();
            }
            if (z2 && (c2Feed = this.q) != null && (recyclerView = c2Feed.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                layoutManager.scrollToPosition(0);
                return;
            }
            return;
        }
        C2Feed c2Feed4 = this.q;
        if (c2Feed4 != null && (smartRefreshLayout = c2Feed4.f) != null) {
            smartRefreshLayout.finishLoadMore();
        }
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String value = LJIILIIL().getScene().getValue();
        c2VariableStore.getClass();
        C2VariableStore.LJIJI(value, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJLIJ(boolean r6, boolean r7, java.util.HashMap r8, java.lang.String r9) {
        /*
            r5 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r5.q
            r4 = 0
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r1 = r0.p
        Lc:
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r0 = com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState.INITIAL
            r3 = 0
            java.lang.String r2 = "HOME"
            if (r1 != r0) goto L26
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r0 = r5.c
            if (r0 == 0) goto L1a
            r0.setRefreshing(r3)
        L1a:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L23
            r0.p40(r2, r3)
        L23:
            return r3
        L24:
            r1 = r4
            goto Lc
        L26:
            X.0ME3 r0 = r5.LJIILIIL()
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto L56
            X.0ME3 r0 = r5.LJIILIIL()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "网络错误"
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r0 = r5.c
            if (r0 == 0) goto L4c
            r0.setRefreshing(r3)
        L4c:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L55
            r0.p40(r2, r3)
        L55:
            return r3
        L56:
            r3 = 1
            if (r6 == 0) goto L5b
            r5.f8809t = r3
        L5b:
            X.1B83 r0 = r5.LJJIJ()
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r5.q
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r0.b
            if (r0 == 0) goto L73
            boolean r0 = r0.LIZ
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L73:
            boolean r0 = X.C098S.LIZIZ(r4)
            if (r0 == 0) goto L90
            r5.LJJIJIL(r9, r6, r7)
        L7c:
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent r0 = r5.LJJIJIIJI()
            X.1BCR r2 = r0.h
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZJ = r0
            com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout r0 = r5.c
            if (r0 == 0) goto L8f
            r0.setRefreshing(r3)
        L8f:
            return r3
        L90:
            X.0ME3 r0 = r5.LJIILIIL()
            X.1B4T r2 = r0.vl0()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r0 = "req_from"
            r1.put(r0, r9)
            if (r8 != 0) goto La8
            java.util.Map r8 = kotlin.collections.MapsKt.emptyMap()
        La8:
            r1.putAll(r8)
            r2.qU(r1)
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent.LJJIJLIJ(boolean, boolean, java.util.HashMap, java.lang.String):boolean");
    }
}
