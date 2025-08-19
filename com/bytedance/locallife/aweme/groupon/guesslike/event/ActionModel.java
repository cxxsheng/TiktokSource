package com.bytedance.locallife.aweme.groupon.guesslike.event;

import X.C0CYU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActionModel implements Serializable {
    public static final C0CYU Companion = new Object() { // from class: X.0CYU
    };
    public static final long serialVersionUID = 0;

    @SerializedName("params")
    public final Map<String, Object> params;

    @SerializedName("type")
    public final String type;

    public final ActionModel copy(String str, Map<String, Object> map) {
        return new ActionModel(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionModel)) {
            return false;
        }
        ActionModel actionModel = (ActionModel) obj;
        return Intrinsics.areEqual(this.type, actionModel.type) && Intrinsics.areEqual(this.params, actionModel.params);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionModel(type=");
        sb.append(this.type);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getType() {
        return this.type;
    }

    public ActionModel() {
        this(null, null);
    }

    public ActionModel(String str, Map<String, Object> map) {
        this.type = str;
        this.params = map;
    }
}
