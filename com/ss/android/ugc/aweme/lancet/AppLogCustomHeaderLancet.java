package com.ss.android.ugc.aweme.lancet;

import X.C01E1;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import me.ele.lancet.base.Origin;

/* loaded from: classes41.dex */
public class AppLogCustomHeaderLancet {
    public static final Set<String> ALLOWED_CUSTOM_HEADER;

    static {
        HashSet hashSet = new HashSet();
        ALLOWED_CUSTOM_HEADER = hashSet;
        hashSet.add("is_new_user");
        hashSet.add("app_session_id_vcloud");
        hashSet.add("filter_warn");
        hashSet.add("is_android_fold");
        hashSet.add("web_ua");
        hashSet.add("is_android_pad");
        hashSet.add("client_ipv4");
        hashSet.add("loc_switch");
        hashSet.add("is_64_apk");
        hashSet.add("client_ipv6");
        hashSet.add("rule_id64");
        hashSet.add("gd_label");
        hashSet.add("outside_screen_height");
        hashSet.add("outside_screen_width");
        hashSet.add("fold_type");
        hashSet.add("timon_install_uuid");
        hashSet.add("enterprise_user_type");
    }

    public static void setCustomerHeader(Bundle bundle) {
        if (((Boolean) C01E1.LIZ.getValue()).booleanValue()) {
            checkCustomHeader(bundle);
        }
        Origin.callVoid();
    }

    public static void checkCustomHeader(Bundle bundle) {
        if (bundle != null && bundle.size() > 0) {
            Iterator it = new HashSet(bundle.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && !ALLOWED_CUSTOM_HEADER.contains(str) && !str.startsWith("polaris_activity_tag")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove header: ");
                    sb.append(str);
                    ALog.e("AppLogCustomHeaderLancet", StringBuilderCache.release(sb));
                    bundle.remove(str);
                }
            }
        }
    }
}
