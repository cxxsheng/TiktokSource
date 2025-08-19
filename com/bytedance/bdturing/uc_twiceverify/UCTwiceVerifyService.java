package com.bytedance.bdturing.uc_twiceverify;

import X.AbstractC825440WJn;
import X.C01ZZ;
import X.C0WBP;
import X.C0WBQ;
import X.C0WJB;
import X.C0WK0;
import X.C0WK6;
import X.C0WLE;
import X.C825550WJy;
import X.InterfaceC804510VaQ;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class UCTwiceVerifyService implements ITuringVerifyService {
    public boolean isOnVerify;
    public AbstractC825440WJn mRequest;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return 17 == i;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return this.isOnVerify;
    }

    public synchronized void setOnVerify(boolean z) {
        EventReport.LIZLLL(this.mRequest, "UCTwiceVerify", z);
        this.isOnVerify = z;
    }

    public void doVerify(C0WK0 c0wk0, C0WJB c0wjb) throws JSONException {
        InterfaceC804510VaQ ucTwiceVerifyDepend;
        String str;
        JSONObject jSONObject;
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        JSONObject jSONObject2 = null;
        if (bdTuringConfig != null) {
            ucTwiceVerifyDepend = bdTuringConfig.getUcTwiceVerifyDepend();
        } else {
            ucTwiceVerifyDepend = null;
        }
        try {
            jSONObject = new JSONObject(c0wk0.LJIILJJIL);
            try {
                str = c0wk0.LJIILL;
            } catch (Exception e) {
                e = e;
                jSONObject2 = jSONObject;
                CatcherTrace.reportThrowable(e, "c.b.bdt.uc_twiceverify.UCTwiceVerifyService", "doVerify", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                str = "";
                jSONObject = jSONObject2;
                if (ucTwiceVerifyDepend == null) {
                }
                JSONObject jSONObject3 = new JSONObject();
                C01ZZ.LIZIZ("msg", "depend is null or decision is null", jSONObject3);
                noticeResult(false, jSONObject3, c0wjb);
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (ucTwiceVerifyDepend == null && jSONObject != null) {
            setOnVerify(true);
            boolean zLIZ = ucTwiceVerifyDepend.LIZ(jSONObject, new C825550WJy(this, str, c0wjb));
            int i = !zLIZ ? 1 : 0;
            AbstractC825440WJn abstractC825440WJn = this.mRequest;
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("key", "uc_twice_verify_start");
                jSONObject4.put("result", i);
                EventReport.onEvent("turing_verify_sdk", jSONObject4, abstractC825440WJn);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bdt.EventReport", "ucTwiceVerifyStart", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            if (!zLIZ) {
                JSONObject jSONObject5 = new JSONObject();
                C01ZZ.LIZIZ("msg", "UCTwiceVerify start failed", jSONObject5);
                noticeResult(false, jSONObject5, c0wjb);
                return;
            }
            return;
        }
        JSONObject jSONObject32 = new JSONObject();
        C01ZZ.LIZIZ("msg", "depend is null or decision is null", jSONObject32);
        noticeResult(false, jSONObject32, c0wjb);
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) throws JSONException {
        final AbstractC825440WJn abstractC825440WJn2;
        if (abstractC825440WJn instanceof C0WK6) {
            abstractC825440WJn2 = ((C0WK6) abstractC825440WJn).LJIILL;
        } else {
            abstractC825440WJn2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "uc_twice_verify_received");
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "ucTwiceParamReceive", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
        if (abstractC825440WJn2 != null && (abstractC825440WJn2 instanceof C0WK0)) {
            if (isOnVerify()) {
                c0wjb.LIZ(998, null);
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                EventReport.LJJJJL(abstractC825440WJn, "UC_Twice_Verify");
                return true;
            }
            this.mRequest = abstractC825440WJn;
            abstractC825440WJn.getClass();
            Activity activityLIZJ = AbstractC825440WJn.LIZJ();
            if (activityLIZJ != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0WJz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.c.doVerify((C0WK0) abstractC825440WJn2, c0wjb);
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
        C01ZZ.LIZIZ("errorMsg", "request type is not UCTwiceVerifyRequest!", jSONObject3);
        c0wjb.LIZ(996, jSONObject3);
        return true;
    }

    public void noticeResult(boolean z, JSONObject jSONObject, C0WJB c0wjb) {
        setOnVerify(false);
        if (c0wjb != null) {
            if (z) {
                c0wjb.onSuccess(0, jSONObject);
            } else {
                c0wjb.LIZ(1, jSONObject);
            }
        }
    }
}
