package com.ss.android.ugc.aweme.frontier.ws.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.frontier.ws.setting.WsEventSampleRateSetting;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class TeaEventReporter {
    public final JSONObject dataJson;
    public final String event;

    public static final class Builder {
        public final JSONObject dataJson;
        public final String event;

        public final TeaEventReporter build() {
            return new TeaEventReporter(this.event, this.dataJson);
        }

        public Builder(String event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            this.dataJson = new JSONObject();
        }

        public final Builder appendParam(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                this.dataJson.put(key, value);
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.mob.tea6", "appar", "java/lang/Throwable", ProfileManager.VERSION);
                return this;
            }
        }
    }

    public final void report() {
        try {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(this.event, this.dataJson, "com.ss.android.ugc.aweme.frontier.ws.mob.TeaEventReporter", "com.ss.android.ugc.aweme.frontier.ws.mob.TeaEventReporter", "report", "()V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.mob.tea5", "r", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void report(float f) {
        if (WsEventSampleRateSetting.INSTANCE.shouldReport(this.event, f)) {
            report();
        }
    }

    public TeaEventReporter(String str, JSONObject jSONObject) {
        this.event = str;
        this.dataJson = jSONObject;
    }
}
