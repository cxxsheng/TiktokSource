package com.bytedance.router.plugin;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class Plugin {
    public String mName;
    public String mPackageName;
    public String mSchemaRegExp;

    public String getName() {
        return this.mName;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getSchemaRegExp() {
        return this.mSchemaRegExp;
    }

    private List<String> parseUrlJsonArray() {
        JSONArray jSONArray = new JSONArray(this.mSchemaRegExp);
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
        }
        return arrayList;
    }

    public boolean containsUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String schemeSpecificPart = Uri.parse(str).getSchemeSpecificPart();
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return false;
        }
        String realRouteUrl = Util.getRealRouteUrl(str);
        if (TextUtils.isEmpty(realRouteUrl)) {
            return false;
        }
        try {
            List<String> urlJsonArray = parseUrlJsonArray();
            if (urlJsonArray != null && !urlJsonArray.isEmpty()) {
                for (String str2 : urlJsonArray) {
                    if (!Pattern.matches(str2, schemeSpecificPart) && !TextUtils.equals(str2, realRouteUrl)) {
                    }
                    return true;
                }
            }
            return Pattern.matches(this.mSchemaRegExp, schemeSpecificPart);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ro.plu.Plugin", "containsUrl", "java/lang/Throwable", ProfileManager.VERSION);
            throw new RuntimeException(O.C("插件路由匹配过程中发生异常，插件名 = [", this.mName, "], 插件包名 = [", this.mPackageName, "], 插件路由协议正则列表 = [", this.mSchemaRegExp, "]，请联系插件开发者"), th);
        }
    }

    public Plugin(String str, String str2, String str3) {
        this.mName = str;
        this.mPackageName = str2;
        this.mSchemaRegExp = str3;
    }
}
