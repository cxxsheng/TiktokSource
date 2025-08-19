package com.ss.avframework.livestreamv2.log;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class InternalUploaderImpl implements ILogUploader {
    @Override // com.ss.avframework.livestreamv2.log.ILogUploader
    public void uploadLog(JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("livesdk_live_client_applog_monitor_log", obj, "com.ss.avframework.livestreamv2.log.InternalUploaderImpl", "com.ss.avframework.livestreamv2.log.InternalUploaderImpl", "uploadLog", "(Lorg/json/JSONObject;)V", "0");
    }
}
