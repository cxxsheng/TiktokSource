package com.ss.android.ugc.aweme.following.service;

import X.AbstractC1023460cdB;
import X.AbstractC851310XLa;
import X.AnonymousClass1100;
import X.C00DU;
import X.C01AY;
import X.C08CQ;
import X.C0FWU;
import X.C0KYH;
import X.C0XL1;
import X.C0XLZ;
import X.C1090650eNY;
import X.C10XQ;
import X.C1104720ekF;
import X.C111Q;
import X.C1291404uj;
import X.C1321460kNp;
import X.C1492780oq9;
import X.C1514100pOX;
import X.C19359210hn;
import X.C19459310xw;
import X.C19465710yy;
import X.C19468310zO;
import X.C19471510zu;
import X.C19471610zv;
import X.C194766111t;
import X.C194818113t;
import X.C1G33;
import X.C1GS6;
import X.C2238871CdG;
import X.C2256131DCe;
import X.C285070Aze;
import X.C411070FxO;
import X.C414630G7m;
import X.C520800KNv;
import X.C520810KNw;
import X.C556340Ll7;
import X.C566460M3l;
import X.C8362038j;
import X.C851270XKw;
import X.C968810bD2;
import X.InterfaceC1254860ieP;
import X.InterfaceC19319110bK;
import X.InterfaceC414660G7p;
import X.InterfaceC549780LaX;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.monitor.FollowNetApiLocalTestChecker;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedComponentExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedMobExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadUIExtension;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderPanelFragment;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingCacheManager;
import com.ss.android.ugc.aweme.following.repository.FollowWidgetEventReportApi;
import com.ss.android.ugc.aweme.following.repository.FollowWidgetGuideFreqApi;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.following.ui.FansSubTabRegister;
import com.ss.android.ugc.aweme.following.ui.FollowRelationTabActivity;
import com.ss.android.ugc.aweme.following.ui.RemoveFollowerDialogFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.FansManagerServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.unity3d.player.api.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS36S0000100_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class FollowRelationServiceImpl implements IFollowRelationService {
    public static volatile FollowRelationServiceImpl LIZIZ;
    public final Map<Observer<C0XL1>, C285070Aze<Observer<C0XL1>>> LIZ = new LinkedHashMap();

    public static FollowRelationServiceImpl LJJIJ() {
        if (LIZIZ == null) {
            synchronized (FollowRelationServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FollowRelationServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LIZLLL(BottomSheetDialogFragment fragment, FragmentActivity context, String enterFrom, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC549780LaX LIZ() {
        return new InterfaceC549780LaX() { // from class: X.10zx
            @Override // X.InterfaceC549780LaX
            public final void LIZ() {
            }

            @Override // X.InterfaceC549780LaX
            public final int LIZIZ() {
                return FansSubTabRegister.MINE_FANS_SUB_TAB.getTabType();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final C10XQ LJIIL() {
        return C556340Ll7.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC1254860ieP LJIILJJIL() {
        return new InterfaceC1254860ieP() { // from class: X.0fAu
            @Override // X.InterfaceC1254860ieP
            public final void LIZ() {
            }

            @Override // X.InterfaceC1254860ieP
            public final boolean LIZIZ() {
                Keva keva = C1117110f4E.LIZ;
                return C1117110f4E.LIZ.getBoolean("should_request_show_guide", true);
            }

            @Override // X.InterfaceC1254860ieP
            public final void LIZJ(boolean z) {
                C1117110f4E.LIZ.storeBoolean("should_show_guide_response", z);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IFollowingListUnreadService LJIJI() {
        return C566460M3l.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC414660G7p LJIJJLI() {
        return C414630G7m.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IFansManagerService LJJIFFI() {
        return FansManagerServiceImpl.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIZI() {
        FollowVideoUpdateSettingCacheManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final BaseComponent<ViewModel> LJFF() {
        return new FollowRelationComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Object LJI() {
        return new C0FWU();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IInterceptor LJIILL() {
        return new IInterceptor() { // from class: X.0jw6
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                return Intrinsics.areEqual(host, "fanstar");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                User curUser = AccountProxyService.userService().getCurUser();
                String path = uri.getPath();
                if (path == null) {
                    return false;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
                    path = path.substring(1);
                    Intrinsics.checkNotNullExpressionValue(path, "substring(...)");
                }
                if (Intrinsics.areEqual(path, curUser.getUid()) && !Intrinsics.areEqual(path, "0")) {
                    String queryParameter = uri.getQueryParameter("type");
                    if (queryParameter == null) {
                        queryParameter = "0";
                    }
                    String queryParameter2 = uri.getQueryParameter("extra_previous_page");
                    String str = "";
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    String queryParameter3 = uri.getQueryParameter("extra_previous_page");
                    if (queryParameter3 == null) {
                        queryParameter3 = "";
                    }
                    String queryParameter4 = uri.getQueryParameter("enter_method");
                    if (queryParameter4 != null) {
                        str = queryParameter4;
                    }
                    boolean booleanQueryParameter = uri.getBooleanQueryParameter("push", false);
                    if (Intrinsics.areEqual(queryParameter, "0")) {
                        User curUser2 = AccountProxyService.userService().getCurUser();
                        C1321460kNp.LIZLLL = curUser2;
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//profile/following/relation");
                        smartRouteBuildRoute.withParam("uid", curUser2.getUid());
                        smartRouteBuildRoute.withParam("sec_uid", curUser2.getSecUid());
                        smartRouteBuildRoute.withParam("follow_relation_type", "follower_relation");
                        smartRouteBuildRoute.withParam("self_follower_relation_landing_tab", 2);
                        smartRouteBuildRoute.withParam("request_id", curUser2.getRequestId());
                        smartRouteBuildRoute.withParam("enter_from", queryParameter3);
                        smartRouteBuildRoute.withParam("extra_previous_page", queryParameter2);
                        smartRouteBuildRoute.withParam("previous_page", queryParameter2);
                        smartRouteBuildRoute.withParam("enter_method", str);
                        smartRouteBuildRoute.withParam("push", booleanQueryParameter);
                        smartRouteBuildRoute.withParam("need_right_to_left_enter_anim", true);
                        smartRouteBuildRoute.open();
                        return true;
                    }
                    if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                        User curUser3 = AccountProxyService.userService().getCurUser();
                        C1321460kNp.LIZLLL = curUser3;
                        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//profile/following/relation");
                        smartRouteBuildRoute2.withParam("uid", curUser3.getUid());
                        smartRouteBuildRoute2.withParam("sec_uid", curUser3.getSecUid());
                        smartRouteBuildRoute2.withParam("follow_relation_type", "following_relation");
                        smartRouteBuildRoute2.withParam("request_id", curUser3.getRequestId());
                        smartRouteBuildRoute2.withParam("enter_from", queryParameter3);
                        smartRouteBuildRoute2.withParam("extra_previous_page", queryParameter2);
                        smartRouteBuildRoute2.withParam("previous_page", queryParameter2);
                        smartRouteBuildRoute2.withParam("enter_method", str);
                        smartRouteBuildRoute2.withParam("push", booleanQueryParameter);
                        smartRouteBuildRoute2.withParam("need_right_to_left_enter_anim", true);
                        smartRouteBuildRoute2.open();
                        return true;
                    }
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("curUid=");
                sb.append(curUser.getUid());
                sb.append(", requestUri=");
                sb.append(uri);
                ALog.i("FollowRelationTabInterceptor", StringBuilderCache.release(sb));
                return false;
            }
        };
    }

    public FollowRelationServiceImpl() {
        FollowNetApiLocalTestChecker.a.getClass();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJII() {
        C8362038j.LIZ.storeLong(C8362038j.LIZ("horizontal_follow"), System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final boolean LJIJJ() {
        return !C19471510zu.LIZ.getBoolean("follow_update_reminder_guide", false);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJII() {
        C19471510zu.LIZ.storeBoolean("follow_update_reminder_guide", true);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final boolean LIZIZ() {
        Disposable disposable;
        Disposable disposable2;
        List<User> users;
        List<User> users2;
        if (!C1090650eNY.LIZ || (((disposable = FollowVideoUpdateSettingCacheManager.LIZLLL) != null && !disposable.isDisposed()) || ((disposable2 = FollowVideoUpdateSettingCacheManager.LIZJ) != null && !disposable2.isDisposed()))) {
            return false;
        }
        FollowBellPushListResp followBellPushListResp = FollowVideoUpdateSettingCacheManager.LIZ;
        if (followBellPushListResp == null || (users2 = followBellPushListResp.getUsers()) == null || users2.size() <= 0) {
            FollowBellPushListResp followBellPushListResp2 = FollowVideoUpdateSettingCacheManager.LIZIZ;
            if (followBellPushListResp2 == null || (users = followBellPushListResp2.getUsers()) == null || users.size() <= 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC19319110bK LIZJ() {
        String bindPhone;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (bindPhone = curUser.getBindPhone()) != null && StringsKt__StringsJVMKt.startsWith$default(bindPhone, BuildConfig.VERSION_CODE, false, 2, null) && ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).verifySSOStatus(null, null, null) == 1 && C00DU.LIZ) {
            return new C19359210hn() { // from class: X.10zq
                @Override // X.C19359210hn, X.InterfaceC19319110bK
                public final boolean LJIIZILJ(C19358710hi c19358710hi) {
                    String pageKey;
                    boolean zLJIIZILJ = super.LJIIZILJ(c19358710hi);
                    if (zLJIIZILJ && c19358710hi != null && c19358710hi.LIZJ == 1) {
                        C19471210zr c19471210zr = C19471210zr.LIZIZ;
                        C19471310zs c19471310zs = new C19471310zs();
                        c19471310zs.LIZ.getClass();
                        c19471310zs.LIZ.getClass();
                        c19471310zs.LIZ.getClass();
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            pageKey = currentActivity.getClass().getSimpleName();
                        } else {
                            pageKey = "Unknown";
                        }
                        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
                        c19471310zs.LIZ.getClass();
                        if (c19358710hi.LJIJ <= 0) {
                            C16EP.LIZ(c19358710hi.LJI);
                        }
                        c19471310zs.LIZ.getClass();
                        c19471210zr.captureAppViewAndUpload(c19471310zs.LIZ);
                    }
                    return zLJIIZILJ;
                }

                @Override // X.C19359210hn, X.InterfaceC19319110bK
                public final void LJJJJIZL(JSONObject params, AnonymousClass1105 followUserCallback) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(followUserCallback, "followUserCallback");
                    AnonymousClass1103.LIZ(params, followUserCallback, this);
                }
            };
        }
        return new C19359210hn();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final List<Class<? extends IDLXBridgeMethod>> LJIIJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C0KYH.class, C520810KNw.class, C1514100pOX.class, C520800KNv.class, C1GS6.class, C1G33.class, C1492780oq9.class});
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable LJJIII() {
        FollowWidgetGuideFreqApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FollowWidgetGuideFreqApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return ((FollowWidgetGuideFreqApi) objCreate).getFollowWidgetGuideFreq("follow_widget");
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIJ() {
        Keva keva = C8362038j.LIZ;
        String[] stringArray = keva.getStringArray(C8362038j.LIZ("horizontal_show"), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        if (mutableList.size() >= 5) {
            if (mutableList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new Comparator() { // from class: X.02BZ
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        String str = (String) t2;
                        Intrinsics.checkNotNull(str);
                        Long lValueOf = Long.valueOf(Long.parseLong(str));
                        String str2 = (String) t3;
                        Intrinsics.checkNotNull(str2);
                        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Long.parseLong(str2)));
                    }
                });
            }
            mutableList.remove(0);
        }
        mutableList.add(String.valueOf(System.currentTimeMillis()));
        keva.storeStringArray(C8362038j.LIZ("horizontal_show"), (String[]) mutableList.toArray(new String[0]));
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable LJIILIIL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        FollowWidgetEventReportApi.LIZ.getClass();
        return C411070FxO.LIZ().postFollowWidgetEvent("follow_widget", eventName, 1);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable<FollowBellPushResp> getBellPushStatus(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        FollowSetUpdateApi.LIZ.getClass();
        return C1104720ekF.LIZ().getBellPushStatus(uid);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJ(C0XL1 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.Observer) ((Map.Entry) it.next()).getKey()).onChanged(model);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIJ(User user) {
        int i;
        Intrinsics.checkNotNullParameter(user, "user");
        C968810bD2 c968810bD2 = AnonymousClass1100.LIZ;
        if (c968810bD2 != null && Intrinsics.areEqual(c968810bD2.LIZJ, user.getUid())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c968810bD2.LIZ);
            int followStatus = user.getFollowStatus();
            Integer num = c968810bD2.LIZIZ;
            if (num != null && followStatus == num.intValue()) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("accuracy_check", i);
            eventMapBuilderNewBuilder.appendParam("follow_status", user.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("previous_follow_status", c968810bD2.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("concern_follow_status_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.utils.FollowAccuracyMobHelper", "com.ss.android.ugc.aweme.following.utils.FollowAccuracyMobHelper", "mobAccuracyOnEnterProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2) {
        return new C2256131DCe(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIIZ(C08CQ config, NotificationAdapterV2.AnonymousClass2 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new C194818113t(config, listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIIIZZ(final C851270XKw config, final Observer<C0XL1> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final Map<Observer<C0XL1>, C285070Aze<Observer<C0XL1>>> map = this.LIZ;
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            EnsureManager.ensureNotReachHere(new RuntimeException("register user service not in main thread"), "bytex_handleException");
            CrashlyticsWrapper.log("TAG", "[FollowRelationService] register FollowRelationService not in main thread");
        }
        map.put(listener, new ByteXGenericLifecycleObserver(config, listener, map) { // from class: X.0Aze
            public final T a;
            public final C851270XKw b;
            public final Map<T, C285070Aze<T>> c;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Lifecycle lifecycle;
                LifecycleOwner lifecycleOwner = this.b.LIZ;
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this);
                }
                this.c.remove(this.a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(config, "registerConfig");
                Intrinsics.checkNotNullParameter(map, "map");
                this.a = listener;
                this.b = config;
                this.c = map;
                LifecycleOwner lifecycleOwner = config.LIZ;
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIILLIIL(Integer num, String str, String str2) {
        AnonymousClass1100.LIZ = new C968810bD2(str, num, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIZ(FragmentActivity context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileAddGroupDialog(context, str, str2, "others_homepage"));
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJ(Context context, int i, List userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(context, "context");
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(RecentUpdateUnreadDataExtension.class, new C19468310zO(userList, 27));
        detailFeedRouterBuildRoute.uiExtension(RecentUpdateUnreadUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(RecentUpdateUnreadFeedComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(RecentUpdateUnreadFeedMobExtension.class);
        RecentUpdateFeedParam recentUpdateFeedParam = new RecentUpdateFeedParam();
        recentUpdateFeedParam.setFromScene(5);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10)), 16));
        Iterator it = userList.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String recommendReason = user.getRecommendReason();
            if (recommendReason != null) {
                str = recommendReason;
            }
            linkedHashMap.put(uid, str);
        }
        recentUpdateFeedParam.setUserRecReason(linkedHashMap);
        recentUpdateFeedParam.setInitialIndex(i);
        recentUpdateFeedParam.setFrom("following_recent_update");
        recentUpdateFeedParam.setEnterFrom("homepage_follow");
        recentUpdateFeedParam.setPreviousPage("homepage_follow");
        recentUpdateFeedParam.setUid(AccountProxyService.userService().getCurUserId());
        recentUpdateFeedParam.setSecUid(AccountProxyService.userService().getCurSecUserId());
        recentUpdateFeedParam.setIgnoreUnfollowed(true);
        recentUpdateFeedParam.setSkipAllUpdateWatchedAuthor(false);
        detailFeedRouterBuildRoute.feedParam(recentUpdateFeedParam);
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIZILJ(FragmentManager fragmentManager, User user, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(user, "user");
        RemoveFollowerDialogFragment.Companion.getClass();
        C1291404uj.LIZ(fragmentManager, user, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIJZLJL(int i, int i2, int i3, boolean z) {
        boolean zBooleanValue;
        C19471610zv c19471610zv = new C19471610zv();
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c19471610zv.LIZ = i2;
        c19471610zv.LIZIZ = i3;
        if (zBooleanValue && i != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", String.valueOf(c19471610zv.LIZ));
            eventMapBuilderNewBuilder.appendParam("previous_page", String.valueOf(c19471610zv.LIZIZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.event.FollowRequestEvent", "com.ss.android.ugc.aweme.following.event.FollowRequestEvent", "post", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJI(int i, Context context, User user, String relationType) {
        String uid;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.isEmpty(uid)) {
            CrashlyticsWrapper.log("FollowRelationTabActivity", "is uid empty");
            return;
        }
        if (user == null) {
            return;
        }
        C1321460kNp.LIZLLL = user;
        Intent intent = new Intent(context, (Class<?>) FollowRelationTabActivity.class);
        intent.putExtra("uid", user.getUid());
        intent.putExtra("sec_uid", user.getSecUid());
        intent.putExtra("follow_relation_type", relationType);
        intent.putExtra("self_follower_relation_landing_tab", i);
        intent.putExtra("request_id", user.getRequestId());
        intent.putExtra("type", 1);
        intent.putExtra("enter_from", "others_homepage_more");
        if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), user.getUid())) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        intent.putExtra("extra_previous_page", str);
        intent.putExtra("previous_page", str);
        intent.putExtra("need_right_to_left_enter_anim", true);
        C19465710yy.LIZIZ = false;
        final String str2 = "";
        if (TextUtils.equals("follower_relation", relationType)) {
            boolean zEquals = TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId());
            C19459310xw.LIZLLL(1, "fans_list", zEquals);
            if (zEquals && C01AY.LIZ) {
                AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
                final String uid2 = user.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                String secUid = user.getSecUid();
                if (secUid != null) {
                    str2 = secUid;
                }
                AbstractC851310XLa abstractC851310XLa2 = RelationListPreLoadData.LJIIIIZZ;
                C0XLZ c0xlz = C0XLZ.LIZ;
                if (!Intrinsics.areEqual(abstractC851310XLa2, c0xlz)) {
                    RelationListPreLoadData.LJIIIIZZ = c0xlz;
                    RelationListPreLoadData.LJIIJ = new CountDownLatch(1);
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Task.callInBackground(new Callable() { // from class: X.111v
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return C194767111u.LIZ(RelationListPreLoadData.LJIIJJI, uid2, str2, null).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS36S0000100_38(jCurrentTimeMillis, 0), 76), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(199), 76), new Action() { // from class: X.1125
                                @Override // io.reactivex.functions.Action
                                public final void run() {
                                }
                            }, new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 76));
                        }
                    });
                }
            }
        } else if (TextUtils.equals("following_relation", relationType)) {
            boolean zEquals2 = TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId());
            C19459310xw.LIZLLL(1, "fans_follow", zEquals2);
            if (zEquals2) {
                if (C01AY.LIZ) {
                    AbstractC851310XLa abstractC851310XLa3 = RelationListPreLoadData.LIZ;
                    String uid3 = user.getUid();
                    if (uid3 == null) {
                        uid3 = "";
                    }
                    String secUid2 = user.getSecUid();
                    if (secUid2 != null) {
                        str2 = secUid2;
                    }
                    RelationListPreLoadData.LIZ(uid3, str2);
                }
                C19465710yy.LIZIZ = true;
                Keva keva = C111Q.LIZ;
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.111P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C111Q.LIZJ();
                        C111Q.LIZLLL();
                        C111Q.LIZIZ();
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadData cache data for FollowingListCache open=");
                sb.append(C19465710yy.LIZ());
                CrashlyticsWrapper.log("FollowingListCache", StringBuilderCache.release(sb));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIJJI(FragmentManager fragmentManager, User user, String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        FollowSetUpdateReminderPanelFragment.Companion.getClass();
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragmentLIZ = C2238871CdG.LIZ(user, enterFrom, enterMethod, i);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(followSetUpdateReminderPanelFragmentLIZ, FollowSetUpdateReminderPanelFragment.class.getName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Disposable LJIL(String uid, String secUserId, int i, FragmentActivity context, String enterFrom, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        return C194766111t.LIZIZ(uid, secUserId, i, context, enterFrom, null, -1, onSuccess, 256);
    }
}
