package com.bytedance.android.ug.legacy.bargain;

import X.AbstractC21647719h2;
import X.C1522770pcW;
import X.C1FR4;
import X.C2002107m4;
import X.C232200oH;
import X.C565630M0g;
import X.InterfaceC2137908Ja;
import Y.ACallableS436S0100000_50;
import Y.AObjectS185S0100000_50;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BargainServiceImpl {
    public static final Lazy<BargainServiceImpl> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS348S0000000_50.get$arr$(246));
    public final LinkedList<C1FR4> LIZ = new LinkedList<>();

    public BargainServiceImpl() {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1FR6
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "BargainServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if ((i != 1 && i != 2) || !C232200oH.LIZ()) {
                    return;
                }
                Task.callInBackground(new ACallableS436S0100000_50(this.a, 2));
            }
        });
    }

    public final void LIZLLL() {
        final C1FR4 c1fr4;
        if (C232200oH.LIZ() && (c1fr4 = (C1FR4) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZ)) != null) {
            FragmentActivity fragmentActivity = c1fr4.b;
            if (fragmentActivity != null && c1fr4.a != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity).ql1(c1fr4.a, new AObjectS185S0100000_50(c1fr4, 0));
                C565630M0g.LIZ(c1fr4.b).Cl1(c1fr4.a, new AObjectS185S0100000_50(c1fr4, 1));
                C565630M0g.LIZ(c1fr4.b).sl1(c1fr4.a, new AObjectS185S0100000_50(c1fr4, 2));
                C2002107m4.Yk1(c1fr4.b, c1fr4.a, new InterfaceC2137908Ja() { // from class: X.1FR5
                    @Override // X.InterfaceC2137908Ja
                    public final void Uj(Aweme aweme) {
                        C1FR4 c1fr42 = c1fr4;
                        if (!c1fr42.e) {
                            return;
                        }
                        if (c1fr42.LIZ()) {
                            BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
                            BargainCountdownTaskManager.LIZ();
                        } else {
                            BargainCountdownTaskManager bargainCountdownTaskManager2 = BargainCountdownTaskManager.LIZ;
                            BargainCountdownTaskManager.LIZIZ();
                        }
                    }
                });
                return;
            }
            CrashlyticsWrapper.log("bargain_count_down", "registerAwemeStatus: fragmentActivity == null || lifecycleOwner == null");
            ALog.e("bargain_count_down", "registerAwemeStatus: fragmentActivity == null || lifecycleOwner == null");
        }
    }

    public final void LIZ(List<C1522770pcW> bargainCountDownList) {
        Intrinsics.checkNotNullParameter(bargainCountDownList, "bargainCountDownList");
        if (C232200oH.LIZ()) {
            if (!AccountService.LIZLLL().userService().isLogin()) {
                ALog.e("bargain_count_down", "applyTask: User is not login.");
                return;
            }
            BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
            synchronized (bargainCountdownTaskManager) {
                if (!BargainCountdownTaskManager.LJIIJJI) {
                    EventBusWrapper.register(bargainCountdownTaskManager);
                    BargainCountdownTaskManager.LJIIJJI = true;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply Task: list = ");
            sb.append(bargainCountDownList);
            ALog.e("bargain_count_down", StringBuilderCache.release(sb));
            BargainCountdownTaskManager.LIZLLL = bargainCountDownList;
            BargainCountdownTaskManager.LIZ();
        }
    }

    public final JSONObject LIZIZ(String str) throws JSONException {
        String curUserId;
        List<C1522770pcW> listLIZJ;
        C1522770pcW c1522770pcW;
        IAccountUserService iAccountUserServiceUserService;
        if (C232200oH.LIZ()) {
            BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
            JSONObject jSONObject = new JSONObject();
            IAccountService iAccountService = AccountProxyService.get();
            String strLJFF = null;
            if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(curUserId);
            sb.append('_');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(strRelease)) {
                C1522770pcW c1522770pcW2 = BargainCountdownTaskManager.LJFF;
                if (c1522770pcW2 != null) {
                    strLJFF = c1522770pcW2.LJFF();
                }
                if (TextUtils.equals(strRelease, strLJFF) && (c1522770pcW = BargainCountdownTaskManager.LJFF) != null) {
                    jSONObject.put("task_total_time", c1522770pcW.LJIIIIZZ());
                    Long l = BargainCountdownTaskManager.LJIIJ;
                    long jLJIIIIZZ = c1522770pcW.LJIIIIZZ();
                    if (l != null) {
                        Long l2 = BargainCountdownTaskManager.LJIIJ;
                        Intrinsics.checkNotNull(l2);
                        jLJIIIIZZ -= l2.longValue();
                    }
                    jSONObject.put("already_watch_time", jLJIIIIZZ);
                } else {
                    List<C1522770pcW> list = BargainCountdownTaskManager.LIZLLL;
                    if (list != null) {
                        for (C1522770pcW c1522770pcW3 : list) {
                            if (TextUtils.equals(strRelease, c1522770pcW3.LJFF())) {
                                jSONObject.put("task_total_time", c1522770pcW3.LJIIIIZZ());
                                jSONObject.put("already_watch_time", 0);
                                return jSONObject;
                            }
                        }
                    }
                    long j = BargainCountdownTaskManager.LIZLLL().getLong(strRelease, -1L);
                    if (j != -1) {
                        if (j == Long.MAX_VALUE && (listLIZJ = BargainCountdownTaskManager.LIZJ()) != null) {
                            for (C1522770pcW c1522770pcW4 : listLIZJ) {
                                if (TextUtils.equals(strRelease, c1522770pcW4.LJFF())) {
                                    jSONObject.put("task_total_time", c1522770pcW4.LJIIIIZZ());
                                    jSONObject.put("already_watch_time", c1522770pcW4.LJIIIIZZ());
                                    return jSONObject;
                                }
                            }
                        }
                        List<C1522770pcW> listLJ = BargainCountdownTaskManager.LJ();
                        if (listLJ != null) {
                            for (C1522770pcW c1522770pcW5 : listLJ) {
                                if (TextUtils.equals(strRelease, c1522770pcW5.LJFF())) {
                                    jSONObject.put("task_total_time", c1522770pcW5.LJIIIIZZ());
                                    jSONObject.put("already_watch_time", c1522770pcW5.LJIIIIZZ() - j);
                                    return jSONObject;
                                }
                            }
                        }
                    }
                }
            }
            return jSONObject;
        }
        return new JSONObject();
    }

    public final void LIZJ(FragmentActivity fragmentActivity, IBargainService$Page currentPage) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        boolean zLIZ = C232200oH.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initBargainManager enable : ");
        sb.append(zLIZ);
        sb.append(", fragmentActivity=");
        sb.append(fragmentActivity);
        CrashlyticsWrapper.log("bargain_count_down", StringBuilderCache.release(sb));
        if (zLIZ) {
            final C1FR4 c1fr4 = new C1FR4(fragmentActivity, fragmentActivity, currentPage);
            this.LIZ.add(c1fr4);
            if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0kaN
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        while (this.a.LIZ.contains(c1fr4)) {
                            this.a.LIZ.remove(c1fr4);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDestroy : size=");
                        sb2.append(this.a.LIZ.size());
                        CrashlyticsWrapper.log("bargain_count_down", StringBuilderCache.release(sb2));
                    }
                });
            }
            if (currentPage == IBargainService$Page.MainPage) {
                Task.callInBackground(new ACallableS436S0100000_50(this, 3));
            }
        }
    }
}
