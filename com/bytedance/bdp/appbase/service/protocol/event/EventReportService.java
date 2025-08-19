package com.bytedance.bdp.appbase.service.protocol.event;

import X.C1800440wqN;
import android.util.Pair;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class EventReportService extends ContextService<BdpAppContext> {
    public static final C1800440wqN Companion = new Object() { // from class: X.0wqN
    };
    public static String EVENT_MP_CP_EVENT_LOG = "mp_cp_event_log";
    public static final String CP_EVENT_KEY_NAME = "cp_event_key_name";

    public abstract void addDeveloperReportCommonParams(String str, String str2);

    public abstract void batchReportEvent(List<? extends Pair<String, JSONObject>> list);

    public abstract void logEvent(ReportEvent reportEvent, boolean z);

    public abstract void reportEvent(String str, JSONObject jSONObject);

    public abstract void sendLogV1(String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    /* loaded from: classes4.dex */
    public static final class ReportEvent {
        public final String LIZ;
        public final JSONObject LIZIZ;
        public final boolean LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReportEvent)) {
                return false;
            }
            ReportEvent reportEvent = (ReportEvent) obj;
            return Intrinsics.areEqual(this.LIZ, reportEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, reportEvent.LIZIZ) && this.LIZJ == reportEvent.LIZJ;
        }

        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            JSONObject jSONObject = this.LIZIZ;
            return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
        }

        public final JSONObject getEventData() {
            return this.LIZIZ;
        }

        public final String getEventName() {
            return this.LIZ;
        }

        public final boolean isDeveloperEvent() {
            return this.LIZJ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName: ");
            sb.append(this.LIZ);
            sb.append(" eventData: ");
            sb.append(this.LIZIZ);
            sb.append(" isDeveloperEvent: ");
            sb.append(this.LIZJ);
            return StringBuilderCache.release(sb);
        }

        public ReportEvent(String eventName, JSONObject jSONObject, boolean z) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.LIZ = eventName;
            this.LIZIZ = jSONObject;
            this.LIZJ = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventReportService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
