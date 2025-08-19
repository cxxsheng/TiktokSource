package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIMsgErrorRetryState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;
    public final Function0<List<Message>> msgListProvider;
    public final Function1<Unit, Unit> netListener;

    public final AIMsgErrorRetryState copy(boolean z, Message message, boolean z2, Function0<? extends List<Message>> function0, Function1<? super Unit, Unit> function1) {
        return new AIMsgErrorRetryState(z, message, z2, function0, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIMsgErrorRetryState)) {
            return false;
        }
        AIMsgErrorRetryState aIMsgErrorRetryState = (AIMsgErrorRetryState) obj;
        return this.canShow == aIMsgErrorRetryState.canShow && Intrinsics.areEqual(this.msg, aIMsgErrorRetryState.msg) && this.isWallpaperFinalSet == aIMsgErrorRetryState.isWallpaperFinalSet && Intrinsics.areEqual(this.msgListProvider, aIMsgErrorRetryState.msgListProvider) && Intrinsics.areEqual(this.netListener, aIMsgErrorRetryState.netListener);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        int iHashCode = (((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237)) * 31;
        Function0<List<Message>> function0 = this.msgListProvider;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<Unit, Unit> function1 = this.netListener;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIMsgErrorRetryState(canShow=");
        sb.append(this.canShow);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isWallpaperFinalSet=");
        sb.append(this.isWallpaperFinalSet);
        sb.append(", msgListProvider=");
        sb.append(this.msgListProvider);
        sb.append(", netListener=");
        sb.append(this.netListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final Function0<List<Message>> getMsgListProvider() {
        return this.msgListProvider;
    }

    public final Function1<Unit, Unit> getNetListener() {
        return this.netListener;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public AIMsgErrorRetryState() {
        this(false, null, false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIMsgErrorRetryState(boolean z, Message message, boolean z2, Function0<? extends List<Message>> function0, Function1<? super Unit, Unit> function1) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
        this.msgListProvider = function0;
        this.netListener = function1;
    }
}
