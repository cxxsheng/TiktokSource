package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AdvTipsState extends C05I4 {
    public final String advkey;
    public final boolean canShow;
    public final boolean isSender;
    public final Function0<Unit> onShowDialogClick;

    public final AdvTipsState copy(boolean z, boolean z2, String str, Function0<Unit> function0) {
        return new AdvTipsState(z, z2, str, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdvTipsState)) {
            return false;
        }
        AdvTipsState advTipsState = (AdvTipsState) obj;
        return this.isSender == advTipsState.isSender && this.canShow == advTipsState.canShow && Intrinsics.areEqual(this.advkey, advTipsState.advkey) && Intrinsics.areEqual(this.onShowDialogClick, advTipsState.onShowDialogClick);
    }

    public int hashCode() {
        int i = (((this.isSender ? 1231 : 1237) * 31) + (this.canShow ? 1231 : 1237)) * 31;
        String str = this.advkey;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.onShowDialogClick;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdvTipsState(isSender=");
        sb.append(this.isSender);
        sb.append(", canShow=");
        sb.append(this.canShow);
        sb.append(", advkey=");
        sb.append(this.advkey);
        sb.append(", onShowDialogClick=");
        sb.append(this.onShowDialogClick);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdvkey() {
        return this.advkey;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Function0<Unit> getOnShowDialogClick() {
        return this.onShowDialogClick;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public AdvTipsState() {
        this(false, false, null, null);
    }

    public AdvTipsState(boolean z, boolean z2, String str, Function0<Unit> function0) {
        this.isSender = z;
        this.canShow = z2;
        this.advkey = str;
        this.onShowDialogClick = function0;
    }
}
