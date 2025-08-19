package com.ss.android.ugc.aweme.port.in;

import com.bytedance.ies.common.IESAppLogger;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class IESApplogPresenter implements IESAppLogger.IESAppLoggerCallback {
    @Override // com.bytedance.ies.common.IESAppLogger.IESAppLoggerCallback
    public final void onInternalEventV3(String str, JSONObject jSONObject, String str2) {
        if (str != null) {
            CreativeMonitorExperiment.LJII(str, new ALambdaS896S0100000_12(jSONObject, 716));
        }
    }
}
