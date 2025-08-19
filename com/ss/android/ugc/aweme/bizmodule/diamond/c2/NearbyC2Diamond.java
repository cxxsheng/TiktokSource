package com.ss.android.ugc.aweme.bizmodule.diamond.c2;

import O.O;
import X.AbstractC992620bpR;
import X.C0GAP;
import X.C0WTV;
import X.C1002310c54;
import X.C1002490c5M;
import X.C1002590c5W;
import X.C1002760c5n;
import X.C1007020cCf;
import X.C1009660cGv;
import X.C1010240cHr;
import X.C1B2O;
import X.C20744015zf;
import X.C353301Iq;
import X.C547560LSt;
import X.C635702Tg;
import X.C776390UQw;
import X.C788130Up6;
import X.C895400Yxj;
import X.C959690ayK;
import X.C962600b31;
import X.C965410b7Y;
import X.C972350bIk;
import X.C972400bIp;
import X.C972830bJW;
import X.C973550bKg;
import X.C973600bKl;
import X.C974770bMe;
import X.C974970bMy;
import X.C975750bOE;
import X.C975900bOT;
import X.C976360bPD;
import X.C976530bPU;
import X.C979050bTY;
import X.C979250bTs;
import X.C979280bTv;
import X.C979530bUK;
import X.C979750bUg;
import X.C979930bUy;
import X.C979940bUz;
import X.C979950bV0;
import X.C980410bVk;
import X.C980750bWI;
import X.C980850bWS;
import X.C981140bWv;
import X.C982030bYM;
import X.C982150bYY;
import X.C983380baX;
import X.C987770bhc;
import X.C987780bhd;
import X.C987790bhe;
import X.C988060bi5;
import X.C988560bit;
import X.C988570biu;
import X.C988600bix;
import X.C988770bjE;
import X.C988940bjV;
import X.C988960bjX;
import X.C988990bja;
import X.C989080bjj;
import X.C989110bjm;
import X.C989120bjn;
import X.C989140bjp;
import X.C989170bjs;
import X.C989340bk9;
import X.C989600bkZ;
import X.C989620bkb;
import X.C989680bkh;
import X.C989860bkz;
import X.C989900bl3;
import X.C989910bl4;
import X.C990320blj;
import X.C990460blx;
import X.C992010boS;
import X.C992270bos;
import X.C993090bqC;
import X.C993440bql;
import X.C993750brG;
import X.C993790brK;
import X.C993850brQ;
import X.C994360bsF;
import X.C998670bzC;
import X.C998700bzF;
import X.C998760bzL;
import X.C999050bzo;
import X.C999330c0G;
import X.InterfaceC973680bKt;
import X.InterfaceC978770bT6;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC982160bYZ;
import X.InterfaceC987320bgt;
import X.InterfaceC988390bic;
import X.InterfaceC988490bim;
import X.InterfaceC989220bjx;
import X.InterfaceC990440blv;
import X.RunnableC988530biq;
import X.ViewTreeObserverOnGlobalLayoutListenerC987760bhb;
import Y.AObjectS161S0100000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.NearbyC2DiamondContainerLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2Const$NearbyC2FragmentEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.AnchorViewProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DialogProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.DelayRenderModule;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV2;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.AsyncExposeCardConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.manager.NearbyOrderManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.BaseGlobalConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.refresh.experiment.NearbyByteSyncRetrySettings;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.vivo.push.BuildConfig;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2Diamond implements InterfaceC988390bic<C988960bjX, C979940bUz> {
    public static final /* synthetic */ int x1 = 0;
    public boolean A;
    public boolean B;
    public RunnableC988530biq C;
    public final List<Runnable> D;
    public final NearbyC2DiamondContainerLayout E;
    public final Lazy F;
    public final HashSet<Integer> G;
    public final Map<Integer, Integer> H;
    public final AObjectS161S0100000_23 H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f8733J;
    public C988960bjX K;
    public final SparseIntArray L;
    public final AObjectS161S0100000_23 L0;
    public int M;
    public NearbyDiamondVM N;

    /* renamed from: O, reason: collision with root package name */
    public DiamondRefreshType f8734O;
    public DiamondEnterMethod P;
    public final AObjectS161S0100000_23 P0;
    public long Q;
    public final BaseGlobalConfig R;
    public final C988990bja S;
    public SharkContainerView T;
    public final NFNearbyDiamondPoiStatusHelper U;
    public final C1002760c5n V;
    public final AObjectS161S0100000_23 V0;
    public ViewTreeObserverOnGlobalLayoutListenerC987760bhb W;

    /* renamed from: X, reason: collision with root package name */
    public final DiamondPositionComponent f8735X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS161S0100000_23 f8736Y;
    public final AObjectS161S0100000_23 Z;
    public final InterfaceC973680bKt a;
    public final InterfaceC980940bWb b;
    public final AObjectS161S0100000_23 b1;
    public final Context c;
    public final NearbyC2DialogHelper d;
    public final NearbyHalfDialogManager e;
    public final C990460blx f;
    public final C989600bkZ g;
    public final AObjectS161S0100000_23 g1;
    public final C1007020cCf h;
    public final C1B2O i;
    public final Lazy j;
    public final float k;
    public final NearbyC2FmpManager l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8737m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final AObjectS161S0100000_23 p1;
    public final NearbyC2FeedPreloadManager q;
    public final NearbyC2FeedCacheManager r;
    public final C988560bit s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8738t;
    public boolean u;
    public final C989170bjs u1;
    public boolean v;
    public final C989340bk9 v1;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC988390bic
    public final C989170bjs Ja1() {
        return this.u1;
    }

    @Override // X.InterfaceC988390bic
    public final C989340bk9 Yl0() {
        return this.v1;
    }

    @Override // X.InterfaceC988390bic
    public final ViewGroup getRootView() {
        return this.E;
    }

    @Override // X.InterfaceC988490bim
    public final DiamondPositionComponent lj0() {
        return this.f8735X;
    }

    @Override // X.InterfaceC988390bic
    public final void refreshView() {
        C988960bjX c988960bjX = this.K;
        if (c988960bjX != null) {
            LJLJL(c988960bjX);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DiamondEnterMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DiamondEnterMethod[] $VALUES;
        public static final DiamondEnterMethod REFRESH;
        public static final DiamondEnterMethod TAB_SWITCH;
        public static final DiamondEnterMethod UNKNOWN;

        public static EnumEntries<DiamondEnterMethod> getEntries() {
            return $ENTRIES;
        }

        public static DiamondEnterMethod[] values() {
            return (DiamondEnterMethod[]) $VALUES.clone();
        }

        static {
            DiamondEnterMethod diamondEnterMethod = new DiamondEnterMethod("UNKNOWN", 0);
            UNKNOWN = diamondEnterMethod;
            DiamondEnterMethod diamondEnterMethod2 = new DiamondEnterMethod("REFRESH", 1);
            REFRESH = diamondEnterMethod2;
            DiamondEnterMethod diamondEnterMethod3 = new DiamondEnterMethod("TAB_SWITCH", 2);
            TAB_SWITCH = diamondEnterMethod3;
            DiamondEnterMethod[] diamondEnterMethodArr = {diamondEnterMethod, diamondEnterMethod2, diamondEnterMethod3};
            $VALUES = diamondEnterMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(diamondEnterMethodArr);
        }

        public static DiamondEnterMethod valueOf(String str) {
            return (DiamondEnterMethod) Enum.valueOf(DiamondEnterMethod.class, str);
        }

        public DiamondEnterMethod(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DiamondRefreshType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DiamondRefreshType[] $VALUES;
        public static final DiamondRefreshType AUTO;
        public static final DiamondRefreshType MANUALLY;
        public static final DiamondRefreshType UNKNOWN;

        public static EnumEntries<DiamondRefreshType> getEntries() {
            return $ENTRIES;
        }

        public static DiamondRefreshType[] values() {
            return (DiamondRefreshType[]) $VALUES.clone();
        }

        static {
            DiamondRefreshType diamondRefreshType = new DiamondRefreshType("UNKNOWN", 0);
            UNKNOWN = diamondRefreshType;
            DiamondRefreshType diamondRefreshType2 = new DiamondRefreshType("AUTO", 1);
            AUTO = diamondRefreshType2;
            DiamondRefreshType diamondRefreshType3 = new DiamondRefreshType("MANUALLY", 2);
            MANUALLY = diamondRefreshType3;
            DiamondRefreshType[] diamondRefreshTypeArr = {diamondRefreshType, diamondRefreshType2, diamondRefreshType3};
            $VALUES = diamondRefreshTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(diamondRefreshTypeArr);
        }

        public static DiamondRefreshType valueOf(String str) {
            return (DiamondRefreshType) Enum.valueOf(DiamondRefreshType.class, str);
        }

        public DiamondRefreshType(String str, int i) {
        }
    }

    public final boolean LJ() {
        NearbyDiamondVM nearbyDiamondVM = this.N;
        if (nearbyDiamondVM != null) {
            return nearbyDiamondVM.Y7();
        }
        return false;
    }

    @Override // X.InterfaceC988390bic
    public final void he() {
        AbstractC992620bpR globalConfig;
        int i = ApplicationHolder.getResources().getDisplayMetrics().widthPixels;
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null && (globalConfig = sharkContainerView.getGlobalConfig()) != null) {
            globalConfig.LJ = i;
        }
    }

    public final boolean LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.Q;
        C989140bjp.LIZ.getClass();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C959690ayK c959690ayK = C989140bjp.LIZIZ;
        C959690ayK c959690ayK2 = (C959690ayK) settingsManager.getValueSafely("nearby_order_service_config", C959690ayK.class, c959690ayK);
        if (c959690ayK2 != null) {
            c959690ayK = c959690ayK2;
        }
        if (jCurrentTimeMillis < c959690ayK.LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        C999050bzo c999050bzo;
        Boolean boolValueOf;
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.a.getPageType());
        if ((c993790brKLJIIL == null || (c999050bzo = c993790brKLJIIL.LJIJJ) == null) && (c999050bzo = ((C980750bWI) ViewModelProviders.of(this.a.getFragment()).get(C980750bWI.class)).c) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(c999050bzo.LIZIZ());
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    @Override // X.InterfaceC988490bim
    public final String h00() {
        List<AbsElement<?>> cardElement;
        Object next;
        C993090bqC c993090bqC;
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView == null || (cardElement = sharkContainerView.getCardElement()) == null) {
            return null;
        }
        Iterator<T> it = cardElement.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AbsElement) next).LJI() == 6) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbsElement absElement = (AbsElement) next;
        if (absElement == null || !(absElement instanceof C993090bqC) || (c993090bqC = (C993090bqC) absElement) == null) {
            return null;
        }
        return c993090bqC.LJJIJ();
    }

    public final void LJIIZILJ() {
        NearbyDiamondVM nearbyDiamondVM;
        Integer value;
        if (!LIZJ() && LJ() && (nearbyDiamondVM = this.N) != null && (value = nearbyDiamondVM.l.getValue()) != null && value.intValue() == 1 && this.v && !this.y) {
            this.y = true;
            this.a.LIZLLL(new C973600bKl(RefreshScene.DIAMOND_VISIBLE, RefreshType.COLLECT, new C776390UQw(1), null, null, null, false, null, 0, BuildConfig.VERSION_CODE));
        }
    }

    public final void LJIJ() {
        float fFloatValue;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        if (!LIZJ() && LJ() && this.w && !this.z) {
            NearbyDiamondVM nearbyDiamondVM = this.N;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.p) != null && (value = mutableLiveData.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue >= this.k && !C989900bl3.LJIILJJIL(this.a.getPageType())) {
                this.z = true;
                this.a.LIZLLL(new C973600bKl(RefreshScene.DIAMOND_VISIBLE, RefreshType.COUPON_GET_SUCCESS, new C776390UQw(5), null, null, null, false, null, 0, BuildConfig.VERSION_CODE));
            }
        }
    }

    public final void LJIJJLI() {
        float fFloatValue;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        if (!LIZJ() && LJ() && this.u && !this.x) {
            NearbyDiamondVM nearbyDiamondVM = this.N;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.p) != null && (value = mutableLiveData.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue >= this.k) {
                this.x = true;
                this.a.LIZLLL(new C973600bKl(RefreshScene.DIAMOND_VISIBLE, RefreshType.ORDER_MSG, new C776390UQw(2), null, null, null, false, null, 0, BuildConfig.VERSION_CODE));
                C979530bUK c979530bUK = new C979530bUK(0);
                c979530bUK.LIZIZ("type", "diamond_order_msg", NearbyMonitorParameterType.METRIC);
                c979530bUK.report();
            }
        }
    }

    @Override // X.InterfaceC972370bIm
    public final C972350bIk<C988960bjX, C979940bUz> LLIZ() {
        return new C972350bIk<>("diamond", this, new ALambdaS907S0100000_23(this, 272), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW, RefreshScene.DIAMOND_VISIBLE), CollectionsKt__CollectionsKt.arrayListOf(RefreshType.PULL_DOWN, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.CLICK_BOTTOM_NAV, RefreshType.COLLECT, RefreshType.POI_ARRIVE, RefreshType.CLICK_POI_BUBBLE, RefreshType.INIT, RefreshType.ORDER_MSG, RefreshType.COUPON_GET_SUCCESS, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.JSB_TRIGGER_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_SETTING, RefreshType.JSB_TRIGGER_FEED_SETTING, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING), new ALambdaS907S0100000_23(this, 273), 64);
    }

    @Override // X.InterfaceC988490bim
    public final List<LynxView> VY0() {
        IKitViewService kitView;
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            List<AbsElement<?>> cardElement = sharkContainerView.getCardElement();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = cardElement.iterator();
            while (it.hasNext()) {
                View viewLJIILLIIL = ((AbsElement) it.next()).LJIILLIIL();
                View viewRealView = null;
                if (!(viewLJIILLIIL instanceof BulletContainerView)) {
                    viewLJIILLIIL = null;
                }
                BulletCardView bulletCardView = (BulletCardView) viewLJIILLIIL;
                if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                    viewRealView = kitView.realView();
                }
                if ((viewRealView instanceof LynxView) && viewRealView != null) {
                    arrayList.add(viewRealView);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC988390bic
    public final void onDestroy() {
        NearbyDiamondVM nearbyDiamondVM = this.N;
        if (nearbyDiamondVM != null) {
            nearbyDiamondVM.k.removeObserver(this.f8736Y);
            nearbyDiamondVM.B.removeObserver(this.Z);
            nearbyDiamondVM.o.removeObserver(this.H0);
            nearbyDiamondVM.f7929m.removeObserver(this.L0);
            nearbyDiamondVM.n.removeObserver(this.P0);
            nearbyDiamondVM.l.removeObserver(this.V0);
            nearbyDiamondVM.p.removeObserver(this.b1);
            nearbyDiamondVM.D.removeObserver(this.g1);
            nearbyDiamondVM.F.removeObserver(this.p1);
            nearbyDiamondVM.Zk1();
        }
        C1002590c5W.LIZ(this.a.getPageType()).unregister(this);
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            Iterator<T> it = sharkContainerView.e.LIZ.iterator();
            while (it.hasNext()) {
                ((C992010boS) it.next()).LIZIZ();
            }
        }
        Lazy lazy = NearbyOrderManager.LIZ;
        NearbyOrderManager.LIZJ.remove(this.u1);
        C982150bYY c982150bYY = C982150bYY.LIZ;
        C989340bk9 c989340bk9 = this.v1;
        c982150bYY.getClass();
        C982150bYY.LIZIZ.remove(c989340bk9);
        ((ArrayList) this.D).clear();
        SharkContainerView sharkContainerView2 = this.T;
        if (sharkContainerView2 != null) {
            sharkContainerView2.onDestroy();
        }
        ((LinkedHashMap) C992270bos.LIZ).clear();
        C989600bkZ c989600bkZ = this.g;
        if (c989600bkZ != null) {
            c989600bkZ.LJI(this.S);
        }
        C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
        CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.a.getPageType());
        if (cardContainerManagerLIZ != null) {
            cardContainerManagerLIZ.LIZ.remove(Integer.valueOf(C0GAP.LIZ(this.a.getPageType())));
        }
        C988990bja c988990bja = this.S;
        c988990bja.getClass();
        C1002590c5W.LIZ(c988990bja.LJ).unregister(c988990bja);
        ViewTreeObserverOnGlobalLayoutListenerC987760bhb viewTreeObserverOnGlobalLayoutListenerC987760bhb = this.W;
        if (viewTreeObserverOnGlobalLayoutListenerC987760bhb != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC987760bhb.b.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC987760bhb);
            viewTreeObserverOnGlobalLayoutListenerC987760bhb.a = null;
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC988490bim.class, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e8  */
    @Override // X.InterfaceC988390bic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jr() {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.Jr():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[PHI: r1
      0x0080: PHI (r1v32 java.lang.String) = (r1v30 java.lang.String), (r1v33 java.lang.String) binds: [B:23:0x007e, B:21:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.LJIL():void");
    }

    @Override // X.InterfaceC988490bim
    public final View Hh0(int i) {
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            return sharkContainerView.Hh0(i);
        }
        return null;
    }

    @Override // X.InterfaceC989530bkS
    public final void LIZ(float f) {
        MutableLiveData<Float> mutableLiveData;
        NearbyDiamondVM nearbyDiamondVM = this.N;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.p) != null) {
            mutableLiveData.setValue(Float.valueOf(f));
        }
    }

    @Override // X.InterfaceC989520bkR
    public final void LJIIIZ(InterfaceC978770bT6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            sharkContainerView.LJIIIZ(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveCloseFloatingBackEvent(C989910bl4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyHalfDialogManager nearbyHalfDialogManager = this.e;
        if (nearbyHalfDialogManager != null) {
            nearbyHalfDialogManager.LJI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryRequestNearbySetting(C975900bOT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIFFI(event, null);
    }

    @Override // X.InterfaceC988490bim
    public final int Dp0(int i) {
        View viewHh0;
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null && (viewHh0 = sharkContainerView.Hh0(i)) != null) {
            return (int) viewHh0.getY();
        }
        return 0;
    }

    @Subscribe
    public final void onDiamondShow(C972400bIp event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == RefreshScene.DIAMOND_VISIBLE) {
            if (event.LIZIZ) {
                i = 1;
            } else {
                i = 2;
            }
            NearbyDiamondVM nearbyDiamondVM = this.N;
            if (nearbyDiamondVM != null) {
                C635702Tg.LIZ(nearbyDiamondVM.l, Integer.valueOf(i));
            }
        }
    }

    @Subscribe
    public final void onNearbyRefreshEndEvent(C989860bkz event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", event.LIZ);
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            sharkContainerView.LJIIIZ(new InterfaceC978770bT6(jSONObject) { // from class: X.0bkF
                public final JSONObject LIZ;

                @Override // X.InterfaceC978770bT6
                public final String getName() {
                    return "onYellowDotChanged";
                }

                @Override // X.InterfaceC978770bT6
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveShowFloatingBackEvent(C895400Yxj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyHalfDialogManager nearbyHalfDialogManager = this.e;
        if (nearbyHalfDialogManager != null) {
            Context currentActivity = event.LIZ.get();
            if (currentActivity == null) {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            nearbyHalfDialogManager.LJIILJJIL(currentActivity);
        }
    }

    public final void LJJ(final boolean z) {
        String str;
        C988960bjX c988960bjX = this.K;
        if (c988960bjX != null && (c988960bjX.g || c988960bjX.h)) {
            return;
        }
        int i = this.M + 1;
        this.M = i;
        if (i >= 4) {
            this.I = false;
        }
        C988560bit c988560bit = this.s;
        if (c988560bit != null) {
            if (this.I) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c988560bit.fl1("diamond", "is_cold_launch", str, SessionParamsType.COMMON_PARAMS);
        }
        TimonTransmit.android_view_View_postDelayed(this.E, new Runnable() { // from class: X.0biv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<AbsElement<?>> cardElement;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                SharkContainerView sharkContainerView = this.a.T;
                if (sharkContainerView != null && (cardElement = sharkContainerView.getCardElement()) != null) {
                    boolean z2 = z;
                    NearbyC2Diamond nearbyC2Diamond = this.a;
                    Iterator<T> it = cardElement.iterator();
                    while (it.hasNext()) {
                        AbsElement absElement = (AbsElement) it.next();
                        linkedHashSet.add(Integer.valueOf(absElement.LJI()));
                        if (z2 || !nearbyC2Diamond.G.contains(Integer.valueOf(absElement.LJI()))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("send show event to ");
                            sb.append(absElement.LJI());
                            StringBuilderCache.release(sb);
                            final JSONObject jSONObjectLJIIIIZZ = nearbyC2Diamond.LJIIIIZZ(absElement.LJI());
                            SharkContainerView sharkContainerView2 = nearbyC2Diamond.T;
                            if (sharkContainerView2 != null) {
                                sharkContainerView2.LJFF(absElement.LJI(), new InterfaceC978770bT6(jSONObjectLJIIIIZZ) { // from class: X.0bkC
                                    public final Object LIZ;

                                    @Override // X.InterfaceC978770bT6
                                    public final String getName() {
                                        return "onSkylightShowChanged";
                                    }

                                    @Override // X.InterfaceC978770bT6
                                    public final Object getParams() {
                                        return this.LIZ;
                                    }

                                    {
                                        this.LIZ = jSONObjectLJIIIIZZ;
                                    }
                                });
                            }
                            nearbyC2Diamond.G.add(Integer.valueOf(absElement.LJI()));
                        }
                    }
                }
                this.a.getClass();
                this.a.G.clear();
                this.a.G.addAll(linkedHashSet);
            }
        }, 300L);
    }

    @Override // X.InterfaceC972370bIm
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public final void LJLJL(final C988960bjX data) {
        C979050bTY c979050bTYLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Runnable runnable = new Runnable() { // from class: X.0bio
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:75:0x01e6  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 755
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC988510bio.run():void");
            }
        };
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.a.getPageType());
        if (nearbyUndertakePerfOptManagerLIZ != null) {
            nearbyUndertakePerfOptManagerLIZ.LIZIZ(runnable, DelayRenderModule.DIAMOND, this.l);
        }
        AtomicTaskConfig atomicTaskConfig = data.i;
        new C979250bTs(this.i).LIZ(new C979280bTv("nearby_setting"));
        if (atomicTaskConfig != null && (c979050bTYLIZ = C976360bPD.LIZ(this.i)) != null) {
            c979050bTYLIZ.al1(atomicTaskConfig);
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(this.a.getPageType());
        if (nearbyFeedColdCacheManagerLIZ != null) {
            nearbyFeedColdCacheManagerLIZ.LJ(NearbyFeedStyle.DUAL);
        }
        C998760bzL.LJ = 0;
        C972830bJW<DopDiamondTraceHelper> c972830bJW2 = DopDiamondTraceHelper.LJIIIIZZ;
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(this.a.getPageType());
        if (dopDiamondTraceHelperLIZ != null) {
            dopDiamondTraceHelperLIZ.LIZLLL();
        }
        NearbyHalfDialogManager nearbyHalfDialogManager = this.e;
        if (nearbyHalfDialogManager != null) {
            nearbyHalfDialogManager.LJIIJJI();
        }
        this.w = false;
        this.u = false;
        this.v = false;
        this.z = false;
        this.x = false;
        this.y = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updatePoiCollectStatus(C20744015zf c20744015zf) {
        String str;
        if (c20744015zf != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PoiCollectEvent() event = [id=");
            PoiStruct poiStruct = c20744015zf.LIZIZ;
            String str2 = null;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", name=");
            PoiStruct poiStruct2 = c20744015zf.LIZIZ;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiName;
            }
            sb.append(str2);
            sb.append(']');
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            this.v = true;
            LJIIZILJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updatePoiComboCollectStatus(C1010240cHr c1010240cHr) {
        String str;
        if (c1010240cHr != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PoiComboCollectEvent() event = [id=");
            PoiStruct poiStruct = c1010240cHr.LIZIZ;
            String str2 = null;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", name=");
            PoiStruct poiStruct2 = c1010240cHr.LIZIZ;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiName;
            }
            sb.append(str2);
            sb.append(']');
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            this.v = true;
            LJIIZILJ();
        }
    }

    public final DiamondPropsCacheData LIZLLL(C987780bhd c987780bhd) {
        Integer numId1;
        C994360bsF c994360bsF = c987780bhd.LIZ;
        int i = c987780bhd.LIZIZ;
        int i2 = c987780bhd.LIZJ;
        int i3 = c987780bhd.LIZLLL;
        String str = c987780bhd.LJ;
        String str2 = c987780bhd.LJFF;
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(this.a.getLifecycleOwner());
        DiamondPropsCacheData diamondPropsCacheData = null;
        if (interfaceC987320bgtLIZ != null && (numId1 = interfaceC987320bgtLIZ.id1()) != null) {
            String str3 = c994360bsF.LIZ;
            String str4 = "";
            if (str3 != null) {
                str4 = str3;
            }
            diamondPropsCacheData = new DiamondPropsCacheData(str4, str, str2, new AnchorViewProps(c994360bsF.LIZLLL, c994360bsF.LJ, c994360bsF.LJFF, c994360bsF.LJI), new DialogProps(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            diamondPropsCacheData.setSearchHeight(numId1);
        }
        return diamondPropsCacheData;
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        AbstractC992620bpR globalConfig;
        C993440bql c993440bql;
        C989600bkZ c989600bkZ;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(this.a.getPageType());
        if (dopDiamondTraceHelperLIZ != null) {
            dopDiamondTraceHelperLIZ.LJFF("before_request");
            dopDiamondTraceHelperLIZ.LIZ("before_request", null, null);
            dopDiamondTraceHelperLIZ.LJFF("settings_request");
        }
        if (requestModel.LJIIL == null && (c989600bkZ = this.g) != null) {
            c989600bkZ.LIZIZ(C0GAP.LIZ(this.a.getPageType()));
        }
        int i = C980410bVk.LIZJ[this.f8734O.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            SharkContainerView sharkContainerView = this.T;
            if (sharkContainerView != null && (globalConfig = sharkContainerView.getGlobalConfig()) != null && (c993440bql = globalConfig.LJIIIIZZ) != null) {
                c993440bql.LIZJ.clear();
            }
        }
    }

    @Override // X.InterfaceC988390bic, X.InterfaceC988490bim
    public void onNearbyFragmentEvent(NearbyC2Const$NearbyC2FragmentEvent type) {
        NearbyDiamondVM nearbyDiamondVM;
        Integer value;
        SharkContainerView sharkContainerView;
        List<AbsElement<?>> cardElement;
        Intrinsics.checkNotNullParameter(type, "type");
        final int iLJI = C979750bUg.LJI(this.a.getPageType());
        if (type == NearbyC2Const$NearbyC2FragmentEvent.TOUCH_EVENT && (nearbyDiamondVM = this.N) != null && (value = nearbyDiamondVM.l.getValue()) != null && value.intValue() == 1 && (sharkContainerView = this.T) != null && (cardElement = sharkContainerView.getCardElement()) != null) {
            Iterator<T> it = cardElement.iterator();
            while (it.hasNext()) {
                AbsElement absElement = (AbsElement) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send touch event to ");
                sb.append(absElement.LJI());
                StringBuilderCache.release(sb);
                SharkContainerView sharkContainerView2 = this.T;
                if (sharkContainerView2 != null) {
                    sharkContainerView2.LJFF(absElement.LJI(), new InterfaceC978770bT6(iLJI) { // from class: X.0bk3
                        public final Object LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "nearbyTouchEvent";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("page_type", iLJI);
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        WeakReference<NearbySkyLightEnterManager> weakReference;
        NearbySkyLightEnterManager nearbySkyLightEnterManager;
        HashMap<String, String> mapLIZIZ;
        C999330c0G.LIZ.getClass();
        if (C999330c0G.LJIIIZ && (weakReference = C999330c0G.LJIIJ) != null && (nearbySkyLightEnterManager = weakReference.get()) != null && (mapLIZIZ = nearbySkyLightEnterManager.LIZIZ()) != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (C989900bl3.LJIILJJIL(this.a.getPageType())) {
            Iterator<C993850brQ> it = C989900bl3.LIZJ(this.a.getPageType()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C993850brQ next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C993850brQ c993850brQ = next;
                jSONObject.put(c993850brQ.LIZ, c993850brQ.LIZIZ);
            }
            return;
        }
        if (C989900bl3.LJIILJJIL(this.a.getPageType())) {
            Iterator it2 = C989900bl3.LIZIZ(this.a.getPageType()).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                C993850brQ c993850brQ2 = (C993850brQ) next2;
                jSONObject.put(c993850brQ2.LIZ, c993850brQ2.LIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    @kotlin.Deprecated(message = "气泡透传数据，后续删掉")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIIJ(int r7) {
        /*
            r6 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            X.0bKt r0 = r6.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            if (r0 == 0) goto L89
            X.0bKt r0 = r6.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            X.0brK r2 = X.C989900bl3.LJIIL(r0)
            if (r2 == 0) goto L3f
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            X.0bKt r0 = r6.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            int r1 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIJJI(r0)
            int r0 = r2.LJJI
            if (r1 != r0) goto L3f
            r0 = 1
        L2e:
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            X.0bKt r0 = r6.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            java.util.HashMap r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJII(r0)
            if (r0 == 0) goto L89
            goto L41
        L3f:
            r0 = 0
            goto L2e
        L41:
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.HashMap r0 = LJIIL(r7, r0)     // Catch: java.lang.Throwable -> L6d
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L6d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L6d
        L51:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L89
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L6d
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L6d
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L6d
            goto L51
        L6d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.dia.c2.nea4"
            java.lang.String r2 = "gnatscpar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "getNativeMobParamFormJson error. "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r2 = O.O.C(r1, r0)
            r1 = 4
            java.lang.String r0 = "nearby-DOP"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L89:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.LJIIJ(int):org.json.JSONObject");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiamondUpdateEvent(C988940bjV event) {
        final View viewHh0;
        final boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ.isDual() && event.LIZLLL == C979750bUg.LJI(this.a.getPageType())) {
            double d = event.LIZ;
            final int i = event.LIZIZ;
            C988960bjX c988960bjX = this.K;
            if (c988960bjX != null && c988960bjX.e != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDiamondUpdateEvent ");
                sb.append(event);
                StringBuilderCache.release(sb);
                SharkContainerView sharkContainerView = this.T;
                if (sharkContainerView != null && (viewHh0 = sharkContainerView.Hh0(i)) != null) {
                    if (ABManager.getInstance().getIntValue(true, "nearby_diamond_dsl_monitor_height", 31744, 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    final int iDp2px = this.L.get(i) + UnitUtils.dp2px(d);
                    final C998700bzF c998700bzF = new C998700bzF(0);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(viewHh0.getLayoutParams().height, iDp2px);
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0bzI
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator va) {
                            boolean z2;
                            Intrinsics.checkNotNullParameter(va, "va");
                            if (z) {
                                C998700bzF c998700bzF2 = c998700bzF;
                                View view = viewHh0;
                                int i2 = iDp2px;
                                c998700bzF2.LIZ++;
                                if (view.getLayoutParams().height == i2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                c998700bzF2.LIZIZ = z2;
                                c998700bzF2.LIZJ = !view.isAttachedToWindow();
                            }
                            ViewGroup.LayoutParams layoutParams = viewHh0.getLayoutParams();
                            Object animatedValue = va.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            layoutParams.height = ((Integer) animatedValue).intValue();
                            viewHh0.requestLayout();
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0bj3
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            boolean z2;
                            String str;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            String strLIZIZ = C997300bwz.LIZIZ(this.a.a.getPageType());
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            String strLJIIJ = C979750bUg.LJIIJ(this.a.a.getPageType());
                            C988960bjX c988960bjX2 = this.a.K;
                            if (c988960bjX2 != null && c988960bjX2.g) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            String str2 = "0";
                            if (!z2) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            if (c988960bjX2 != null && c988960bjX2.h) {
                                str2 = ProfileManager.VERSION;
                            }
                            NearbyC2Diamond.LJJIII(this.a, new C988600bix("update", strLIZIZ, strValueOf, strLJIIJ, "height_update", "none", str2, str));
                        }
                    });
                    if (z) {
                        Intrinsics.checkNotNull(valueAnimatorOfInt);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0bzG
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (viewHh0.isAttachedToWindow()) {
                                    final View view = viewHh0;
                                    final int i2 = iDp2px;
                                    final NearbyC2Diamond nearbyC2Diamond = this;
                                    final int i3 = i;
                                    final C998700bzF c998700bzF2 = c998700bzF;
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0bzH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (view.isAttachedToWindow() && view.getLayoutParams().height != view.getMeasuredHeight()) {
                                                int iPx2dp = UnitUtils.px2dp(i2);
                                                int iPx2dp2 = UnitUtils.px2dp(view.getLayoutParams().height);
                                                int iPx2dp3 = UnitUtils.px2dp(view.getMeasuredHeight());
                                                NearbyC2Diamond nearbyC2Diamond2 = nearbyC2Diamond;
                                                String strValueOf = String.valueOf(i3);
                                                Integer numValueOf = Integer.valueOf(c998700bzF2.LIZ);
                                                Boolean boolValueOf = Boolean.valueOf(c998700bzF2.LIZIZ);
                                                Boolean boolValueOf2 = Boolean.valueOf(c998700bzF2.LIZJ);
                                                nearbyC2Diamond2.getClass();
                                                NearbyC2Diamond.LJJII(strValueOf, ProfileManager.VERSION, iPx2dp, iPx2dp2, iPx2dp3, numValueOf, boolValueOf, boolValueOf2);
                                                view.getLayoutParams().height = i2;
                                                view.requestLayout();
                                                final View view2 = view;
                                                final NearbyC2Diamond nearbyC2Diamond3 = nearbyC2Diamond;
                                                final int i4 = i3;
                                                final int i5 = i2;
                                                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0bzJ
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        if (view2.getLayoutParams().height != view2.getMeasuredHeight()) {
                                                            NearbyC2Diamond nearbyC2Diamond4 = nearbyC2Diamond3;
                                                            String strValueOf2 = String.valueOf(i4);
                                                            int iPx2dp4 = UnitUtils.px2dp(i5);
                                                            int iPx2dp5 = UnitUtils.px2dp(view2.getLayoutParams().height);
                                                            int iPx2dp6 = UnitUtils.px2dp(view2.getMeasuredHeight());
                                                            nearbyC2Diamond4.getClass();
                                                            NearbyC2Diamond.LJJII(strValueOf2, "2", iPx2dp4, iPx2dp5, iPx2dp6, null, null, null);
                                                        }
                                                    }
                                                });
                                            }
                                        }
                                    });
                                    return;
                                }
                                int iPx2dp = UnitUtils.px2dp(iDp2px);
                                int iPx2dp2 = UnitUtils.px2dp(viewHh0.getLayoutParams().height);
                                int iPx2dp3 = UnitUtils.px2dp(viewHh0.getMeasuredHeight());
                                NearbyC2Diamond nearbyC2Diamond2 = this;
                                String strValueOf = String.valueOf(i);
                                Integer numValueOf = Integer.valueOf(c998700bzF.LIZ);
                                Boolean boolValueOf = Boolean.valueOf(c998700bzF.LIZIZ);
                                Boolean boolValueOf2 = Boolean.valueOf(c998700bzF.LIZJ);
                                nearbyC2Diamond2.getClass();
                                NearbyC2Diamond.LJJII(strValueOf, "3", iPx2dp, iPx2dp2, iPx2dp3, numValueOf, boolValueOf, boolValueOf2);
                            }
                        });
                    }
                    valueAnimatorOfInt.setDuration(250L);
                    valueAnimatorOfInt.start();
                    this.H.put(Integer.valueOf(i), Integer.valueOf(UnitUtils.dp2px(d)));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJI(int r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.LJI(int):org.json.JSONObject");
    }

    public final JSONObject LJIIIIZZ(int i) {
        JSONObject jSONObjectPut;
        HashMap<String, Object> mapBl1;
        Object value;
        HashMap<String, Object> mapCl1;
        Object value2;
        HashMap<String, Object> mapDl1;
        Object value3;
        HashMap<String, Object> mapAl1;
        Object value4;
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            String strLJFF = C989900bl3.LJFF(this.a.getPageType());
            if (!TextUtils.isEmpty(strLJFF)) {
                jSONObject.put("guide_inject_params", new JSONObject(strLJFF));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.c2.nea4", "gnatpartly", "java/lang/Throwable", ProfileManager.VERSION);
        }
        jSONObject.put("show", true);
        LIZIZ(jSONObject);
        jSONObject.put("common_params", LJI(i));
        jSONObject.put("common_schema_params", LJIIJ(i));
        HashMap<String, Object> map = new HashMap<>();
        map.put("enter_from", C979750bUg.LJIIJ(this.a.getPageType()));
        map.put("enter_method", "default");
        map.put("life_fresh_action_type", "fresh_dual_outer");
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.a.getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            if (IMExtensionsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZJ)) {
                str = c988060bi5LIZ.LIZJ;
            } else {
                str = c988060bi5LIZ.LIZ;
            }
            map.put("previous_enter_from", str);
            if (IMExtensionsKt.isNonNullOrEmpty(c988060bi5LIZ.LIZLLL)) {
                str2 = c988060bi5LIZ.LIZLLL;
            } else {
                str2 = c988060bi5LIZ.LIZIZ;
            }
            map.put("previous_enter_method", str2);
        }
        map.put("guide_inject_params", C989900bl3.LJFF(this.a.getPageType()));
        C988560bit c988560bit = this.s;
        if (c988560bit != null) {
            c988560bit.gl1("diamond", map, SessionParamsType.TRACK_PARAMS);
        }
        try {
            C988560bit c988560bit2 = this.s;
            if (c988560bit2 != null && (mapAl1 = c988560bit2.al1("diamond")) != null) {
                Map<String, Object> mapLIZ = C353301Iq.LIZ(mapAl1);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
                for (Object obj : ((LinkedHashMap) mapLIZ).entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getValue() instanceof XBaseModel) {
                        Object value5 = entry.getValue();
                        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value4 = ((XBaseModel) value5).convert();
                        if (value4 == null) {
                            value4 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value4 = entry.getValue();
                    }
                    linkedHashMap.put(key, value4);
                }
                jSONObject.put("common_param", new JSONObject(linkedHashMap));
            }
            C988560bit c988560bit3 = this.s;
            if (c988560bit3 != null && (mapDl1 = c988560bit3.dl1("diamond")) != null) {
                Map<String, Object> mapLIZ2 = C353301Iq.LIZ(mapDl1);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ2.size()));
                for (Object obj2 : ((LinkedHashMap) mapLIZ2).entrySet()) {
                    Object key2 = ((Map.Entry) obj2).getKey();
                    Map.Entry entry2 = (Map.Entry) obj2;
                    if (entry2.getValue() instanceof XBaseModel) {
                        Object value6 = entry2.getValue();
                        Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value3 = ((XBaseModel) value6).convert();
                        if (value3 == null) {
                            value3 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value3 = entry2.getValue();
                    }
                    linkedHashMap2.put(key2, value3);
                }
                jSONObject.put("track_param", new JSONObject(linkedHashMap2));
            }
            C988560bit c988560bit4 = this.s;
            if (c988560bit4 != null && (mapCl1 = c988560bit4.cl1("diamond")) != null) {
                Map<String, Object> mapLIZ3 = C353301Iq.LIZ(mapCl1);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ3.size()));
                for (Object obj3 : ((LinkedHashMap) mapLIZ3).entrySet()) {
                    Object key3 = ((Map.Entry) obj3).getKey();
                    Map.Entry entry3 = (Map.Entry) obj3;
                    if (entry3.getValue() instanceof XBaseModel) {
                        Object value7 = entry3.getValue();
                        Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value2 = ((XBaseModel) value7).convert();
                        if (value2 == null) {
                            value2 = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value2 = entry3.getValue();
                    }
                    linkedHashMap3.put(key3, value2);
                }
                jSONObject.put("schema_param", new JSONObject(linkedHashMap3));
            }
            C988560bit c988560bit5 = this.s;
            if (c988560bit5 != null && (mapBl1 = c988560bit5.bl1("diamond")) != null) {
                Map<String, Object> mapLIZ4 = C353301Iq.LIZ(mapBl1);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ4.size()));
                for (Object obj4 : ((LinkedHashMap) mapLIZ4).entrySet()) {
                    Object key4 = ((Map.Entry) obj4).getKey();
                    Map.Entry entry4 = (Map.Entry) obj4;
                    if (entry4.getValue() instanceof XBaseModel) {
                        Object value8 = entry4.getValue();
                        Intrinsics.checkNotNull(value8, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel");
                        value = ((XBaseModel) value8).convert();
                        if (value == null) {
                            value = MapsKt__MapsKt.emptyMap();
                        }
                    } else {
                        value = entry4.getValue();
                    }
                    linkedHashMap4.put(key4, value);
                }
                jSONObjectPut = jSONObject.put("extra_param", FormatExtensionKtKt.toJSONString(linkedHashMap4));
            } else {
                jSONObjectPut = null;
            }
            Result.m1866constructorimpl(jSONObjectPut);
            return jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.dia.c2.nea4", "gnatpartly", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return jSONObject;
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void Ls0(final NearbySettingResponse response) {
        C993750brG value;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        Integer numLIZJ;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        C988560bit c988560bit;
        Integer numValueOf;
        Integer numValueOf2;
        FrequencyInfo frequencyInfoLIZJ;
        boolean zBooleanValue;
        Integer cardType;
        RunnableC988530biq runnableC988530biq;
        String imprId;
        MutableLiveData<NearbySettingResponse> mutableLiveData2;
        NearbySettingResponse value2;
        LogPbBean logPbBean;
        Boolean asyncEnable;
        C989680bkh c989680bkh;
        C989620bkb c989620bkb;
        MutableLiveData<C993750brG> mutableLiveData3;
        Intrinsics.checkNotNullParameter(response, "response");
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(this.a.getPageType());
        if (nearbyFeedColdCacheManagerLIZ != null) {
            nearbyFeedColdCacheManagerLIZ.LJ(NearbyFeedStyle.DUAL);
        }
        NearbyDiamondVM nearbyDiamondVM = this.N;
        FrequencyInfo frequencyInfoLIZJ2 = null;
        if (nearbyDiamondVM != null && (mutableLiveData3 = nearbyDiamondVM.Q) != null) {
            value = mutableLiveData3.getValue();
        } else {
            value = null;
        }
        C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
        NLynxShotHelper.LJIILIIL(NLynxShotScene.DIAMOND);
        if (!response.isPartialRefresh()) {
            if (value != null && (c989680bkh = value.LJIIL) != null && (c989620bkb = c989680bkh.LIZJ) != null) {
                numLIZJ = c989620bkb.LIZJ();
            } else {
                numLIZJ = null;
            }
            if (numLIZJ == null) {
                numLIZJ = 0;
            }
            if (numLIZJ.intValue() <= 0) {
                AsyncExposeCardConfig asyncExposeCardConfig = response.asyncExposeCardConfig;
                if (asyncExposeCardConfig != null && asyncExposeCardConfig.getAsyncEnable() != null) {
                    AsyncExposeCardConfig asyncExposeCardConfig2 = response.asyncExposeCardConfig;
                    if (asyncExposeCardConfig2 != null && (asyncEnable = asyncExposeCardConfig2.getAsyncEnable()) != null) {
                        zBooleanValue = asyncEnable.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    C972830bJW<RefreshMonitor> c972830bJW2 = RefreshMonitor.LIZIZ;
                    RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.a.getPageType());
                    if (refreshMonitorLIZ != null) {
                        refreshMonitorLIZ.LIZIZ(response.logPb.getImprId(), zBooleanValue);
                    }
                    if (zBooleanValue) {
                        String imprId2 = response.logPb.getImprId();
                        AsyncExposeCardConfig asyncExposeCardConfig3 = response.asyncExposeCardConfig;
                        if (asyncExposeCardConfig3 != null) {
                            cardType = asyncExposeCardConfig3.getCardType();
                        } else {
                            cardType = null;
                        }
                        if (value != null && imprId2 != null) {
                            RefreshMonitor refreshMonitorLIZ2 = C989120bjn.LIZ(this.a.getPageType());
                            if (refreshMonitorLIZ2 != null) {
                                refreshMonitorLIZ2.LIZJ(imprId2);
                            }
                            if (this.A && (runnableC988530biq = this.C) != null) {
                                NearbyDiamondVM nearbyDiamondVM2 = this.N;
                                if (nearbyDiamondVM2 != null && (mutableLiveData2 = nearbyDiamondVM2.f) != null && (value2 = mutableLiveData2.getValue()) != null && (logPbBean = value2.logPb) != null) {
                                    imprId = logPbBean.getImprId();
                                } else {
                                    imprId = null;
                                }
                                RefreshMonitor refreshMonitorLIZ3 = C989120bjn.LIZ(this.a.getPageType());
                                if (refreshMonitorLIZ3 != null) {
                                    refreshMonitorLIZ3.LIZLLL(imprId2, imprId, null, this.B);
                                }
                                TimonTransmit.android_view_View_removeCallbacks(this.E, runnableC988530biq);
                            }
                            this.A = true;
                            this.B = true;
                            RunnableC988530biq runnableC988530biq2 = new RunnableC988530biq(this, imprId2, cardType, value);
                            this.C = runnableC988530biq2;
                            TimonTransmit.android_view_View_postDelayed(this.E, runnableC988530biq2, ((Number) NearbyByteSyncRetrySettings.LIZ.getValue()).intValue() * 1000);
                        }
                    }
                }
                C998760bzL.LJ = 0;
                C972830bJW<DopDiamondTraceHelper> c972830bJW3 = DopDiamondTraceHelper.LJIIIIZZ;
                DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(this.a.getPageType());
                if (dopDiamondTraceHelperLIZ != null) {
                    dopDiamondTraceHelperLIZ.LIZ("settings_request", null, response);
                }
                DopDiamondTraceHelper dopDiamondTraceHelperLIZ2 = C989080bjj.LIZ(this.a.getPageType());
                if (dopDiamondTraceHelperLIZ2 != null) {
                    dopDiamondTraceHelperLIZ2.LJFF("before_sdk_process");
                }
                C980850bWS c980850bWS = response.diamondControlInfo;
                NearbyHalfDialogManager nearbyHalfDialogManager = this.e;
                if (nearbyHalfDialogManager != null) {
                    if (c980850bWS != null) {
                        numValueOf2 = Integer.valueOf(c980850bWS.LIZLLL());
                        frequencyInfoLIZJ = c980850bWS.LIZJ();
                    } else {
                        numValueOf2 = null;
                        frequencyInfoLIZJ = null;
                    }
                    nearbyHalfDialogManager.LJIIL(new Pair<>(numValueOf2, frequencyInfoLIZJ));
                }
                NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.a.getPageType());
                if (nearbyOpenSubPageHandlerLJIIJ != null) {
                    if (c980850bWS != null) {
                        numValueOf = Integer.valueOf(c980850bWS.LIZLLL());
                        frequencyInfoLIZJ2 = c980850bWS.LIZJ();
                    } else {
                        numValueOf = null;
                    }
                    nearbyOpenSubPageHandlerLJIIJ.LJIIIZ(new Pair<>(numValueOf, frequencyInfoLIZJ2));
                }
                this.w = false;
                this.u = false;
                this.v = false;
                this.z = false;
                this.x = false;
                this.y = false;
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bjJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean boolValueOf;
                        C972830bJW<NearbyDiamondCacheManager> c972830bJW4 = NearbyDiamondCacheManager.LJ;
                        NearbyDiamondCacheManager nearbyDiamondCacheManagerLIZ = C989070bji.LIZ(this.a.a.getPageType());
                        if (nearbyDiamondCacheManagerLIZ != null) {
                            boolValueOf = Boolean.valueOf(nearbyDiamondCacheManagerLIZ.LIZIZ(CacheScene.DUAL, response));
                        } else {
                            boolValueOf = null;
                        }
                        C547560LSt.LIZLLL(boolValueOf, false);
                    }
                });
                String str = response.diamondGlobalConfig;
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        HashMap<String, Object> map = new HashMap<>();
                        HashMap<String, Object> map2 = new HashMap<>();
                        HashMap<String, Object> map3 = new HashMap<>();
                        Iterator<String> itKeys3 = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                        while (itKeys3.hasNext()) {
                            String next = itKeys3.next();
                            if (TextUtils.equals(next, "track_param") && (jSONObject.get("track_param") instanceof JSONObject)) {
                                JSONObject jSONObject2 = (JSONObject) jSONObject.get("track_param");
                                if (jSONObject2 != null && (itKeys2 = jSONObject2.keys()) != null) {
                                    while (itKeys2.hasNext()) {
                                        String next2 = itKeys2.next();
                                        map2.put(next2, jSONObject2.get(next2));
                                    }
                                }
                            } else if (TextUtils.equals(next, "schema_param") && (jSONObject.get("schema_param") instanceof JSONObject)) {
                                JSONObject jSONObject3 = (JSONObject) jSONObject.get("schema_param");
                                if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
                                    while (itKeys.hasNext()) {
                                        String next3 = itKeys.next();
                                        map3.put(next3, jSONObject3.get(next3));
                                    }
                                }
                            } else {
                                map.put(next, jSONObject.get(next));
                            }
                        }
                        C988560bit c988560bit2 = this.s;
                        if (c988560bit2 != null) {
                            c988560bit2.gl1("diamond", map, SessionParamsType.COMMON_PARAMS);
                        }
                        C988560bit c988560bit3 = this.s;
                        if (c988560bit3 != null) {
                            c988560bit3.gl1("diamond", map2, SessionParamsType.TRACK_PARAMS);
                        }
                        C988560bit c988560bit4 = this.s;
                        if (c988560bit4 != null) {
                            c988560bit4.gl1("diamond", map3, SessionParamsType.SCHEMA_PARAMS);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.c2.nea4", "odia1resu", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                NearbyDiamondGlobalReportParams nearbyDiamondGlobalReportParams = response.globalReportParams;
                if (nearbyDiamondGlobalReportParams != null && (c988560bit = this.s) != null) {
                    String current_location_city = nearbyDiamondGlobalReportParams.getCurrent_location_city();
                    if (current_location_city == null) {
                        current_location_city = "";
                    }
                    c988560bit.fl1("diamond", "current_location_city", current_location_city, SessionParamsType.TRACK_PARAMS);
                    return;
                }
                return;
            }
        }
        NearbyDiamondVM nearbyDiamondVM3 = this.N;
        if (nearbyDiamondVM3 != null && (mutableLiveData = nearbyDiamondVM3.g) != null) {
            mutableLiveData.postValue(response);
        }
    }

    public static HashMap LJIIL(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("globalSchemaParams");
            if (jSONObjectOptJSONObject != null) {
                NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
                return NearbyExtensionUtils.LJIIJJI(i, jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.c2.nea4", "gnatscparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "nearby-DOP", O.C("getNativeSchemaParamFormJson error. ", th.getMessage()));
        }
        return new HashMap();
    }

    public static void LJJIII(final NearbyC2Diamond nearbyC2Diamond, final C988600bix c988600bix) {
        List<AbsElement<?>> cardElement;
        C988560bit c988560bit = nearbyC2Diamond.s;
        if (c988560bit != null) {
            c988560bit.fl1("diamond", "diamond_lifecycle_event", c988600bix, SessionParamsType.COMMON_PARAMS);
        }
        SharkContainerView sharkContainerView = nearbyC2Diamond.T;
        if (sharkContainerView != null && (cardElement = sharkContainerView.getCardElement()) != null) {
            Iterator<T> it = cardElement.iterator();
            while (it.hasNext()) {
                AbsElement absElement = (AbsElement) it.next();
                SharkContainerView sharkContainerView2 = nearbyC2Diamond.T;
                if (sharkContainerView2 != null) {
                    int iLJI = absElement.LJI();
                    final HashMap map = null;
                    sharkContainerView2.LJFF(iLJI, new InterfaceC978770bT6(c988600bix, nearbyC2Diamond, map) { // from class: X.0biw
                        public final Object LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "diamondLifeCycleEvent";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            boolean z;
                            Object obj;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("state", c988600bix.LIZ);
                            jSONObject.put(Scene.SCENE_SERVICE, c988600bix.LIZIZ);
                            jSONObject.put("timestamp", c988600bix.LIZJ);
                            jSONObject.put("source_type", c988600bix.LJ);
                            jSONObject.put("page_type", c988600bix.LIZLLL);
                            C988960bjX c988960bjX = nearbyC2Diamond.K;
                            if (c988960bjX != null && c988960bjX.g) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str = ProfileManager.VERSION;
                            if (!z) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            jSONObject.put("is_cache", obj);
                            C988960bjX c988960bjX2 = nearbyC2Diamond.K;
                            jSONObject.put("is_preload", (c988960bjX2 == null || !c988960bjX2.h) ? "0" : str);
                            if (map != null) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                            }
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC988490bim
    public final View zE0(int i, String targetViewName) {
        View viewHh0;
        View viewRealView;
        LynxView lynxView;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(targetViewName, "targetViewName");
        SharkContainerView sharkContainerView = this.T;
        if (sharkContainerView != null) {
            viewHh0 = sharkContainerView.Hh0(i);
        } else {
            viewHh0 = null;
        }
        if (!(viewHh0 instanceof BulletContainerView)) {
            viewHh0 = null;
        }
        BulletCardView bulletCardView = (BulletCardView) viewHh0;
        if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findViewByName(targetViewName);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    @Override // X.InterfaceC988390bic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.ui.common.BulletContainerView sT(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView r0 = r5.T
            r4 = 0
            if (r0 == 0) goto L4c
            java.util.List r0 = r0.getCardElement()
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement r1 = (com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement) r1
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponLynxEventTaskHelper> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponLynxEventTaskHelper.LIZLLL
            boolean r0 = r1 instanceof X.C993090bqC
            if (r0 == 0) goto L48
            X.0bqC r1 = (X.C993090bqC) r1
            if (r1 == 0) goto L48
            java.lang.String r0 = r1.LJJIJIIJI()
        L32:
            boolean r0 = X.C985190bdS.LIZ(r0, r6, r7)
            if (r0 == 0) goto L17
        L38:
            com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement r2 = (com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement) r2
            if (r2 == 0) goto L4c
            android.view.View r1 = r2.LJIILLIIL()
        L40:
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.ui.common.BulletContainerView
            if (r0 == 0) goto L47
            r4 = r1
            com.bytedance.ies.bullet.ui.common.BulletContainerView r4 = (com.bytedance.ies.bullet.ui.common.BulletContainerView) r4
        L47:
            return r4
        L48:
            r0 = r4
            goto L32
        L4a:
            r2 = r4
            goto L38
        L4c:
            r1 = r4
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.sT(java.lang.String, java.lang.String):com.bytedance.ies.bullet.ui.common.BulletContainerView");
    }

    @Override // X.InterfaceC988490bim
    public final C990320blj F61(int i, String targetViewName) {
        Integer numLJII;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(targetViewName, "targetViewName");
        View viewZE0 = zE0(i, targetViewName);
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            numLJII = interfaceC980900bWXQy.LJII();
            numValueOf = Integer.valueOf(interfaceC980900bWXQy.getScrollOffset());
        } else {
            numLJII = null;
            numValueOf = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
        boolean z = true;
        if (viewZE0 == null) {
            int iLIZIZ2 = C547560LSt.LIZIZ(0, Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZIZ))));
            if (numLJII == null || numLJII.intValue() != 0) {
                z = false;
            }
            return new C990320blj(null, iLIZIZ2, z, false);
        }
        if (numLJII != null && numLJII.intValue() == 0) {
            if (iLIZIZ != 0) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewZE0, iArr);
                int[] iArr2 = new int[2];
                SharkContainerView sharkContainerView = this.T;
                if (sharkContainerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(sharkContainerView, iArr2);
                }
                int i2 = iArr[1] - iArr2[1];
                int px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZIZ));
                if (iLIZIZ <= i2) {
                    z = false;
                }
                return new C990320blj(viewZE0, px2Dp, false, z);
            }
            return new C990320blj(viewZE0, 0, false, false);
        }
        return new C990320blj(viewZE0, 0, true, true);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0bjs] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0bk9] */
    public NearbyC2Diamond(C981140bWv pageContext, InterfaceC980940bWb pageAbility) {
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ;
        NearbyHalfDialogManager nearbyHalfDialogManagerLIZ;
        String str;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.a = pageContext;
        this.b = pageAbility;
        Context contextRequireContext = pageContext.getFragment().requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.c = contextRequireContext;
        InterfaceC978810bTA interfaceC978810bTAUj = pageAbility.uj();
        C1002760c5n c1002760c5n = null;
        if (interfaceC978810bTAUj != null) {
            nearbyC2DialogHelperLIZIZ = interfaceC978810bTAUj.LIZIZ();
        } else {
            nearbyC2DialogHelperLIZIZ = null;
        }
        this.d = nearbyC2DialogHelperLIZIZ;
        InterfaceC978810bTA interfaceC978810bTAUj2 = pageAbility.uj();
        if (interfaceC978810bTAUj2 != null) {
            nearbyHalfDialogManagerLIZ = interfaceC978810bTAUj2.LIZ();
        } else {
            nearbyHalfDialogManagerLIZ = null;
        }
        this.e = nearbyHalfDialogManagerLIZ;
        this.f = pageContext.getLifecycleOwner();
        this.g = pageAbility.iA();
        this.h = pageAbility.mO();
        C1B2O fragment = pageContext.getFragment();
        this.i = fragment;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 277));
        this.k = 0.9f;
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        this.l = C973550bKg.LIZIZ(pageContext.getPageType());
        this.f8737m = true;
        this.n = true;
        this.o = true;
        C972830bJW<NearbyC2FeedPreloadManager> c972830bJW2 = NearbyC2FeedPreloadManager.f8721O;
        this.q = C974770bMe.LIZ(pageContext.getPageType());
        C972830bJW<NearbyC2FeedCacheManager> c972830bJW3 = NearbyC2FeedCacheManager.LJIJ;
        this.r = C974970bMy.LIZ(pageContext.getPageType());
        C988560bit c988560bitLIZ = C987790bhe.LIZ(fragment);
        if (c988560bitLIZ != null) {
            c988560bitLIZ.Yk1(new C988570biu("diamond"), C979750bUg.LJIIJ(pageContext.getPageType()));
        } else {
            c988560bitLIZ = null;
        }
        this.s = c988560bitLIZ;
        this.B = true;
        this.D = new ArrayList();
        NearbyC2DiamondContainerLayout nearbyC2DiamondContainerLayout = new NearbyC2DiamondContainerLayout(this.c, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nearbyC2DiamondContainerLayout, new ViewGroup.LayoutParams(-1, -2));
        this.E = nearbyC2DiamondContainerLayout;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 278));
        this.G = new HashSet<>();
        this.H = new LinkedHashMap();
        this.I = true;
        this.f8733J = true;
        this.L = new SparseIntArray();
        this.f8734O = DiamondRefreshType.UNKNOWN;
        this.P = DiamondEnterMethod.UNKNOWN;
        BaseGlobalConfig baseGlobalConfig = new BaseGlobalConfig();
        int i = C980410bVk.LIZ[pageContext.getPageType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "diamond_refresh";
            } else {
                str = "diamond_refresh_tab";
            }
        } else {
            str = "diamond_refresh_page";
        }
        baseGlobalConfig.LIZ = str;
        baseGlobalConfig.LJFF = false;
        this.R = baseGlobalConfig;
        this.S = new C988990bja(pageContext);
        int i2 = NFNearbyDiamondPoiStatusHelper.LJ;
        this.U = C998670bzC.LIZ(pageContext.getPageType());
        if (fragment.isAdded() && fragment.getActivity() != null) {
            c1002760c5n = (C1002760c5n) ViewModelProviders.of(fragment).get(C1002760c5n.class);
        }
        this.V = c1002760c5n;
        this.f8735X = new DiamondPositionComponent(pageContext.getPageType());
        this.f8736Y = new AObjectS161S0100000_23(this, 29);
        this.Z = new AObjectS161S0100000_23(this, 33);
        this.H0 = new AObjectS161S0100000_23(this, 31);
        this.L0 = new AObjectS161S0100000_23(this, 32);
        this.P0 = new AObjectS161S0100000_23(this, 34);
        this.V0 = new AObjectS161S0100000_23(this, 27);
        this.b1 = new AObjectS161S0100000_23(this, 28);
        this.g1 = new AObjectS161S0100000_23(this, 26);
        this.p1 = new AObjectS161S0100000_23(this, 30);
        this.u1 = new InterfaceC990440blv() { // from class: X.0bjs
            @Override // X.InterfaceC990440blv
            public final void LJ(OrderMessage it) {
                Intrinsics.checkNotNullParameter(it, "it");
                NearbyC2Diamond nearbyC2Diamond = this.a;
                nearbyC2Diamond.u = true;
                nearbyC2Diamond.LJIJJLI();
            }
        };
        this.v1 = new InterfaceC982160bYZ() { // from class: X.0bk9
            @Override // X.InterfaceC982160bYZ
            public final void LIZIZ() {
                NearbyC2Diamond nearbyC2Diamond = this.LIZ;
                nearbyC2Diamond.w = true;
                nearbyC2Diamond.LJIJ();
            }
        };
    }

    public final void LJJIFFI(C975900bOT event, InterfaceC989220bjx interfaceC989220bjx) {
        boolean z;
        int iIntValue;
        Boolean boolValueOf;
        NearbyHalfScreenStruct halfScreen;
        Integer requestSource;
        NearbyDiamondVM nearbyDiamondVM;
        int iIntValue2;
        String strLIZIZ;
        C989620bkb c989620bkb;
        Integer numLIZIZ;
        NearbyDiamondVM nearbyDiamondVM2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (interfaceC989220bjx != null && (nearbyDiamondVM2 = this.N) != null) {
            nearbyDiamondVM2.Yk1(interfaceC989220bjx);
        }
        C989680bkh c989680bkh = event.LIZ;
        if (c989680bkh != null && (c989620bkb = c989680bkh.LIZJ) != null && (numLIZIZ = c989620bkb.LIZIZ()) != null && numLIZIZ.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            C989620bkb c989620bkb2 = event.LIZ.LIZJ;
            Integer numLIZJ = c989620bkb2.LIZJ();
            if (numLIZJ != null) {
                iIntValue2 = numLIZJ.intValue();
            } else {
                iIntValue2 = 0;
            }
            C965410b7Y c965410b7YLJIIIZ = event.LIZ.LIZJ.LJIIIZ();
            if (c965410b7YLJIIIZ == null || (strLIZIZ = c965410b7YLJIIIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            if (iIntValue2 > 0 && strLIZIZ.length() != 0) {
                LruCache<String, C989620bkb> lruCache = C988770bjE.LIZ;
                if (!C988770bjE.LIZ(c989620bkb2.LJFF())) {
                    String strLJFF = c989620bkb2.LJFF();
                    if (strLJFF != null) {
                        str = strLJFF;
                    }
                    C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
                    RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.a.getPageType());
                    if (refreshMonitorLIZ != null) {
                        RefreshMonitor.LJFF(refreshMonitorLIZ, str);
                    }
                    C972830bJW<CardContainerManager> c972830bJW2 = CardContainerManager.LIZIZ;
                    CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.a.getPageType());
                    if (cardContainerManagerLIZ != null) {
                        cardContainerManagerLIZ.LIZIZ(C0GAP.LIZ(this.a.getPageType()), iIntValue2, strLIZIZ, str);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            C979930bUy c979930bUyLIZ = C983380baX.LIZ(this.a.getPageType());
            C979950bV0 c979950bV0LIZIZ = C983380baX.LIZIZ(this.a.getPageType(), false);
            NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.a.getPageType());
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null && (requestSource = halfScreen.getRequestSource()) != null) {
                iIntValue = requestSource.intValue();
            } else {
                iIntValue = 0;
            }
            String str2 = c979930bUyLIZ.LIZ;
            int i = c979930bUyLIZ.LIZIZ;
            String str3 = c979930bUyLIZ.LIZJ;
            String str4 = c979930bUyLIZ.LIZLLL;
            if (str4 != null) {
                str = str4;
            }
            int i2 = c979930bUyLIZ.LJ;
            boolean z2 = this.f8733J;
            String str5 = c979950bV0LIZIZ.LIZ;
            int i3 = c979950bV0LIZIZ.LIZIZ;
            String str6 = c979950bV0LIZIZ.LIZJ;
            String str7 = c979950bV0LIZIZ.LIZLLL;
            int iOrdinal = NearbyFeedStyle.DUAL.ordinal();
            C989680bkh c989680bkh2 = event.LIZ;
            NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
            Integer numValueOf = null;
            if (nearbyContainerViewModelLJII != null) {
                boolValueOf = Boolean.valueOf(nearbyContainerViewModelLJII.getEnableSwitchFeedStyle());
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.FALSE;
            if (boolValueOf == null) {
                boolValueOf = bool;
            }
            boolean zBooleanValue = boolValueOf.booleanValue();
            NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
            if (nearbyContainerViewModelLJII2 != null) {
                numValueOf = Integer.valueOf(nearbyContainerViewModelLJII2.getDiamondSwitchPullType());
            }
            if (numValueOf == null) {
                numValueOf = 0;
            }
            C993750brG c993750brG = new C993750brG(str2, i, str3, str, i2, z2, str5, i3, str6, str7, iIntValue, iOrdinal, c989680bkh2, zBooleanValue, numValueOf.intValue(), this.a.getPageType(), "");
            boolean z3 = C962600b31.LIZ;
            if (C962600b31.LIZ(this.a.getPageType())) {
                NearbyDiamondVM nearbyDiamondVM3 = this.N;
                if (nearbyDiamondVM3 != null) {
                    nearbyDiamondVM3.bl1(c993750brG, this.a);
                }
            } else {
                NearbyDiamondVM nearbyDiamondVM4 = this.N;
                if (nearbyDiamondVM4 != null) {
                    nearbyDiamondVM4.al1(c993750brG, this.a, false);
                }
            }
        }
        if (interfaceC989220bjx != null && (nearbyDiamondVM = this.N) != null) {
            ((ArrayList) nearbyDiamondVM.a).remove(interfaceC989220bjx);
            C1009660cGv.LIZJ(interfaceC989220bjx);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ad  */
    @Override // X.InterfaceC972370bIm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJZI(X.C973590bKk<X.C979940bUz> r31, kotlin.coroutines.CoroutineContext r32, kotlin.coroutines.Continuation<? super X.C988960bjX> r33) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.LJJJJZI(X.0bKk, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final C994360bsF LJIILIIL(JSONObject jSONObject, boolean z, int i, Function1<? super C987780bhd, Unit> function1) {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        View viewHh0;
        View viewRealView;
        View viewFindViewByName;
        LynxView lynxView;
        IKitViewService kitView;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("anchor_view_name");
            int iOptInt4 = jSONObject.optInt("card_type");
            String strOptString2 = jSONObject.optString("view_id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("y_offset");
            } else {
                iOptInt = 0;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject2 != null) {
                iOptInt2 = jSONObjectOptJSONObject2.optInt("x_radius");
            } else {
                iOptInt2 = 0;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("dialog_props");
            if (jSONObjectOptJSONObject3 != null) {
                iOptInt3 = jSONObjectOptJSONObject3.optInt("y_radius");
            } else {
                iOptInt3 = 0;
            }
            String strOptString3 = jSONObject.optString("icon_name");
            SharkContainerView sharkContainerView = this.T;
            if (sharkContainerView != null) {
                viewHh0 = sharkContainerView.Hh0(iOptInt4);
            } else {
                viewHh0 = null;
            }
            if (!(viewHh0 instanceof BulletContainerView)) {
                viewHh0 = null;
            }
            BulletCardView bulletCardView = (BulletCardView) viewHh0;
            if (bulletCardView != null && (kitView = bulletCardView.getKitView()) != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                viewFindViewByName = lynxView.findViewByName(strOptString);
            } else {
                viewFindViewByName = null;
            }
            DiamondPositionComponent diamondPositionComponent = this.f8735X;
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString3);
            diamondPositionComponent.LIZJ(new C987770bhc(iOptInt4, iOptInt, iOptInt2, iOptInt3, strOptString2, strOptString, strOptString3));
            if (viewFindViewByName != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByName, iArr);
                if (i <= 0) {
                    i = C0WTV.LIZ(this.E.getContext());
                }
                C994360bsF c994360bsF = new C994360bsF(strOptString2, Integer.valueOf((((ScreenUtils.getScreenHeight(this.E.getContext()) - i) - iArr[1]) - viewFindViewByName.getHeight()) - DuxUnitExtensionKt.dp2px(iOptInt)), Integer.valueOf(iArr[0] + (viewFindViewByName.getWidth() / 2)), Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[0] + viewFindViewByName.getWidth()), Integer.valueOf(iArr[1] + viewFindViewByName.getHeight()), Integer.valueOf(DuxUnitExtensionKt.dp2px(iOptInt2)), Integer.valueOf(DuxUnitExtensionKt.dp2px(iOptInt3)));
                if (NearbyHalfFmpOptV2.LIZ() && z) {
                    String strOptString4 = jSONObject.optString("group_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    c994360bsF = c994360bsF;
                    C987780bhd c987780bhd = new C987780bhd(c994360bsF, iOptInt, iOptInt2, iOptInt3, strOptString, strOptString4);
                    if (function1 != null) {
                        function1.invoke(c987780bhd);
                    } else {
                        DiamondPropsCacheData diamondPropsCacheDataLIZLLL = LIZLLL(c987780bhd);
                        if (diamondPropsCacheDataLIZLLL != null) {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbyC2Diamond$cacheDiamondInfo$1(this, diamondPropsCacheDataLIZLLL, null), 2, null);
                            return c994360bsF;
                        }
                    }
                }
                return c994360bsF;
            }
            return null;
        }
        return null;
    }

    public static void LJJII(String str, String str2, int i, int i2, int i3, Integer num, Boolean bool, Boolean bool2) {
        String string;
        String string2;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("card_name", str);
        pairArr[1] = TuplesKt.to("error_reason", str2);
        pairArr[2] = TuplesKt.to("expected_value", String.valueOf(i));
        pairArr[3] = TuplesKt.to("calculate_vale", String.valueOf(i2));
        pairArr[4] = TuplesKt.to("actual_value", String.valueOf(i3));
        String string3 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[5] = TuplesKt.to("anim_update_count", string);
        if (bool != null) {
            string2 = bool.toString();
        } else {
            string2 = null;
        }
        pairArr[6] = TuplesKt.to("update_value_right", string2);
        if (bool2 != null) {
            string3 = bool2.toString();
        }
        pairArr[7] = TuplesKt.to("update_view_detached", string3);
        C1002310c54.LIZJ("diamond_card_height_exception", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
