package com.huawei.updatesdk.a.b.d;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.b.d.a.d;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class a {
    public static Map<String, Class> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("client.updateCheck", com.huawei.updatesdk.service.appmgr.bean.b.class);
    }

    public static d a(String str) throws InstantiationException {
        Class cls = a.get(str);
        if (cls != null) {
            return (d) cls.newInstance();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseBean class not found, method:");
        sb.append(str);
        throw new InstantiationException(StringBuilderCache.release(sb));
    }
}
