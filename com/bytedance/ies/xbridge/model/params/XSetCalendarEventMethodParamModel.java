package com.bytedance.ies.xbridge.model.params;

import X.C21307218Jv;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class XSetCalendarEventMethodParamModel extends XBaseParamModel {
    public static final C21307218Jv Companion = new C21307218Jv();
    public final String action;
    public Long alarmOffsets;
    public Boolean allDay;
    public Long endDate;
    public String eventID;
    public String location;
    public String notes;
    public Long startDate;
    public String title;
    public String url;

    @JvmStatic
    public static final XSetCalendarEventMethodParamModel convert(XReadableMap xReadableMap) {
        Companion.getClass();
        return C21307218Jv.LIZ(xReadableMap);
    }

    public final String getAction() {
        return this.action;
    }

    public final Long getAlarmOffsets() {
        return this.alarmOffsets;
    }

    public final Boolean getAllDay() {
        return this.allDay;
    }

    public final Long getEndDate() {
        return this.endDate;
    }

    public final String getEventID() {
        return this.eventID;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final Long getStartDate() {
        return this.startDate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public String toString() {
        String canonicalName = XSetCalendarEventMethodParamModel.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "XCalendarMethodParamModel";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(canonicalName);
        sb2.append('(');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("action = ");
        sb3.append(this.action);
        sb3.append(" ,");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("eventID = ");
        sb4.append(this.eventID);
        sb4.append(" , ");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("startDate = ");
        sb5.append(this.startDate);
        sb5.append(" , ");
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("endDate = ");
        sb6.append(this.endDate);
        sb6.append(" , ");
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("alarmOffsets = [ ");
        sb7.append(this.alarmOffsets);
        sb7.append(' ');
        sb.append(StringBuilderCache.release(sb7));
        sb.append("], ");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("allDay = ");
        sb8.append(this.allDay);
        sb8.append(" , ");
        sb.append(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("title = ");
        sb9.append(this.title);
        sb9.append(" , ");
        sb.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("notes = ");
        sb10.append(this.notes);
        sb10.append(" , ");
        sb.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("location = ");
        sb11.append(this.location);
        sb11.append(" , ");
        sb.append(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("url = ");
        sb12.append(this.url);
        sb12.append(')');
        sb.append(StringBuilderCache.release(sb12));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ret.toString()");
        return string;
    }

    public final void setAlarmOffsets(Long l) {
        this.alarmOffsets = l;
    }

    public final void setAllDay(Boolean bool) {
        this.allDay = bool;
    }

    public final void setEndDate(Long l) {
        this.endDate = l;
    }

    public final void setEventID(String str) {
        this.eventID = str;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final void setStartDate(Long l) {
        this.startDate = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public XSetCalendarEventMethodParamModel(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.endDate = 0L;
        this.startDate = 0L;
    }
}
