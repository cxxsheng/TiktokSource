package com.tt.miniapp.event.remedy.delegate;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.remedy.AbsEventDelegate;
import com.tt.miniapp.event.remedy.EventEntity;
import com.tt.miniapp.event.remedy.InnerEventHandler;
import com.tt.miniapphost.EventHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DelegatePageLoadResult extends AbsEventDelegate {
    public DelegatePageLoadResult(InnerEventHandler innerEventHandler) {
        super(innerEventHandler);
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public EventEntity keepKeyVal(EventEntity eventEntity) throws JSONException {
        putKeyVal(eventEntity.eventData, "result_type", "cancel");
        if (!eventEntity.eventData.has("duration")) {
            putKeyVal(eventEntity.eventData, "duration", 0);
        }
        if (TextUtils.isEmpty(eventEntity.eventData.optString("error_msg", ""))) {
            putKeyVal(eventEntity.eventData, "error_msg", "process killed");
        }
        super.keepKeyVal(eventEntity);
        return eventEntity;
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public boolean handle(EventEntity eventEntity) throws JSONException {
        JSONObject jSONObject;
        if (!eventEntity.innerHandled && "mp_page_load_start".equals(eventEntity.eventName)) {
            try {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventEntity.eventData));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.rem3.del.del5", "h", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("DelegatePageLoadResult", "build page_load_result json exp!", e);
                jSONObject = new JSONObject();
            }
            EventHelper.copyBasicCommonParams(eventEntity.eventData, jSONObject);
            try {
                jSONObject.put("page_path", eventEntity.eventData.optString("page_path", "")).put("result_type", "cancel").put("duration", 0).put("error_msg", "process killed");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ev.rem3.del.del5", "h", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("DelegatePageLoadResult", "49411_put load_result json exp!", e2);
            }
            EventEntity eventEntity2 = new EventEntity("mp_page_load_result", jSONObject, false);
            keepKeyVal(eventEntity2);
            add(eventEntity2);
            return false;
        }
        if (!"mp_page_load_result".equals(eventEntity.eventName)) {
            return false;
        }
        if (eventEntity.innerHandled) {
            keepKeyVal(eventEntity);
            update(eventEntity);
            return true;
        }
        return !remove(eventEntity);
    }
}
