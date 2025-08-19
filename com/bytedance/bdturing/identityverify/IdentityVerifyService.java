package com.bytedance.bdturing.identityverify;

import X.AbstractC825440WJn;
import X.C01ZZ;
import X.C08RN;
import X.C0WBQ;
import X.C0WBR;
import X.C0WCB;
import X.C0WJB;
import X.C0WK6;
import X.C0WKG;
import X.C0WKQ;
import X.C0WKR;
import X.C0WKS;
import X.C0WKU;
import X.C0WLE;
import X.C825670WKk;
import X.HandlerC826170WMi;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class IdentityVerifyService extends C0WKR implements ITuringVerifyService {
    public static volatile IdentityVerifyService sInstance;
    public boolean isOnVerify;
    public IdentityVerifyDialog mDialog;
    public C08RN mDialogCallback;
    public AbstractC825440WJn mRequest;
    public String mSubType = "";
    public String mResultTicket = "";

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return 14 == i;
    }

    public C08RN getDialogCallback() {
        return this.mDialogCallback;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return this.isOnVerify;
    }

    public static IdentityVerifyService getInstance() {
        if (sInstance == null) {
            synchronized (IdentityVerifyService.class) {
                if (sInstance == null) {
                    sInstance = new IdentityVerifyService();
                }
            }
        }
        return sInstance;
    }

    public synchronized void setVerifySate(boolean z) {
        EventReport.LIZLLL(this.mRequest, "IdentityVerifyService", z);
        this.isOnVerify = z;
    }

    @Override // X.C0WKR, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        IdentityVerifyDialog identityVerifyDialog = this.mDialog;
        if (identityVerifyDialog != null && identityVerifyDialog.isShowing() && this.mDialog.getHostActivity() == activity) {
            setVerifySate(false);
            this.mDialog.dismiss();
            this.mDialog = null;
        }
    }

    public void reportVerifyResult(final JSONObject jSONObject, final C0WKG c0wkg) {
        C0WCB c0wcb = C0WBR.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0WCd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, NumberFormatException {
                String appId;
                String strOptString;
                try {
                    String strLJII = c0wkg.LJII();
                    if (!TextUtils.isEmpty(strLJII)) {
                        JSONObject jSONObject2 = new JSONObject();
                        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                        JSONObject jSONObjectOptJSONObject = null;
                        if (bdTuringConfig != null) {
                            appId = bdTuringConfig.getAppId();
                        } else {
                            appId = null;
                        }
                        long j = 0;
                        try {
                            if (!TextUtils.isEmpty(appId)) {
                                j = Long.parseLong(appId);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        jSONObject2.put("aid", j);
                        jSONObject2.put(Scene.SCENE_SERVICE, c0wkg.LJIILJJIL);
                        jSONObject2.put("detail", c0wkg.LJIIZILJ);
                        JSONObject jSONObject3 = jSONObject;
                        if (jSONObject3 != null) {
                            jSONObjectOptJSONObject = jSONObject3.optJSONObject("ext_data");
                        }
                        if (jSONObjectOptJSONObject == null) {
                            strOptString = "";
                        } else {
                            strOptString = jSONObjectOptJSONObject.optString("ticket");
                        }
                        jSONObject2.put("ticket", strOptString);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Charset charset = Charsets.UTF_8;
                        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charset);
                        C0HQO httpClient = C0WBQ.LIZ.LIZ.getHttpClient();
                        HashMap map = new HashMap();
                        map.put("Content-Type", "application/json; charset=utf-8");
                        new JSONObject(new String(httpClient.post(strLJII, map, bytes), charset)).optInt("err_code", -1);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.identityverify.IdentityVerifyService$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        };
        HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
        if (handlerC826170WMi != null) {
            handlerC826170WMi.post(runnable);
        }
    }

    public boolean isVerifySuccess(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("error_code", -1);
            String strOptString2 = jSONObject.optString("error_msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_data");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("ticket");
            } else {
                strOptString = "";
            }
            this.mResultTicket = strOptString;
            if ("certificate_success".equals(strOptString2) && iOptInt == 0) {
                return true;
            }
            C01ZZ.LIZIZ("errorCode", Integer.valueOf(iOptInt), jSONObject2);
            C01ZZ.LIZIZ("errorMsg", strOptString2, jSONObject2);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) {
        final AbstractC825440WJn abstractC825440WJn2;
        final boolean z;
        if (abstractC825440WJn instanceof C0WK6) {
            z = abstractC825440WJn.LJII;
            abstractC825440WJn2 = ((C0WK6) abstractC825440WJn).LJIILL;
        } else {
            abstractC825440WJn2 = null;
            z = false;
        }
        if (abstractC825440WJn2 != null && (abstractC825440WJn2 instanceof C0WKG)) {
            if (isOnVerify()) {
                c0wjb.LIZ(998, null);
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                EventReport.LJJJJL(abstractC825440WJn, "IdentityVerifyService");
                return true;
            }
            abstractC825440WJn.getClass();
            final Activity activityLIZJ = AbstractC825440WJn.LIZJ();
            this.mRequest = abstractC825440WJn;
            if (activityLIZJ != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0WKP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        AbstractC825440WJn abstractC825440WJn3 = abstractC825440WJn2;
                        if (((C0WKG) abstractC825440WJn3).LJIJI && !z) {
                            C825650WKi c825650WKi = C825650WKi.LIZ;
                            if (C825650WKi.LJ("common").optInt("identity_use_dialog_v2", 0) == 1) {
                                this.e.verifyWithDialogV2(activityLIZJ, abstractC825440WJn2, c0wjb);
                                return;
                            } else {
                                this.e.verifyWithDialog(activityLIZJ, abstractC825440WJn2, c0wjb);
                                return;
                            }
                        }
                        this.e.verifyWithOutDialog(activityLIZJ, abstractC825440WJn3, c0wjb);
                    }
                });
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("errorMsg", "topActivity is null", jSONObject);
            noticeResult(false, jSONObject, c0wjb);
            return true;
        }
        JSONObject jSONObject2 = new JSONObject();
        C01ZZ.LIZIZ("errorMsg", "request type is not CertifyRequest!", jSONObject2);
        c0wjb.LIZ(996, jSONObject2);
        return true;
    }

    public void verifyWithOutDialog(Activity activity, AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) {
        try {
            EventReport.LJIIIZ(2, this.mRequest);
            setVerifySate(true);
            doVerify((C0WKG) abstractC825440WJn, activity, c0wjb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService", "verifyWithOutDialog", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("errorMsg", "doVerify exception", jSONObject);
            noticeResult(false, jSONObject, c0wjb);
        }
    }

    public void noticeResult(boolean z, JSONObject jSONObject, C0WJB c0wjb) {
        setVerifySate(false);
        this.mDialog = null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        C01ZZ.LIZIZ("subtype", this.mSubType, jSONObject2);
        C01ZZ.LIZIZ("ticket", this.mResultTicket, jSONObject2);
        C01ZZ.LIZIZ("notify_data", jSONObject2, jSONObject);
        if (c0wjb != null) {
            try {
                if (z) {
                    c0wjb.onSuccess(0, jSONObject);
                } else {
                    c0wjb.LIZ(1, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService", "noticeResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void verifyWithDialog(final Activity activity, final AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) throws JSONException {
        try {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            this.mDialog = new IdentityVerifyDialog(activity, new C08RN() { // from class: X.0WKN
                @Override // X.C08RN
                public final void onConfirm() throws JSONException {
                    EventReport.LJIIIIZZ(0, this.LIZLLL.mRequest);
                    this.LIZLLL.doVerify((C0WKG) abstractC825440WJn, activity, c0wjb);
                }

                @Override // X.C08RN
                public final void onCancel() throws JSONException {
                    EventReport.LJIIIIZZ(1, this.LIZLLL.mRequest);
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this.LIZLLL);
                    this.LIZLLL.setVerifySate(false);
                    JSONObject jSONObject = new JSONObject();
                    C01ZZ.LIZIZ("errorMsg", "cert verify cancel by user", jSONObject);
                    this.LIZLLL.noticeResult(false, jSONObject, c0wjb);
                }
            });
            if (!activity.isFinishing() && !this.mDialog.isShowing()) {
                activity.getApplication().registerActivityLifecycleCallbacks(this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mDialog);
                EventReport.LJIIIZ(0, this.mRequest);
                setVerifySate(true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService", "verifyWithDialog", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EventReport.LJIIIZ(1, this.mRequest);
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            }
            if (c0wjb != null) {
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("errorMsg", "hand cert verify fail", jSONObject);
                c0wjb.LIZ(1, jSONObject);
            }
        }
    }

    public void verifyWithDialogV2(final Activity activity, final AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) throws JSONException {
        try {
            this.mDialogCallback = new C08RN() { // from class: X.0WKO
                @Override // X.C08RN
                public final void onConfirm() throws JSONException {
                    EventReport.LJIIIIZZ(0, this.LIZLLL.mRequest);
                    this.LIZLLL.doVerify((C0WKG) abstractC825440WJn, activity, c0wjb);
                }

                @Override // X.C08RN
                public final void onCancel() throws JSONException {
                    EventReport.LJIIIIZZ(1, this.LIZLLL.mRequest);
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this.LIZLLL);
                    this.LIZLLL.setVerifySate(false);
                    JSONObject jSONObject = new JSONObject();
                    C01ZZ.LIZIZ("errorMsg", "cert verify cancel by user", jSONObject);
                    this.LIZLLL.noticeResult(false, jSONObject, c0wjb);
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) IdentityDialogActivity.class));
            EventReport.LJIIIZ(0, this.mRequest);
            setVerifySate(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService", "verifyWithDialogV2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EventReport.LJIIIZ(1, this.mRequest);
            if (activity != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            }
            if (c0wjb != null) {
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("errorMsg", "hand cert verify fail", jSONObject);
                c0wjb.LIZ(1, jSONObject);
            }
        }
    }

    public void doVerify(C0WKG c0wkg, Activity activity, C0WJB c0wjb) throws JSONException {
        C0WKU identityVerifyDepend;
        String str = c0wkg.LJIILJJIL;
        String str2 = c0wkg.LJIILLIIL;
        String str3 = c0wkg.LJIILL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===>execute:scene=");
        sb.append(str);
        sb.append(":channel=");
        sb.append(str2);
        sb.append(":flow=");
        sb.append(str3);
        StringBuilderCache.release(sb);
        this.mSubType = c0wkg.LJIJJ;
        C825670WKk c825670WKk = C0WBQ.LIZ;
        BdTuringConfig bdTuringConfig = c825670WKk.LIZ;
        if (bdTuringConfig != null) {
            identityVerifyDepend = bdTuringConfig.getIdentityVerifyDepend();
        } else {
            identityVerifyDepend = null;
        }
        if (identityVerifyDepend != null) {
            try {
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, str);
                map.put("flow", str3);
                map.put("cert_app_id", c825670WKk.LIZ.getAppId());
                map.put("mode", "0");
                map.put("source", str2);
                map.put("use_new_api", "true");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("detail", c0wkg.LJIIZILJ);
                map.put("biz_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (!TextUtils.isEmpty(c0wkg.LJIJ)) {
                    map.put("ticket", c0wkg.LJIJ);
                }
                c825670WKk.LIZ.getRegionType();
                C0WKQ c0wkq = new C0WKQ(activity, map);
                c825670WKk.LIZ.getThemeConfig();
                identityVerifyDepend.LIZ(c0wkq, new C0WKS(this, c0wjb, c0wkg));
                EventReport.LJIIJ(0, this.mRequest);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.identityverify.IdentityVerifyService", "doVerify", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                EventReport.LJIIJ(1, this.mRequest);
                JSONObject jSONObject2 = new JSONObject();
                C01ZZ.LIZIZ("msg", "load cert sdk failed", jSONObject2);
                noticeResult(false, jSONObject2, c0wjb);
                return;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        C01ZZ.LIZIZ("msg", "certVerifyDepend is null", jSONObject3);
        noticeResult(false, jSONObject3, c0wjb);
    }
}
