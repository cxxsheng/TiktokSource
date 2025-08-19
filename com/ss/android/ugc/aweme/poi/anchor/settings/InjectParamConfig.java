package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C20830416Wl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InjectParamConfig implements Serializable {
    public static final C20830416Wl Companion = new Object() { // from class: X.16Wl
    };

    @SerializedName("defaultValue")
    public final Object defaultValue;

    @SerializedName("isForceRewrite")
    public final Boolean isForceRewrite;

    @SerializedName("key")
    public final String key;

    @SerializedName("localKey")
    public final Object localKey;

    @SerializedName("staticValue")
    public final Object staticValue;

    @SerializedName("target")
    public final String target;

    @SerializedName("type")
    public final String type;

    public final InjectParamConfig copy(String str, String str2, Object obj, Object obj2, Object obj3, String str3, Boolean bool) {
        return new InjectParamConfig(str, str2, obj, obj2, obj3, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InjectParamConfig)) {
            return false;
        }
        InjectParamConfig injectParamConfig = (InjectParamConfig) obj;
        return Intrinsics.areEqual(this.key, injectParamConfig.key) && Intrinsics.areEqual(this.type, injectParamConfig.type) && Intrinsics.areEqual(this.staticValue, injectParamConfig.staticValue) && Intrinsics.areEqual(this.localKey, injectParamConfig.localKey) && Intrinsics.areEqual(this.defaultValue, injectParamConfig.defaultValue) && Intrinsics.areEqual(this.target, injectParamConfig.target) && Intrinsics.areEqual(this.isForceRewrite, injectParamConfig.isForceRewrite);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.staticValue;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.localKey;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.defaultValue;
        int iHashCode5 = (iHashCode4 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str3 = this.target;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isForceRewrite;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final String getKey() {
        return this.key;
    }

    public final Object getLocalKey() {
        return this.localKey;
    }

    public final Object getStaticValue() {
        return this.staticValue;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isForceRewrite() {
        return this.isForceRewrite;
    }

    public InjectParamConfig() {
        this("", "", null, null, null, "", Boolean.FALSE);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InjectParamConfig:{key = ");
        sb.append(this.key);
        sb.append(", type = ");
        sb.append(this.type);
        sb.append(", staticValue = ");
        sb.append(this.staticValue);
        sb.append(", localKey = ");
        sb.append(this.localKey);
        sb.append(", defaultValue = ");
        sb.append(this.defaultValue);
        sb.append(", target = ");
        sb.append(this.target);
        sb.append(", isForceRewrite = ");
        sb.append(this.isForceRewrite);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public InjectParamConfig(String str, String str2, Object obj, Object obj2, Object obj3, String str3, Boolean bool) {
        this.key = str;
        this.type = str2;
        this.staticValue = obj;
        this.localKey = obj2;
        this.defaultValue = obj3;
        this.target = str3;
        this.isForceRewrite = bool;
    }
}
