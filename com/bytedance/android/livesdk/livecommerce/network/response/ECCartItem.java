package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCartItem implements Serializable {

    @SerializedName("basic_info")
    public final ECCartItemBasicInfo basicInfo;

    public final ECCartItem copy(ECCartItemBasicInfo eCCartItemBasicInfo) {
        return new ECCartItem(eCCartItemBasicInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECCartItem) && Intrinsics.areEqual(this.basicInfo, ((ECCartItem) obj).basicInfo);
    }

    public int hashCode() {
        ECCartItemBasicInfo eCCartItemBasicInfo = this.basicInfo;
        if (eCCartItemBasicInfo == null) {
            return 0;
        }
        return eCCartItemBasicInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCartItem(basicInfo=");
        sb.append(this.basicInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECCartItemBasicInfo getBasicInfo() {
        return this.basicInfo;
    }

    public ECCartItem() {
        this(null);
    }

    public ECCartItem(ECCartItemBasicInfo eCCartItemBasicInfo) {
        this.basicInfo = eCCartItemBasicInfo;
    }
}
