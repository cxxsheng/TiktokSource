package com.ss.android.ugc.aweme.account.web;

import X.C0V2W;
import X.C0VM8;
import X.C0VMX;
import X.C800370VLc;
import X.C800460VLl;
import X.C810030VjK;
import X.C810080VjP;
import X.InterfaceC537170KvI;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.api.IBDAccountCoreApi;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LoginSuccessJsHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(340));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 389));

    public final void LIZIZ(JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject != null) {
                C810030VjK c810030VjKLIZ = C0V2W.LIZ(jSONObjectOptJSONObject);
                if (c810030VjKLIZ.LIZ > 0) {
                    boolean zIsLogin = AccountProxyService.userService().isLogin();
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HybridLoginSucessCallbackMethod login success, userInfo: ");
                    sb.append(c810030VjKLIZ);
                    sb.append(", data: ");
                    sb.append(jSONObjectOptJSONObject);
                    AccountLog.LIZJ("monitor_hybrid_login_callback", StringBuilderCache.release(sb));
                    C800460VLl.LJIILIIL(c810030VjKLIZ);
                    IBDAccount iBDAccountLIZ = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    String str = UserManager.c;
                    iBDAccountLIZ.LJII(C0VMX.LIZ.LJ());
                    ((IBDAccountCoreApi) this.LIZIZ.getValue()).LJIILL("login", null);
                    Bundle bundle = new Bundle();
                    boolean zLJIIJ = MultiAccountsDataManager.LJIIJ(c810030VjKLIZ);
                    if (zIsLogin && !Intrinsics.areEqual(String.valueOf(c810030VjKLIZ.LIZ), curUserId)) {
                        bundle.putBoolean("need_restart", zLJIIJ);
                    } else {
                        bundle.putBoolean("need_restart", false);
                    }
                    bundle.putBoolean("block_bind_phone", true);
                    bundle.putString("auth_from_app", "for do not alert contact");
                    bundle.putBoolean("show_fill_detail", false);
                    C800370VLc.LIZ(bundle).continueWith((Continuation<Bundle, TContinuationResult>) new Continuation() { // from class: X.0VI2
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            if (!task.isFaulted()) {
                                User userLIZJ = C800460VLl.LIZJ();
                                MultiAccountsDataManager.LJIILIIL(userLIZJ.getNickname(), C800420VLh.LIZ(userLIZJ));
                            }
                            Object result = task.getResult();
                            if (result == null) {
                                return new Bundle();
                            }
                            return result;
                        }
                    }, Task.BACKGROUND_EXECUTOR).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.0VIK
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            if (!task.isFaulted()) {
                                C800460VLl.LJII(C800460VLl.LIZJ());
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    TerminalMonitor.monitorStatusRate("monitor_hybrid_login_callback", 0, LIZ(c810030VjKLIZ, 0, "login sucess", bundle.getBoolean("need_restart", false)));
                    if (interfaceC537170KvI != null) {
                        interfaceC537170KvI.onSuccess(0);
                        return;
                    }
                    return;
                }
                TerminalMonitor.monitorStatusRate("monitor_hybrid_login_callback", 1, LIZ(null, 1, "Deserializer error", false));
                if (interfaceC537170KvI == null) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("msg", "Deserializer error");
                jSONObject2.put("err_code", 1);
                interfaceC537170KvI.onFailed(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                return;
            }
            TerminalMonitor.monitorStatusRate("monitor_hybrid_login_callback", 1, LIZ(null, 2, "Get User Info Json Error", false));
            if (interfaceC537170KvI == null) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("msg", "Get User Info Json Error");
            jSONObject3.put("err_code", 2);
            interfaceC537170KvI.onFailed(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
    }

    public static JSONObject LIZ(C810080VjP c810080VjP, int i, String str, boolean z) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str);
        eventJsonBuilderNewBuilder.addValuePair("needRestart", Integer.valueOf(z ? 1 : 0));
        if (c810080VjP != null) {
            eventJsonBuilderNewBuilder.addValuePair("uid", Long.valueOf(c810080VjP.LIZ));
            eventJsonBuilderNewBuilder.addValuePair("isNewUser", Integer.valueOf(c810080VjP.LJI ? 1 : 0));
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }
}
