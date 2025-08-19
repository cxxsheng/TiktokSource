package com.bytedance.mobsec.metasec.core;

import X.C442270HFu;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes3.dex */
public class b {
    public static String LIBNAME;

    public static synchronized void a(Context context, int i, Map<String, String> map) {
        String[] strArr;
        C442270HFu.LIZIZ(context, LIBNAME);
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    arrayList.add(key);
                    arrayList.add(value);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            strArr = null;
        }
        com.bytedance.mobsec.matrix.a.a(83886081, i, 0L, null, strArr);
    }
}
