package com.tt.miniapp.event.remedy.delegate;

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
public class DelegateLoadDomReady extends AbsEventDelegate {
    public volatile boolean mHasDomReady;
    public volatile boolean mHasLoadStart;

    private void reset() {
        if (this.mHasDomReady && this.mHasLoadStart) {
            this.mHasDomReady = false;
            this.mHasLoadStart = false;
        }
    }

    public DelegateLoadDomReady(InnerEventHandler innerEventHandler) {
        super(innerEventHandler);
    }

    private boolean needPrepareData(EventEntity eventEntity) {
        if (eventEntity.innerHandled || !"mp_load_start".equals(eventEntity.eventName)) {
            return false;
        }
        this.mHasLoadStart = true;
        if (this.mHasDomReady) {
            reset();
            return false;
        }
        if (!"micro_app".equals(eventEntity.eventData.optString("_param_for_special"))) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.event.remedy.AbsEventDelegate
    public boolean handle(EventEntity eventEntity) throws JSONException {
        if (needPrepareData(eventEntity)) {
            JSONObject jSONObject = new JSONObject();
            EventHelper.copyBasicCommonParams(eventEntity.eventData, jSONObject);
            try {
                jSONObject.put("total_duration", 0).put("result_type", "cancel").put("error_msg", "process killed");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.rem3.del.del15", "h", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("DelegateLoadDomReady", "mp_load_dom_ready json exp!", e);
            }
            EventEntity eventEntity2 = new EventEntity("mp_load_domready", jSONObject, false);
            keepKeyVal(eventEntity2);
            add(eventEntity2);
            return false;
        }
        if ("mp_load_domready".equals(eventEntity.eventName)) {
            this.mHasDomReady = true;
            reset();
            if (eventEntity.innerHandled) {
                keepKeyVal(eventEntity);
                update(eventEntity);
                return true;
            }
            if (this.mList.size() > 0) {
                return !remove(eventEntity);
            }
        }
        return false;
    }
}
