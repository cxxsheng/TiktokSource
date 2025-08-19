package com.bytedance.ies.ugc.aweme.tempo.impl.bridge;

import X.AbstractC812540VnN;
import X.C1868210ybg;
import X.C801390VPa;
import X.C814310VqE;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.LoginBridge$Companion$loginCancelCallback$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class LoginBridge extends AbstractC812540VnN {
    public static final /* synthetic */ int LIZIZ = 0;

    static {
        new Companion();
    }

    @Override // X.AbstractC812540VnN
    public final Object LIZ(List<?> list) {
        Object orNull;
        Object objCreateFailure;
        Map map;
        Object obj;
        String str;
        Object orNull2;
        FunctionToken functionToken;
        Context context = null;
        if (list == null) {
            orNull = null;
        } else {
            try {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.tem1.im.br.log42", "h", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (orNull instanceof Map) {
            map = (Map) orNull;
        } else {
            map = null;
        }
        if (map == null) {
            obj = null;
        } else {
            obj = map.get("platform");
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (list == null) {
            orNull2 = null;
        } else {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        if (orNull2 instanceof FunctionToken) {
            functionToken = (FunctionToken) orNull2;
        } else {
            functionToken = null;
        }
        C1868210ybg c1868210ybg = this.LIZ;
        if (c1868210ybg != null) {
            context = c1868210ybg.LIZLLL;
        }
        Activity activity = ViewUtils.getActivity(context);
        if (activity != null) {
            Companion.LIZ(this.LIZ, activity, str, functionToken);
        } else {
            C814310VqE.LIZ(new IllegalStateException("cannot get current Activity"));
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C814310VqE.LIZ(thM1869exceptionOrNullimpl);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* loaded from: classes13.dex */
    public static final class Companion {
        public static void LIZIZ(C1868210ybg c1868210ybg, FunctionToken functionToken) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, CoroutineStart.UNDISPATCHED, new LoginBridge$Companion$loginSuccessCallback$1(c1868210ybg, functionToken, null), 1, null);
        }

        public static void LIZ(final C1868210ybg c1868210ybg, Activity activity, String platform, final FunctionToken functionToken) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(platform, "platform");
            Bundle bundle = new Bundle();
            if (AccountProxyService.userService().isLogin()) {
                bundle.putAll(AccountProxyService.get().buildSwitchBundle(false));
            }
            if (!AccountProxyService.userService().isLogin()) {
                final Runnable runnable = null;
                if (!TextUtils.isEmpty(platform)) {
                    for (C801390VPa c801390VPa : AccountProxyService.loginService().LJFF()) {
                        if (TextUtils.equals(platform, c801390VPa.LIZIZ)) {
                            bundle.putString("setting_page", "feedback_faq_list_page");
                            bundle.putBoolean("is_login", true);
                            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                            loginParamBuilder.setActivity(activity);
                            loginParamBuilder.setEnterFrom("");
                            loginParamBuilder.LIZLLL = bundle;
                            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VU6
                                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                                public final void onResult(int i, int i2, Object obj) {
                                    if (i == 1) {
                                        if (i2 == 1) {
                                            LoginBridge.Companion.LIZIZ(c1868210ybg, functionToken);
                                            return;
                                        }
                                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, CoroutineStart.UNDISPATCHED, new LoginBridge$Companion$loginCancelCallback$1(c1868210ybg, functionToken, null), 1, null);
                                        Runnable runnable2 = runnable;
                                        if (runnable2 == null) {
                                            return;
                                        }
                                        runnable2.run();
                                    }
                                }
                            });
                            iLoginServiceLoginService.LJJIJLIJ(loginParamBuilder.build(), c801390VPa);
                            return;
                        }
                    }
                }
                AccountProxyService.showLogin(activity, "", "", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0VU5
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        LoginBridge.Companion.LIZIZ(c1868210ybg, functionToken);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle2) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, CoroutineStart.UNDISPATCHED, new LoginBridge$Companion$loginCancelCallback$1(c1868210ybg, functionToken, null), 1, null);
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                });
                return;
            }
            LIZIZ(c1868210ybg, functionToken);
        }
    }
}
