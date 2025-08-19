package com.bytedance.bdturing.verify;

import X.AbstractC825440WJn;
import X.C0WBP;
import X.C0WJB;
import X.C0WLE;
import X.C825500WJt;
import X.C825510WJu;
import X.C825650WKi;
import X.InterfaceC825530WJw;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.twiceverify.TwiceVerifyWebActivity;
import com.bytedance.bdturing.twiceverify.TwiceVerifyWebActivityV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TwiceVerifyService implements ITuringVerifyService {
    public boolean isOnVerify;

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean isProcess(int i) {
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
                return true;
            case 12:
            default:
                return false;
        }
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService
    public synchronized boolean isOnVerify() {
        return this.isOnVerify;
    }

    public synchronized void setOnVerify(boolean z) {
        this.isOnVerify = z;
    }

    @Override // com.bytedance.bdturing.verify.ITuringVerifyService, X.InterfaceC825710WKo
    public boolean execute(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        Class<?> cls;
        if (C825510WJu.LIZ().LIZ == null) {
            return false;
        }
        if (isOnVerify()) {
            c0wjb.LIZ(998, null);
            C0WLE.LIZ().LIZLLL(abstractC825440WJn);
            EventReport.LJJJJL(abstractC825440WJn, "TwiceVerifyService");
            return true;
        }
        setOnVerify(true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "twice_verify_start");
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "twiceVerifyStart", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
        C825510WJu c825510WJuLIZ = C825510WJu.LIZ();
        c825510WJuLIZ.LIZIZ = new C825500WJt(this, abstractC825440WJn, c0wjb);
        c825510WJuLIZ.LIZJ = abstractC825440WJn;
        abstractC825440WJn.getClass();
        Activity activityLIZJ = AbstractC825440WJn.LIZJ();
        if (activityLIZJ != null) {
            Intent intent = new Intent();
            C825650WKi c825650WKi = C825650WKi.LIZ;
            if (C825650WKi.LJ("common").optInt("h5_load_retry_enable", 0) == 1) {
                cls = TwiceVerifyWebActivityV2.class;
            } else {
                cls = TwiceVerifyWebActivity.class;
            }
            intent.setClass(activityLIZJ, cls);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent);
        } else {
            InterfaceC825530WJw interfaceC825530WJw = c825510WJuLIZ.LIZIZ;
            if (interfaceC825530WJw != null) {
                ((C825500WJt) interfaceC825530WJw).LIZ(-1, "start verify error activity is null");
                return true;
            }
        }
        return true;
    }
}
