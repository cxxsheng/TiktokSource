package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SeiMessage {
    public final String action;
    public final String msg;
    public final int type;

    public final SeiMessage copy(int i, String action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SeiMessage(i, action, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeiMessage)) {
            return false;
        }
        SeiMessage seiMessage = (SeiMessage) obj;
        return this.type == seiMessage.type && Intrinsics.areEqual(this.action, seiMessage.action) && Intrinsics.areEqual(this.msg, seiMessage.msg);
    }

    public int hashCode() {
        int iHashCode = ((this.type * 31) + this.action.hashCode()) * 31;
        String str = this.msg;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiMessage(type=");
        sb.append(this.type);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getType() {
        return this.type;
    }

    public SeiMessage(int i, String action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.type = i;
        this.action = action;
        this.msg = str;
    }
}
