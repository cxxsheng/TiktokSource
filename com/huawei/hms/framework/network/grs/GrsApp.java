package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.Logger;

/* loaded from: classes3.dex */
public class GrsApp {
    public static final String BRAND;
    public static final GrsApp INSTANCE = new GrsApp();
    public String appConfigName;

    static {
        String str;
        String name = GrsApp.class.getPackage().getName();
        if (BuildConfig.APPLICATION_ID.equals(name)) {
            str = "";
        } else {
            String[] strArrSplit = name.split("\\.");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current brand is:");
            sb.append(strArrSplit[1]);
            Logger.v("GrsApp", StringBuilderCache.release(sb));
            str = strArrSplit[1];
        }
        BRAND = str;
    }

    public static GrsApp getInstance() {
        return INSTANCE;
    }

    public String getAppConfigName() {
        return this.appConfigName;
    }

    public String getBrand(String str) {
        String str2 = BRAND;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public String getIssueCountryCode(Context context) {
        return a.a(context, false).getCountryCode();
    }

    public void setAppConfigName(String str) {
        this.appConfigName = str;
    }
}
