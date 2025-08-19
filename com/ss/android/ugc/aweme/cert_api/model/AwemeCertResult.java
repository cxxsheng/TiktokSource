package com.ss.android.ugc.aweme.cert_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AwemeCertResult extends BaseResult {
    public final int ageRange;
    public final int certStatus;
    public final JSONObject extra;
    public final int manualStatus;
    public final String ticket;

    public final AwemeCertResult copy(String str, int i, int i2, int i3, JSONObject jSONObject) {
        return new AwemeCertResult(str, i, i2, i3, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeCertResult)) {
            return false;
        }
        AwemeCertResult awemeCertResult = (AwemeCertResult) obj;
        return Intrinsics.areEqual(this.ticket, awemeCertResult.ticket) && this.certStatus == awemeCertResult.certStatus && this.manualStatus == awemeCertResult.manualStatus && this.ageRange == awemeCertResult.ageRange && Intrinsics.areEqual(this.extra, awemeCertResult.extra);
    }

    public int hashCode() {
        String str = this.ticket;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.certStatus) * 31) + this.manualStatus) * 31) + this.ageRange) * 31;
        JSONObject jSONObject = this.extra;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeCertResult(ticket=");
        sb.append(this.ticket);
        sb.append(", certStatus=");
        sb.append(this.certStatus);
        sb.append(", manualStatus=");
        sb.append(this.manualStatus);
        sb.append(", ageRange=");
        sb.append(this.ageRange);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAgeRange() {
        return this.ageRange;
    }

    public final int getCertStatus() {
        return this.certStatus;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public final int getManualStatus() {
        return this.manualStatus;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public AwemeCertResult() {
        this(null, 0, 0, 0, null);
    }

    public AwemeCertResult(String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.ticket = str;
        this.certStatus = i;
        this.manualStatus = i2;
        this.ageRange = i3;
        this.extra = jSONObject;
    }
}
