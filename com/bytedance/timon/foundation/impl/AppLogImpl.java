package com.bytedance.timon.foundation.impl;

import com.bytedance.timon.foundation.interfaces.IAppLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class AppLogImpl implements IAppLog {
    @Override // com.bytedance.timon.foundation.interfaces.IAppLog
    public final void log(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.timon.foundation.impl.AppLogImpl", "com.bytedance.timon.foundation.impl.AppLogImpl", "log", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
