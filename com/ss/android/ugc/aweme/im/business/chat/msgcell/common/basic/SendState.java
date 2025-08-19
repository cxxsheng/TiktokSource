package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C2171008Vt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SendState extends C05I4 {
    public final Function1<Unit, Unit> clickListener;
    public final boolean isWallpaperFinalSet;
    public final Message message;
    public final C2171008Vt stateContext;

    public final SendState copy(Message message, C2171008Vt c2171008Vt, boolean z, Function1<? super Unit, Unit> function1) {
        return new SendState(message, c2171008Vt, z, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendState)) {
            return false;
        }
        SendState sendState = (SendState) obj;
        return Intrinsics.areEqual(this.message, sendState.message) && Intrinsics.areEqual(this.stateContext, sendState.stateContext) && this.isWallpaperFinalSet == sendState.isWallpaperFinalSet && Intrinsics.areEqual(this.clickListener, sendState.clickListener);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        C2171008Vt c2171008Vt = this.stateContext;
        int iHashCode2 = (((iHashCode + (c2171008Vt == null ? 0 : c2171008Vt.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237)) * 31;
        Function1<Unit, Unit> function1 = this.clickListener;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendState(message=");
        sb.append(this.message);
        sb.append(", stateContext=");
        sb.append(this.stateContext);
        sb.append(", isWallpaperFinalSet=");
        sb.append(this.isWallpaperFinalSet);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<Unit, Unit> getClickListener() {
        return this.clickListener;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final C2171008Vt getStateContext() {
        return this.stateContext;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public SendState() {
        this(null, null, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SendState(Message message, C2171008Vt c2171008Vt, boolean z, Function1<? super Unit, Unit> function1) {
        this.message = message;
        this.stateContext = c2171008Vt;
        this.isWallpaperFinalSet = z;
        this.clickListener = function1;
    }
}
