package com.bytedance.android.shopping.orderlist.list.cache;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListCacheKey implements Serializable {

    @SerializedName("biz_identity")
    public final String bizIdentity;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("user_id")
    public final String userId;

    public final Object[] LIZ() {
        return new Object[]{this.userId, this.bizIdentity, this.tabId};
    }

    public final OrderListCacheKey copy(String userId, String bizIdentity, String tabId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(bizIdentity, "bizIdentity");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return new OrderListCacheKey(userId, bizIdentity, tabId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderListCacheKey) {
            return CheckNpe.checkEqual(((OrderListCacheKey) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderListCacheKey:%s,%s,%s", LIZ());
    }

    public final String getBizIdentity() {
        return this.bizIdentity;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public OrderListCacheKey(String userId, String bizIdentity, String tabId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(bizIdentity, "bizIdentity");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.userId = userId;
        this.bizIdentity = bizIdentity;
        this.tabId = tabId;
    }
}
