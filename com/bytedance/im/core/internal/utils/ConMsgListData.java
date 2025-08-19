package com.bytedance.im.core.internal.utils;

import X.InterfaceC20420414oZ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ConMsgListData {
    public final InterfaceC20420414oZ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConMsgListData) && Intrinsics.areEqual(this.LIZ, ((ConMsgListData) obj).LIZ);
    }

    public final int hashCode() {
        InterfaceC20420414oZ interfaceC20420414oZ = this.LIZ;
        if (interfaceC20420414oZ == null) {
            return 0;
        }
        return interfaceC20420414oZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConMsgListData(msgList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ConMsgListData() {
        this(null);
    }

    public ConMsgListData(InterfaceC20420414oZ interfaceC20420414oZ) {
        this.LIZ = interfaceC20420414oZ;
    }
}
