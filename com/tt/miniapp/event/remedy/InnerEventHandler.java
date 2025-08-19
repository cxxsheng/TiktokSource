package com.tt.miniapp.event.remedy;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.remedy.InnerEventHandler;
import com.tt.miniapp.event.remedy.delegate.DelegateLoadDetail;
import com.tt.miniapp.event.remedy.delegate.DelegateLoadDomReady;
import com.tt.miniapp.event.remedy.delegate.DelegateLoadResult;
import com.tt.miniapp.event.remedy.delegate.DelegatePageLoadResult;
import com.tt.miniapp.event.remedy.delegate.DelegateStayPage;
import com.tt.miniapp.mmkv.KVUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerEventHandler {
    public List<AbsEventDelegate> mDelegates = new ArrayList();
    public String mMiniAppId;

    public static void checkAndReportSavedEvents() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerEventHandler", "checkAndReportSavedEvents");
        }
        getCheckAndReportSavedEventsTask().start();
    }

    public static Chain<Object> getCheckAndReportSavedEventsTask() {
        Chain<Object> chainCreate = Chain.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ICnCall() { // from class: X.0Ivb
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return InnerEventHandler.lambda$getCheckAndReportSavedEventsTask$0(obj, flow);
            }
        });
    }

    public static SharedPreferences getEventSP() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            return null;
        }
        return KVUtil.getSharedPreferences(hostApplication, "mp_events_prefs");
    }

    public void clearEntity() {
        SharedPreferences eventSP = getEventSP();
        if (eventSP == null) {
            return;
        }
        eventSP.edit().clear().apply();
    }

    private void initDelegate() {
        this.mDelegates.add(new DelegateLoadResult(this));
        this.mDelegates.add(new DelegatePageLoadResult(this));
        this.mDelegates.add(new DelegateLoadDetail(this));
        this.mDelegates.add(new DelegateStayPage(this));
        this.mDelegates.add(new DelegateLoadDomReady(this));
    }

    public void onDied() {
        ArrayList arrayList = new ArrayList();
        for (AbsEventDelegate absEventDelegate : this.mDelegates) {
            List<EventEntity> finalLogs = absEventDelegate.getFinalLogs();
            if (finalLogs != null && !finalLogs.isEmpty()) {
                arrayList.addAll(finalLogs);
            }
            absEventDelegate.clear();
        }
        report(arrayList);
        this.mDelegates.clear();
    }

    public void delEntity(EventEntity eventEntity) {
        SharedPreferences eventSP = getEventSP();
        if (eventSP != null && eventEntity != null) {
            eventSP.edit().remove(EventEntityHelper.getSaveKey(this.mMiniAppId, eventEntity)).apply();
        }
    }

    public void onAlive(String str) {
        Iterator<AbsEventDelegate> it = this.mDelegates.iterator();
        while (it.hasNext()) {
            it.next().onAlive(str, this.mMiniAppId);
        }
    }

    public void saveEntity(EventEntity eventEntity) {
        SharedPreferences eventSP = getEventSP();
        if (eventSP != null && eventEntity != null) {
            eventSP.edit().putString(EventEntityHelper.getSaveKey(this.mMiniAppId, eventEntity), EventEntityHelper.getSaveVal(eventEntity)).apply();
        }
    }

    public InnerEventHandler(String str) {
        this.mMiniAppId = str;
        initDelegate();
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("49411_AbsInnerLogHandler: ");
            sb.append(str);
            BdpLogger.d("InnerEventHandler", StringBuilderCache.release(sb));
        }
    }

    public boolean handle(EventEntity eventEntity) {
        boolean z = eventEntity.innerHandled;
        Iterator<AbsEventDelegate> it = this.mDelegates.iterator();
        while (it.hasNext()) {
            boolean zHandle = it.next().handle(eventEntity);
            if (!z && !zHandle) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public static void report(List<EventEntity> list) {
        if (list != null && !list.isEmpty()) {
            BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
            if (bdpEventService == null) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InnerEventHandler", "report: null handler");
                    return;
                }
                return;
            }
            for (EventEntity eventEntity : list) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report: ");
                    sb.append(eventEntity);
                    BdpLogger.d("InnerEventHandler", StringBuilderCache.release(sb));
                }
                String str = eventEntity.eventName;
                JSONObject jSONObject = eventEntity.eventData;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                bdpEventService.sendEventV3(str, jSONObject);
            }
        }
    }

    public static EventEntity buildEntity(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new EventEntity(EventEntityHelper.getEventNameFromSaveKey(str), new JSONObject(str2), false);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ev.rem3.inn14", "buent4", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("InnerEventHandler", "host_check", e);
            }
        }
        return null;
    }

    public static /* synthetic */ Object lambda$getCheckAndReportSavedEventsTask$0(Object obj, Flow flow) {
        EventEntity eventEntityBuildEntity;
        SharedPreferences eventSP = getEventSP();
        if (eventSP == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("InnerEventHandler", "host_check: no prefs");
            }
            return null;
        }
        Map<String, ?> all = eventSP.getAll();
        if (all != null && !all.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (String str : all.keySet()) {
                Object obj2 = all.get(str);
                if ((obj2 instanceof String) && (eventEntityBuildEntity = buildEntity(str, obj2.toString())) != null) {
                    arrayList.add(eventEntityBuildEntity);
                }
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("InnerEventHandler", "checkAndReportSavedEvents: clear");
            }
            eventSP.edit().clear().apply();
            if (arrayList.isEmpty()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InnerEventHandler", "host_check: empty events");
                }
                return null;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkAndReportSavedEvents: report=");
                sb.append(arrayList.size());
                BdpLogger.d("InnerEventHandler", StringBuilderCache.release(sb));
            }
            report(arrayList);
            return null;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InnerEventHandler", "host_check: prefs empty events");
        }
        return null;
    }
}
