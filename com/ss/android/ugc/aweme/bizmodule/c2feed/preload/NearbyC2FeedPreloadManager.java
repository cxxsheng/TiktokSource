package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import X.C0G0D;
import X.C1002310c54;
import X.C1003980c7l;
import X.C1972707hK;
import X.C972830bJW;
import X.C975320bNX;
import X.C975700bO9;
import X.C975740bOD;
import X.C975850bOO;
import X.C975870bOQ;
import X.C975910bOU;
import X.C976390bPG;
import X.C979750bUg;
import X.C982530bZA;
import X.C989900bl3;
import X.C993910brW;
import X.C996910bwM;
import Y.AActionS586S0100000_23;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2DiamondRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2ResourceRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreloadUpdateAwemeSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyMultiTabCacheExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.NearbyDualFeedApi;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2FeedPreloadManager implements IAccountService.ILoginOrLogoutListener {

    /* renamed from: O, reason: collision with root package name */
    public static final C972830bJW<NearbyC2FeedPreloadManager> f8721O = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(131));
    public long A;
    public String B;
    public String C;
    public String D;
    public String E;
    public boolean F;
    public Disposable G;
    public Disposable H;
    public volatile boolean I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f8722J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final NearbyPageType a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f8723m;
    public volatile boolean n;
    public volatile String o;
    public volatile boolean p;
    public volatile boolean q;
    public volatile NearbyFeedItemList r;
    public volatile C975320bNX s;

    /* renamed from: t, reason: collision with root package name */
    public volatile List<GuessLikeNode> f8724t;
    public volatile boolean u;
    public final ConcurrentHashSet<String> v;
    public String w;
    public volatile NearbySettingResponse x;
    public boolean y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyC2FeedPreloadManager";
    }

    public final C982530bZA LJ() {
        return (C982530bZA) this.c.getValue();
    }

    public final boolean LJFF() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void LIZ() {
        this.y = false;
        this.z = false;
        this.A = 0L;
        this.r = null;
        this.v.clear();
        this.x = null;
        this.M = false;
        this.N = false;
        this.j = false;
    }

    public final void LIZJ() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bZ9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ObservableSource map;
                final int i;
                Boolean boolValueOf;
                String str;
                Observable observableJust;
                Disposable disposable;
                boolean z;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManager;
                List<C976630bPe> diamondCardList;
                Object objCreateFailure;
                LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ;
                int size;
                int size2;
                Unit unit;
                List<NearbyC2DynamicCard> dynamicCardList;
                List<Aweme> items;
                List<NearbyC2DynamicCard> dynamicCardList2;
                List<Aweme> items2;
                FeedTabConfig feedTabConfig;
                C982530bZA c982530bZALJ = this.a.LJ();
                Observable<NearbySettingResponse> observableFetchNearbySetting = null;
                if (c982530bZALJ.LIZJ && !c982530bZALJ.LJIIJJI) {
                    c982530bZALJ.LJII = c982530bZALJ.LJIIL.getBoolean("is_cache_feed", false);
                    c982530bZALJ.LJIIIIZZ = c982530bZALJ.LJIIL.getBoolean("is_cache_diamond", false);
                    boolean z2 = c982530bZALJ.LJIIL.getBoolean("is_cache_saas_feed", false);
                    c982530bZALJ.LJIIJ = z2;
                    if ((!c982530bZALJ.LJII && !c982530bZALJ.LJIIIIZZ && !z2) || C988360biZ.LIZJ(NearbyPageType.TAB_NEARBY)) {
                        c982530bZALJ.LJIIJJI = true;
                    } else {
                        c982530bZALJ.LJIIIZ = c982530bZALJ.LJIIL.getLong("cache_time", 0L);
                        c982530bZALJ.LJ = c982530bZALJ.LJIIL.getString("city_code", "");
                        String string = c982530bZALJ.LJIIL.getString("user_id", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c982530bZALJ.LJI = string;
                        c982530bZALJ.LJFF = c982530bZALJ.LJIIL.getBoolean("permission", false);
                        if (c982530bZALJ.LJ()) {
                            c982530bZALJ.LJIIIIZZ = false;
                            c982530bZALJ.LJII = false;
                            c982530bZALJ.LJIIJ = false;
                            c982530bZALJ.LJIIJJI = true;
                            c982530bZALJ.LJIJ = "time out";
                        } else {
                            try {
                                c982530bZALJ.LJIILIIL = (NearbyFeedItemList) GsonUtil.fromJson(c982530bZALJ.LJIIL.getString("feed_cache_data", ""), NearbyFeedItemList.class);
                                NearbyFeedItemList nearbyFeedItemList = c982530bZALJ.LJIILIIL;
                                if (nearbyFeedItemList != null) {
                                    diamondCardList = nearbyFeedItemList.getDiamondCardList();
                                } else {
                                    diamondCardList = null;
                                }
                                c982530bZALJ.LJIILJJIL = diamondCardList;
                                if (NearbyMultiTabCacheExp.LIZ()) {
                                    NearbyFeedItemList nearbyFeedItemList2 = c982530bZALJ.LJIILIIL;
                                    if (nearbyFeedItemList2 != null) {
                                        feedTabConfig = nearbyFeedItemList2.getFeedTabConfig();
                                    } else {
                                        feedTabConfig = null;
                                    }
                                    c982530bZALJ.LJIILL = feedTabConfig;
                                }
                                c982530bZALJ.LJIILLIIL = (NearbySettingResponse) GsonUtil.fromJson(c982530bZALJ.LJIIL.getString("setting_response", ""), NearbySettingResponse.class);
                                c982530bZALJ.LJIIZILJ = (C975320bNX) GsonUtil.fromJson(c982530bZALJ.LJIIL.getString("saas_feed_cache_data", ""), C975320bNX.class);
                                if (c982530bZALJ.LJIIZILJ == null) {
                                    c982530bZALJ.LJIIJ = false;
                                } else {
                                    try {
                                        C975320bNX c975320bNX = c982530bZALJ.LJIIZILJ;
                                        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
                                        String strLIZIZ = GuessLikePerfManager.LIZIZ();
                                        if (strLIZIZ != null) {
                                            C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                                            LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ2 = C973450bKW.LIZ(strLIZIZ);
                                            if (lifeMallPreloadCoverExpLIZ2 != null && lifeMallPreloadCoverExpLIZ2.LIZ() && (lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(strLIZIZ)) != null) {
                                                lifeMallPreloadCoverExpLIZ.LIZJ(c975320bNX, true, false);
                                            }
                                            objCreateFailure = Unit.INSTANCE;
                                        } else {
                                            objCreateFailure = null;
                                        }
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea6", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Result.m1865boximpl(objCreateFailure);
                                }
                                NearbyFeedItemList nearbyFeedItemList3 = c982530bZALJ.LJIILIIL;
                                if (nearbyFeedItemList3 != null && (items2 = nearbyFeedItemList3.getItems()) != null) {
                                    size = items2.size();
                                } else {
                                    size = 0;
                                }
                                NearbyFeedItemList nearbyFeedItemList4 = c982530bZALJ.LJIILIIL;
                                if (nearbyFeedItemList4 != null && (dynamicCardList2 = nearbyFeedItemList4.getDynamicCardList()) != null) {
                                    size2 = dynamicCardList2.size();
                                } else {
                                    size2 = 0;
                                }
                                if (size + size2 < 4) {
                                    c982530bZALJ.LJII = false;
                                    c982530bZALJ.LJIIJJI = true;
                                    c982530bZALJ.LJIJ = "for list length";
                                } else {
                                    NearbyFeedItemList nearbyFeedItemList5 = c982530bZALJ.LJIILIIL;
                                    if (nearbyFeedItemList5 != null && (items = nearbyFeedItemList5.getItems()) != null) {
                                        for (Aweme aweme : items) {
                                            if (aweme != null) {
                                                C996910bwM.LIZIZ(aweme);
                                                AwemeService.LJIJI().LLIIIZ(aweme);
                                            }
                                        }
                                    }
                                    try {
                                        NearbyFeedItemList nearbyFeedItemList6 = c982530bZALJ.LJIILIIL;
                                        if (nearbyFeedItemList6 != null && (dynamicCardList = nearbyFeedItemList6.getDynamicCardList()) != null) {
                                            Iterator<T> it = dynamicCardList.iterator();
                                            while (it.hasNext()) {
                                                C996910bwM.LIZJ((NearbyC2DynamicCard) it.next(), false);
                                            }
                                            unit = Unit.INSTANCE;
                                        } else {
                                            unit = null;
                                        }
                                        Result.m1866constructorimpl(unit);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.c2.pre1.nea6", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    c982530bZALJ.LJIIJJI = true;
                                }
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.bi.c2.pre1.nea6", "ana1ca", "java/lang/Throwable", ProfileManager.VERSION);
                                if (c982530bZALJ.LJIILLIIL == null) {
                                    c982530bZALJ.LJIIIIZZ = false;
                                }
                                if (c982530bZALJ.LJIILIIL == null) {
                                    c982530bZALJ.LJII = false;
                                }
                                if (c982530bZALJ.LJIIZILJ == null) {
                                    c982530bZALJ.LJIIJ = false;
                                }
                                c982530bZALJ.LJIIJJI = true;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("for local data err:");
                                sb.append(th3.getMessage());
                                c982530bZALJ.LJIJ = StringBuilderCache.release(sb);
                            }
                        }
                    }
                }
                C982530bZA c982530bZALJ2 = this.a.LJ();
                NearbyC2FeedCacheManager nearbyC2FeedCacheManager2 = c982530bZALJ2.LJIJJ;
                if (nearbyC2FeedCacheManager2 != null && ((Boolean) nearbyC2FeedCacheManager2.LJFF.getValue()).booleanValue() && (nearbyC2FeedCacheManager = c982530bZALJ2.LJIJJ) != null && nearbyC2FeedCacheManager.LJI()) {
                    return;
                }
                if (c982530bZALJ2.LIZJ && c982530bZALJ2.LJII && TextUtils.equals(C1006140cBF.LIZJ(), c982530bZALJ2.LJ) && c982530bZALJ2.LJFF == SimpleLocationHelper.Companion.isLocationEnabled() && TextUtils.equals(AccountProxyService.userService().getCurUserId(), c982530bZALJ2.LJI)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - c982530bZALJ2.LJIIIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isNeedUpdateTimeAllow cacheTime ");
                    if (jCurrentTimeMillis > c982530bZALJ2.LIZIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    sb2.append(": ");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append(" start time: ");
                    sb2.append(c982530bZALJ2.LJIIIZ);
                    StringBuilderCache.release(sb2);
                    if (jCurrentTimeMillis <= c982530bZALJ2.LIZIZ) {
                        return;
                    }
                }
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager = this.a;
                if (nearbyC2FeedPreloadManager.n || !AccountProxyService.userService().isLogin() || !nearbyC2FeedPreloadManager.I || !MainPageExperimentServiceImpl.LJI().LJFF()) {
                    return;
                }
                String str2 = nearbyC2FeedPreloadManager.B;
                if (str2 != null && str2.length() != 0) {
                    if (C988360biZ.LIZJ(nearbyC2FeedPreloadManager.a)) {
                        nearbyC2FeedPreloadManager.LJIIJ("nearby already create", null, false);
                        return;
                    }
                    final NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager2 = this.a;
                    Disposable disposable2 = nearbyC2FeedPreloadManager2.H;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = nearbyC2FeedPreloadManager2.H) != null) {
                        disposable.dispose();
                    }
                    nearbyC2FeedPreloadManager2.LIZ();
                    nearbyC2FeedPreloadManager2.F = SimpleLocationHelper.Companion.isLocationEnabled();
                    NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
                    NearbyPageType nearbyPageType = nearbyC2FeedPreloadManager2.a;
                    nearbyExtensionUtils.getClass();
                    if (NearbyExtensionUtils.LJIILJJIL(nearbyPageType) && C974780bMf.LIZ) {
                        nearbyC2FeedPreloadManager2.w = nearbyC2FeedPreloadManager2.LIZLLL();
                        map = new NearbyC2HomepageRepository(nearbyC2FeedPreloadManager2.a).LJII(nearbyC2FeedPreloadManager2.LIZIZ(), new C976460bPN(0), true).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(nearbyC2FeedPreloadManager2, 252), 8));
                        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                    } else {
                        NearbyPageType nearbyPageType2 = nearbyC2FeedPreloadManager2.a;
                        if (nearbyPageType2 != NearbyPageType.TAB_GROUP_BUY && nearbyPageType2 != NearbyPageType.PAGE_GROUP_BUY) {
                            NearbyDualFeedNetRetryInterceptor nearbyDualFeedNetRetryInterceptor = NearbyDualFeedApi.LIZ;
                            map = C976730bPo.LIZ().fetchNearbyFeed(1, nearbyC2FeedPreloadManager2.F ? 1 : 0, 0, 8, null, null, nearbyC2FeedPreloadManager2.B, nearbyC2FeedPreloadManager2.C, null, null, null, 0, C1004010c7o.LIZIZ(), NearbyAppSessionManager.LIZ(), C976400bPH.LIZJ(), C976400bPH.LIZIZ(), 0, "", nearbyC2FeedPreloadManager2.LJ().LIZJ ? 1 : 0, 0, null, "{}", null);
                        } else {
                            nearbyC2FeedPreloadManager2.w = nearbyC2FeedPreloadManager2.LIZLLL();
                            map = new NearbyC2HomepageRepository(nearbyC2FeedPreloadManager2.a).LJII(nearbyC2FeedPreloadManager2.LIZIZ(), new C976460bPN(0), true).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(nearbyC2FeedPreloadManager2, 251), 8));
                            Intrinsics.checkNotNull(map);
                        }
                    }
                    NearbyPageType nearbyPageType3 = nearbyC2FeedPreloadManager2.a;
                    NearbySettingApi.RetrofitApi retrofitApi = NearbySettingApi.LIZ;
                    if (C20741315zE.LIZ(nearbyPageType3)) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    final InterfaceC994440bsN interfaceC994440bsNLIZIZ = C1002590c5W.LIZIZ(nearbyC2FeedPreloadManager2.a);
                    C976390bPG c976390bPG = NearbyPageConfig.Companion;
                    NearbyPageType nearbyPageType4 = nearbyC2FeedPreloadManager2.a;
                    c976390bPG.getClass();
                    NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType4);
                    if (nearbyPageConfigLIZ != null) {
                        boolValueOf = Boolean.valueOf(nearbyPageConfigLIZ.needRequestDiamond());
                    } else {
                        boolValueOf = null;
                    }
                    boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, true);
                    final boolean zZ7 = C2401111IsM.LIZIZ.z7();
                    String str3 = nearbyC2FeedPreloadManager2.C;
                    if (str3 != null && str3.length() != 0) {
                        str = nearbyC2FeedPreloadManager2.C;
                    } else {
                        str = nearbyC2FeedPreloadManager2.D;
                    }
                    if (zLIZLLL) {
                        final String str4 = str;
                        C993910brW c993910brWLIZ = C993920brX.LIZ(new Function1<C993910brW, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager$startRequest$setting$nearbySettingRequestParam$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C993910brW c993910brW) {
                                String strDiamondTransParam;
                                C993910brW build = c993910brW;
                                Intrinsics.checkNotNullParameter(build, "$this$build");
                                build.LJI(nearbyC2FeedPreloadManager2.B);
                                build.LJJIIJ(NearbySettingApi.LIZIZ(nearbyC2FeedPreloadManager2.a));
                                build.LJIIJ(i);
                                build.LJIJJLI(NearbyUtils.LIZIZ());
                                build.LJII(true);
                                build.LJIJJ(NearbyFeedStyle.DUAL.ordinal());
                                build.LJ(false);
                                build.LIZLLL(false);
                                build.LJIIL(interfaceC994440bsNLIZIZ.LJ());
                                build.LJIL(C979750bUg.LJI(nearbyC2FeedPreloadManager2.a));
                                C976390bPG c976390bPG2 = NearbyPageConfig.Companion;
                                NearbyPageType nearbyPageType5 = nearbyC2FeedPreloadManager2.a;
                                c976390bPG2.getClass();
                                NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(nearbyPageType5);
                                if (nearbyPageConfigLIZ2 != null) {
                                    strDiamondTransParam = nearbyPageConfigLIZ2.diamondTransParam();
                                } else {
                                    strDiamondTransParam = null;
                                }
                                if (strDiamondTransParam == null) {
                                    strDiamondTransParam = "";
                                }
                                build.LJJIJ(strDiamondTransParam);
                                build.LJIILLIIL(zZ7 ? 1 : 0);
                                build.LJIIJJI(str4);
                                return Unit.INSTANCE;
                            }
                        });
                        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_DIAMOND);
                        if (mapLIZ == null) {
                            mapLIZ = new LinkedHashMap<>();
                        }
                        observableFetchNearbySetting = NearbySettingApi.LIZIZ.fetchNearbySetting(c993910brWLIZ.LJJIJIIJI(), mapLIZ);
                    }
                    nearbyC2FeedPreloadManager2.E = nearbyC2FeedPreloadManager2.B;
                    if (nearbyC2FeedPreloadManager2.LJFF()) {
                        if (observableFetchNearbySetting != null) {
                            observableJust = Observable.mergeDelayError(map, observableFetchNearbySetting);
                        } else {
                            observableJust = Observable.just(map);
                        }
                        observableJust.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnDispose(new AActionS586S0100000_23(nearbyC2FeedPreloadManager2, 3)).subscribe(new Observer<Object>() { // from class: X.0bZ8
                            @Override // io.reactivex.Observer
                            public final void onComplete() throws JSONException {
                                List<C976630bPe> diamondCardList2;
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager3 = nearbyC2FeedPreloadManager2;
                                FeedTabConfig feedTabConfig2 = null;
                                if (nearbyC2FeedPreloadManager3.y) {
                                    if (nearbyC2FeedPreloadManager3.z) {
                                        nearbyC2FeedPreloadManager3.o = "";
                                        NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager4 = nearbyC2FeedPreloadManager2;
                                        nearbyC2FeedPreloadManager4.LJIIJ(null, nearbyC2FeedPreloadManager4.B, true);
                                    }
                                } else {
                                    nearbyC2FeedPreloadManager3.LJIIJ("fetch feed error item empty ", nearbyC2FeedPreloadManager3.B, false);
                                }
                                C982530bZA c982530bZALJ3 = nearbyC2FeedPreloadManager2.LJ();
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager5 = nearbyC2FeedPreloadManager2;
                                String str5 = nearbyC2FeedPreloadManager5.E;
                                NearbyFeedItemList nearbyFeedItemList7 = nearbyC2FeedPreloadManager5.r;
                                if (c982530bZALJ3.LIZJ && str5 != null && str5.length() != 0) {
                                    c982530bZALJ3.LJII = true;
                                    c982530bZALJ3.LJIILIIL = nearbyFeedItemList7;
                                    if (nearbyFeedItemList7 != null) {
                                        diamondCardList2 = nearbyFeedItemList7.getDiamondCardList();
                                    } else {
                                        diamondCardList2 = null;
                                    }
                                    c982530bZALJ3.LJIILJJIL = diamondCardList2;
                                    if (NearbyMultiTabCacheExp.LIZ()) {
                                        if (nearbyFeedItemList7 != null) {
                                            feedTabConfig2 = nearbyFeedItemList7.getFeedTabConfig();
                                        }
                                        c982530bZALJ3.LJIILL = feedTabConfig2;
                                    }
                                    c982530bZALJ3.LJ = str5;
                                    c982530bZALJ3.LJIIIZ = System.currentTimeMillis();
                                    c982530bZALJ3.LJFF = SimpleLocationHelper.Companion.isLocationEnabled();
                                    String curUserId = AccountProxyService.userService().getCurUserId();
                                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                                    c982530bZALJ3.LJI = curUserId;
                                    c982530bZALJ3.LJIIL.storeLong("cache_time", c982530bZALJ3.LJIIIZ);
                                    c982530bZALJ3.LJIIL.storeBoolean("permission", c982530bZALJ3.LJFF);
                                    c982530bZALJ3.LJIIL.storeString("city_code", str5);
                                    c982530bZALJ3.LJIIL.storeString("user_id", c982530bZALJ3.LJI);
                                    try {
                                        c982530bZALJ3.LJIIL.storeString("feed_cache_data", GsonUtil.toJson(nearbyFeedItemList7));
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.bi.c2.pre1.nea6", "cac2fed", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    c982530bZALJ3.LJIIL.storeBoolean("is_cache_feed", true);
                                }
                                C982530bZA c982530bZALJ4 = nearbyC2FeedPreloadManager2.LJ();
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager6 = nearbyC2FeedPreloadManager2;
                                String str6 = nearbyC2FeedPreloadManager6.E;
                                NearbySettingResponse nearbySettingResponse = nearbyC2FeedPreloadManager6.x;
                                if (c982530bZALJ4.LIZJ && str6 != null && str6.length() != 0) {
                                    String json = GsonUtil.toJson(nearbySettingResponse);
                                    c982530bZALJ4.LJIIIIZZ = true;
                                    c982530bZALJ4.LJIILLIIL = nearbySettingResponse;
                                    c982530bZALJ4.LJIIL.storeString("setting_response", json);
                                    c982530bZALJ4.LJIIL.storeBoolean("is_cache_diamond", true);
                                }
                                C982530bZA c982530bZALJ5 = nearbyC2FeedPreloadManager2.LJ();
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager7 = nearbyC2FeedPreloadManager2;
                                String str7 = nearbyC2FeedPreloadManager7.E;
                                C975320bNX c975320bNX2 = nearbyC2FeedPreloadManager7.s;
                                if (c982530bZALJ5.LIZJ && str7 != null && str7.length() != 0 && c975320bNX2 != null) {
                                    c982530bZALJ5.LJIIJ = true;
                                    c982530bZALJ5.LJIIZILJ = c975320bNX2;
                                    c982530bZALJ5.LJIIL.storeString("saas_feed_cache_data", GsonUtil.toJson(c975320bNX2));
                                    c982530bZALJ5.LJIIL.storeBoolean("is_cache_saas_feed", true);
                                }
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable disposable3) {
                                Intrinsics.checkNotNullParameter(disposable3, "disposable");
                                nearbyC2FeedPreloadManager2.H = disposable3;
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable error) throws JSONException {
                                Intrinsics.checkNotNullParameter(error, "error");
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager3 = nearbyC2FeedPreloadManager2;
                                if (!nearbyC2FeedPreloadManager3.y) {
                                    if (!nearbyC2FeedPreloadManager3.z) {
                                        nearbyC2FeedPreloadManager3.LJIIJ("fetch all error: ", nearbyC2FeedPreloadManager3.B, false);
                                        return;
                                    } else {
                                        nearbyC2FeedPreloadManager3.LJIIJ("fetch feed error: ", nearbyC2FeedPreloadManager3.B, false);
                                        return;
                                    }
                                }
                                if (nearbyC2FeedPreloadManager3.z) {
                                    return;
                                }
                                nearbyC2FeedPreloadManager3.LJIIJ("fetch setting error: ", nearbyC2FeedPreloadManager3.B, false);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
                            /* JADX WARN: Removed duplicated region for block: B:64:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
                            @Override // io.reactivex.Observer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onNext(java.lang.Object r13) {
                                /*
                                    Method dump skipped, instructions count: 273
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C982510bZ8.onNext(java.lang.Object):void");
                            }
                        });
                    }
                    if (((Boolean) nearbyC2FeedPreloadManager2.g.getValue()).booleanValue() && observableFetchNearbySetting != null) {
                        observableFetchNearbySetting.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnDispose(new AActionS586S0100000_23(nearbyC2FeedPreloadManager2, 4)).subscribe(new Observer<NearbySettingResponse>() { // from class: X.0bZB
                            @Override // io.reactivex.Observer
                            public final void onComplete() throws JSONException {
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager3 = nearbyC2FeedPreloadManager2;
                                if (nearbyC2FeedPreloadManager3.z) {
                                    nearbyC2FeedPreloadManager3.getClass();
                                    nearbyC2FeedPreloadManager3.o = "";
                                    NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager4 = nearbyC2FeedPreloadManager2;
                                    nearbyC2FeedPreloadManager4.LJIIJ(null, nearbyC2FeedPreloadManager4.B, true);
                                }
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable error) throws JSONException {
                                Intrinsics.checkNotNullParameter(error, "error");
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager3 = nearbyC2FeedPreloadManager2;
                                nearbyC2FeedPreloadManager3.LJIIJ("fetch setting error: ", nearbyC2FeedPreloadManager3.B, false);
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable disposable3) {
                                Intrinsics.checkNotNullParameter(disposable3, "disposable");
                                nearbyC2FeedPreloadManager2.H = disposable3;
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(NearbySettingResponse nearbySettingResponse) {
                                NearbySettingResponse resp = nearbySettingResponse;
                                Intrinsics.checkNotNullParameter(resp, "resp");
                                resp.isPreload = true;
                                nearbyC2FeedPreloadManager2.x = resp;
                                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager3 = nearbyC2FeedPreloadManager2;
                                nearbyC2FeedPreloadManager3.z = true;
                                nearbyC2FeedPreloadManager3.A = System.currentTimeMillis();
                            }
                        });
                    }
                    if (nearbyC2FeedPreloadManager2.K) {
                        return;
                    }
                    nearbyC2FeedPreloadManager2.K = true;
                    AccountProxyService.get().addLoginOrLogoutListener(nearbyC2FeedPreloadManager2);
                    nearbyC2FeedPreloadManager2.G = C982570bZE.LIZ.LIZ.hide().subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(nearbyC2FeedPreloadManager2, 249), 28), new AConsumerS110S0100000_23((Function1) AFLambdaS362S0000000_9.get$arr$(73), 28));
                    return;
                }
                nearbyC2FeedPreloadManager.LJIIJ("current city null", null, false);
            }
        }, ABManager.getInstance().getLongValue(true, "nearby_feed_preload_delay_time", 31744, 0L), TimeUnit.MILLISECONDS);
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strHexDigest);
        return strHexDigest;
    }

    public final C975700bO9 LIZIZ() {
        HomepageRefreshParams homepageRefreshParams = new HomepageRefreshParams(CollectionsKt__CollectionsKt.arrayListOf(0), 8, null, null, null, null);
        C975740bOD c975740bOD = NearbyC2CommonRequestParams.Companion;
        ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23(this, homepageRefreshParams, 34);
        c975740bOD.getClass();
        NearbyC2CommonRequestParams nearbyC2CommonRequestParamsLIZ = C975740bOD.LIZ(aLambdaS496S0200000_23);
        C975850bOO c975850bOO = NearbyC2DiamondRequestParams.Companion;
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(132);
        c975850bOO.getClass();
        NearbyC2DiamondRequestParams nearbyC2DiamondRequestParamsLIZ = C975850bOO.LIZ(aFLambdaS381S0000000_23);
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 250);
        C975910bOU c975910bOU = new C975910bOU();
        aLambdaS907S0100000_23.invoke(c975910bOU);
        C975870bOQ c975870bOQ = NearbyC2ResourceRequestParams.Companion;
        AFLambdaS381S0000000_23 aFLambdaS381S0000000_232 = AFLambdaS381S0000000_23.get$arr$(133);
        c975870bOQ.getClass();
        return new C975700bO9(homepageRefreshParams, nearbyC2CommonRequestParamsLIZ, nearbyC2DiamondRequestParamsLIZ, c975910bOU, C975870bOQ.LIZ(aFLambdaS381S0000000_232), null);
    }

    public final boolean LJIIIIZZ() {
        if (!C989900bl3.LJIILJJIL(this.a)) {
            Keva keva = C1003980c7l.LIZ;
            if (!C1003980c7l.LJIIL(this.a)) {
                if (!LJFF()) {
                    return false;
                }
                NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.a);
                if (nearbyUndertakePerfOptManagerLIZ != null && nearbyUndertakePerfOptManagerLIZ.LJIIJ()) {
                    this.o = "half page disable use cache";
                    return false;
                }
                if (this.j && ((Boolean) this.i.getValue()).booleanValue()) {
                    return false;
                }
                if (this.N) {
                    return this.M;
                }
                boolean zLJIIIZ = LJIIIZ();
                this.M = zLJIIIZ;
                this.N = true;
                return zLJIIIZ;
            }
        }
        this.o = "for insert aweme";
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        if ((r1 + r0) < 5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0051, code lost:
    
        if (r7.o.length() != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
    
        r7.o = "for invalid response";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0055, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0078, code lost:
    
        if ((r1 + r0) < 4) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ() {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager.LJIIIZ():boolean");
    }

    public final boolean LJII(boolean z) {
        if (!LJFF()) {
            return false;
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.a);
        int i = 1;
        if (nearbyUndertakePerfOptManagerLIZ != null && nearbyUndertakePerfOptManagerLIZ.LJIIJ()) {
            return false;
        }
        C982530bZA c982530bZALJ = LJ();
        if (z) {
            i = 3;
        }
        return c982530bZALJ.LIZLLL(i);
    }

    public NearbyC2FeedPreloadManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = pageType;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 227));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 226));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 233));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 228));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 231));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 230));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 232));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 229));
        this.o = "";
        this.v = new ConcurrentHashSet<>();
        this.w = "";
    }

    public final void LJI(NearbyFeedItemList nearbyFeedItemList) {
        List<NearbyC2DynamicCard> dynamicCardList;
        ArrayList arrayList;
        Unit unit = null;
        try {
            List<Aweme> items = nearbyFeedItemList.getItems();
            if (items != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) items, (Function1) AFLambdaS381S0000000_23.get$arr$(134));
            }
            List<NearbyC2DynamicCard> dynamicCardList2 = nearbyFeedItemList.getDynamicCardList();
            if (dynamicCardList2 != null) {
                arrayList = new ArrayList();
                for (Object obj : dynamicCardList2) {
                    if (!((NearbyC2DynamicCard) obj).getCacheDisable()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            nearbyFeedItemList.setDynamicCardList(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.pre1.nea15", "deldis4ca", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("NearbyC2FeedPreload", "deleteDisableCache error " + e.getMessage());
        }
        if (C0G0D.LIZIZ(nearbyFeedItemList.getItems()).size() > 0 || ((dynamicCardList = nearbyFeedItemList.getDynamicCardList()) != null && dynamicCardList.size() > 0)) {
            this.v.clear();
            String requestId = nearbyFeedItemList.getRequestId();
            if (requestId == null || requestId.length() == 0) {
                Extra extra = nearbyFeedItemList.getExtra();
                if (extra != null) {
                    requestId = extra.LIZIZ();
                } else {
                    requestId = null;
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(requestId)) {
                C1972707hK.LIZ.LJII(nearbyFeedItemList.getLogPb(), requestId);
                List<Aweme> items2 = nearbyFeedItemList.getItems();
                if (items2 != null && items2.size() != 0) {
                    int size = items2.size();
                    for (int i = 0; i < size; i++) {
                        Aweme awemeLLIIIZ = items2.get(i);
                        if (awemeLLIIIZ != null) {
                            awemeLLIIIZ.setRequestId(requestId);
                            if (((Boolean) NearbyC2PreloadUpdateAwemeSetting.LIZ.getValue()).booleanValue()) {
                                awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ);
                                if (awemeLLIIIZ == null) {
                                }
                            } else {
                                AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ);
                            }
                            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(awemeLLIIIZ.getAid());
                            sb.append(7);
                            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                            items2.set(i, awemeLLIIIZ);
                        }
                    }
                }
            }
            List<Aweme> items3 = nearbyFeedItemList.getItems();
            if (items3 != null) {
                for (Aweme aweme : items3) {
                    aweme.nearbyVideoType = 1;
                    ConcurrentHashSet<String> concurrentHashSet = this.v;
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    concurrentHashSet.add(aid);
                    Intrinsics.checkNotNull(aweme);
                    C996910bwM.LIZIZ(aweme);
                }
            }
            try {
                List<NearbyC2DynamicCard> dynamicCardList3 = nearbyFeedItemList.getDynamicCardList();
                if (dynamicCardList3 != null) {
                    Iterator<T> it = dynamicCardList3.iterator();
                    while (it.hasNext()) {
                        C996910bwM.LIZJ((NearbyC2DynamicCard) it.next(), false);
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea15", "hferes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.r = nearbyFeedItemList;
            this.A = System.currentTimeMillis();
            this.y = true;
        }
    }

    public final void LJIIJJI(final boolean z, boolean z2) {
        if (StringUtilsKt.isNonNullOrEmpty(LJ().LJIJ)) {
            this.o = LJ().LJIJ;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z2;
        if (LJ().LIZJ && !z) {
            booleanRef.element = true;
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bZ7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager = this.a;
                boolean z3 = z;
                String str2 = nearbyC2FeedPreloadManager.o;
                boolean z4 = booleanRef.element;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", C979750bUg.LJIIJ(nearbyC2FeedPreloadManager.a));
                if (z3) {
                    str2 = "";
                }
                jSONObject.put("false_reason", str2);
                String str3 = ProfileManager.VERSION;
                if (z3) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("has_cache", str);
                jSONObject.put("cache_time", nearbyC2FeedPreloadManager.f8723m);
                jSONObject.put("page_type", C979750bUg.LIZLLL(nearbyC2FeedPreloadManager.a));
                if (z4) {
                    jSONObject.put("cache_type", 3);
                } else {
                    jSONObject.put("cache_type", 1);
                }
                if (!nearbyC2FeedPreloadManager.LJFF()) {
                    str3 = "2";
                }
                jSONObject.put("pre_mode", str3);
                C1002310c54.LIZLLL("nearby_dual_check_cache", jSONObject);
            }
        });
    }

    public final void LJIIJ(String str, String str2, boolean z) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        String str4 = ProfileManager.VERSION;
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        jSONObject.put("result", str3);
        if (str2 != null) {
            jSONObject.put("city_code", str2);
        }
        if (str != null) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        }
        jSONObject.put("page_type", C979750bUg.LIZLLL(this.a));
        if (!LJFF()) {
            str4 = "2";
        }
        jSONObject.put("pre_mode", str4);
        C1002310c54.LIZLLL("nearby_dual_preload_result", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        this.n = true;
    }
}
