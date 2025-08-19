package com.tt.miniapp.event.remedy;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsEventDelegate {
    public InnerEventHandler mEventHandler;
    public final Object mLock = new Object();
    public List<EventEntity> mList = new ArrayList();

    public abstract boolean handle(EventEntity eventEntity);

    public void onAlive(String str, String str2) {
    }

    public List<EventEntity> getFinalLogs() {
        if (this.mList.isEmpty()) {
            return Collections.emptyList();
        }
        return this.mList;
    }

    public void clear() {
        InnerEventHandler innerEventHandler = this.mEventHandler;
        if (innerEventHandler != null) {
            innerEventHandler.clearEntity();
        }
        synchronized (this.mLock) {
            this.mList.clear();
        }
    }

    public void addOrUpdate(EventEntity eventEntity) {
        if (this.mList.contains(eventEntity)) {
            update(eventEntity);
        } else {
            add(eventEntity);
        }
    }

    public EventEntity keepKeyVal(EventEntity eventEntity) {
        if (eventEntity.eventData.has("__inner_handled")) {
            eventEntity.eventData.remove("__inner_handled");
        }
        return eventEntity;
    }

    public AbsEventDelegate(InnerEventHandler innerEventHandler) {
        this.mEventHandler = innerEventHandler;
    }

    public void add(EventEntity eventEntity) {
        synchronized (this.mLock) {
            if (this.mList.contains(eventEntity)) {
                return;
            }
            this.mList.add(eventEntity);
            InnerEventHandler innerEventHandler = this.mEventHandler;
            if (innerEventHandler != null) {
                innerEventHandler.saveEntity(eventEntity);
            }
        }
    }

    public boolean remove(EventEntity eventEntity) {
        boolean zRemove;
        InnerEventHandler innerEventHandler = this.mEventHandler;
        if (innerEventHandler != null) {
            innerEventHandler.delEntity(eventEntity);
        }
        synchronized (this.mLock) {
            zRemove = this.mList.remove(eventEntity);
        }
        return zRemove;
    }

    public void update(EventEntity eventEntity) {
        synchronized (this.mLock) {
            if (!this.mList.contains(eventEntity)) {
                return;
            }
            List<EventEntity> list = this.mList;
            list.set(list.indexOf(eventEntity), eventEntity);
            InnerEventHandler innerEventHandler = this.mEventHandler;
            if (innerEventHandler != null) {
                innerEventHandler.saveEntity(eventEntity);
            }
        }
    }

    public void putKeyVal(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ev.rem3.abs92", "pukval2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AbsEventDelegate", "49411_build json put exp", e);
        }
    }
}
