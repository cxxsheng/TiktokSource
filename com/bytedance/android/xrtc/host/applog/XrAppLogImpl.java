package com.bytedance.android.xrtc.host.applog;

import com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrAppLogImpl implements IXQAppLogApi {
    public static volatile XrAppLogImpl LIZ;

    public static XrAppLogImpl LIZ() {
        if (LIZ == null) {
            synchronized (XrAppLogImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrAppLogImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.applog.IXQAppLogApi
    public final void onEventV3(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.android.xrtc.host.applog.XrAppLogImpl", "com.bytedance.android.xrtc.host.applog.XrAppLogImpl", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
