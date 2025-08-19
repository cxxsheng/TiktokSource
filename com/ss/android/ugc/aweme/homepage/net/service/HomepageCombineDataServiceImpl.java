package com.ss.android.ugc.aweme.homepage.net.service;

import X.C0XJ4;
import X.C0XP9;
import X.C0XPR;
import X.C1022360cbP;
import X.C1241530iIu;
import X.C1AS1;
import X.C852290XOu;
import X.C852980XRl;
import X.InterfaceC788260UpJ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.api.IHomepageCombineDataService;
import com.ss.android.ugc.aweme.homepage.experiment.ProfileSideBarCombineRequestRetryExp;
import com.ss.android.ugc.aweme.homepage.net.HomePageCombineApi;
import com.ss.android.ugc.aweme.homepage.net.service.HomepageCombineDataServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.slo.SideBarBusinessVerifyResult;
import com.ss.android.ugc.aweme.sidebar.slo.SideBarDataVerifyResult;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.xtab.XTabProcessScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class HomepageCombineDataServiceImpl implements IHomepageCombineDataService {
    public static volatile HomepageCombineDataServiceImpl LIZIZ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static HomepageCombineDataServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HomepageCombineDataServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomepageCombineDataServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public final void LJIIIIZZ(boolean z) {
        if (z) {
            this.LIZ.set(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomepageCombineDataService
    public final void LIZ(C0XPR requestBody, CombineRequestScene scene) throws JSONException {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZLLL(requestBody, scene, 0);
    }

    public static void LJIIIZ(CombineRequestScene combineRequestScene, Throwable th, boolean z) throws JSONException {
        int i = C852980XRl.LIZ[combineRequestScene.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            C0XP9.LIZLLL.LJII(th, null, z);
            return;
        }
        C0XJ4.LIZLLL.LJII(th, null, z);
    }

    public final void LIZLLL(final C0XPR c0xpr, final CombineRequestScene combineRequestScene, final int i) throws JSONException {
        boolean z;
        if (combineRequestScene == CombineRequestScene.FIRST_ENTER_HOMEPAGE_PROFILE && i > ((Number) ProfileSideBarCombineRequestRetryExp.LIZ.getValue()).intValue()) {
            C1AS1 c1as1 = C1AS1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene: ");
            sb.append(combineRequestScene);
            sb.append(", call fetchData, hasTryTimes = ");
            sb.append(i);
            sb.append(", but all failed");
            c1as1.LIZ("HomepageCombineDataService", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("has try ");
            sb2.append(i);
            sb2.append(" times, but all failed");
            String strRelease = StringBuilderCache.release(sb2);
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            LJIIJ(combineRequestScene, 2, strRelease, z);
            return;
        }
        C1AS1 c1as12 = C1AS1.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("scene: ");
        sb3.append(combineRequestScene);
        sb3.append(", call fetchData, hasTryTimes = ");
        sb3.append(i);
        c1as12.LIZLLL("HomepageCombineDataService", StringBuilderCache.release(sb3));
        final String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        C1241530iIu c1241530iIu = C1241530iIu.LIZIZ;
        if (c1241530iIu.LIZ().isCurrentThread()) {
            LIZJ(curUserId, c0xpr, combineRequestScene, i);
        } else {
            c1241530iIu.LIZ().post(new Runnable() { // from class: X.0XRo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.LIZJ(curUserId, c0xpr, combineRequestScene, i);
                }
            });
        }
    }

    public final void LJFF(CombineRequestScene combineRequestScene, JSONObject jSONObject, boolean z) throws JSONException {
        if (jSONObject == null) {
            C1AS1.LIZIZ.LIZ("HomepageCombineDataService_ProfileSideBar", "no sidebar data return.");
            SideBarBusinessVerifyResult sideBarBusinessVerifyResult = SideBarBusinessVerifyResult.NO_BUSINESS_DATA;
            LJI(combineRequestScene, sideBarBusinessVerifyResult.getCode(), sideBarBusinessVerifyResult.getMessage(), z);
            LJIIIIZZ(true);
            return;
        }
        int iOptInt = jSONObject.optInt("status_code", -1);
        if (iOptInt != 0) {
            C1AS1 c1as1 = C1AS1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code ");
            sb.append(iOptInt);
            sb.append('.');
            c1as1.LIZ("HomepageCombineDataService_ProfileSideBar", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("service error, status_code = ");
            sb2.append(iOptInt);
            LJI(combineRequestScene, iOptInt, StringBuilderCache.release(sb2), z);
            LJIIIIZZ(true);
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            C1AS1.LIZIZ.LIZ("HomepageCombineDataService_ProfileSideBar", "sidebar data is null.");
            SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.DATA_IS_NULL;
            LJII(combineRequestScene, sideBarDataVerifyResult.getCode(), sideBarDataVerifyResult.getMessage(), z);
            LJIIIIZZ(true);
            return;
        }
        C852290XOu.LIZIZ.LIZJ().LIZ(jSONObjectOptJSONObject, z);
    }

    public static void LJI(CombineRequestScene combineRequestScene, int i, String str, boolean z) throws JSONException {
        int i2 = C852980XRl.LIZ[combineRequestScene.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            C0XP9.LIZLLL.LJ(i, str, null, z);
            return;
        }
        C0XJ4.LIZLLL.LJ(i, str, null, z);
    }

    public static void LJII(CombineRequestScene combineRequestScene, int i, String str, boolean z) throws JSONException {
        int i2 = C852980XRl.LIZ[combineRequestScene.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            C0XP9.LIZLLL.LJFF(i, str, null, z);
            return;
        }
        C0XJ4.LIZLLL.LJFF(i, str, null, z);
    }

    public static void LJIIJ(CombineRequestScene combineRequestScene, int i, String str, boolean z) throws JSONException {
        int i2 = C852980XRl.LIZ[combineRequestScene.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            C0XP9.LIZLLL.LJIIIZ(i, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str)), z);
            return;
        }
        C0XJ4.LIZLLL.LJIIIZ(i, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str)), z);
    }

    public final void LIZJ(final String str, final C0XPR requestBody, final CombineRequestScene combineRequestScene, final int i) throws JSONException {
        boolean z;
        String str2;
        boolean z2 = false;
        if (this.LIZ.getAndSet(true)) {
            C1AS1 c1as1 = C1AS1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last fetch not done, abort. scene:");
            sb.append(combineRequestScene);
            c1as1.LJIIIIZZ("HomepageCombineDataService", StringBuilderCache.release(sb));
            if (i > 0) {
                z2 = true;
            }
            LJIIJ(combineRequestScene, 1, "last fetch not done, abort", z2);
            return;
        }
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = C852980XRl.LIZ[combineRequestScene.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            C1022360cbP.LJIIJJI(C0XP9.LIZLLL, z);
        } else {
            C1022360cbP.LJIIJJI(C0XJ4.LIZLLL, z);
        }
        FutureCallback<String> futureCallback = new FutureCallback<String>() { // from class: X.0XRn
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) throws JSONException {
                boolean z3;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1AS1 c1as12 = C1AS1.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch failed. ");
                sb2.append(t2.getMessage());
                c1as12.LIZIZ("HomepageCombineDataService", StringBuilderCache.release(sb2), t2);
                HomepageCombineDataServiceImpl homepageCombineDataServiceImpl = this;
                CombineRequestScene combineRequestScene2 = combineRequestScene;
                if (i > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                homepageCombineDataServiceImpl.getClass();
                HomepageCombineDataServiceImpl.LJIIIZ(combineRequestScene2, t2, z3);
                this.LJIIIIZZ(true);
                if (combineRequestScene == CombineRequestScene.FIRST_ENTER_HOMEPAGE_PROFILE && ((Number) ProfileSideBarCombineRequestRetryExp.LIZ.getValue()).intValue() > 0) {
                    this.LIZLLL(requestBody, combineRequestScene, i + 1);
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(String str3) throws JSONException {
                Object objCreateFailure;
                boolean z3;
                String curUserId;
                boolean z4;
                JSONObject jSONObjectOptJSONObject;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                boolean z5;
                JSONObject jSONObjectOptJSONObject2;
                boolean z6;
                String str4 = str3;
                C1AS1 c1as12 = C1AS1.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("success, result: ");
                sb2.append(str4);
                c1as12.LIZLLL("HomepageCombineDataService", StringBuilderCache.release(sb2));
                boolean z7 = false;
                if (str4 == null) {
                    c1as12.LIZ("HomepageCombineDataService", "fetch success, but result is null");
                    HomepageCombineDataServiceImpl homepageCombineDataServiceImpl = this;
                    CombineRequestScene combineRequestScene2 = combineRequestScene;
                    SideBarBusinessVerifyResult sideBarBusinessVerifyResult = SideBarBusinessVerifyResult.DATA_IS_NULL;
                    int code = sideBarBusinessVerifyResult.getCode();
                    String message = sideBarBusinessVerifyResult.getMessage();
                    if (i > 0) {
                        z7 = true;
                    }
                    homepageCombineDataServiceImpl.getClass();
                    HomepageCombineDataServiceImpl.LJI(combineRequestScene2, code, message, z7);
                    this.LJIIIIZZ(true);
                    return;
                }
                String str5 = str;
                HomepageCombineDataServiceImpl homepageCombineDataServiceImpl2 = this;
                CombineRequestScene combineRequestScene3 = combineRequestScene;
                int i3 = i;
                C0XPR c0xpr = requestBody;
                try {
                    curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId == null) {
                        curUserId = "0";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ne.se.HomepageCombineDataServiceImpl$doFetchData$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Intrinsics.areEqual(str5, curUserId)) {
                    c1as12.LJIIIIZZ("HomepageCombineDataService", "data verify failed, account change");
                    SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.ACCOUNT_CHANGE;
                    int code2 = sideBarDataVerifyResult.getCode();
                    String message2 = sideBarDataVerifyResult.getMessage();
                    if (i3 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    homepageCombineDataServiceImpl2.getClass();
                    HomepageCombineDataServiceImpl.LJII(combineRequestScene3, code2, message2, z6);
                    homepageCombineDataServiceImpl2.LJIIIIZZ(true);
                    return;
                }
                JSONObject jSONObject = new JSONObject(str4);
                if (c0xpr.LIZIZ() != null) {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sidebar");
                    if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("trace_info")) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    if (i3 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    homepageCombineDataServiceImpl2.LJ(combineRequestScene3, jSONObjectOptJSONObject3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, z5);
                }
                if (c0xpr.LIZ() != null) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("profile_sidebar");
                    if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("trace_info")) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    if (i3 > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    homepageCombineDataServiceImpl2.LJFF(combineRequestScene3, jSONObjectOptJSONObject4, z4);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                HomepageCombineDataServiceImpl homepageCombineDataServiceImpl3 = this;
                CombineRequestScene combineRequestScene4 = combineRequestScene;
                int i4 = i;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1AS1 c1as13 = C1AS1.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("process data error. ");
                    sb3.append(thM1869exceptionOrNullimpl.getMessage());
                    c1as13.LIZIZ("HomepageCombineDataService", StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl);
                    if (i4 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    homepageCombineDataServiceImpl3.getClass();
                    HomepageCombineDataServiceImpl.LJIIIZ(combineRequestScene4, thM1869exceptionOrNullimpl, z3);
                    homepageCombineDataServiceImpl3.LJIIIIZZ(true);
                }
                this.LIZ.set(false);
            }
        };
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.net.service.HomepageCombineDataServiceImpl$doFetchData$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                HomepageCombineDataServiceImpl homepageCombineDataServiceImpl = this.LIZ;
                CombineRequestScene combineRequestScene2 = combineRequestScene;
                homepageCombineDataServiceImpl.getClass();
                int i3 = C852980XRl.LIZ[combineRequestScene2.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    return 1;
                }
                return 0;
            }
        };
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("aweme.snssdk.com");
        HomePageCombineApi.Api api = (HomePageCombineApi.Api) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb2)).build().create(HomePageCombineApi.Api.class);
        C1AS1 c1as12 = C1AS1.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("postHomepageCombineData() requestBody: ");
        sb3.append(requestBody);
        c1as12.LIZLLL("HomeTabDataApi", StringBuilderCache.release(sb3));
        try {
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            str2 = (String) second;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ne.hom39", "gretag", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HomeTabDataApi", "RequestTag e:" + e);
            str2 = "";
        }
        Futures.addCallback(api.postHomepageCombineData(str2, requestBody), futureCallback, ThreadPoolHelper.getBackgroundExecutor());
    }

    public final void LJ(CombineRequestScene combineRequestScene, JSONObject jSONObject, String str, boolean z) throws JSONException {
        if (jSONObject == null) {
            C1AS1.LIZIZ.LIZ("HomepageCombineDataService_HomeSideBar", "no sidebar data return.");
            SideBarBusinessVerifyResult sideBarBusinessVerifyResult = SideBarBusinessVerifyResult.NO_BUSINESS_DATA;
            LJI(combineRequestScene, sideBarBusinessVerifyResult.getCode(), sideBarBusinessVerifyResult.getMessage(), z);
            LJIIIIZZ(true);
            return;
        }
        int iOptInt = jSONObject.optInt("status_code", -1);
        if (iOptInt != 0) {
            C1AS1 c1as1 = C1AS1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code ");
            sb.append(iOptInt);
            sb.append('.');
            c1as1.LIZ("HomepageCombineDataService_HomeSideBar", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("service error, status_code = ");
            sb2.append(iOptInt);
            LJI(combineRequestScene, iOptInt, StringBuilderCache.release(sb2), z);
            LJIIIIZZ(true);
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            C1AS1.LIZIZ.LIZ("HomepageCombineDataService_HomeSideBar", "sidebar data is null.");
            SideBarDataVerifyResult sideBarDataVerifyResult = SideBarDataVerifyResult.DATA_IS_NULL;
            LJII(combineRequestScene, sideBarDataVerifyResult.getCode(), sideBarDataVerifyResult.getMessage(), z);
            LJIIIIZZ(true);
            return;
        }
        InterfaceC788260UpJ<JSONObject> interfaceC788260UpJApiResponseProcessor = HomeSideBarServiceProxy.INSTANCE.apiResponseProcessor();
        if (interfaceC788260UpJApiResponseProcessor != null) {
            interfaceC788260UpJApiResponseProcessor.LIZ(jSONObjectOptJSONObject, XTabProcessScene.COMBINE_REQUEST, str, z);
        }
    }
}
