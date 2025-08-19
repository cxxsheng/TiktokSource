package com.bytedance.aweme.smart_client_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SmartClientResultInfo {

    @SerializedName("action")
    public String action;

    @SerializedName("data")
    public SmartClientResultData data;

    @SerializedName("result")
    public boolean result;

    public final SmartClientResultInfo copy(String str, SmartClientResultData smartClientResultData, boolean z) {
        return new SmartClientResultInfo(str, smartClientResultData, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartClientResultInfo)) {
            return false;
        }
        SmartClientResultInfo smartClientResultInfo = (SmartClientResultInfo) obj;
        return Intrinsics.areEqual(this.action, smartClientResultInfo.action) && Intrinsics.areEqual(this.data, smartClientResultInfo.data) && this.result == smartClientResultInfo.result;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SmartClientResultData smartClientResultData = this.data;
        return ((iHashCode + (smartClientResultData != null ? smartClientResultData.hashCode() : 0)) * 31) + (this.result ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartClientResultInfo(action=");
        sb.append(this.action);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.action;
    }

    public final SmartClientResultData getData() {
        return this.data;
    }

    public final boolean getResult() {
        return this.result;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setData(SmartClientResultData smartClientResultData) {
        this.data = smartClientResultData;
    }

    public final void setResult(boolean z) {
        this.result = z;
    }

    public SmartClientResultInfo(String str, SmartClientResultData smartClientResultData, boolean z) {
        this.action = str;
        this.data = smartClientResultData;
        this.result = z;
    }
}
