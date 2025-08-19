package com.oplus.pantanal.seedling.intelligent;

import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class IntelligentData {
    public JSONObject businessData;
    public JSONObject data;
    public String event;
    public int eventCode;
    public SeedlingCardOptions seedlingCardOptions;
    public long timestamp;

    public IntelligentData(long j, int i, String event, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.timestamp = j;
        this.eventCode = i;
        this.event = event;
        this.data = jSONObject;
        this.businessData = jSONObject2;
        this.seedlingCardOptions = seedlingCardOptions;
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.timestamp), Integer.valueOf(this.eventCode), this.event, this.data, this.businessData, this.seedlingCardOptions};
    }

    public final IntelligentData copy(long j, int i, String event, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new IntelligentData(j, i, event, jSONObject, jSONObject2, seedlingCardOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntelligentData) {
            return CheckNpe.checkEqual(((IntelligentData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final JSONObject getBusinessData() {
        return this.businessData;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getEvent() {
        return this.event;
    }

    public final int getEventCode() {
        return this.eventCode;
    }

    public final SeedlingCardOptions getSeedlingCardOptions() {
        return this.seedlingCardOptions;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final void setBusinessData(JSONObject jSONObject) {
        this.businessData = jSONObject;
    }

    public final void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public final void setEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.event = str;
    }

    public final void setEventCode(int i) {
        this.eventCode = i;
    }

    public final void setSeedlingCardOptions(SeedlingCardOptions seedlingCardOptions) {
        this.seedlingCardOptions = seedlingCardOptions;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        return CheckNpe.toStringFormat("IntelligentData:%s,%s,%s,%s,%s,%s", getObjects());
    }
}
