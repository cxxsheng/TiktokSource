package com.ss.videoarch.liveplayer;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Set;

/* loaded from: classes.dex */
public final class j {
    public static String LIZ(String str, String str2) {
        String queryParameter;
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames.contains("abr_pts")) {
            builderBuildUpon.clearQuery();
            for (String str3 : queryParameterNames) {
                if (TextUtils.equals(str3, "abr_pts")) {
                    queryParameter = str2;
                } else {
                    queryParameter = uri.getQueryParameter(str3);
                }
                builderBuildUpon.appendQueryParameter(str3, queryParameter);
            }
        } else {
            builderBuildUpon.appendQueryParameter("abr_pts", str2);
        }
        return builderBuildUpon.build().toString();
    }
}
