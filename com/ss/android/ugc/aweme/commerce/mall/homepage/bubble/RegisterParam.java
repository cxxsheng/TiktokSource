package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RegisterParam {

    @SerializedName("register_id")
    public final String registerId;

    @SerializedName("register_type")
    public final Long registerType;

    public final RegisterParam copy(Long l, String str) {
        return new RegisterParam(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterParam)) {
            return false;
        }
        RegisterParam registerParam = (RegisterParam) obj;
        return Intrinsics.areEqual(this.registerType, registerParam.registerType) && Intrinsics.areEqual(this.registerId, registerParam.registerId);
    }

    public int hashCode() {
        Long l = this.registerType;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.registerId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegisterParam(registerType=");
        sb.append(this.registerType);
        sb.append(", registerId=");
        sb.append(this.registerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRegisterId() {
        return this.registerId;
    }

    public final Long getRegisterType() {
        return this.registerType;
    }

    public RegisterParam() {
        this(0L, "");
    }

    public final boolean isBubble() {
        Long l = this.registerType;
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isRedDot() {
        Long l = this.registerType;
        if (l != null && l.longValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isRedText() {
        Long l = this.registerType;
        if (l != null && l.longValue() == 3) {
            return true;
        }
        return false;
    }

    public RegisterParam(Long l, String str) {
        this.registerType = l;
        this.registerId = str;
    }
}
