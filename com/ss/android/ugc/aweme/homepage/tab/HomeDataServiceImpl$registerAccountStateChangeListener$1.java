package com.ss.android.ugc.aweme.homepage.tab;

import X.C1241530iIu;
import X.C1BOO;
import X.C1BP3;
import X.C1BP6;
import X.C1BPF;
import X.C21293218El;
import X.C2208461BOv;
import X.C806920VeJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.model.AccountListenerWorkType;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataService;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpAccountSwitchHotSwitchOptExp;
import com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataPreHandler;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabDataSLO;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class HomeDataServiceImpl$registerAccountStateChangeListener$1 implements IAccountService.ILoginOrLogoutListener {
    public final /* synthetic */ HomeDataServiceImpl a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "HomeDataServiceImpl";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final AccountListenerParam getListenerParam() {
        AccountListenerWorkType accountListenerWorkType;
        if (AccountLoginSuccessThreadPart2Experiment.LIZ() != 3 && AccountLoginSuccessThreadPart2Experiment.LIZ() != 4) {
            accountListenerWorkType = AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD;
        } else {
            accountListenerWorkType = AccountListenerWorkType.AFTER_LOGIN_WORKER_THREAD;
        }
        return new AccountListenerParam(accountListenerWorkType);
    }

    public HomeDataServiceImpl$registerAccountStateChangeListener$1(HomeDataServiceImpl homeDataServiceImpl) {
        this.a = homeDataServiceImpl;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, final User user) {
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountResult, type: ");
        sb.append(i);
        sb.append(", success: ");
        sb.append(z);
        sb.append(", loginReasonType: ");
        sb.append(i2);
        c806920VeJ.LIZLLL("HomeDataService", StringBuilderCache.release(sb));
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        IHomeDataService.LIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("account_change_");
        sb2.append(i);
        final String strRelease = StringBuilderCache.release(sb2);
        C1BP3.LIZ = -1L;
        C1BP3.LIZIZ = false;
        C1BP6.LIZIZ.LJ();
        this.a.getClass();
        IHandler iHandlerLIZ = C1241530iIu.LIZIZ.LIZ();
        final HomeDataServiceImpl homeDataServiceImpl = this.a;
        iHandlerLIZ.post(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl$registerAccountStateChangeListener$1$onAccountResult$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zLJI;
                final String uid;
                if (homeDataServiceImpl.LJI.get()) {
                    C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c806920VeJ2.getClass();
                        PLog.LJFF("HomeDataService", "onAccountResult, hot switching, abort this time.");
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(homeDataServiceImpl.LJIIJJI);
                if (HpAccountSwitchHotSwitchOptExp.LIZ()) {
                    C806920VeJ.LIZIZ.LIZLLL("HomeDataService", "onAccountResult HpAccountSwitchHotSwitchOptExp open, only fetch render data");
                    C2208461BOv.LIZ.LJIIJ(new ALambdaS982S0100000_46(homeDataServiceImpl, 91));
                    homeDataServiceImpl.LJIILL(new C21293218El(strRelease, null, null, null, null, null, null, null, null, null, 8190), true);
                    return;
                }
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                synchronized (c2208461BOv) {
                    c2208461BOv.LJIIIIZZ(null, false);
                    zLJI = C2208461BOv.LJI();
                }
                if (zLJI) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    homeDataServiceImpl.LJI.set(true);
                    C1BOO c1boo = C2208461BOv.LJI;
                    if (c1boo != null) {
                        final HomeDataServiceImpl homeDataServiceImpl2 = homeDataServiceImpl;
                        User user2 = user;
                        final String str = strRelease;
                        HomeTabDataPreHandler.LIZIZ(c1boo);
                        if (user2 == null || (uid = user2.getUid()) == null) {
                            uid = "0";
                        }
                        homeDataServiceImpl2.getClass();
                        C806920VeJ.LIZIZ.LIZLLL("HomeDataService", "accountSwitch");
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BP4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                                if (C2208461BOv.LJII()) {
                                    List listLIZ = C2208281BOd.LIZ();
                                    List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                                    C2208361BOl.LJFF(listLIZ, MultiTabChangeEvent.Reason.USER_LOGIN, new C781740Uen(null, null, 3), uid, null, 16);
                                }
                                homeDataServiceImpl2.LJIILL(new C21293218El(str, null, null, null, null, null, null, null, null, null, 8190), true);
                            }
                        });
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((C1BPF) it.next()).onResult(true);
                        }
                        HomeTabDataSLO.LIZJ(HomeTabDataSLO.HotSwitchResult.SUCCESS, str);
                    } else {
                        C806920VeJ.LIZIZ.LIZ("HomeDataService", "getNewData false");
                    }
                    homeDataServiceImpl.LJI.set(false);
                    return;
                }
                C806920VeJ.LIZIZ.LIZ("HomeDataService", "reLoadData false");
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((C1BPF) it2.next()).onResult(false);
                }
                HomeTabDataSLO.LIZJ(HomeTabDataSLO.HotSwitchResult.NO_SERVER_DATA, strRelease);
                homeDataServiceImpl.LJIILL(new C21293218El(strRelease, null, null, null, null, null, null, null, null, null, 8190), true);
            }
        });
    }
}
