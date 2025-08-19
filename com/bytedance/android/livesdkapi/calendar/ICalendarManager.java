package com.bytedance.android.livesdkapi.calendar;

import com.byted.mgl.merge.local.BuildConfig;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface ICalendarManager {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ErrorCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorCode[] $VALUES;
        public static final ErrorCode AlreadyExists;
        public static final ErrorCode ArgumentError;
        public static final ErrorCode NoAccount;
        public static final ErrorCode NoPermission;
        public static final ErrorCode NotFound;
        public static final ErrorCode Success;
        public static final ErrorCode Unknown;
        public final int value;

        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) $VALUES.clone();
        }

        static {
            ErrorCode errorCode = new ErrorCode("Unknown", 0, -1);
            Unknown = errorCode;
            ErrorCode errorCode2 = new ErrorCode("Success", 1, 1);
            Success = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("NoPermission", 2, 10000);
            NoPermission = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("ArgumentError", 3, 10001);
            ArgumentError = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("NoAccount", 4, BuildConfig.VERSION_CODE);
            NoAccount = errorCode5;
            ErrorCode errorCode6 = new ErrorCode("NotFound", 5, 10003);
            NotFound = errorCode6;
            ErrorCode errorCode7 = new ErrorCode("AlreadyExists", 6, 10004);
            AlreadyExists = errorCode7;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5, errorCode6, errorCode7};
            $VALUES = errorCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr);
        }

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
        }

        public ErrorCode(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static final class EventParams extends EventRecord {

        @SerializedName("anchor_id")
        public String LJIIIIZZ = "";

        @SerializedName("sec_anchor_id")
        public String LJIIIZ = "";

        public final String LIZ() {
            return this.LJIIIIZZ;
        }
    }

    public static class EventRecord {

        @SerializedName("start_time")
        public long LIZ;

        @SerializedName("end_time")
        public long LIZIZ;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String LIZJ;

        @SerializedName(MiPushMessage.KEY_DESC)
        public String LIZLLL;

        @SerializedName("alarm_minutes")
        public Integer LJ;

        @SerializedName("scheduled_weekdays")
        public List<Integer> LJI;

        @SerializedName("event_id")
        public String LJFF = "";

        @SerializedName("url")
        public String LJII = "";

        public final Integer getAlarmMinutes() {
            return this.LJ;
        }

        public final String getAppUrl() {
            return this.LJII;
        }

        public final String getDescription() {
            return this.LIZLLL;
        }

        public final long getEndTime() {
            return this.LIZIZ;
        }

        public final String getEventId() {
            return this.LJFF;
        }

        public final List<Integer> getScheduledWeekDays() {
            return this.LJI;
        }

        public final long getStartTime() {
            return this.LIZ;
        }

        public final String getTitle() {
            return this.LIZJ;
        }

        public final String toString() {
            Field[] declaredFields = EventRecord.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            return ArraysKt___ArraysKt.joinToString$default(declaredFields, (CharSequence) null, "EventRecord(", ")", 0, (CharSequence) null, new ALambdaS907S0100000_23(this, 6), 25, (Object) null);
        }

        public final void setAlarmMinutes(Integer num) {
            this.LJ = num;
        }

        public final void setDescription(String str) {
            this.LIZLLL = str;
        }

        public final void setEndTime(long j) {
            this.LIZIZ = j;
        }

        public final void setEventId(String str) {
            this.LJFF = str;
        }

        public final void setScheduledWeekDays(List<Integer> list) {
            this.LJI = list;
        }

        public final void setStartTime(long j) {
            this.LIZ = j;
        }

        public final void setTitle(String str) {
            this.LIZJ = str;
        }
    }
}
