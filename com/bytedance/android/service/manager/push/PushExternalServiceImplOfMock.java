package com.bytedance.android.service.manager.push;

import android.content.Context;
import com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureService;
import com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureServiceImplOfMock;
import com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService;
import com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceServiceImplOfMock;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderServiceImplOfMock;
import com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor;
import com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitorImplOfMock;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorServiceImplOfMock;
import com.bytedance.android.service.manager.push.notification.INotificationMonitorService;
import com.bytedance.android.service.manager.push.notification.INotificationMonitorServiceImplOfMock;
import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushExternalServiceImplOfMock implements PushExternalService {
    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean allowStartNonMainProcess() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public String checkAndGetValidChannelId(Context context, String str) {
        return "";
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void createDefaultChannel(Context context) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean curIsWorkerProcess(Context context) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public ProcessEnum getWorkerProcess(Context context) {
        return null;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isAppNotifyOpen() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isNewUserLaunch() {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isSupportSystemPushPermissionDialog(Context context) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void onContentProviderLaunch(String str, String str2) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void onNotificationDelete(long j, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void registerSettingsUpdateListener(ISettingsUpdateListener iSettingsUpdateListener) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean requestNotificationPermissionBySysDialog(String str, RequestResultCallback requestResultCallback) {
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void requestSettings(List<String> list, boolean z) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void requestSettingsSynchronous(List<String> list, boolean z) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void showPush(JSONObject jSONObject, int i, String str) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void showPush(JSONObject jSONObject, int i, String str, boolean z) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void triggerSignalReport(String str) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void tryUpdateSender() {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void unRegisterSettingsUpdateListener(ISettingsUpdateListener iSettingsUpdateListener) {
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IClientFeatureService getClientFeatureService() {
        return new IClientFeatureServiceImplOfMock();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IClientIntelligenceService getClientIntelligenceService() {
        return new IClientIntelligenceServiceImplOfMock();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IMultiProcessMonitor getIMultiProcessMonitor() {
        return new IMultiProcessMonitorImplOfMock();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IMultiProcessEventSenderService getMultiProcessEventSenderService() {
        return new IMultiProcessEventSenderServiceImplOfMock();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public INotificationMonitorService getNotificationMonitorService() {
        return new INotificationMonitorServiceImplOfMock();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IPushSdkMonitorService getPushSdkMonitorService() {
        return new IPushSdkMonitorServiceImplOfMock();
    }
}
