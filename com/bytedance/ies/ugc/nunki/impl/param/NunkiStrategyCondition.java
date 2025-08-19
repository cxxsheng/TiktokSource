package com.bytedance.ies.ugc.nunki.impl.param;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiStrategyCondition {

    @SerializedName("fac")
    public final String feature;

    @SerializedName("op")
    public final String op;

    @SerializedName("typ")
    public final String type;

    @SerializedName("val")
    public final String value;

    public final NunkiStrategyCondition copy(String str, String str2, String str3, String str4) {
        return new NunkiStrategyCondition(str, str2, str3, str4);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiStrategyCondition(feature=");
        sb.append(this.feature);
        sb.append(", op=");
        sb.append(this.op);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeature() {
        return this.feature;
    }

    public final String getOp() {
        return this.op;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public NunkiStrategyCondition() {
        this("nunki_default_feature", "=", "0", "STRING");
    }

    public int hashCode() {
        String str = this.feature;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, NunkiStrategyCondition.class)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition");
        NunkiStrategyCondition nunkiStrategyCondition = (NunkiStrategyCondition) obj;
        if (Intrinsics.areEqual(this.feature, nunkiStrategyCondition.feature) && Intrinsics.areEqual(this.op, nunkiStrategyCondition.op) && Intrinsics.areEqual(this.value, nunkiStrategyCondition.value) && Intrinsics.areEqual(this.type, nunkiStrategyCondition.type)) {
            return true;
        }
        return false;
    }

    public NunkiStrategyCondition(String str, String str2, String str3, String str4) {
        this.feature = str;
        this.op = str2;
        this.value = str3;
        this.type = str4;
    }
}
