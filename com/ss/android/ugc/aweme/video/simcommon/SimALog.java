package com.ss.android.ugc.aweme.video.simcommon;

import X.C13UI;
import X.C687002fR;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimALog implements IALog {
    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public boolean isEnabled() {
        return C687002fR.LIZ();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C687002fR.LIZ()) {
            CrashlyticsWrapper.log(3, "VideoPlayer_Log", msg);
        }
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void d(String str, JSONObject jSONObject) {
        C13UI.LIZIZ(str, jSONObject);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void e(String str, String str2) {
        C13UI.LIZJ(str, str2);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void e(String eventName, JSONObject msg) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C687002fR.LIZ()) {
            String msg2 = C13UI.LIZ(eventName, msg);
            if (!TextUtils.isEmpty(msg2)) {
                Intrinsics.checkNotNullParameter(msg2, "msg");
                if (C687002fR.LIZ()) {
                    CrashlyticsWrapper.log(6, "VideoPlayer_Log", msg2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void i(String eventName, JSONObject msg) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C687002fR.LIZ()) {
            String msg2 = C13UI.LIZ(eventName, msg);
            if (!TextUtils.isEmpty(msg2)) {
                Intrinsics.checkNotNullParameter(msg2, "msg");
                if (C687002fR.LIZ()) {
                    CrashlyticsWrapper.log(4, "VideoPlayer_Log", msg2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void v(String eventName, JSONObject msg) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C687002fR.LIZ()) {
            String msg2 = C13UI.LIZ(eventName, msg);
            if (!TextUtils.isEmpty(msg2)) {
                Intrinsics.checkNotNullParameter(msg2, "msg");
                if (C687002fR.LIZ()) {
                    CrashlyticsWrapper.log(2, "VideoPlayer_Log", msg2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
    public void w(String eventName, JSONObject msg) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C687002fR.LIZ()) {
            String msg2 = C13UI.LIZ(eventName, msg);
            if (!TextUtils.isEmpty(msg2)) {
                Intrinsics.checkNotNullParameter(msg2, "msg");
                if (C687002fR.LIZ()) {
                    CrashlyticsWrapper.log(5, "VideoPlayer_Log", msg2);
                }
            }
        }
    }
}
