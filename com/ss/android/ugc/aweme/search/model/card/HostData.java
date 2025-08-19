package com.ss.android.ugc.aweme.search.model.card;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HostData {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostData)) {
            return false;
        }
        HostData hostData = (HostData) obj;
        return Intrinsics.areEqual(this.LIZ, hostData.LIZ) && Intrinsics.areEqual(this.LIZIZ, hostData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, hostData.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HostData(id=");
        sb.append(this.LIZ);
        sb.append(", docType=");
        sb.append(this.LIZIZ);
        sb.append(", alaSrc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlaSrc() {
        return this.LIZJ;
    }

    public final Integer getDocType() {
        return this.LIZIZ;
    }

    public final String getId() {
        return this.LIZ;
    }

    public HostData(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
