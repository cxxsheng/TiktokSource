package com.bytedance.android.service.manager.alliance;

import X.C446350HVm;
import android.app.Application;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface IAllianceService {
    boolean allowStartOthersProcessFromSmp();

    boolean allowSyncInSmpWhenProcessIsolate();

    boolean depthsInMainProcess(Context context);

    void doAfterProcessIsolationProtected(Runnable runnable);

    ICommonInstrumentation getInstrumentationService();

    boolean hasWaked();

    String isRiskDevice(Context context, C446350HVm c446350HVm);

    boolean isRiskDevice(Context context, boolean z);

    boolean isStartByAlliance(Context context);

    IsSupportWakeUp isSupportWakeUp(Context context);

    void onApplicationInit(String str, Context context);

    void onAttachBaseContext(Application application);

    void onBackgroundProcessAlive(String str);

    void onEventV3(boolean z, String str, JSONObject jSONObject);

    void onEventV3WithHttp(boolean z, String str, JSONObject jSONObject);

    void onInitOnProcessIsolationProtectedMode();

    void onMainProcessStart();

    void onSmpProcessStart(Context context, Object obj, String str, SmpProcessInitCallback smpProcessInitCallback);

    void onWorkerApplicationStart();

    void reportEventByHttpNow(Context context, String str, JSONObject jSONObject);

    void startClientAccountRetryTask(String str);

    void updateSettings(Context context, JSONObject jSONObject);

    boolean verifySign(String str, String str2);

    void wakeUpTargetPartner(JSONObject jSONObject);
}
