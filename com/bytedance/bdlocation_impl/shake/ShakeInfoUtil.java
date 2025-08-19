package com.bytedance.bdlocation_impl.shake;

import com.bytedance.bdlocation.scan.bluetooth.BDBleInfo;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* loaded from: classes41.dex */
public class ShakeInfoUtil {
    public static JsonArray getBleInfoArray(List<BDBleInfo> list) {
        JsonElement jsonTreeSafely;
        if (list == null || (jsonTreeSafely = JsonUtil.toJsonTreeSafely(list, new TypeToken<List<BDBleInfo>>() { // from class: com.bytedance.bdlocation_impl.shake.ShakeInfoUtil.1
        }.getType())) == null || !jsonTreeSafely.isJsonArray()) {
            return null;
        }
        return jsonTreeSafely.getAsJsonArray();
    }
}
