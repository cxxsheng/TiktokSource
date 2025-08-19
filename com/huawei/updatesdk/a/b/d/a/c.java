package com.huawei.updatesdk.a.b.d.a;

import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.a.c.f;
import com.huawei.updatesdk.a.a.c.g;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class c {
    public static String url;
    public String method_;
    public String ver_ = HTTP.VERSION;

    private String a(Field field) throws IllegalAccessException, IllegalArgumentException {
        Object obj = field.get(this);
        if (obj != null) {
            return obj instanceof b ? ((b) obj).toJson() : String.valueOf(obj);
        }
        return null;
    }

    public static void a(String str) {
        url = str;
    }

    public String a() {
        return this.method_;
    }

    public String b() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        c();
        Map<String, Field> mapE = e();
        int size = mapE.size();
        String[] strArr = new String[size];
        mapE.keySet().toArray(strArr);
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            String strA = a(mapE.get(strArr[i]));
            if (strA != null) {
                String strA2 = g.a(strA);
                sb.append(strArr[i]);
                sb.append("=");
                sb.append(strA2);
                sb.append("&");
            }
            i++;
        } while (i < size);
        int length = sb.length();
        if (length > 0) {
            int i2 = length - 1;
            if (sb.charAt(i2) == '&') {
                sb.deleteCharAt(i2);
            }
        }
        return sb.toString();
    }

    public void b(String str) {
        this.method_ = str;
    }

    public void c() {
    }

    public void c(String str) {
        this.ver_ = str;
    }

    public String d() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(url);
        sb.append("clientApi");
        return StringBuilderCache.release(sb);
    }

    public Map<String, Field> e() throws SecurityException {
        HashMap map = new HashMap();
        for (Field field : f.a(getClass())) {
            field.setAccessible(true);
            String name = field.getName();
            if (name.endsWith("_")) {
                map.put(name.substring(0, name.length() - 1), field);
            }
        }
        return map;
    }
}
