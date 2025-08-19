package com.ss.android.ugc.aweme.lancet;

import android.net.Uri;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LaunchLogManagerLancet {
    public Map<String, String> splitUri(Uri uri) {
        Uri uri2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri == null) {
            return linkedHashMap;
        }
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str)) {
                linkedHashMap.put(str, uri.getQueryParameter(str));
            }
        }
        String queryParameter = uri.getQueryParameter("params_url");
        if (!TextUtils.isEmpty(queryParameter) && (uri2 = Uri.parse(queryParameter)) != null) {
            for (String str2 : uri2.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str2)) {
                    linkedHashMap.put(str2, uri2.getQueryParameter(str2));
                }
            }
        }
        linkedHashMap.put("launchlog_protocol", uri.getScheme());
        linkedHashMap.put("launchlog_authority", uri.getAuthority());
        linkedHashMap.put("launchlog_path", uri.getPath());
        return linkedHashMap;
    }
}
