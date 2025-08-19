package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.base.BaseMonitorData;
import com.bytedance.android.monitorV2.util.JsonUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ContainerInfo extends BaseMonitorData {
    public final CopyOnWriteArrayList<Map<String, Object>> containerInfoMapList;

    public final CopyOnWriteArrayList<Map<String, Object>> getContainerInfoMapList() {
        return this.containerInfoMapList;
    }

    public final Map<String, Object> toSingleMap() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator<Map<String, Object>> it = this.containerInfoMapList.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Object> entry : it.next().entrySet()) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    public ContainerInfo(CopyOnWriteArrayList<Map<String, Object>> containerInfoMapList) {
        Intrinsics.checkNotNullParameter(containerInfoMapList, "containerInfoMapList");
        this.containerInfoMapList = containerInfoMapList;
    }

    public ContainerInfo(Map<String, ? extends Object> map) {
        this((CopyOnWriteArrayList<Map<String, Object>>) new CopyOnWriteArrayList());
        if (map != null) {
            this.containerInfoMapList.add(map);
        }
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Iterator<Map<String, Object>> it = this.containerInfoMapList.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Object> entry : it.next().entrySet()) {
                JsonUtils.safePut(jsonObject, entry.getKey(), entry.getValue());
            }
        }
    }
}
