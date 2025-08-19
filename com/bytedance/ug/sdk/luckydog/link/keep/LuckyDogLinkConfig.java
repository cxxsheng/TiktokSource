package com.bytedance.ug.sdk.luckydog.link.keep;

import X.C204999153i;
import X.InterfaceC204967152c;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.link.LongLinkManager;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogLinkConfig implements InterfaceC204967152c {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.InterfaceC204967152c
    public void onAccountRefresh(Boolean bool) {
        LuckyDogLogger.i("long_link_LuckyDogLinkConfig", "onAccountRefresh() called;");
        LongLinkManager longLinkManager = LongLinkManager.getInstance();
        if (bool != null) {
            bool.booleanValue();
        }
        synchronized (longLinkManager) {
            LuckyDogLogger.i("long_link_LongLinkManager", "onAccountRefresh() called;");
            Iterator<Map.Entry<Activity, C204999153i>> it = longLinkManager.d.entrySet().iterator();
            while (it.hasNext()) {
                C204999153i value = it.next().getValue();
                if (value != null) {
                    value.LIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC204967152c
    public void updateAppSettings(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        LuckyDogLogger.i("long_link_LuckyDogLinkConfig", "updateAppSettings() called;");
        LongLinkManager longLinkManager = LongLinkManager.getInstance();
        longLinkManager.getClass();
        LuckyDogLogger.i("long_link_LongLinkManager", "onAppSettings() called; ");
        if (jSONObject == null) {
            LuckyDogLogger.i("long_link_LongLinkManager", "onAppSettings() data is null; return");
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("long_link_config")) == null) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("long_link_url", "");
            String strOptString2 = jSONObjectOptJSONObject.optString("short_link_url", "");
            longLinkManager.c = jSONObjectOptJSONObject.optBoolean("is_anchor", false);
            SharePrefHelper.getInstance().setPref("is_anchor", longLinkManager.c);
            if (!TextUtils.isEmpty(strOptString) && !strOptString.equals(longLinkManager.a)) {
                LuckyDogLogger.i("long_link_LongLinkManager", "onAppSettings() 长连接url发生变化, new = ".concat(strOptString));
                longLinkManager.a = strOptString;
                SharePrefHelper.getInstance().setPref("long_link_config", longLinkManager.a);
            }
            if (TextUtils.isEmpty(strOptString2) || strOptString2.equals(longLinkManager.b)) {
                return;
            }
            LuckyDogLogger.i("long_link_LongLinkManager", "onAppSettings() 短连接url发生变化, new = ".concat(strOptString2));
            longLinkManager.b = strOptString2;
            SharePrefHelper.getInstance().setPref("short_link_url", longLinkManager.b);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.LongLinkManager", "onAppSettings", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("long_link_LongLinkManager", th.getLocalizedMessage());
        }
    }
}
