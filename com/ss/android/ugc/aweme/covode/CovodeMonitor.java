package com.ss.android.ugc.aweme.covode;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class CovodeMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReportEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReportEvent[] $VALUES;
        public static final ReportEvent JAVA_COLLECT_FAILED;
        public static final ReportEvent JAVA_COLLECT_START;
        public static final ReportEvent JAVA_COLLECT_SUCCESS;
        public static final ReportEvent JAVA_INIT_FAILED;
        public static final ReportEvent JAVA_INIT_START;
        public static final ReportEvent JAVA_INIT_SUCCESS;
        public static final ReportEvent JAVA_UPDATE_FAILED;
        public static final ReportEvent JAVA_UPDATE_START;
        public static final ReportEvent JAVA_UPDATE_SUCCESS;
        public static final ReportEvent NATIVE_COLLECT_FAILED;
        public static final ReportEvent NATIVE_COLLECT_SUCCESS;
        public static final ReportEvent NATIVE_INIT_FAILED;
        public static final ReportEvent NATIVE_INIT_SUCCESS;
        public static final ReportEvent UPDATE_WITHOUT_RECORD;
        public static final ReportEvent UPDATE_WITHOUT_RECORD_START;
        public final int value;

        public static EnumEntries<ReportEvent> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ReportEvent[] values() {
            return (ReportEvent[]) $VALUES.clone();
        }

        static {
            ReportEvent reportEvent = new ReportEvent("JAVA_INIT_START", 0, 0);
            JAVA_INIT_START = reportEvent;
            ReportEvent reportEvent2 = new ReportEvent("JAVA_INIT_SUCCESS", 1, 1);
            JAVA_INIT_SUCCESS = reportEvent2;
            ReportEvent reportEvent3 = new ReportEvent("JAVA_INIT_FAILED", 2, -1);
            JAVA_INIT_FAILED = reportEvent3;
            ReportEvent reportEvent4 = new ReportEvent("NATIVE_INIT_SUCCESS", 3, 2);
            NATIVE_INIT_SUCCESS = reportEvent4;
            ReportEvent reportEvent5 = new ReportEvent("NATIVE_INIT_FAILED", 4, -2);
            NATIVE_INIT_FAILED = reportEvent5;
            ReportEvent reportEvent6 = new ReportEvent("JAVA_COLLECT_START", 5, 10);
            JAVA_COLLECT_START = reportEvent6;
            ReportEvent reportEvent7 = new ReportEvent("JAVA_COLLECT_SUCCESS", 6, 11);
            JAVA_COLLECT_SUCCESS = reportEvent7;
            ReportEvent reportEvent8 = new ReportEvent("JAVA_COLLECT_FAILED", 7, -11);
            JAVA_COLLECT_FAILED = reportEvent8;
            ReportEvent reportEvent9 = new ReportEvent("NATIVE_COLLECT_SUCCESS", 8, 12);
            NATIVE_COLLECT_SUCCESS = reportEvent9;
            ReportEvent reportEvent10 = new ReportEvent("NATIVE_COLLECT_FAILED", 9, -12);
            NATIVE_COLLECT_FAILED = reportEvent10;
            ReportEvent reportEvent11 = new ReportEvent("JAVA_UPDATE_START", 10, 20);
            JAVA_UPDATE_START = reportEvent11;
            ReportEvent reportEvent12 = new ReportEvent("JAVA_UPDATE_SUCCESS", 11, 21);
            JAVA_UPDATE_SUCCESS = reportEvent12;
            ReportEvent reportEvent13 = new ReportEvent("JAVA_UPDATE_FAILED", 12, -21);
            JAVA_UPDATE_FAILED = reportEvent13;
            ReportEvent reportEvent14 = new ReportEvent("UPDATE_WITHOUT_RECORD_START", 13, -31);
            UPDATE_WITHOUT_RECORD_START = reportEvent14;
            ReportEvent reportEvent15 = new ReportEvent("UPDATE_WITHOUT_RECORD", 14, -32);
            UPDATE_WITHOUT_RECORD = reportEvent15;
            ReportEvent[] reportEventArr = {reportEvent, reportEvent2, reportEvent3, reportEvent4, reportEvent5, reportEvent6, reportEvent7, reportEvent8, reportEvent9, reportEvent10, reportEvent11, reportEvent12, reportEvent13, reportEvent14, reportEvent15};
            $VALUES = reportEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reportEventArr);
        }

        public static ReportEvent valueOf(String str) {
            return (ReportEvent) Enum.valueOf(ReportEvent.class, str);
        }

        public ReportEvent(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReportType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReportType[] $VALUES;
        public static final ReportType ERROR;
        public static final ReportType INFO;
        public static final ReportType WARNING;
        public final int value;

        public static EnumEntries<ReportType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ReportType[] values() {
            return (ReportType[]) $VALUES.clone();
        }

        static {
            ReportType reportType = new ReportType("INFO", 0, 0);
            INFO = reportType;
            ReportType reportType2 = new ReportType("ERROR", 1, -1);
            ERROR = reportType2;
            ReportType reportType3 = new ReportType("WARNING", 2, 1);
            WARNING = reportType3;
            ReportType[] reportTypeArr = {reportType, reportType2, reportType3};
            $VALUES = reportTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
        }

        public static ReportType valueOf(String str) {
            return (ReportType) Enum.valueOf(ReportType.class, str);
        }

        public ReportType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZ(ReportType type, ReportEvent event, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(type.getValue());
        sb.append(", event: ");
        sb.append(event.getValue());
        sb.append(", ");
        sb.append(msg);
        Intrinsics.checkNotNullParameter(StringBuilderCache.release(sb), "msg");
        jSONObject.putOpt("event", Integer.valueOf(event.getValue()));
        jSONObject.putOpt("type", Integer.valueOf(type.getValue()));
        jSONObject.putOpt("msg", msg);
        ApmAgent.monitorEvent("covode_method_record", jSONObject, new JSONObject(), new JSONObject());
    }
}
