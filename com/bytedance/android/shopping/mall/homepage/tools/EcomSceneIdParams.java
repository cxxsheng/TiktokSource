package com.bytedance.android.shopping.mall.homepage.tools;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class EcomSceneIdParams {
    public final String addEcomSceneId;
    public final String currentEcomSceneId;
    public final String entranceInfo;
    public final EcomSceneIdUrlType type;

    public final EcomSceneIdParams copy(String str, String str2, EcomSceneIdUrlType type, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new EcomSceneIdParams(str, str2, type, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcomSceneIdParams)) {
            return false;
        }
        EcomSceneIdParams ecomSceneIdParams = (EcomSceneIdParams) obj;
        return Intrinsics.areEqual(this.entranceInfo, ecomSceneIdParams.entranceInfo) && Intrinsics.areEqual(this.currentEcomSceneId, ecomSceneIdParams.currentEcomSceneId) && this.type == ecomSceneIdParams.type && Intrinsics.areEqual(this.addEcomSceneId, ecomSceneIdParams.addEcomSceneId);
    }

    public int hashCode() {
        String str = this.entranceInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currentEcomSceneId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str3 = this.addEcomSceneId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomSceneIdParams(entranceInfo=");
        sb.append(this.entranceInfo);
        sb.append(", currentEcomSceneId=");
        sb.append(this.currentEcomSceneId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", addEcomSceneId=");
        sb.append(this.addEcomSceneId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddEcomSceneId() {
        return this.addEcomSceneId;
    }

    public final String getCurrentEcomSceneId() {
        return this.currentEcomSceneId;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final EcomSceneIdUrlType getType() {
        return this.type;
    }

    public EcomSceneIdParams(String str, String str2, EcomSceneIdUrlType type, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.entranceInfo = str;
        this.currentEcomSceneId = str2;
        this.type = type;
        this.addEcomSceneId = str3;
    }
}
