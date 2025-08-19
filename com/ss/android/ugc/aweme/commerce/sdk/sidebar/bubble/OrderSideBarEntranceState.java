package com.ss.android.ugc.aweme.commerce.sdk.sidebar.bubble;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OrderSideBarEntranceState implements State {
    public final String bubbleText;
    public final Long tabId;

    public final OrderSideBarEntranceState copy(String str, Long l) {
        return new OrderSideBarEntranceState(str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSideBarEntranceState)) {
            return false;
        }
        OrderSideBarEntranceState orderSideBarEntranceState = (OrderSideBarEntranceState) obj;
        return Intrinsics.areEqual(this.bubbleText, orderSideBarEntranceState.bubbleText) && Intrinsics.areEqual(this.tabId, orderSideBarEntranceState.tabId);
    }

    public int hashCode() {
        String str = this.bubbleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.tabId;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSideBarEntranceState(bubbleText=");
        sb.append(this.bubbleText);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final Long getTabId() {
        return this.tabId;
    }

    public OrderSideBarEntranceState() {
        this(null, null);
    }

    public OrderSideBarEntranceState(String str, Long l) {
        this.bubbleText = str;
        this.tabId = l;
    }
}
