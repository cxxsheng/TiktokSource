package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MsgSelectBoxState extends C05I4 {
    public final boolean isSelected;
    public final Function1<Unit, Unit> onSelected;
    public final boolean show;
    public final int topMargin;

    public final MsgSelectBoxState copy(boolean z, int i, boolean z2, Function1<? super Unit, Unit> function1) {
        return new MsgSelectBoxState(z, i, z2, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgSelectBoxState)) {
            return false;
        }
        MsgSelectBoxState msgSelectBoxState = (MsgSelectBoxState) obj;
        return this.isSelected == msgSelectBoxState.isSelected && this.topMargin == msgSelectBoxState.topMargin && this.show == msgSelectBoxState.show && Intrinsics.areEqual(this.onSelected, msgSelectBoxState.onSelected);
    }

    public int hashCode() {
        int i = (((((this.isSelected ? 1231 : 1237) * 31) + this.topMargin) * 31) + (this.show ? 1231 : 1237)) * 31;
        Function1<Unit, Unit> function1 = this.onSelected;
        return i + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgSelectBoxState(isSelected=");
        sb.append(this.isSelected);
        sb.append(", topMargin=");
        sb.append(this.topMargin);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(", onSelected=");
        sb.append(this.onSelected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<Unit, Unit> getOnSelected() {
        return this.onSelected;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public MsgSelectBoxState() {
        this(false, 0, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MsgSelectBoxState(boolean z, int i, boolean z2, Function1<? super Unit, Unit> function1) {
        this.isSelected = z;
        this.topMargin = i;
        this.show = z2;
        this.onSelected = function1;
    }
}
