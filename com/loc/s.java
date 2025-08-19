package com.loc;

import O.O;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public abstract class s extends bu {
    @Override // com.loc.bu
    public String c() {
        Uri.Builder builderBuildUpon;
        String strC;
        if (TextUtils.isEmpty(b())) {
            return b();
        }
        String strB = b();
        Uri uri = Uri.parse(strB);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strB;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            builderBuildUpon = uri.buildUpon();
            strC = "dualstack-arestapi.amap.com";
        } else {
            builderBuildUpon = uri.buildUpon();
            strC = O.C("dualstack-", uri.getAuthority());
        }
        return builderBuildUpon.authority(strC).build().toString();
    }
}
