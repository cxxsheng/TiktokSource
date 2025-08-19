package com.bytedance.bdturing.senseless;

import O.O;
import X.AbstractC825440WJn;
import X.C01ZZ;
import X.C08NZ;
import X.C0WBP;
import X.C0WBQ;
import X.C0WBR;
import X.C0WJB;
import X.C0WK6;
import X.C0WKD;
import X.C0WLE;
import X.C0WLG;
import X.C0WLI;
import X.C0WLJ;
import X.C0WLM;
import X.C296590Bd8;
import X.C826090WMa;
import X.HandlerC826170WMi;
import X.InterfaceC825830WLa;
import X.InterfaceC825840WLb;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.comonui.TuringAlertDialog;
import com.bytedance.bdturing.senseless.SenselessVerifyService;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class SenselessVerifyService implements ITuringVerifyService {
    public static volatile SenselessVerifyService sInstance;
    public boolean asyncReportRunning;
    public TuringAlertDialog mDlg;
    public C0WLG mReportDog;
    public AbstractC825440WJn mRequest;
    public boolean preReportRunning;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        return 18 == i;
    }

    public AbstractC825440WJn getRiskRequest() {
        return this.mRequest;
    }

    public static SenselessVerifyService getInstance() {
        if (sInstance == null) {
            synchronized (SenselessVerifyService.class) {
                if (sInstance == null) {
                    sInstance = new SenselessVerifyService();
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000b  */
    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isOnVerify() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.preReportRunning     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto Lb
            boolean r0 = r1.asyncReportRunning     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            monitor-exit(r1)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdturing.senseless.SenselessVerifyService.isOnVerify():boolean");
    }

    private void doSecReport() throws JSONException {
        BdTuringConfig bdTuringConfig;
        String message;
        boolean zLIZ;
        int i = 0;
        if (C0WLI.LIZ().optBoolean("trigger_sec_sdk", false) && (bdTuringConfig = C0WBQ.LIZ.LIZ) != null && bdTuringConfig.getSecDepend() != null) {
            String appId = bdTuringConfig.getAppId();
            String installId = bdTuringConfig.getInstallId();
            String deviceId = bdTuringConfig.getDeviceId();
            if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(installId) && !TextUtils.isEmpty(deviceId)) {
                try {
                    zLIZ = bdTuringConfig.getSecDepend().LIZ(appId, deviceId, installId);
                    message = "";
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.SenselessVerifyService", "doSecReport", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    message = e.getMessage();
                    zLIZ = false;
                }
                AbstractC825440WJn abstractC825440WJn = this.mRequest;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("key", "senseless_trigger_sec");
                    if (!zLIZ) {
                        i = 1;
                    }
                    jSONObject.put("result", i);
                    if (!TextUtils.isEmpty(message)) {
                        jSONObject.put("custom", message);
                    }
                    EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "triggerSec", "org/json/JSONException", ProfileManager.VERSION);
                    C0WBP.LIZIZ(e2);
                }
            }
        }
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        AbstractC825440WJn abstractC825440WJn2;
        if (abstractC825440WJn instanceof C0WK6) {
            abstractC825440WJn2 = ((C0WK6) abstractC825440WJn).LJIILL;
        } else {
            abstractC825440WJn2 = null;
        }
        if (abstractC825440WJn2 != null && (abstractC825440WJn2 instanceof C0WKD)) {
            if (isOnVerify()) {
                c0wjb.LIZ(998, null);
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                EventReport.LJJJJL(abstractC825440WJn, "SenselessVerifyService");
                return true;
            }
            this.mRequest = abstractC825440WJn;
            C0WKD c0wkd = (C0WKD) abstractC825440WJn2;
            doVerify(Intrinsics.areEqual("nocaptcha", c0wkd.LJIILJJIL), c0wkd.LJ, c0wkd.LJIILJJIL, c0wkd.LJIILL, c0wjb);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        C01ZZ.LIZIZ("errorMsg", "request type is not available!", jSONObject);
        c0wjb.LIZ(996, jSONObject);
        return true;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0WLS] */
    private void startAsyncReport(final String str, final String str2) throws JSONException {
        Activity topActivity;
        this.asyncReportRunning = true;
        if (C0WLI.LIZ().optBoolean("collect_touch_event", false)) {
            C826090WMa c826090WMaLIZJ = C826090WMa.LIZJ();
            c826090WMaLIZJ.LIZJ = true;
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null && (topActivity = bdTuringConfig.getTopActivity()) != null) {
                c826090WMaLIZJ.LJII(topActivity);
            }
        }
        if (C0WLI.LIZ().optBoolean("collect_page_history", false)) {
            C826090WMa.LIZJ().LIZLLL = true;
        }
        final C0WLM c0wlmLIZ = C0WLM.LIZ();
        final ?? r8 = new InterfaceC825840WLb() { // from class: X.0WLS
            @Override // X.InterfaceC825840WLb
            public final void onSuccess() throws JSONException {
                EventReport.LJJIIZI(0, this.LIZ.mRequest, "async_collect", "");
                this.LIZ.asyncReportRunning = false;
            }

            @Override // X.InterfaceC825840WLb
            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                EventReport.LJJIIZI(i, this.LIZ.mRequest, "async_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                this.LIZ.asyncReportRunning = false;
            }
        };
        c0wlmLIZ.getClass();
        long jOptLong = C0WLI.LIZ().optLong("async_collect_time_out");
        if (jOptLong <= 0) {
            jOptLong = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        c0wlmLIZ.LIZIZ = jOptLong;
        C0WLG c0wlg = c0wlmLIZ.LIZ;
        if (c0wlg != null) {
            c0wlg.b = false;
            HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
            if (handlerC826170WMi != null) {
                QmiHandler.removeCallbacks2(handlerC826170WMi, c0wlg);
            }
        }
        C0WLG c0wlg2 = new C0WLG(new C0WLJ() { // from class: X.0WLL
            @Override // X.C0WLJ
            public final void LIZ() {
                final C0WLM c0wlm = c0wlmLIZ;
                final String str3 = str;
                final String str4 = str2;
                final InterfaceC825840WLb interfaceC825840WLb = r8;
                C0WLG c0wlg3 = c0wlm.LIZ;
                if (c0wlg3 != null) {
                    c0wlg3.b = false;
                    HandlerC826170WMi handlerC826170WMi2 = C0WBR.LIZ.LIZIZ;
                    if (handlerC826170WMi2 != null) {
                        QmiHandler.removeCallbacks2(handlerC826170WMi2, c0wlg3);
                    }
                }
                c0wlm.LJFF = 0;
                c0wlm.LIZJ(str3, str4, new InterfaceC825830WLa() { // from class: X.0WLQ
                    @Override // X.InterfaceC825830WLa
                    public final void onSuccess() {
                        InterfaceC825840WLb interfaceC825840WLb2 = interfaceC825840WLb;
                        if (interfaceC825840WLb2 != null) {
                            interfaceC825840WLb2.onSuccess();
                        }
                    }

                    @Override // X.InterfaceC825830WLa
                    public final void onFail(JSONObject jSONObject) {
                        InterfaceC825840WLb interfaceC825840WLb2 = interfaceC825840WLb;
                        if (interfaceC825840WLb2 != null) {
                            interfaceC825840WLb2.LIZ(1, jSONObject);
                        }
                    }

                    @Override // X.InterfaceC825830WLa
                    public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                        C0WLM c0wlm2 = c0wlm;
                        int i2 = c0wlm2.LJFF + 1;
                        c0wlm2.LJFF = i2;
                        if (i2 < 3) {
                            EventReport.LJJIIJZLJL(SenselessVerifyService.getInstance().getRiskRequest(), c0wlm.LJFF, "async_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            c0wlm.LIZJ(str3, str4, this, 1000L);
                        } else {
                            InterfaceC825840WLb interfaceC825840WLb2 = interfaceC825840WLb;
                            if (interfaceC825840WLb2 == null) {
                                return;
                            }
                            interfaceC825840WLb2.LIZ(i, jSONObject);
                        }
                    }
                }, 0L);
            }
        });
        c0wlmLIZ.LIZ = c0wlg2;
        long j = c0wlmLIZ.LIZIZ;
        if (!c0wlg2.b) {
            c0wlg2.b = true;
            C0WBR.LIZ.LIZ(j, c0wlg2);
        }
        c0wlmLIZ.LIZLLL = System.currentTimeMillis();
    }

    private void doVerify(boolean z, String str, String str2, String str3, C0WJB c0wjb) throws JSONException {
        doSecReport();
        if (!z && c0wjb != null) {
            c0wjb.LIZ(1, null);
        }
        reportPreCollectData(z, str, str2, str3, c0wjb);
        startAsyncReport(str2, str3);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0WLO] */
    public void reportPreCollectData(final boolean z, final String str, final String str2, final String str3, final C0WJB c0wjb) {
        this.preReportRunning = true;
        if (z) {
            C0WLG c0wlg = this.mReportDog;
            if (c0wlg != null) {
                c0wlg.b = false;
                HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
                if (handlerC826170WMi != null) {
                    QmiHandler.removeCallbacks2(handlerC826170WMi, c0wlg);
                }
            }
            this.mReportDog = new C0WLG(new C0WLJ() { // from class: X.0WLK
                @Override // X.C0WLJ
                public final void LIZ() throws JSONException {
                    SenselessVerifyService senselessVerifyService = this;
                    if (senselessVerifyService.preReportRunning) {
                        AbstractC825440WJn abstractC825440WJn = senselessVerifyService.mRequest;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("key", "senseless_report_timeout");
                            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "senselessReportTimeOut", "org/json/JSONException", ProfileManager.VERSION);
                            C0WBP.LIZIZ(e);
                        }
                        this.showFailDlg("", "", z, str, str2, str3, c0wjb);
                    }
                }
            });
            long j = 2000;
            long jOptLong = C0WLI.LIZ().optLong("report_time_out", 2000L);
            if (jOptLong > 0) {
                j = jOptLong;
            }
            C0WLG c0wlg2 = this.mReportDog;
            if (!c0wlg2.b) {
                c0wlg2.b = true;
                C0WBR.LIZ.LIZ(j, c0wlg2);
            }
        }
        final C0WLM c0wlmLIZ = C0WLM.LIZ();
        final ?? r10 = new InterfaceC825840WLb() { // from class: X.0WLO
            @Override // X.InterfaceC825840WLb
            public final void onSuccess() throws JSONException {
                SenselessVerifyService senselessVerifyService = this;
                senselessVerifyService.preReportRunning = false;
                EventReport.LJJIIZI(0, senselessVerifyService.mRequest, "pre_collect", "");
                if (z) {
                    c0wjb.onSuccess(0, null);
                }
            }

            @Override // X.InterfaceC825840WLb
            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                EventReport.LJJIIZI(i, this.mRequest, "pre_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (z) {
                    this.showFailDlg(jSONObject.optString("message"), jSONObject.optString("sec_message"), z, str, str2, str3, c0wjb);
                    return;
                }
                this.preReportRunning = false;
            }
        };
        c0wlmLIZ.LJ = 0;
        C0WLM.LIZLLL(str2, str3, new InterfaceC825830WLa() { // from class: X.0WLP
            @Override // X.InterfaceC825830WLa
            public final void onSuccess() {
                InterfaceC825840WLb interfaceC825840WLb = r10;
                if (interfaceC825840WLb != null) {
                    interfaceC825840WLb.onSuccess();
                }
            }

            @Override // X.InterfaceC825830WLa
            public final void onFail(JSONObject jSONObject) {
                InterfaceC825840WLb interfaceC825840WLb = r10;
                if (interfaceC825840WLb != null) {
                    interfaceC825840WLb.LIZ(1, jSONObject);
                }
            }

            @Override // X.InterfaceC825830WLa
            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                C0WLM c0wlm = c0wlmLIZ;
                int i2 = c0wlm.LJ + 1;
                c0wlm.LJ = i2;
                if (i2 < 3) {
                    EventReport.LJJIIJZLJL(SenselessVerifyService.getInstance().getRiskRequest(), c0wlmLIZ.LJ, "pre_collect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    C0WLM c0wlm2 = c0wlmLIZ;
                    String str4 = str2;
                    String str5 = str3;
                    c0wlm2.getClass();
                    C0WLM.LIZLLL(str4, str5, this, 1000L);
                    return;
                }
                InterfaceC825840WLb interfaceC825840WLb = r10;
                if (interfaceC825840WLb == null) {
                    return;
                }
                interfaceC825840WLb.LIZ(i, jSONObject);
            }
        }, 0L);
    }

    public void showFailDlg(String str, String str2, final boolean z, final String str3, final String str4, final String str5, final C0WJB c0wjb) throws JSONException {
        Activity topActivity;
        C0WLG c0wlg = this.mReportDog;
        if (c0wlg != null && c0wlg.b) {
            c0wlg.b = false;
            HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
            if (handlerC826170WMi != null) {
                QmiHandler.removeCallbacks2(handlerC826170WMi, c0wlg);
            }
        }
        if (this.mDlg != null) {
            return;
        }
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            topActivity = bdTuringConfig.getTopActivity();
        } else {
            topActivity = null;
        }
        if (topActivity != null) {
            C296590Bd8 c296590Bd8 = new C296590Bd8();
            if (TextUtils.isEmpty(str)) {
                str = topActivity.getString(R.string.__res_0x7f11b428);
            }
            c296590Bd8.LIZ = str;
            new StringBuilder();
            if (TextUtils.isEmpty(str2)) {
                str2 = topActivity.getString(R.string.__res_0x7f11b422);
            }
            c296590Bd8.LIZIZ = O.C(str2, "\n\n", str3);
            c296590Bd8.LIZJ = topActivity.getString(R.string.__res_0x7f11b421);
            c296590Bd8.LIZLLL = topActivity.getString(R.string.__res_0x7f11b427);
            TuringAlertDialog turingAlertDialog = new TuringAlertDialog(topActivity, c296590Bd8, true, new C08NZ() { // from class: X.0WLR
                @Override // X.C08NZ
                public final void LIZ() throws JSONException {
                    EventReport.LJJIIZ(1, this.mRequest);
                    this.mDlg.dismiss();
                    SenselessVerifyService senselessVerifyService = this;
                    senselessVerifyService.mDlg = null;
                    senselessVerifyService.preReportRunning = false;
                    C0WJB c0wjb2 = c0wjb;
                    if (c0wjb2 != null) {
                        c0wjb2.LIZ(1, null);
                    }
                }

                @Override // X.C08NZ
                public final void onCancel() throws JSONException {
                    EventReport.LJJIIZ(1, this.mRequest);
                    this.mDlg.dismiss();
                    SenselessVerifyService senselessVerifyService = this;
                    senselessVerifyService.mDlg = null;
                    senselessVerifyService.preReportRunning = false;
                    C0WJB c0wjb2 = c0wjb;
                    if (c0wjb2 != null) {
                        c0wjb2.LIZ(1, null);
                    }
                }

                @Override // X.C08NZ
                public final void LIZIZ() throws JSONException {
                    this.mDlg.dismiss();
                    SenselessVerifyService senselessVerifyService = this;
                    senselessVerifyService.mDlg = null;
                    EventReport.LJJIIZ(0, senselessVerifyService.mRequest);
                    this.reportPreCollectData(z, str3, str4, str5, c0wjb);
                }
            });
            this.mDlg = turingAlertDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog);
            AbstractC825440WJn abstractC825440WJn = this.mRequest;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", "senseless_dialog_display");
                if (!TextUtils.isEmpty("")) {
                    jSONObject.put("custom", "");
                }
                EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "senselessDialogDisplay", "org/json/JSONException", ProfileManager.VERSION);
                C0WBP.LIZIZ(e);
                return;
            }
        }
        this.preReportRunning = false;
        if (c0wjb != null) {
            c0wjb.LIZ(1, null);
        }
    }
}
