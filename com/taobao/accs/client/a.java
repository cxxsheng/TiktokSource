package com.taobao.accs.client;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.umeng.message.UmengIntentService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class a {
    public static String a;
    public static AtomicInteger b = new AtomicInteger(-1);

    public static boolean b() {
        if (b.intValue() == 0) {
            return true;
        }
        return false;
    }

    public static String a() {
        String name;
        if (TextUtils.isEmpty(a)) {
            name = UmengIntentService.class.getName();
        } else {
            name = a;
        }
        ALog.d("AdapterGlobalClientInfo", "getAgooCustomServiceName", "serviceName", name);
        return name;
    }
}
