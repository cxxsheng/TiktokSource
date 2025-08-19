package com.oplus.pantanal.seedling.bean;

import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SeedlingIntent {
    public final String action;
    public final SeedlingCardOptions cardOptions;
    public final JSONObject data;
    public final SeedlingIntentFlagEnum flag;
    public boolean isSupportMultiInstance;
    public final JSONObject options;
    public String serviceInstanceId;
    public final long timestamp;

    public SeedlingIntent(long j, String action, SeedlingIntentFlagEnum flag, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.timestamp = j;
        this.action = action;
        this.flag = flag;
        this.data = jSONObject;
        this.options = jSONObject2;
        this.cardOptions = seedlingCardOptions;
        this.serviceInstanceId = "";
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.timestamp), this.action, this.flag, this.data, this.options, this.cardOptions};
    }

    public final SeedlingIntent copy(long j, String action, SeedlingIntentFlagEnum flag, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(flag, "flag");
        return new SeedlingIntent(j, action, flag, jSONObject, jSONObject2, seedlingCardOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SeedlingIntent) {
            return CheckNpe.checkEqual(((SeedlingIntent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final String getAction() {
        return this.action;
    }

    public final SeedlingCardOptions getCardOptions() {
        return this.cardOptions;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final SeedlingIntentFlagEnum getFlag() {
        return this.flag;
    }

    public final JSONObject getOptions() {
        return this.options;
    }

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final boolean isSupportMultiInstance() {
        return this.isSupportMultiInstance;
    }

    public final void setServiceInstanceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceInstanceId = str;
    }

    public final void setSupportMultiInstance(boolean z) {
        this.isSupportMultiInstance = z;
    }

    public String toString() {
        return CheckNpe.toStringFormat("SeedlingIntent:%s,%s,%s,%s,%s,%s", getObjects());
    }
}
