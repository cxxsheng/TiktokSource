package com.oplus.pantanal.seedling.update;

import X.C0CYP;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class b {
    public static final /* synthetic */ int LIZ = 0;

    public static C0CYP LIZ(JSONObject obj) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(obj, "obj");
        int i = JSONObjectProtectorUtils.getInt(obj, "cardId");
        int i2 = JSONObjectProtectorUtils.getInt(obj, "hostId");
        int i3 = JSONObjectProtectorUtils.getInt(obj, "action");
        int i4 = JSONObjectProtectorUtils.getInt(obj, "cardType");
        if (obj.has("param")) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(obj, "param");
        } else {
            jSONObject = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "paramObj.keys()");
        HashMap map = null;
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            if (map == null) {
                map = new HashMap();
            }
            Intrinsics.checkNotNullExpressionValue(key, "key");
            String string = JSONObjectProtectorUtils.getString(jSONObject, key);
            Intrinsics.checkNotNullExpressionValue(string, "paramObj.getString(key)");
            map.put(key, string);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i4);
        sb.append('&');
        sb.append(i);
        sb.append('&');
        sb.append(i2);
        return new C0CYP(sb.toString(), i3, map);
    }
}
