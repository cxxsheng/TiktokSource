package com.bytedance.android.livesdkapi.multilink;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommonMultiLinkLayoutEvent {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonMultiLinkLayoutEvent)) {
            return false;
        }
        CommonMultiLinkLayoutEvent commonMultiLinkLayoutEvent = (CommonMultiLinkLayoutEvent) obj;
        return Intrinsics.areEqual(this.LIZ, commonMultiLinkLayoutEvent.LIZ) && this.LIZIZ == commonMultiLinkLayoutEvent.LIZIZ && this.LIZJ == commonMultiLinkLayoutEvent.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonMultiLinkLayoutEvent(roomId=");
        sb.append(this.LIZ);
        sb.append(", isFloatWindow=");
        sb.append(this.LIZIZ);
        sb.append(", guestSeatXPosition=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CommonMultiLinkLayoutEvent(String str, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
