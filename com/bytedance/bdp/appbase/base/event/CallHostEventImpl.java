package com.bytedance.bdp.appbase.base.event;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CallHostEventImpl implements ICallHostEvent {
    @Override // com.bytedance.bdp.appbase.base.event.ICallHostEvent
    public void sendEventV3(String str, String str2) {
        doSendEventV3(str, str2);
    }

    @Override // com.bytedance.bdp.appbase.base.event.ICallHostEvent
    public void sendEventV3Async(String str, String str2) {
        doSendEventV3(str, str2);
    }

    @Override // com.bytedance.bdp.appbase.base.event.ICallHostEvent
    public void sendEventV3Sync(String str, String str2) {
        doSendEventV3(str, str2);
    }

    private void doSendEventV3(String str, String str2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ev.cal8", "dosenev3", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("CallHostEventImpl", "JSON params format error.");
            }
        } else {
            jSONObject = null;
        }
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV3(str, jSONObject);
    }

    @Override // com.bytedance.bdp.appbase.base.event.ICallHostEvent
    public void sendEventV1(String str, String str2, String str3, long j, long j2, String str4) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str4)) {
            try {
                jSONObject = new JSONObject(str4);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ev.cal8", "senev1", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("CallHostEventImpl", "JSON params format error.");
            }
        } else {
            jSONObject = null;
        }
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).sendEventV1(str, str2, str3, j, j2, jSONObject);
    }
}
