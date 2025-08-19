package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.proto.PropertyItem;
import com.bytedance.im.core.proto.PropertyItemList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public class ModelConvertUtils {
    public static Map<String, PropertyItemList> LIZ(Map<String, List<LocalPropertyItem>> map) {
        PropertyItem propertyItem;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<LocalPropertyItem>> entry : map.entrySet()) {
            ArrayList arrayList = new ArrayList();
            for (LocalPropertyItem localPropertyItem : entry.getValue()) {
                if (localPropertyItem == null) {
                    propertyItem = null;
                } else {
                    propertyItem = new PropertyItem(localPropertyItem.uid, localPropertyItem.sec_uid, localPropertyItem.create_time, localPropertyItem.idempotent_id, localPropertyItem.value);
                }
                arrayList.add(propertyItem);
            }
            map2.put(entry.getKey(), new PropertyItemList(arrayList));
        }
        return map2;
    }
}
