package com.bytedance.bdturing.loginverify;

import X.AbstractC825440WJn;
import X.C01ZZ;
import X.C0WBP;
import X.C0WBQ;
import X.C0WBR;
import X.C0WJB;
import X.C0WK6;
import X.C0WKC;
import X.C0WKH;
import X.C0WKJ;
import X.C0WKK;
import X.C0WLE;
import X.HandlerC826170WMi;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class LoginVerifyService implements ITuringVerifyService {
    public boolean isOnVerify;
    public AbstractC825440WJn mRequest;
    public C0WKH mTimeOutWatchDog;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return 15 == i;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return this.isOnVerify;
    }

    private void stopWatchDog() {
        C0WKH c0wkh = this.mTimeOutWatchDog;
        if (c0wkh != null) {
            c0wkh.b = true;
            HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
            if (handlerC826170WMi != null) {
                QmiHandler.removeCallbacks2(handlerC826170WMi, c0wkh);
            }
            this.mTimeOutWatchDog = null;
        }
    }

    private synchronized void setVerifySate(boolean z) {
        EventReport.LIZLLL(this.mRequest, "LoginVerifyService", z);
        this.isOnVerify = z;
    }

    private void startWatchDog(C0WJB c0wjb) {
        stopWatchDog();
        C0WKH c0wkh = new C0WKH(this, c0wjb);
        this.mTimeOutWatchDog = c0wkh;
        C0WBR.LIZ.LIZ(600000L, c0wkh);
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) throws JSONException {
        final AbstractC825440WJn abstractC825440WJn2;
        String deviceId;
        JSONObject jSONObject = new JSONObject();
        try {
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null) {
                deviceId = bdTuringConfig.getDeviceId();
            } else {
                deviceId = "";
            }
            jSONObject.put("did", deviceId);
            jSONObject.put("key", "login_start");
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "loginVerifyStart", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
        if (abstractC825440WJn instanceof C0WK6) {
            abstractC825440WJn2 = ((C0WK6) abstractC825440WJn).LJIILL;
        } else {
            abstractC825440WJn2 = null;
        }
        if (abstractC825440WJn2 != null && (abstractC825440WJn2 instanceof C0WKC)) {
            if (isOnVerify()) {
                c0wjb.LIZ(998, null);
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                EventReport.LJJJJL(abstractC825440WJn, "LoginVerifyService");
                EventReport.LJIJJLI(false, abstractC825440WJn);
                return true;
            }
            this.mRequest = abstractC825440WJn;
            abstractC825440WJn.getClass();
            final Activity activityLIZJ = AbstractC825440WJn.LIZJ();
            if (activityLIZJ != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0WKI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.d.doLoginVerify(activityLIZJ, (C0WKC) abstractC825440WJn2, c0wjb);
                    }
                });
                return true;
            }
            JSONObject jSONObject2 = new JSONObject();
            C01ZZ.LIZIZ("errorMsg", "topActivity is null", jSONObject2);
            noticeResult(false, jSONObject2, c0wjb);
            return true;
        }
        JSONObject jSONObject3 = new JSONObject();
        C01ZZ.LIZIZ("errorMsg", "request type is not LoginVerifyRequest!", jSONObject3);
        c0wjb.LIZ(996, jSONObject3);
        EventReport.LJIJJLI(false, abstractC825440WJn);
        return true;
    }

    public void noticeResult(boolean z, JSONObject jSONObject, C0WJB c0wjb) {
        stopWatchDog();
        noticeLoginResult(z, jSONObject, c0wjb);
    }

    private void noticeLoginResult(boolean z, JSONObject jSONObject, C0WJB c0wjb) {
        setVerifySate(false);
        EventReport.LJIJJLI(z, this.mRequest);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        C01ZZ.LIZIZ("subtype", "login", jSONObject2);
        C01ZZ.LIZIZ("notify_data", jSONObject2, jSONObject);
        if (c0wjb != null) {
            try {
                if (z) {
                    c0wjb.onSuccess(0, jSONObject);
                } else {
                    c0wjb.LIZ(1, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.loginverify.LoginVerifyService", "noticeLoginResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void doLoginVerify(Activity activity, C0WKC c0wkc, C0WJB c0wjb) {
        C0WKJ loginVerifyDepend;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            loginVerifyDepend = bdTuringConfig.getLoginVerifyDepend();
        } else {
            loginVerifyDepend = null;
        }
        if (loginVerifyDepend != null) {
            try {
                setVerifySate(true);
                startWatchDog(c0wjb);
                if (!TextUtils.isEmpty(c0wkc.LJIILJJIL)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, c0wkc.LJIILJJIL, 0));
                }
                loginVerifyDepend.LIZ(activity, new JSONObject(), new C0WKK(this, c0wjb));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.loginverify.LoginVerifyService", "doLoginVerify", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("msg", "start login failed", jSONObject);
                noticeResult(false, jSONObject, c0wjb);
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        C01ZZ.LIZIZ("msg", "LoginVerifyDepend is null", jSONObject2);
        noticeResult(false, jSONObject2, c0wjb);
    }
}
