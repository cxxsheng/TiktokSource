package com.tt.miniapp.event.remedy.delegate;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.remedy.AbsEventDelegate;
import com.tt.miniapp.event.remedy.EventEntity;
import com.tt.miniapp.event.remedy.InnerEventHandler;
import com.tt.miniapphost.EventHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DelegateLoadResult extends AbsEventDelegate {
    public String reportedCloudAppid;

    public DelegateLoadResult(InnerEventHandler innerEventHandler) {
        super(innerEventHandler);
        this.reportedCloudAppid = "";
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public boolean handle(EventEntity eventEntity) throws JSONException {
        JSONObject jSONObject;
        if (!eventEntity.innerHandled && "mp_load_start".equals(eventEntity.eventName)) {
            try {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventEntity.eventData));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.rem3.del.del6", "h", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("tma_DelegateLoadResult", "49411_build load_result json exp!", e);
                jSONObject = new JSONObject();
                EventHelper.copyBasicCommonParams(eventEntity.eventData, jSONObject);
            }
            try {
                jSONObject.put("result_type", "cancel").put("load_type", "").put("err_code", 0).put("error_msg", "process killed").put("load_state", "host_process_unknown");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ev.rem3.del.del6", "h", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("tma_DelegateLoadResult", "49411_put load_result json exp!", e2);
            }
            EventEntity eventEntity2 = new EventEntity("mp_load_result", jSONObject, false);
            keepKeyVal(eventEntity2);
            add(eventEntity2);
            return false;
        }
        if (!"mp_load_result".equals(eventEntity.eventName)) {
            return false;
        }
        JSONObject jSONObject2 = eventEntity.eventData;
        if (jSONObject2 != null) {
            String strOptString = jSONObject2.optString("mp_id");
            if (eventEntity.eventData.optString("render_type").equals("cloud")) {
                this.reportedCloudAppid = strOptString;
            } else if (!TextUtils.isEmpty(strOptString) && strOptString.equals(this.reportedCloudAppid)) {
                return false;
            }
        }
        if (eventEntity.innerHandled) {
            keepKeyVal(eventEntity);
            update(eventEntity);
            return true;
        }
        return !remove(eventEntity);
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public EventEntity keepKeyVal(EventEntity eventEntity) throws JSONException {
        if (TextUtils.isEmpty(eventEntity.eventData.optString("result_type", CharacterUtils.empty()))) {
            putKeyVal(eventEntity.eventData, "result_type", "cancel");
        }
        if (!eventEntity.eventData.has("duration")) {
            putKeyVal(eventEntity.eventData, "duration", 0);
        }
        if (!eventEntity.eventData.has("total_duration")) {
            putKeyVal(eventEntity.eventData, "total_duration", 0);
        }
        if (!eventEntity.eventData.has("load_state")) {
            putKeyVal(eventEntity.eventData, "load_state", "host_process_unknown");
        }
        if (TextUtils.isEmpty(eventEntity.eventData.optString("error_msg", CharacterUtils.empty()))) {
            putKeyVal(eventEntity.eventData, "error_msg", "process killed");
        }
        if (TextUtils.isEmpty(eventEntity.eventData.optString("load_image", CharacterUtils.empty()))) {
            putKeyVal(eventEntity.eventData, "load_image", "no_image");
        }
        super.keepKeyVal(eventEntity);
        return eventEntity;
    }
}
