package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EventDefineDsl {

    @SerializedName("token")
    public String LIZ;

    @SerializedName("event_name")
    public String LIZIZ;

    @SerializedName("event_name_list")
    public List<String> LIZJ;

    @SerializedName("param_pattern")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventDefineDsl)) {
            return false;
        }
        EventDefineDsl eventDefineDsl = (EventDefineDsl) obj;
        return Intrinsics.areEqual(this.LIZ, eventDefineDsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, eventDefineDsl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eventDefineDsl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eventDefineDsl.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventDefineDsl(eventToken=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append(this.LIZIZ);
        sb.append(", eventNameList=");
        sb.append(this.LIZJ);
        sb.append(", paramPattern=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.LIZIZ;
    }

    public final List<String> getEventNameList() {
        return this.LIZJ;
    }

    public final String getEventToken() {
        return this.LIZ;
    }

    public final String getParamPattern() {
        return this.LIZLLL;
    }

    public EventDefineDsl() {
        this(null, null, null, null);
    }

    public EventDefineDsl(String str, String str2, List<String> list, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = str3;
    }
}
