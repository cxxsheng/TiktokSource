package com.ss.android.ugc.aweme.homepage.tab;

import X.C02HD;
import X.C02HE;
import X.C0VYM;
import X.C1241530iIu;
import X.C1BJ2;
import X.C1BNJ;
import X.C1BNK;
import X.C1BNU;
import X.C1BNV;
import X.C1BOD;
import X.C1BOO;
import X.C1BOT;
import X.C1BOW;
import X.C1BOY;
import X.C1BOZ;
import X.C1BP3;
import X.C1BP5;
import X.C1BP6;
import X.C1BP7;
import X.C1BPE;
import X.C1BPF;
import X.C1BTA;
import X.C21293218El;
import X.C2208231BNy;
import X.C2208251BOa;
import X.C2208261BOb;
import X.C2208281BOd;
import X.C2208301BOf;
import X.C2208331BOi;
import X.C2208361BOl;
import X.C2208391BOo;
import X.C2208401BOp;
import X.C2208461BOv;
import X.C2208491BOy;
import X.C2209211BRs;
import X.C781740Uen;
import X.C806920VeJ;
import X.C853320XSt;
import X.C975560bNv;
import X.InterfaceC2208311BOg;
import X.InterfaceC497770JXg;
import X.InterfaceC852610XQa;
import Y.AConsumerS133S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.HpTabDataRequestInterceptExp;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataService;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTabLegoTaskOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HpRenderColdReqTimeOutConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HpRenderReqWaitToken;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpAccountSwitchHotSwitchOptExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpHotSwitchC2PreviewCloseFix;
import com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataPreHandler;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabDataSLO;
import com.ss.android.ugc.aweme.homepage.tab.net.HomeTabDataApi;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HomeDataServiceImpl implements IHomeDataService {
    public static volatile HomeDataServiceImpl LJIILIIL;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public boolean LJFF;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public boolean LJII = true;
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final Set<C1BPE> LJIIJ = new LinkedHashSet();
    public final Set<C1BPF> LJIIJJI = new LinkedHashSet();
    public final Set<InterfaceC497770JXg> LJIIL = new LinkedHashSet();

    public static HomeDataServiceImpl LJIIL() {
        if (LJIILIIL == null) {
            synchronized (HomeDataServiceImpl.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new HomeDataServiceImpl();
                }
            }
        }
        return LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final String LJII() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LJ("homepage_home", true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final boolean LIZLLL() {
        AccountProxyService.userService().getCurUserId();
        if (!this.LJ.get() && !this.LJI.get()) {
            return false;
        }
        return true;
    }

    public static boolean LJIJI() {
        FragmentActivity fragmentActivity;
        if (ActivityStack.isAppBackGround()) {
            return false;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null || !(fragmentActivity instanceof IMainActivity)) {
            return false;
        }
        return Intrinsics.areEqual(C2209211BRs.LIZ(fragmentActivity).d.LIZJ("page_feed"), "HOME");
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJFF() {
        boolean z;
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z = true;
        } else {
            z = false;
        }
        this.LJII = z;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPrivacyAgreedState hasClickPrivacyAgreed ");
        sb.append(this.LJII);
        sb.append('.');
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c806920VeJ.getClass();
            PLog.LJFF("HomeDataService", strRelease);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void initData() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        interfaceC2208311BOgLIZIZ.LJ();
        interfaceC2208311BOgLIZIZ.LIZLLL();
        interfaceC2208311BOgLIZIZ.LJFF();
        C1241530iIu.LIZIZ.LIZ().post(new Runnable() { // from class: X.1BNA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    if (!C11IR.LIZIZ) {
                        C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ2 = C2208461BOv.LIZIZ();
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        for (String str : C2208461BOv.LIZIZ().LIZLLL()) {
                            C2208231BNy c2208231BNyLJIIJJI = interfaceC2208311BOgLIZIZ2.LJIIJJI(str);
                            if (c2208231BNyLJIIJJI != null && (!HomeTabLegoTaskOpt.LIZ() || ((LinkedHashMap) C11IR.LIZ).get(str) == null)) {
                                C1BQV c1bqvLIZIZ = C1BN8.LIZIZ(applicationContext, c2208231BNyLJIIJJI);
                                String strLJFF = c2208231BNyLJIIJJI.LJFF();
                                if (Intrinsics.areEqual(strLJFF, "mall") || Intrinsics.areEqual(str, "homepage_hot_container") || C1BTA.LIZIZ.LJIIIIZZ(strLJFF) || C1BNB.class.isAssignableFrom(c1bqvLIZIZ.getClass())) {
                                    c1bqvLIZIZ.LJJJJZ();
                                }
                                C11IR.LIZ.put(str, c1bqvLIZIZ);
                            }
                        }
                    }
                    C1289520jYJ.LIZ.LIZ();
                    objCreateFailure = Boolean.FALSE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom26", "pre1lod", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
            }
        });
        if (!HomeTabLegoTaskOpt.LIZ()) {
            AccountProxyService.get().addLoginOrLogoutListener(new HomeDataServiceImpl$registerAccountStateChangeListener$1(this));
            LJFF();
        }
    }

    public HomeDataServiceImpl() {
        if (HomeTabLegoTaskOpt.LIZ()) {
            AccountProxyService.get().addLoginOrLogoutListener(new HomeDataServiceImpl$registerAccountStateChangeListener$1(this));
        }
    }

    public final void LJJIIJ(boolean z) {
        this.LJ.set(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJ(C975560bNv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJJI.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIIIZZ(C21293218El requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        LJIILL(requestParam, false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIIZ(C1BPE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIJJI(C1BJ2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LJIIL.remove(interceptor);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public static boolean LJIJJ(C1BOO c1boo) {
        if (c1boo == null) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZJ(C975560bNv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIIJJI.contains(listener)) {
            return;
        }
        this.LJIIJJI.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIJ(C1BPE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIIJ.contains(listener)) {
            return;
        }
        this.LJIIJ.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZIZ(C1BJ2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!((Boolean) HpHotSwitchC2PreviewCloseFix.LIZ.getValue()).booleanValue() || this.LJIIL.contains(interceptor)) {
            return;
        }
        this.LJIIL.add(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJI(final MultiTabChangeEvent.Reason reason) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C1241530iIu.LIZIZ.LIZ().post(new Runnable() { // from class: X.1BPC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MultiTabChangeEvent.Reason reason2;
                    HomeDataServiceImpl homeDataServiceImpl = this.a;
                    Object obj = reason;
                    if (obj instanceof MultiTabChangeEvent.Reason) {
                        reason2 = (MultiTabChangeEvent.Reason) obj;
                    } else {
                        reason2 = null;
                    }
                    homeDataServiceImpl.getClass();
                    HomeDataServiceImpl.LJIILJJIL(reason2);
                }
            });
            return;
        }
        if (!(reason instanceof MultiTabChangeEvent.Reason)) {
            reason = null;
        }
        LJIILJJIL(reason);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZ(final String... tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offlineTab, tabIds: ");
        sb.append(ArraysKt___ArraysKt.toList(tabIds));
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        if (tabIds.length == 0) {
            return;
        }
        boolean z = false;
        for (String str : tabIds) {
            if (C1BTA.LIZIZ.LJIIJ(str, "homepage_home")) {
                z = true;
            } else {
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("offlineTab, ");
                sb2.append(str);
                sb2.append(" not exit in top tab.");
                c806920VeJ2.LIZ("HomeDataService", StringBuilderCache.release(sb2));
            }
        }
        if (z) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                LJJII(C2208461BOv.LIZIZ, ArraysKt___ArraysKt.toMutableList(tabIds));
            } else {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BP8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeDataServiceImpl homeDataServiceImpl = this.a;
                        C1BOO c1boo = C2208461BOv.LIZIZ;
                        List mutableList = ArraysKt___ArraysKt.toMutableList(tabIds);
                        homeDataServiceImpl.getClass();
                        HomeDataServiceImpl.LJJII(c1boo, mutableList);
                    }
                });
            }
        }
    }

    public final void LJIJJLI(String str) {
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchFailed, reason ");
        sb.append(str);
        sb.append('.');
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LJIIJ);
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1BPE) it.next()).onFailed(str);
            }
        }
        LJIILLIIL(str);
    }

    public final void LJIILLIIL(String str) {
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAccountSwitchWhenHotSwitchFail reason ");
        sb.append(str);
        sb.append(", optConfig: ");
        sb.append(HpAccountSwitchHotSwitchOptExp.LIZ());
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        if (HpAccountSwitchHotSwitchOptExp.LIZ()) {
            IHomeDataService.LIZ.getClass();
            if (C1BP5.LIZJ(str)) {
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                if (C2208461BOv.LJI()) {
                    if (!LJIJJ(C2208461BOv.LJI)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleAccountSwitchWhenHotSwitchFail reason ");
                        sb2.append(str);
                        sb2.append(", isNewDataSupportHotSwitch false");
                        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb2));
                        return;
                    }
                    this.LJI.set(true);
                    C1BOO c1boo = C2208461BOv.LJI;
                    if (c1boo != null) {
                        HomeTabDataPreHandler.LIZIZ(c1boo);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("handleAccountSwitchWhenHotSwitchFail accountSwitch, reason ");
                        sb3.append(str);
                        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb3));
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BP0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                                if (C2208461BOv.LJII()) {
                                    List listLIZ = C2208281BOd.LIZ();
                                    List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                                    MultiTabChangeEvent.Reason reason = MultiTabChangeEvent.Reason.USER_LOGIN;
                                    C781740Uen c781740Uen = new C781740Uen(null, null, 3);
                                    String curUserId = AccountProxyService.userService().getCurUserId();
                                    if (curUserId == null) {
                                        curUserId = "0";
                                    }
                                    C2208361BOl.LJFF(listLIZ, reason, c781740Uen, curUserId, null, 16);
                                }
                            }
                        });
                        HomeTabDataSLO.LIZJ(HomeTabDataSLO.HotSwitchResult.SUCCESS, str);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("handleAccountSwitchWhenHotSwitchFail getNewData false, reason ");
                        sb4.append(str);
                        c806920VeJ.LIZ("HomeDataService", StringBuilderCache.release(sb4));
                    }
                    this.LJI.set(false);
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handleAccountSwitchWhenHotSwitchFail hasNewData false, reason ");
                sb5.append(str);
                c806920VeJ.LIZ("HomeDataService", StringBuilderCache.release(sb5));
                HomeTabDataSLO.LIZJ(HomeTabDataSLO.HotSwitchResult.NO_SERVER_DATA, str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl$doReportData$1$3] */
    public static void LJIILJJIL(final MultiTabChangeEvent.Reason reason) {
        Object objCreateFailure;
        String strLJ;
        boolean z;
        String strLJ2;
        Object next;
        C1BNU c1bnuLJIILIIL;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        try {
            List<C2208231BNy> listLJFF = interfaceC2208311BOgLIZIZ.LJFF();
            List<String> listLIZLLL = interfaceC2208311BOgLIZIZ.LIZLLL();
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "0";
            }
            ArrayList arrayList = null;
            if (listLIZLLL.contains("homepage_hot_container")) {
                Iterator<T> it = listLJFF.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C2208231BNy) next).LIZLLL(), "homepage_hot_container")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2208231BNy c2208231BNy = (C2208231BNy) next;
                if (c2208231BNy != null && (c1bnuLJIILIIL = c2208231BNy.LJIILIIL()) != null && (c1bnvLIZJ = c1bnuLJIILIIL.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listLIZ) {
                        if (((C2208231BNy) obj).LJIILL()) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String strLIZLLL = ((C2208231BNy) it2.next()).LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        arrayList.add(strLIZLLL);
                    }
                }
            }
            int sourceType = interfaceC2208311BOgLIZIZ.getSourceType();
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            C1BOO c1boo = C2208461BOv.LIZIZ;
            if (c1boo == null || (strLJ = c1boo.LJ()) == null) {
                strLJ = "";
            }
            Keva keva = C2208331BOi.LIZ;
            Keva keva2 = C2208331BOi.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show_tab_hash_");
            sb.append(curUserId);
            String string = keva2.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!Intrinsics.areEqual(strLJ, string)) {
                z = true;
            } else {
                z = false;
            }
            String str = C2208461BOv.LIZJ;
            List<String> listLIZJ = interfaceC2208311BOgLIZIZ.LIZJ();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLJFF) {
                if (!CollectionsKt___CollectionsKt.contains(listLIZLLL, ((C2208231BNy) obj2).LIZLLL())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                String strLIZLLL2 = ((C2208231BNy) it3.next()).LIZLLL();
                if (strLIZLLL2 == null) {
                    strLIZLLL2 = "";
                }
                arrayList4.add(strLIZLLL2);
            }
            HomeTabDataApi.LIZIZ(sourceType, 1, z, str, listLIZJ, listLIZLLL, arrayList4, HomeSideBarServiceProxy.INSTANCE.getLoadedBusinessIds(), CollectionsKt__CollectionsKt.emptyList(), arrayList, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl$doReportData$1$3
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    if (!C1BOT.LIZLLL(reason) && reason != MultiTabChangeEvent.Reason.USER_LOGIN) {
                        return 0;
                    }
                    return 1;
                }
            });
            Keva keva3 = C2208331BOi.LIZ;
            C2208461BOv c2208461BOv3 = C2208461BOv.LIZ;
            C1BOO c1boo2 = C2208461BOv.LIZIZ;
            if (c1boo2 == null || (strLJ2 = c1boo2.LJ()) == null) {
                strLJ2 = "";
            }
            Keva keva4 = C2208331BOi.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show_tab_hash_");
            sb2.append(curUserId);
            keva4.storeString(StringBuilderCache.release(sb2), strLJ2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.hom22", "dord", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("reportHomeTab failed, ");
            sb3.append(thM1869exceptionOrNullimpl);
            c806920VeJ.LIZ("HomeDataService", StringBuilderCache.release(sb3));
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "reportHomeTab failed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0329 A[PHI: r7
      0x0329: PHI (r7v2 'preTabs' java.util.List<X.1BOY>) = 
      (r7v1 'preTabs' java.util.List<X.1BOY>)
      (r7v1 'preTabs' java.util.List<X.1BOY>)
      (r7v7 'preTabs' java.util.List<X.1BOY>)
     binds: [B:100:0x0323, B:101:0x0325, B:83:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0336 A[PHI: r2
      0x0336: PHI (r2v4 boolean) = (r2v3 boolean), (r2v6 boolean) binds: [B:107:0x0332, B:67:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0250 A[PHI: r6 r7
      0x0250: PHI (r6v6 'editRecordList' java.util.List<java.lang.String>) = (r6v1 'editRecordList' java.util.List<java.lang.String>), (r6v7 'editRecordList' java.util.List<java.lang.String>) binds: [B:103:0x0329, B:84:0x024f] A[DONT_GENERATE, DONT_INLINE]
      0x0250: PHI (r7v6 'preTabs' java.util.List<X.1BOY>) = (r7v2 'preTabs' java.util.List<X.1BOY>), (r7v7 'preTabs' java.util.List<X.1BOY>) binds: [B:103:0x0329, B:84:0x024f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(final X.C21293218El r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl.LJJI(X.18El):void");
    }

    public static void LJJIFFI(C1BOO c1boo, String str) {
        if (HpAccountSwitchHotSwitchOptExp.LIZ()) {
            C2208461BOv.LIZ.LJIIJJI(c1boo, str);
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LJII()) {
            List listLIZ = C2208281BOd.LIZ();
            List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
            C2208361BOl.LJFF(listLIZ, MultiTabChangeEvent.Reason.HOT_SWITCH, new C781740Uen(null, null, 3), null, null, 24);
        }
    }

    public final void LJIILL(final C21293218El c21293218El, final boolean z) throws JSONException {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C1241530iIu.LIZIZ.LIZ().post(new Runnable() { // from class: X.1BPB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJIILIIL(c21293218El, z);
                }
            });
        } else {
            LJIILIIL(c21293218El, z);
        }
    }

    public static boolean LJIJ(Long l, String str) {
        if (l != null && l.longValue() > 0) {
            C2208301BOf c2208301BOfLIZ = C2208331BOi.LIZ(str);
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEditTimestampExpire: timestamp: ");
            sb.append(l);
            sb.append(", nowTimestamp: ");
            Long lLJ = null;
            if (c2208301BOfLIZ != null) {
                lLJ = c2208301BOfLIZ.LJ();
            }
            sb.append(lLJ);
            sb.append('.');
            c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
            if (c2208301BOfLIZ != null && c2208301BOfLIZ.LJ() != null && c2208301BOfLIZ.LJ().longValue() > 0 && !Intrinsics.areEqual(l, c2208301BOfLIZ.LJ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJ(String str, String str2) {
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchSuccess, reason ");
        sb.append(str);
        sb.append('.');
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LJIIJ);
        if (arrayList.size() > 0) {
            C2208261BOb c2208261BOb = new C2208261BOb(str2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1BPE) it.next()).LIZ(str, c2208261BOb);
            }
        }
    }

    public static void LJJIIZ(C1BOO c1boo, String str) {
        C1BOD c1bodLJIILIIL;
        List<C2208231BNy> listLJFF;
        long jOptLong = 0;
        if (!TextUtils.isEmpty(str)) {
            try {
                jOptLong = new JSONObject(str).optLong("time", 0L);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.hom22", "utabsymsd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        List<C1BNJ> listLJFF2 = c1boo.LJFF();
        Object obj = null;
        if (listLJFF2 != null) {
            Iterator<T> it = listLJFF2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                    obj = next;
                    break;
                }
            }
            C1BNJ c1bnj = (C1BNJ) obj;
            if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                for (C1BNK c1bnk : listLJFF) {
                    if (C1BTA.LIZIZ.LJIIIIZZ(c1bnk.LJFF())) {
                        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateTabSyncMsgData, reset. tabId:");
                        sb.append(c1bnk.LIZLLL());
                        sb.append(" tabType:");
                        sb.append(c1bnk.LJFF());
                        sb.append(" response time:");
                        sb.append(jOptLong);
                        String strRelease = StringBuilderCache.release(sb);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c806920VeJ.getClass();
                            PLog.LJFF("HomeDataService", strRelease);
                        }
                        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
                        if (interfaceC852610XQaLIZLLL != null) {
                            String strLIZLLL = c1bnk.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "";
                            }
                            interfaceC852610XQaLIZLLL.LJFF(10000, jOptLong, strLIZLLL);
                        }
                    }
                }
            }
        }
    }

    public static void LJJII(C1BOO c1boo, List list) {
        List<C1BNJ> listLJFF;
        Object next;
        C1BOD c1bodLJIILIIL;
        List<C2208231BNy> listLJFF2;
        Object next2;
        List<C2208391BOo> mutableList;
        Object next3;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realRemoveTab, ");
        sb.append(list);
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        if (C2208461BOv.LIZLLL == 2 && (listLJFF = c1boo.LJFF()) != null) {
            Iterator<T> it = listLJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1BNJ c1bnj = (C1BNJ) next;
            if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF2 = c1bodLJIILIIL.LJFF()) != null) {
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                List<String> listLIZLLL = C2208461BOv.LIZIZ().LIZLLL();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZLLL) {
                    if (!list.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                List<C1BOZ> listLJIIJ = C2208461BOv.LIZIZ().LJIIJ();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listLJIIJ) {
                    if (!CollectionsKt___CollectionsKt.contains(list, ((C2208251BOa) obj2).LIZ())) {
                        arrayList2.add(obj2);
                    }
                }
                for (Object obj3 : list) {
                    Iterator<T> it2 = listLJFF2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next3 = it2.next();
                            if (Intrinsics.areEqual(((C1BNK) next3).LIZLLL(), obj3)) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    C1BNK c1bnk = (C1BNK) next3;
                    if (c1bnk != null) {
                        c1bnk.LIZ = false;
                    }
                }
                C2208461BOv c2208461BOv3 = C2208461BOv.LIZ;
                C1BOW.LIZ.LJIJJLI(arrayList, arrayList2);
                C2208461BOv.LJIIIZ();
                List listLIZ = C2208281BOd.LIZ();
                Iterator it3 = ((ArrayList) listLIZ).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (Intrinsics.areEqual(((C2208401BOp) next2).LIZ, "homepage_home")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C2208401BOp c2208401BOp = (C2208401BOp) next2;
                if (c2208401BOp != null) {
                    List<C2208391BOo> list2 = c2208401BOp.LIZLLL;
                    if (list2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : list2) {
                            if (!list.contains(((C2208391BOo) obj4).LIZ)) {
                                arrayList3.add(obj4);
                            }
                        }
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                    } else {
                        mutableList = null;
                    }
                    c2208401BOp.LIZLLL = mutableList;
                }
                List<MultiTabChangeEvent> list3 = C2208361BOl.LIZ;
                C2208361BOl.LJFF(listLIZ, MultiTabChangeEvent.Reason.OFFLINE_TAB, new C781740Uen(null, null, 3), null, null, 24);
            }
        }
    }

    public final void LJIILIIL(final C21293218El c21293218El, boolean z) throws JSONException {
        String curSecUserId;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        if (AccountProxyService.userService().isLogin()) {
            curSecUserId = AccountProxyService.userService().getCurSecUserId();
        } else {
            curSecUserId = "";
        }
        String str = c21293218El.LIZ;
        if (!z && !Intrinsics.areEqual(str, "sync_local_data") && C2208331BOi.LJFF(curUserId) && !((Boolean) HpTabDataRequestInterceptExp.LIZ.getValue()).booleanValue()) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ignoreSyncLocal ");
            sb.append(z);
            sb.append(", first request, not sync local data yet, abort ");
            sb.append(str);
            sb.append('.');
            c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
            C1BP7.LIZLLL.LJIIIZ(1, null, false);
            return;
        }
        if (Intrinsics.areEqual(str, "sync_local_data") && !C2208331BOi.LJFF(curUserId)) {
            C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not first request, abort ");
            sb2.append(str);
            sb2.append('.');
            c806920VeJ2.LIZLLL("HomeDataService", StringBuilderCache.release(sb2));
            C1BP7.LIZLLL.LJIIIZ(2, null, false);
            return;
        }
        if (Intrinsics.areEqual(str, "warm_launch") && (!C1BP3.LIZIZ() || !C1BP3.LIZ())) {
            C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("warm_launch fraquency, abort ");
            sb3.append(str);
            sb3.append('.');
            c806920VeJ3.LIZLLL("HomeDataService", StringBuilderCache.release(sb3));
            C1BP7.LIZLLL.LJIIIZ(5, null, false);
            return;
        }
        if (Intrinsics.areEqual(str, "net_resume")) {
            C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("isLastFailed=");
            sb4.append(C1BP3.LIZIZ);
            c806920VeJ4.LIZLLL("HomeDataRenewManager", StringBuilderCache.release(sb4));
            if (!C1BP3.LIZIZ || !C1BP3.LIZIZ() || !C1BP3.LIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("net_resume fraquency, abort ");
                sb5.append(str);
                sb5.append('.');
                c806920VeJ4.LIZLLL("HomeDataService", StringBuilderCache.release(sb5));
                C1BP7.LIZLLL.LJIIIZ(6, null, false);
                return;
            }
        }
        if (!C02HD.LIZ && !this.LJFF) {
            C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("StatisticLoggerWrapper un-init, register did init, reason ");
            sb6.append(c21293218El.LIZ);
            sb6.append('.');
            c806920VeJ5.LIZLLL("HomeDataService", StringBuilderCache.release(sb6));
            ((CopyOnWriteArrayList) C02HD.LJFF).add(new C02HE() { // from class: com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl$doFetchData$1
                /* JADX WARN: Type inference failed for: r0v6, types: [T, io.reactivex.disposables.Disposable] */
                @Override // X.C02HE
                public final void onInit() {
                    C02HD.LIZ(this);
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("StatisticLoggerWrapper inited, re-request home tab, device id: ");
                    sb7.append(deviceId);
                    c806920VeJ6.LIZLLL("HomeDataService", StringBuilderCache.release(sb7));
                    if (!TextUtils.isEmpty(deviceId)) {
                        this.LIZ.LJIIIIZZ(new C21293218El(c21293218El.LIZ, null, null, null, null, null, null, null, null, null, 8190));
                    } else {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(objectRef, (Ref.ObjectRef<Disposable>) this.LIZ, (HomeDataServiceImpl) c21293218El, (C21293218El) 21), 72));
                    }
                }
            });
            this.LJFF = true;
            C1BP7.LIZLLL.LJIIIZ(3, null, false);
            return;
        }
        if (Intrinsics.areEqual(c21293218El.LIZ, "mpf_create") && this.LJIIIIZZ.compareAndSet(false, true)) {
            if (!AccountProxyService.get().hasTTTokenInited()) {
                C806920VeJ c806920VeJ6 = C806920VeJ.LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("hasTokenInited:FALSE, will waiting:");
                Lazy lazy = HpRenderReqWaitToken.LIZJ;
                sb7.append(((Boolean) lazy.getValue()).booleanValue());
                c806920VeJ6.LIZLLL("HomeDataService", StringBuilderCache.release(sb7));
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    AccountProxyService.get().addTokenInitListener(new C0VYM() { // from class: X.1BPD
                        @Override // X.C0VYM
                        public final void onInitComplete() {
                            this.LIZ.LJJIII(c21293218El, jCurrentTimeMillis, false);
                        }
                    });
                    C1241530iIu.LIZIZ.LIZ().postDelayed(new Runnable() { // from class: X.1BPA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJIII(c21293218El, jCurrentTimeMillis, true);
                        }
                    }, ((Number) HpRenderColdReqTimeOutConfig.LIZ.getValue()).longValue());
                    return;
                }
                C2208491BOy.LIZIZ(1, 0L, false);
            } else {
                C2208491BOy.LIZIZ(0, 0L, false);
            }
        }
        this.LIZLLL = SystemClock.elapsedRealtime();
        this.LIZIZ = 0;
        c21293218El.LIZJ = curUserId;
        Intrinsics.checkNotNull(curSecUserId);
        Intrinsics.checkNotNullParameter(curSecUserId, "<set-?>");
        c21293218El.LIZLLL = curSecUserId;
        if (c21293218El.LJ != null && c21293218El.LJII != null) {
            C806920VeJ c806920VeJ7 = C806920VeJ.LIZIZ;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("fetchHomeTabData, timestamp: ");
            sb8.append(c21293218El.LJ);
            String strRelease = StringBuilderCache.release(sb8);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ7.getClass();
                PLog.LJFF("HomeDataService", strRelease);
            }
        } else {
            C2208301BOf c2208301BOfLIZIZ = C2208281BOd.LIZIZ(curUserId);
            C806920VeJ c806920VeJ8 = C806920VeJ.LIZIZ;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("fetchHomeTabData, timestamp: ");
            sb9.append(c2208301BOfLIZIZ.LJ());
            String strRelease2 = StringBuilderCache.release(sb9);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ8.getClass();
                PLog.LJFF("HomeDataService", strRelease2);
            }
            c21293218El.LJ = c2208301BOfLIZIZ.LJ();
            c21293218El.LJFF = c2208301BOfLIZIZ.LJI();
            c21293218El.LJI = c2208301BOfLIZIZ.LJFF();
            c21293218El.LJII = c2208301BOfLIZIZ.LIZIZ();
            c21293218El.LJIIIIZZ = c2208301BOfLIZIZ.LJFF;
            c21293218El.LJIIIZ = c2208301BOfLIZIZ.LJI;
            c21293218El.LJIIJ = c2208301BOfLIZIZ.LIZJ();
            c21293218El.LJIIL = c2208301BOfLIZIZ.LIZLLL();
            c21293218El.LJIIJJI = c2208301BOfLIZIZ.LIZ();
        }
        LJJI(c21293218El);
    }

    public final void LJJIII(C21293218El c21293218El, long j, boolean z) {
        if (this.LJIIIZ.compareAndSet(false, true)) {
            C2208491BOy.LIZIZ(1, System.currentTimeMillis() - j, z);
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reqRenderAfterTokenInit. is Trigger by TimeOut:");
            sb.append(z);
            c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
            LJIIIIZZ(c21293218El);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(final X.C1BOO r14, java.lang.String r15, final java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl.LJIIZILJ(X.1BOO, java.lang.String, java.lang.String):void");
    }

    public final void LJIL(Long l, String str, String str2, String str3) {
        LJJIIJ(false);
        if (!LJJIIJZLJL(l, str, str2, str3)) {
            LJIJJLI(str2);
        }
    }

    public final boolean LJJIIJZLJL(Long l, String str, String str2, String str3) throws JSONException {
        C2208301BOf c2208301BOfLIZIZ;
        Long lLJ;
        boolean z;
        boolean zBooleanValue;
        if (!HpAccountSwitchHotSwitchOptExp.LIZ()) {
            c2208301BOfLIZIZ = C2208331BOi.LIZ(str);
        } else {
            c2208301BOfLIZIZ = C2208281BOd.LIZIZ(str);
        }
        Long lLJ2 = null;
        if (c2208301BOfLIZIZ != null) {
            lLJ = c2208301BOfLIZIZ.LJ();
        } else {
            lLJ = null;
        }
        long jLongValue = 0;
        boolean zBooleanValue2 = false;
        if (lLJ != null && c2208301BOfLIZIZ.LJ().longValue() > 0 && !Intrinsics.areEqual(l, c2208301BOfLIZIZ.LJ())) {
            z = true;
        } else {
            z = false;
        }
        if (!C1BP6.LIZIZ.LJI() || !z || c2208301BOfLIZIZ == null || c2208301BOfLIZIZ.LIZIZ() == null) {
            return false;
        }
        C806920VeJ.LIZIZ.LIZLLL("HomeDataService", "isEditTimestampExpire: try re fetch data.");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryReFetchData, timestamp: ");
        if (c2208301BOfLIZIZ != null) {
            lLJ2 = c2208301BOfLIZIZ.LJ();
        }
        sb.append(lLJ2);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            PLog.LJFF("HomeDataService", strRelease);
        }
        this.LIZIZ = 0;
        Long lLJ3 = c2208301BOfLIZIZ.LJ();
        if (lLJ3 != null) {
            jLongValue = lLJ3.longValue();
        }
        Boolean boolLJI = c2208301BOfLIZIZ.LJI();
        if (boolLJI != null) {
            zBooleanValue = boolLJI.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolLJFF = c2208301BOfLIZIZ.LJFF();
        if (boolLJFF != null) {
            zBooleanValue2 = boolLJFF.booleanValue();
        }
        List<C1BOY> listLIZIZ = c2208301BOfLIZIZ.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        List<C1BOY> list = c2208301BOfLIZIZ.LJFF;
        List<C1BOY> list2 = c2208301BOfLIZIZ.LJI;
        List<C1BOY> listLIZJ = c2208301BOfLIZIZ.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZ = c2208301BOfLIZIZ.LIZ();
        String strLIZLLL = c2208301BOfLIZIZ.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        LJJI(new C21293218El(str2, false, str, str3, Long.valueOf(jLongValue), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), listLIZIZ, list, list2, listLIZJ, listLIZ, strLIZLLL));
        return true;
    }
}
