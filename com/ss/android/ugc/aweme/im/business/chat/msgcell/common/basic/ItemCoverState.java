package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ItemCoverState extends C05I4 {
    public final Integer backgroundResId;
    public final Function1<Unit, Unit> onSelected;
    public final boolean show;

    public final ItemCoverState copy(boolean z, Integer num, Function1<? super Unit, Unit> function1) {
        return new ItemCoverState(z, num, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemCoverState)) {
            return false;
        }
        ItemCoverState itemCoverState = (ItemCoverState) obj;
        return this.show == itemCoverState.show && Intrinsics.areEqual(this.backgroundResId, itemCoverState.backgroundResId) && Intrinsics.areEqual(this.onSelected, itemCoverState.onSelected);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        Integer num = this.backgroundResId;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Function1<Unit, Unit> function1 = this.onSelected;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemCoverState(show=");
        sb.append(this.show);
        sb.append(", backgroundResId=");
        sb.append(this.backgroundResId);
        sb.append(", onSelected=");
        sb.append(this.onSelected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBackgroundResId() {
        return this.backgroundResId;
    }

    public final Function1<Unit, Unit> getOnSelected() {
        return this.onSelected;
    }

    public final boolean getShow() {
        return this.show;
    }

    public ItemCoverState() {
        this(false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ItemCoverState(boolean z, Integer num, Function1<? super Unit, Unit> function1) {
        this.show = z;
        this.backgroundResId = num;
        this.onSelected = function1;
    }
}
