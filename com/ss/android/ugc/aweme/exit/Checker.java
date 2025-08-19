package com.ss.android.ugc.aweme.exit;

import X.C1G8Y;
import X.C2376611Htw;
import X.HandlerC2376601Htv;
import android.content.Context;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class Checker {
    public static final String LJ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public static final int[] LJFF = {1, 5, 10, 15};
    public static volatile Checker LJI = null;
    public final C2376611Htw LIZ = new C2376611Htw(LJFF);
    public C1G8Y LIZIZ;
    public Context LIZJ;
    public HandlerC2376601Htv LIZLLL;

    public final void LIZIZ(Summary summary) {
        String json = GsonProtectorUtils.toJson(this.LIZ.LIZIZ, summary);
        if (Math.random() < this.LIZIZ.LIZJ) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Scene.SCENE_SERVICE, "app_exit_reason");
                jSONObject.put("predict", json);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject, "com.ss.android.ugc.aweme.exit.Checker", "com.ss.android.ugc.aweme.exit.Checker", "sendExitInfo", "(Lcom/ss/android/ugc/aweme/exit/Summary;)V", "0");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.exi1.Checker", "sendExitInfo", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        if (this.LIZIZ.LIZLLL) {
            try {
                PitayaCoreFactory.getCore(LJ).runTask("app_exit_reason", new PTYTaskData(new JSONObject(json)), new PTYTaskConfig(), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.exit.Checker.1
                    @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                    public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    }
                });
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.exi1.Checker", "sendExitInfo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ(int i, long j, Object obj) {
        if (QmiHandler.hasMessages2(this.LIZLLL, i)) {
            return;
        }
        HandlerC2376601Htv handlerC2376601Htv = this.LIZLLL;
        handlerC2376601Htv.sendMessageDelayed(Message.obtain(handlerC2376601Htv, i, obj), j);
    }
}
