package com.bytedance.android.shopping.store.tabkit.ssr;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SSRRequestBody {

    @SerializedName("initData")
    public final JsonObject data;

    @SerializedName("globalProps")
    public final JsonObject props;

    public final SSRRequestBody copy(JsonObject jsonObject, JsonObject jsonObject2) {
        return new SSRRequestBody(jsonObject, jsonObject2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SSRRequestBody)) {
            return false;
        }
        SSRRequestBody sSRRequestBody = (SSRRequestBody) obj;
        return Intrinsics.areEqual(this.data, sSRRequestBody.data) && Intrinsics.areEqual(this.props, sSRRequestBody.props);
    }

    public int hashCode() {
        JsonObject jsonObject = this.data;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        JsonObject jsonObject2 = this.props;
        return iHashCode + (jsonObject2 != null ? jsonObject2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SSRRequestBody(data=");
        sb.append(this.data);
        sb.append(", props=");
        sb.append(this.props);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getData() {
        return this.data;
    }

    public final JsonObject getProps() {
        return this.props;
    }

    public SSRRequestBody() {
        this(null, null);
    }

    public SSRRequestBody(JsonObject jsonObject, JsonObject jsonObject2) {
        this.data = jsonObject;
        this.props = jsonObject2;
    }
}
