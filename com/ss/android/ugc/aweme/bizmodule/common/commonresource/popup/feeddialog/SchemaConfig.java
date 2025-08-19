package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SchemaConfig {

    @SerializedName("bundle")
    public final String bundle;

    @SerializedName("channel")
    public final String channel;

    public final SchemaConfig copy(String str, String str2) {
        return new SchemaConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaConfig)) {
            return false;
        }
        SchemaConfig schemaConfig = (SchemaConfig) obj;
        return Intrinsics.areEqual(this.channel, schemaConfig.channel) && Intrinsics.areEqual(this.bundle, schemaConfig.bundle);
    }

    public int hashCode() {
        String str = this.channel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bundle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaConfig(channel=");
        sb.append(this.channel);
        sb.append(", bundle=");
        sb.append(this.bundle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public SchemaConfig() {
        this(null, null);
    }

    public SchemaConfig(String str, String str2) {
        this.channel = str;
        this.bundle = str2;
    }
}
