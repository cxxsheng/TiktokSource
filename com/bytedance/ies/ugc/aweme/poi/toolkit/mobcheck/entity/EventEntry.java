package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EventEntry implements Serializable {

    @SerializedName("android_owner")
    public final List<String> androidOwner;

    @SerializedName("event")
    public final String event;

    @SerializedName("ios_owner")
    public final List<String> iosOwner;

    public final EventEntry copy(String str, List<String> list, List<String> list2) {
        return new EventEntry(str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventEntry)) {
            return false;
        }
        EventEntry eventEntry = (EventEntry) obj;
        return Intrinsics.areEqual(this.event, eventEntry.event) && Intrinsics.areEqual(this.androidOwner, eventEntry.androidOwner) && Intrinsics.areEqual(this.iosOwner, eventEntry.iosOwner);
    }

    public int hashCode() {
        String str = this.event;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.androidOwner;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.iosOwner;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventEntry(event=");
        sb.append(this.event);
        sb.append(", androidOwner=");
        sb.append(this.androidOwner);
        sb.append(", iosOwner=");
        sb.append(this.iosOwner);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAndroidOwner() {
        return this.androidOwner;
    }

    public final String getEvent() {
        return this.event;
    }

    public final List<String> getIosOwner() {
        return this.iosOwner;
    }

    public EventEntry() {
        this(null, null, null);
    }

    public EventEntry(String str, List<String> list, List<String> list2) {
        this.event = str;
        this.androidOwner = list;
        this.iosOwner = list2;
    }
}
