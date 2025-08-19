package com.bytedance.android.livesdkapi.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public class BackendGeneratedData {
    public long localBackendResponseTimeStamp;
    public String logId;
    public long now;
    public int requestType;
    public long roomId;
    public String screencastData;
    public String traceId;
    public final Map<Class<?>, BackendItem> backendDataMap = new HashMap();
    public final Map<Class<?>, Object> typedDataMap = new HashMap();
    public final Map<Class<?>, Long> typedWaitTimeMap = new HashMap();
    public final Map<Class<?>, Long> typedRoomIdMap = new HashMap();
    public final Map<Class<?>, Long> typedErrorCodeMap = new HashMap();
    public final Map<Class<?>, String> typedErrorMsgMap = new HashMap();
    public boolean hasDataAllEmitted = false;

    public Map<Class<?>, BackendItem> getBackendItemMap() {
        return this.backendDataMap;
    }

    public BackendItem getBackendItem(Class<?> cls) {
        return this.backendDataMap.get(cls);
    }

    public Long getTypedWaitTime(Class<?> cls) {
        return this.typedWaitTimeMap.get(cls);
    }

    public <T> T getTypedData(Class<T> cls) {
        if (this.typedDataMap.get(cls) == null) {
            return null;
        }
        return (T) this.typedDataMap.get(cls);
    }

    public Long getTypedErrorCode(Class<?> cls) {
        if (this.typedErrorCodeMap.get(cls) == null) {
            return 0L;
        }
        return this.typedErrorCodeMap.get(cls);
    }

    public String getTypedErrorMsgMap(Class<?> cls) {
        if (this.typedErrorMsgMap.get(cls) == null) {
            return "";
        }
        return this.typedErrorMsgMap.get(cls);
    }

    public Long getTypedRoomId(Class<?> cls) {
        if (this.typedRoomIdMap.get(cls) == null) {
            return 0L;
        }
        return this.typedRoomIdMap.get(cls);
    }

    public <T> List<T> getTypedDataList(Class<T> cls) {
        if (this.typedDataMap.get(cls) instanceof List) {
            return (List) this.typedDataMap.get(cls);
        }
        if (this.typedDataMap.get(cls) != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(getTypedData(cls));
            return arrayList;
        }
        return null;
    }

    public void setBackendItem(Class<?> cls, BackendItem backendItem) {
        this.backendDataMap.put(cls, backendItem);
    }

    public void setTypedData(Class<?> cls, Object obj) {
        this.typedDataMap.put(cls, obj);
    }

    public void setTypedErrorCodeMap(Class<?> cls, Long l) {
        this.typedErrorCodeMap.put(cls, l);
    }

    public void setTypedErrorMsgMap(Class<?> cls, String str) {
        this.typedErrorMsgMap.put(cls, str);
    }

    public void setTypedRoomId(Class<?> cls, Long l) {
        this.typedRoomIdMap.put(cls, l);
    }

    public void setTypedWaitTime(Class<?> cls, Long l) {
        this.typedWaitTimeMap.put(cls, l);
    }
}
