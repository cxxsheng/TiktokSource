package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FreeRideApiConfig {
    public final String changeType;
    public final boolean modifiedRequestBody;
    public final String paramsKey;
    public final Boolean passThroughHeader;
    public final int positionType;
    public final boolean reWriteField;
    public final String url;
    public final boolean urlencodedSingleParams;
    public final String valueChangeType;

    public final FreeRideApiConfig copy(String str, String str2, String str3, int i, boolean z, boolean z2, String str4, boolean z3, Boolean bool) {
        return new FreeRideApiConfig(str, str2, str3, i, z, z2, str4, z3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeRideApiConfig)) {
            return false;
        }
        FreeRideApiConfig freeRideApiConfig = (FreeRideApiConfig) obj;
        return Intrinsics.areEqual(this.url, freeRideApiConfig.url) && Intrinsics.areEqual(this.paramsKey, freeRideApiConfig.paramsKey) && Intrinsics.areEqual(this.changeType, freeRideApiConfig.changeType) && this.positionType == freeRideApiConfig.positionType && this.reWriteField == freeRideApiConfig.reWriteField && this.urlencodedSingleParams == freeRideApiConfig.urlencodedSingleParams && Intrinsics.areEqual(this.valueChangeType, freeRideApiConfig.valueChangeType) && this.modifiedRequestBody == freeRideApiConfig.modifiedRequestBody && Intrinsics.areEqual(this.passThroughHeader, freeRideApiConfig.passThroughHeader);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paramsKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.changeType;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.positionType) * 31) + (this.reWriteField ? 1231 : 1237)) * 31) + (this.urlencodedSingleParams ? 1231 : 1237)) * 31;
        String str4 = this.valueChangeType;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.modifiedRequestBody ? 1231 : 1237)) * 31;
        Boolean bool = this.passThroughHeader;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreeRideApiConfig(url=");
        sb.append(this.url);
        sb.append(", paramsKey=");
        sb.append(this.paramsKey);
        sb.append(", changeType=");
        sb.append(this.changeType);
        sb.append(", positionType=");
        sb.append(this.positionType);
        sb.append(", reWriteField=");
        sb.append(this.reWriteField);
        sb.append(", urlencodedSingleParams=");
        sb.append(this.urlencodedSingleParams);
        sb.append(", valueChangeType=");
        sb.append(this.valueChangeType);
        sb.append(", modifiedRequestBody=");
        sb.append(this.modifiedRequestBody);
        sb.append(", passThroughHeader=");
        sb.append(this.passThroughHeader);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChangeType() {
        return this.changeType;
    }

    public final boolean getModifiedRequestBody() {
        return this.modifiedRequestBody;
    }

    public final String getParamsKey() {
        return this.paramsKey;
    }

    public final Boolean getPassThroughHeader() {
        return this.passThroughHeader;
    }

    public final int getPositionType() {
        return this.positionType;
    }

    public final boolean getReWriteField() {
        return this.reWriteField;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getUrlencodedSingleParams() {
        return this.urlencodedSingleParams;
    }

    public final String getValueChangeType() {
        return this.valueChangeType;
    }

    public FreeRideApiConfig() {
        this("", "", null, 0, false, false, null, false, Boolean.FALSE);
    }

    public FreeRideApiConfig(String str, String str2, String str3, int i, boolean z, boolean z2, String str4, boolean z3, Boolean bool) {
        this.url = str;
        this.paramsKey = str2;
        this.changeType = str3;
        this.positionType = i;
        this.reWriteField = z;
        this.urlencodedSingleParams = z2;
        this.valueChangeType = str4;
        this.modifiedRequestBody = z3;
        this.passThroughHeader = bool;
    }
}
