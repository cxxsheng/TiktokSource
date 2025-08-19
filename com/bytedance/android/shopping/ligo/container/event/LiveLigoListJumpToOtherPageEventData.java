package com.bytedance.android.shopping.ligo.container.event;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveLigoListJumpToOtherPageEventData implements Serializable {

    @SerializedName("jump_page")
    public final String jumpPage;

    @SerializedName("product_id")
    public final String productId;

    public final LiveLigoListJumpToOtherPageEventData copy(String str, String str2) {
        return new LiveLigoListJumpToOtherPageEventData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveLigoListJumpToOtherPageEventData)) {
            return false;
        }
        LiveLigoListJumpToOtherPageEventData liveLigoListJumpToOtherPageEventData = (LiveLigoListJumpToOtherPageEventData) obj;
        return Intrinsics.areEqual(this.jumpPage, liveLigoListJumpToOtherPageEventData.jumpPage) && Intrinsics.areEqual(this.productId, liveLigoListJumpToOtherPageEventData.productId);
    }

    public int hashCode() {
        String str = this.jumpPage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLigoListJumpToOtherPageEventData(jumpPage=");
        sb.append(this.jumpPage);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpPage() {
        return this.jumpPage;
    }

    public final String getProductId() {
        return this.productId;
    }

    public LiveLigoListJumpToOtherPageEventData() {
        this(null, null);
    }

    public LiveLigoListJumpToOtherPageEventData(String str, String str2) {
        this.jumpPage = str;
        this.productId = str2;
    }
}
