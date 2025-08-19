package com.bytedance.android.service.manager.alliance;

import X.C446350HVm;
import android.app.Application;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IAllianceServiceImplOfMock implements IAllianceService {
    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean allowStartOthersProcessFromSmp() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean allowSyncInSmpWhenProcessIsolate() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean depthsInMainProcess(Context context) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void doAfterProcessIsolationProtected(Runnable runnable) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean hasWaked() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public String isRiskDevice(Context context, C446350HVm c446350HVm) {
        return "";
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean isRiskDevice(Context context, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean isStartByAlliance(Context context) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public IsSupportWakeUp isSupportWakeUp(Context context) {
        return null;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onApplicationInit(String str, Context context) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onAttachBaseContext(Application application) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onBackgroundProcessAlive(String str) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onEventV3(boolean z, String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onEventV3WithHttp(boolean z, String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onInitOnProcessIsolationProtectedMode() {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onMainProcessStart() {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onSmpProcessStart(Context context, Object obj, String str, SmpProcessInitCallback smpProcessInitCallback) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onWorkerApplicationStart() {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void reportEventByHttpNow(Context context, String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void startClientAccountRetryTask(String str) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void updateSettings(Context context, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean verifySign(String str, String str2) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void wakeUpTargetPartner(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public ICommonInstrumentation getInstrumentationService() {
        return new ICommonInstrumentationImplOfMock();
    }
}
