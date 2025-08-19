package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C03B7;
import X.InterfaceC1051350dMA;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TrackNodeParams {
    public final Function2<? super C03B7, ? super String, Unit> LIZ;
    public final InterfaceC1051350dMA LIZIZ;
    public final InterfaceC1051350dMA LIZJ;

    public TrackNodeParams() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackNodeParams)) {
            return false;
        }
        TrackNodeParams trackNodeParams = (TrackNodeParams) obj;
        return Intrinsics.areEqual(this.LIZ, trackNodeParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, trackNodeParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, trackNodeParams.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA2 = this.LIZJ;
        return iHashCode2 + (interfaceC1051350dMA2 != null ? interfaceC1051350dMA2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackNodeParams(fillTrackParams=");
        sb.append(this.LIZ);
        sb.append(", childTrackNode=");
        sb.append(this.LIZIZ);
        sb.append(", referrerTrackNode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public TrackNodeParams(Function2 fillTrackParams, InterfaceC1051350dMA interfaceC1051350dMA, int i) {
        interfaceC1051350dMA = (i & 4) != 0 ? null : interfaceC1051350dMA;
        Intrinsics.checkNotNullParameter(fillTrackParams, "fillTrackParams");
        this.LIZ = fillTrackParams;
        this.LIZIZ = null;
        this.LIZJ = interfaceC1051350dMA;
    }
}
