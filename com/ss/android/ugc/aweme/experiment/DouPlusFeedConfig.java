package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouPlusFeedConfig {

    @SerializedName("container")
    public String container;

    @SerializedName("schema_params")
    public String schemaParams;

    @SerializedName("url")
    public String url;

    public final DouPlusFeedConfig copy(String str, String str2, String str3) {
        return new DouPlusFeedConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DouPlusFeedConfig)) {
            return false;
        }
        DouPlusFeedConfig douPlusFeedConfig = (DouPlusFeedConfig) obj;
        return Intrinsics.areEqual(this.url, douPlusFeedConfig.url) && Intrinsics.areEqual(this.schemaParams, douPlusFeedConfig.schemaParams) && Intrinsics.areEqual(this.container, douPlusFeedConfig.container);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schemaParams;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.container;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouPlusFeedConfig(url=");
        sb.append(this.url);
        sb.append(", schemaParams=");
        sb.append(this.schemaParams);
        sb.append(", container=");
        sb.append(this.container);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContainer() {
        return this.container;
    }

    public final String getSchemaParams() {
        return this.schemaParams;
    }

    public final String getUrl() {
        return this.url;
    }

    public DouPlusFeedConfig() {
        this(null, null, null);
    }

    public final void setContainer(String str) {
        this.container = str;
    }

    public final void setSchemaParams(String str) {
        this.schemaParams = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public DouPlusFeedConfig(String str, String str2, String str3) {
        this.url = str;
        this.schemaParams = str2;
        this.container = str3;
    }
}
