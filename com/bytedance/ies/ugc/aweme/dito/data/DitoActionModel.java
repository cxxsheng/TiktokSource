package com.bytedance.ies.ugc.aweme.dito.data;

import X.C1912160zkZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoActionModel implements Serializable {
    public static final C1912160zkZ Companion = new Object() { // from class: X.0zkZ
    };
    public static final long serialVersionUID = 0;

    @SerializedName("dito_params")
    public final Map<String, Object> ditoParams;

    @SerializedName("params")
    public final Map<String, Object> params;

    @SerializedName("type")
    public final String type;

    public final DitoActionModel copy(String str, Map<String, Object> map, Map<String, Object> map2) {
        return new DitoActionModel(str, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoActionModel)) {
            return false;
        }
        DitoActionModel ditoActionModel = (DitoActionModel) obj;
        return Intrinsics.areEqual(this.type, ditoActionModel.type) && Intrinsics.areEqual(this.params, ditoActionModel.params) && Intrinsics.areEqual(this.ditoParams, ditoActionModel.ditoParams);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.params;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.ditoParams;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoActionModel(type=");
        sb.append(this.type);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", ditoParams=");
        sb.append(this.ditoParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getDitoParams() {
        return this.ditoParams;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getType() {
        return this.type;
    }

    public DitoActionModel() {
        this(null, null, null);
    }

    public DitoActionModel(String str, Map<String, Object> map, Map<String, Object> map2) {
        this.type = str;
        this.params = map;
        this.ditoParams = map2;
    }
}
