package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I3;
import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class B2cQuickReplyState extends C05I4 {
    public Function1<? super CharSequence, Unit> callback;
    public final boolean canShow;
    public final C05I3 data;

    public final B2cQuickReplyState copy(boolean z, C05I3 c05i3, Function1<? super CharSequence, Unit> function1) {
        return new B2cQuickReplyState(z, c05i3, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2cQuickReplyState)) {
            return false;
        }
        B2cQuickReplyState b2cQuickReplyState = (B2cQuickReplyState) obj;
        return this.canShow == b2cQuickReplyState.canShow && Intrinsics.areEqual(this.data, b2cQuickReplyState.data) && Intrinsics.areEqual(this.callback, b2cQuickReplyState.callback);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        C05I3 c05i3 = this.data;
        int iHashCode = (i + (c05i3 == null ? 0 : c05i3.hashCode())) * 31;
        Function1<? super CharSequence, Unit> function1 = this.callback;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("B2cQuickReplyState(canShow=");
        sb.append(this.canShow);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", callback=");
        sb.append(this.callback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<CharSequence, Unit> getCallback() {
        return this.callback;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final C05I3 getData() {
        return this.data;
    }

    public B2cQuickReplyState() {
        this(false, null, null);
    }

    public final void setCallback(Function1<? super CharSequence, Unit> function1) {
        this.callback = function1;
    }

    public B2cQuickReplyState(boolean z, C05I3 c05i3, Function1<? super CharSequence, Unit> function1) {
        this.canShow = z;
        this.data = c05i3;
        this.callback = function1;
    }
}
