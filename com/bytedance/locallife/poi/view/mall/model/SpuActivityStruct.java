package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SpuActivityStruct implements Serializable {

    @SerializedName("seckill_info")
    public final SecKillInfo secKillInfo;

    public final SpuActivityStruct copy(SecKillInfo secKillInfo) {
        return new SpuActivityStruct(secKillInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SpuActivityStruct) && Intrinsics.areEqual(this.secKillInfo, ((SpuActivityStruct) obj).secKillInfo);
    }

    public int hashCode() {
        SecKillInfo secKillInfo = this.secKillInfo;
        if (secKillInfo == null) {
            return 0;
        }
        return secKillInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuActivityStruct(secKillInfo=");
        sb.append(this.secKillInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SecKillInfo getSecKillInfo() {
        return this.secKillInfo;
    }

    public SpuActivityStruct() {
        this(null);
    }

    public SpuActivityStruct(SecKillInfo secKillInfo) {
        this.secKillInfo = secKillInfo;
    }
}
