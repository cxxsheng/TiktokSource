package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class gb {
    public static HashMap<String, ArrayList<gi>> a(Context context, List<gi> list) {
        if (list != null && list.size() != 0) {
            HashMap<String, ArrayList<gi>> map = new HashMap<>();
            for (gi giVar : list) {
                a(context, giVar);
                ArrayList<gi> arrayList = map.get(giVar.c());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(giVar.c(), arrayList);
                }
                arrayList.add(giVar);
            }
            return map;
        }
        return null;
    }

    public static void a(Context context, gi giVar) {
        if (giVar.f605a) {
            giVar.a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(giVar.d())) {
            giVar.f(com.xiaomi.push.service.az.a());
        }
        giVar.b(System.currentTimeMillis());
        if (TextUtils.isEmpty(giVar.e())) {
            giVar.e(context.getPackageName());
        }
        if (TextUtils.isEmpty(giVar.c())) {
            giVar.e(giVar.e());
        }
    }

    public static void a(Context context, gd gdVar, HashMap<String, ArrayList<gi>> map) {
        for (Map.Entry<String, ArrayList<gi>> entry : map.entrySet()) {
            try {
                ArrayList<gi> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    gdVar.a(value, value.get(0).e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Context context, gd gdVar, List<gi> list) {
        HashMap<String, ArrayList<gi>> mapA = a(context, list);
        if (mapA != null && mapA.size() != 0) {
            a(context, gdVar, mapA);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:");
        sb.append(System.currentTimeMillis());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }
}
