package com.bytedance.timon.calendar;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class EventRecord {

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

    @SerializedName("location")
    public String LJI;

    @SerializedName("all_day")
    public boolean LJII;

    @SerializedName("has_alarm")
    public Integer LJIIIIZZ;

    @SerializedName("is_repeat")
    public boolean LJIIJ;

    @SerializedName("scheduled_weekdays")
    public List<Integer> LJIIJJI;

    @SerializedName("repeat_frequency")
    public String LJIIL;

    @SerializedName("repeat_interval")
    public Integer LJIILIIL;

    @SerializedName("repeat_count")
    public Integer LJIILJJIL;

    @SerializedName("event_id")
    public String LJFF = "";

    @SerializedName("url")
    public String LJIIIZ = "";

    public final boolean LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final Integer LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJIILJJIL;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final Integer LJI() {
        return this.LJIILIIL;
    }

    public final List<Integer> LJII() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Integer getAlarmMinutes() {
        return this.LJ;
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

    public final long getStartTime() {
        return this.LIZ;
    }

    public final String getTitle() {
        return this.LIZJ;
    }

    public final String toString() {
        Field[] declaredFields = EventRecord.class.getDeclaredFields();
        Intrinsics.checkExpressionValueIsNotNull(declaredFields, "EventRecord::class.java.declaredFields");
        return ArraysKt___ArraysKt.joinToString$default(declaredFields, (CharSequence) null, "EventRecord(", ")", 0, (CharSequence) null, new Function1<Field, String>() { // from class: com.bytedance.timon.calendar.EventRecord.toString.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Field field) throws SecurityException {
                Field it = field;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                it.setAccessible(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it.getName());
                sb.append('=');
                sb.append(it.get(EventRecord.this));
                return StringBuilderCache.release(sb);
            }
        }, 25, (Object) null);
    }

    public final void LJIIIZ(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void setAlarmMinutes(Integer num) {
        this.LJ = num;
    }

    public final void setAllDay(boolean z) {
        this.LJII = z;
    }

    public final void setAppUrl(String str) {
        this.LJIIIZ = str;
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

    public final void setLocation(String str) {
        this.LJI = str;
    }

    public final void setRepeat(boolean z) {
        this.LJIIJ = z;
    }

    public final void setRepeatCount(Integer num) {
        this.LJIILJJIL = num;
    }

    public final void setRepeatFrequency(String str) {
        this.LJIIL = str;
    }

    public final void setRepeatInterval(Integer num) {
        this.LJIILIIL = num;
    }

    public final void setScheduledWeekDays(List<Integer> list) {
        this.LJIIJJI = list;
    }

    public final void setStartTime(long j) {
        this.LIZ = j;
    }

    public final void setTitle(String str) {
        this.LIZJ = str;
    }
}
