package com.bytedance.android.livesdkapi.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public class BackendItem {
    public final Object LIZ;
    public long actualRoomId;
    public long localItemResponseTimeStamp;
    public String logId;
    public long now;
    public int requestType;
    public String traceId;
    public long waitTime;

    public <T> T getData(Class<T> cls) {
        return (T) this.LIZ;
    }

    public <T> List<T> getDataList(Class<T> cls) {
        Object obj = this.LIZ;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.LIZ);
            return arrayList;
        }
        return null;
    }

    public BackendItem(long j, Object obj) {
        this.actualRoomId = j;
        this.LIZ = obj;
    }

    public BackendItem(String str, String str2, int i, long j, long j2, long j3, long j4, Object obj) {
        this.traceId = str;
        this.logId = str2;
        this.requestType = i;
        this.actualRoomId = j;
        this.waitTime = j2;
        this.now = j3;
        this.localItemResponseTimeStamp = j4;
        this.LIZ = obj;
    }
}
