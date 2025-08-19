package com.ss.android.download.api.settings;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.api.annotation.ITypeConverter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownLoadConverter implements ITypeConverter<JSONObject> {
    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public String from(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public JSONObject to(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.set1.DownLoadConverter", "t", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new JSONObject();
        }
    }
}
