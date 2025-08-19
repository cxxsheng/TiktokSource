package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.base.BaseMonitorData;
import com.bytedance.android.monitorV2.util.JsonUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ContainerBase extends BaseMonitorData {
    public final CopyOnWriteArrayList<Map<String, Object>> containerBaseMapList;

    public final String getSchema() {
        String str;
        Iterator<Map<String, Object>> it = this.containerBaseMapList.iterator();
        String str2 = "";
        while (it.hasNext()) {
            Map<String, Object> map = it.next();
            Intrinsics.checkNotNullExpressionValue(map, "map");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (Intrinsics.areEqual(key, "schema")) {
                    if (!(value instanceof String) || (str = (String) value) == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (!StringsKt__StringsKt.isBlank(str2)) {
                        break;
                    }
                }
            }
        }
        return str2;
    }

    public ContainerBase(CopyOnWriteArrayList<Map<String, Object>> containerBaseMapList) {
        Intrinsics.checkNotNullParameter(containerBaseMapList, "containerBaseMapList");
        this.containerBaseMapList = containerBaseMapList;
    }

    public ContainerBase(Map<String, ? extends Object> map) {
        this((CopyOnWriteArrayList<Map<String, Object>>) new CopyOnWriteArrayList());
        if (map != null) {
            this.containerBaseMapList.add(map);
        }
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, Object>> it = this.containerBaseMapList.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Object> entry : it.next().entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), "container_id")) {
                    Object value = entry.getValue();
                    if ((value instanceof String) && value != null) {
                        arrayList.add(value);
                    }
                } else {
                    JsonUtils.safePut(jsonObject, entry.getKey(), entry.getValue());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            JsonUtils.safePut(jsonObject, "container_ids", new JSONArray((Collection) arrayList));
        }
    }
}
