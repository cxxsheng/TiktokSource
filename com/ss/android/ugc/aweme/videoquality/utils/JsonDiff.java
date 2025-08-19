package com.ss.android.ugc.aweme.videoquality.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JsonDiff implements Serializable {

    @SerializedName("new")
    public final Object newValue;

    @SerializedName("old")
    public final Object oldValue;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("type")
    public final String type;

    public final JsonDiff copy(String path, String type, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        return new JsonDiff(path, type, obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsonDiff)) {
            return false;
        }
        JsonDiff jsonDiff = (JsonDiff) obj;
        return Intrinsics.areEqual(this.path, jsonDiff.path) && Intrinsics.areEqual(this.type, jsonDiff.type) && Intrinsics.areEqual(this.oldValue, jsonDiff.oldValue) && Intrinsics.areEqual(this.newValue, jsonDiff.newValue);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + this.type.hashCode()) * 31;
        Object obj = this.oldValue;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.newValue;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonDiff(path=");
        sb.append(this.path);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", oldValue=");
        sb.append(this.oldValue);
        sb.append(", newValue=");
        sb.append(this.newValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getNewValue() {
        return this.newValue;
    }

    public final Object getOldValue() {
        return this.oldValue;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getType() {
        return this.type;
    }

    public JsonDiff(String path, String type, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        this.path = path;
        this.type = type;
        this.oldValue = obj;
        this.newValue = obj2;
    }
}
