package com.ss.android.ugc.aweme.qrcode.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public final class HandleSuccessEvent {
    public final int LIZ;
    public final int LIZIZ;
    public final ScanFrom LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HandleSuccessEvent)) {
            return false;
        }
        HandleSuccessEvent handleSuccessEvent = (HandleSuccessEvent) obj;
        return this.LIZ == handleSuccessEvent.LIZ && this.LIZIZ == handleSuccessEvent.LIZIZ && this.LIZJ == handleSuccessEvent.LIZJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        ScanFrom scanFrom = this.LIZJ;
        return i + (scanFrom == null ? 0 : scanFrom.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandleSuccessEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(", scanFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HandleSuccessEvent(int i, int i2, ScanFrom scanFrom, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        i2 = (i3 & 2) != 0 ? 0 : i2;
        scanFrom = (i3 & 4) != 0 ? null : scanFrom;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = scanFrom;
    }
}
