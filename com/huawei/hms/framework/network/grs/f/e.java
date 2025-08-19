package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class e {
    public static final Set<String> b = Collections.unmodifiableSet(new a(16));

    public static class a extends HashSet<String> {
        public a(int i) {
            super(i);
            add("ser_country");
            add("reg_country");
            add("issue_country");
            add("geo_ip");
        }
    }

    public static String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, String str, GrsBaseInfo grsBaseInfo, boolean z) throws NumberFormatException {
        StringBuilder sb;
        String str2;
        String serCountry = grsBaseInfo.getSerCountry();
        String regCountry = grsBaseInfo.getRegCountry();
        String issueCountry = grsBaseInfo.getIssueCountry();
        for (String str3 : str.split(">")) {
            if (b.contains(str3.trim())) {
                if (!"ser_country".equals(str3.trim()) || TextUtils.isEmpty(serCountry) || "UNKNOWN".equals(serCountry)) {
                    if ("reg_country".equals(str3.trim()) && !TextUtils.isEmpty(regCountry) && !"UNKNOWN".equals(regCountry)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current route_by is regCountry and routerCountry is:");
                        sb2.append(regCountry);
                        Logger.i("e", StringBuilderCache.release(sb2));
                        return regCountry;
                    }
                    if ("issue_country".equals(str3.trim()) && !TextUtils.isEmpty(issueCountry) && !"UNKNOWN".equals(issueCountry)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("current route_by is issueCountry and routerCountry is:");
                        sb3.append(issueCountry);
                        Logger.i("e", StringBuilderCache.release(sb3));
                        return issueCountry;
                    }
                    if ("geo_ip".equals(str3.trim())) {
                        serCountry = new com.huawei.hms.framework.network.grs.g.b(context, aVar, grsBaseInfo).a(z);
                        sb = StringBuilderCache.get();
                        str2 = "current route_by is geo_ip and routerCountry is: ";
                    }
                } else {
                    sb = StringBuilderCache.get();
                    str2 = "current route_by is serCountry and routerCountry is:";
                }
                sb.append(str2);
                sb.append(serCountry);
                Logger.i("e", StringBuilderCache.release(sb));
                return serCountry;
            }
        }
        return "";
    }

    public static String b(Context context, com.huawei.hms.framework.network.grs.e.a aVar, String str, GrsBaseInfo grsBaseInfo, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Logger.w("e", "routeBy must be not empty string or null.");
            return null;
        }
        if (!"no_route".equals(str) && !"unconditional".equals(str)) {
            return a(context, aVar, str, grsBaseInfo, z);
        }
        Logger.v("e", "routeBy equals NO_ROUTE_POLICY");
        return "no_route_country";
    }
}
