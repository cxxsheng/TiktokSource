package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DeleteCardState extends C05I4 {
    public final Message message;
    public final Function0<Unit> onReportMob;

    public final DeleteCardState copy(Message message, Function0<Unit> function0) {
        return new DeleteCardState(message, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteCardState)) {
            return false;
        }
        DeleteCardState deleteCardState = (DeleteCardState) obj;
        return Intrinsics.areEqual(this.message, deleteCardState.message) && Intrinsics.areEqual(this.onReportMob, deleteCardState.onReportMob);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        Function0<Unit> function0 = this.onReportMob;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteCardState(message=");
        sb.append(this.message);
        sb.append(", onReportMob=");
        sb.append(this.onReportMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Function0<Unit> getOnReportMob() {
        return this.onReportMob;
    }

    public DeleteCardState() {
        this(null, null);
    }

    public DeleteCardState(Message message, Function0<Unit> function0) {
        this.message = message;
        this.onReportMob = function0;
    }
}
