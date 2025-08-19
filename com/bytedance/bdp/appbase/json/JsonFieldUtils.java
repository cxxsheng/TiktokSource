package com.bytedance.bdp.appbase.json;

import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonFieldUtils {
    public static boolean has(JSONObject jSONObject, boolean z, String str) {
        int iIndexOf;
        if (jSONObject == null) {
            return false;
        }
        if (!z && (iIndexOf = str.indexOf(46)) != -1) {
            return has(jSONObject.optJSONObject(str.substring(0, iIndexOf)), false, str.substring(iIndexOf + 1));
        }
        return jSONObject.has(str);
    }

    public static boolean deepEquals(JSONObject jSONObject, JSONObject jSONObject2, List<String> list) {
        if (jSONObject == null || jSONObject2 == null || list.isEmpty()) {
            return false;
        }
        int size = list.size() - 1;
        for (int i = 0; i < size; i++) {
            jSONObject = jSONObject.optJSONObject(list.get(i));
            if (jSONObject == null || (jSONObject2 = jSONObject2.optJSONObject(list.get(i))) == null) {
                return false;
            }
        }
        String str = list.get(size);
        return Objects.equals(jSONObject.opt(str), jSONObject2.opt(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[PHI: r8
      0x0087: PHI (r8v1 org.json.JSONObject) = (r8v0 org.json.JSONObject), (r8v0 org.json.JSONObject), (r8v0 org.json.JSONObject), (r8v4 org.json.JSONObject) binds: [B:3:0x0005, B:33:0x0085, B:54:0x00cb, B:49:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T opt(org.json.JSONObject r9, boolean r10, java.lang.String r11, java.lang.Class<T> r12, T r13, com.bytedance.bdp.appbase.json.JsonFieldConstraint... r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.json.JsonFieldUtils.opt(org.json.JSONObject, boolean, java.lang.String, java.lang.Class, java.lang.Object, com.bytedance.bdp.appbase.json.JsonFieldConstraint[]):java.lang.Object");
    }
}
