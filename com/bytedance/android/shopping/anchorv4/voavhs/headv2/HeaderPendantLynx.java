package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderPendantLynx implements Serializable {
    public ConfigMode config;

    @SerializedName("data")
    public final JsonObject lynxData;

    @SerializedName("id")
    public final String lynxId;

    @SerializedName("url")
    public final String lynxUrl;

    public final HeaderPendantLynx copy(String str, String str2, JsonObject jsonObject, ConfigMode configMode) {
        return new HeaderPendantLynx(str, str2, jsonObject, configMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderPendantLynx)) {
            return false;
        }
        HeaderPendantLynx headerPendantLynx = (HeaderPendantLynx) obj;
        return Intrinsics.areEqual(this.lynxId, headerPendantLynx.lynxId) && Intrinsics.areEqual(this.lynxUrl, headerPendantLynx.lynxUrl) && Intrinsics.areEqual(this.lynxData, headerPendantLynx.lynxData) && Intrinsics.areEqual(this.config, headerPendantLynx.config);
    }

    public int hashCode() {
        String str = this.lynxId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lynxUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.lynxData;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        ConfigMode configMode = this.config;
        return iHashCode3 + (configMode != null ? configMode.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderPendantLynx(lynxId=");
        sb.append(this.lynxId);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", lynxData=");
        sb.append(this.lynxData);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ConfigMode getConfig() {
        return this.config;
    }

    public final JsonObject getLynxData() {
        return this.lynxData;
    }

    public final String getLynxId() {
        return this.lynxId;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public HeaderPendantLynx() {
        this(null, null, null, null);
    }

    public final void setConfig(ConfigMode configMode) {
        this.config = configMode;
    }

    public HeaderPendantLynx(String str, String str2, JsonObject jsonObject, ConfigMode configMode) {
        this.lynxId = str;
        this.lynxUrl = str2;
        this.lynxData = jsonObject;
        this.config = configMode;
    }
}
