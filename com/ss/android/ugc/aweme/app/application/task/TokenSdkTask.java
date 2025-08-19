package com.ss.android.ugc.aweme.app.application.task;

import X.C0IJF;
import X.C0VUO;
import X.C0VZ8;
import X.C0VZB;
import X.C343301Eu;
import X.C801330VOu;
import X.C803570VXk;
import X.C803580VXl;
import X.C803620VXp;
import X.C803630VXq;
import X.C803640VXr;
import X.InterfaceC801190VOg;
import Y.AContinuationS267S0000000_19;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class TokenSdkTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 524305;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public TokenSdkTask() {
        try {
            IECMallBootService iECMallBootServiceLJI = ECMallBootService.LJI();
            if (iECMallBootServiceLJI != null) {
                iECMallBootServiceLJI.LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.app24.ta.TokenSdkTask", "<i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("ECMallBootService#listenTokenInitialize() failed");
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String str;
        boolean z;
        CrashlyticsWrapper.log("TokenSdkTask");
        AccountService.LIZLLL().tryInit();
        C0VZB tTTokenConfig = AccountService.LIZLLL().getTTTokenConfig();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        TTTokenManager.LJI(appContextManager.getApplicationContext(), tTTokenConfig);
        if (C803640VXr.LIZ == null) {
            if (C0IJF.LJIIL().LIZJ(appContextManager.getApplicationContext(), "awe_network_x_token_disabled") == 0) {
                z = true;
            } else {
                z = false;
            }
            C803640VXr.LIZ = Boolean.valueOf(z);
        }
        boolean zBooleanValue = C803640VXr.LIZ.booleanValue();
        if (TTTokenManager.LIZ && zBooleanValue != TTTokenManager.LIZIZ) {
            C0VZ8.LJII().LJJIFFI(zBooleanValue);
            TTTokenManager.LIZIZ = zBooleanValue;
        }
        boolean zLIZJ = C343301Eu.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2046, 2139, 2148, 4023}));
        C803570VXk c803570VXkLIZJ = C803570VXk.LIZJ();
        C803630VXq c803630VXq = new C803630VXq();
        c803630VXq.LIZ = zLIZJ;
        C803620VXp c803620VXp = new C803620VXp(c803630VXq);
        c803570VXkLIZJ.getClass();
        C803580VXl.LIZIZ("TwiceVerifyManager", "init()");
        if (c803620VXp.LIZ) {
            InterfaceC801190VOg[] interfaceC801190VOgArr = {new InterfaceC801190VOg() { // from class: X.0VIM
                @Override // X.InterfaceC801190VOg
                public final String getName() {
                    return "verify";
                }

                @Override // X.InterfaceC801190VOg
                public final boolean LIZ(int i, final Map map, BaseApiResponse baseApiResponse, final C801280VOp c801280VOp) {
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject != null && jSONObject.optJSONObject("data") != null) {
                        JSONObject jSONObjectOptJSONObject = baseApiResponse.result.optJSONObject("data");
                        C803570VXk c803570VXkLIZJ2 = C803570VXk.LIZJ();
                        JSONObject jSONObject2 = baseApiResponse.result;
                        c803570VXkLIZJ2.getClass();
                        if (C803570VXk.LIZ(i, "", "", jSONObject2, true)) {
                            return C803570VXk.LIZJ().LJII(jSONObjectOptJSONObject, new C06SW() { // from class: X.0VIL
                                @Override // X.C06SW
                                public final void onFail() {
                                    ((C801280VOp) c801280VOp).LIZ(null, false, false);
                                }

                                @Override // X.C06SW
                                public final void LIZ(String str2, String str3, Map<String, String> map2, Map<String, Object> map3) {
                                    Map map4 = map;
                                    if (map4 != null && map4.get("mix_mode") != null) {
                                        boolean zEquals = ProfileManager.VERSION.equals(map.get("mix_mode"));
                                        HashMap map5 = (HashMap) map2;
                                        String str4 = (String) map5.get("sms_code_key");
                                        if (zEquals && !TextUtils.isEmpty(str4)) {
                                            map5.put("sms_code_key", StringUtils.encryptWithXor(str4));
                                        }
                                    }
                                    ((C801280VOp) c801280VOp).LIZ(map2, true, true);
                                }
                            });
                        }
                        return false;
                    }
                    return false;
                }
            }};
            C801330VOu.LIZIZ(interfaceC801190VOgArr);
            Collections.addAll(C801330VOu.LIZIZ, interfaceC801190VOgArr);
        }
        try {
            if (NetworkParams.addRetryRequestByHeaderCallback("x-tt-verify-passport-decision", new C0VUO() { // from class: X.0VUK
                @Override // X.C0VUO
                public final C0VUQ LIZ(Map<String, List<String>> map) throws InterruptedException {
                    String str2;
                    C0VUQ c0vuq = new C0VUQ();
                    if (map != null && !map.isEmpty()) {
                        Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry<String, List<String>> next = it.next();
                                List<String> value = next.getValue();
                                if (value != null && !value.isEmpty() && StringsKt__StringsJVMKt.equals("x-tt-verify-passport-decision", next.getKey(), true)) {
                                    str2 = next.getValue().get(0);
                                    break;
                                }
                            } else {
                                str2 = "";
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return c0vuq;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                Intrinsics.checkExpressionValueIsNotNull(itKeys, "eventParams.keys()");
                                while (itKeys.hasNext()) {
                                    String next2 = itKeys.next();
                                    if (!TextUtils.isEmpty(next2)) {
                                        jSONObject2.put(next2, jSONObjectOptJSONObject.opt(next2));
                                    }
                                }
                                C804750Vao.LIZ("passport_mfa_verify_notify", jSONObject2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.TwiceVerifyRetryRequestCallback", "monitorVerifyNotify", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            booleanRef.element = false;
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                            if (C803570VXk.LIZJ().LJII(jSONObject, new C06SW() { // from class: X.0VUL
                                @Override // X.C06SW
                                public final void onFail() {
                                    getClass();
                                    C0VYC.LIZLLL("TwiceVerifyRetryRequestCallback", "startTwiceVerify callback onFail()");
                                    countDownLatch.countDown();
                                }

                                @Override // X.C06SW
                                public final void LIZ(String str3, String str4, Map<String, String> map2, Map<String, Object> map3) throws JSONException {
                                    String mfaToken;
                                    getClass();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("startTwiceVerify callback onSuccess(), verifyWay=");
                                    sb.append(str3);
                                    sb.append(", ");
                                    sb.append("verifyTicket=");
                                    sb.append(str4);
                                    sb.append(", bizParams=");
                                    sb.append(map2);
                                    C0VYC.LIZLLL("TwiceVerifyRetryRequestCallback", StringBuilderCache.release(sb));
                                    booleanRef.element = true;
                                    if (TTTokenManager.LIZ) {
                                        C0VZ8 c0vz8LJII = C0VZ8.LJII();
                                        if (C0VZ8.M) {
                                            mfaToken = c0vz8LJII.h;
                                        } else {
                                            mfaToken = c0vz8LJII.LJIIJ().LIZIZ("mfa_token");
                                        }
                                    } else {
                                        mfaToken = null;
                                    }
                                    if (!TextUtils.isEmpty(mfaToken)) {
                                        Map map4 = linkedHashMap;
                                        Intrinsics.checkExpressionValueIsNotNull(mfaToken, "mfaToken");
                                        map4.put("x-tt-passport-mfa-token", mfaToken);
                                    }
                                    linkedHashMap.put("x-tt-passport-mfa-retry-tag", ProfileManager.VERSION);
                                    if (!((HashMap) map2).isEmpty()) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        for (Map.Entry entry : ((HashMap) map2).entrySet()) {
                                            String str5 = (String) entry.getKey();
                                            String str6 = (String) entry.getValue();
                                            if (str5 != null && str5.length() != 0 && str6 != null && str6.length() != 0) {
                                                if (StringsKt__StringsJVMKt.equals("sms_code_key", str5, true)) {
                                                    jSONObject3.put(str5, StringUtils.encryptWithXor(str6));
                                                } else {
                                                    jSONObject3.put(str5, str6);
                                                }
                                            }
                                        }
                                        Map map5 = linkedHashMap;
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "bizParamsJson.toString()");
                                        map5.put("x-tt-passport-mfa-retry-params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    }
                                    countDownLatch.countDown();
                                }
                            })) {
                                try {
                                    countDownLatch.await();
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.twi1.TwiceVerifyRetryRequestCallback", "onCallToRetryRequestByHeader", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                LIZJ(jSONObjectOptJSONObject, true);
                                return new C0VUQ(booleanRef.element, linkedHashMap);
                            }
                            LIZJ(jSONObjectOptJSONObject, false);
                            return c0vuq;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.sd.ac.twi1.TwiceVerifyRetryRequestCallback", "onCallToRetryRequestByHeader", "java/lang/Exception", ProfileManager.VERSION);
                            C0VYC.LIZ.LIZ(5, "TwiceVerifyRetryRequestCallback", "parse decision fail", e2);
                            return c0vuq;
                        }
                    }
                    return c0vuq;
                }

                public static void LIZJ(JSONObject jSONObject, boolean z2) {
                    String str2;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "eventParams.keys()");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next)) {
                                jSONObject2.put(next, jSONObject.opt(next));
                            }
                        }
                        if (z2) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        jSONObject2.put("result", str2);
                        C804750Vao.LIZ("passport_mfa_verify_result", jSONObject2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.TwiceVerifyRetryRequestCallback", "monitorVerifyResult", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            })) {
                str = "success";
            } else {
                str = "fail";
            }
            C803580VXl.LIZIZ("TwiceVerifyManager", "addRetryRequestByHeaderCallback ".concat(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.twi3", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C803580VXl.LIZJ(5, "TwiceVerifyManager", "addRetryRequestByHeaderCallback fail, switch to use error handler", th);
        }
        AccountProxyService.get().notifyTokenInitComplete();
        if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            Task.delay(600L).continueWith(new AContinuationS267S0000000_19(6), Task.BACKGROUND_EXECUTOR);
        }
    }
}
