package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MirrorPrefLogContent {

    @SerializedName("event_name")
    public final String eventName;

    @SerializedName("params")
    public final String params;

    public final MirrorPrefLogContent copy(String str, String str2) {
        return new MirrorPrefLogContent(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MirrorPrefLogContent)) {
            return false;
        }
        MirrorPrefLogContent mirrorPrefLogContent = (MirrorPrefLogContent) obj;
        return Intrinsics.areEqual(this.eventName, mirrorPrefLogContent.eventName) && Intrinsics.areEqual(this.params, mirrorPrefLogContent.params);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.params;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MirrorPrefLogContent(eventName=");
        sb.append(this.eventName);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getParams() {
        return this.params;
    }

    public MirrorPrefLogContent() {
        this("", "");
    }

    public MirrorPrefLogContent(String str, String str2) {
        this.eventName = str;
        this.params = str2;
    }
}
