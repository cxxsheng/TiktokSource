package com.bytedance.im.core.model.csbbox;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CSBConversationMeta {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final CSBMessageMeta LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CSBConversationMeta)) {
            return false;
        }
        CSBConversationMeta cSBConversationMeta = (CSBConversationMeta) obj;
        return Intrinsics.areEqual(this.LIZ, cSBConversationMeta.LIZ) && this.LIZIZ == cSBConversationMeta.LIZIZ && this.LIZJ == cSBConversationMeta.LIZJ && this.LIZLLL == cSBConversationMeta.LIZLLL && this.LJ == cSBConversationMeta.LJ && this.LJFF == cSBConversationMeta.LJFF && this.LJI == cSBConversationMeta.LJI && Intrinsics.areEqual(this.LJII, cSBConversationMeta.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        CSBMessageMeta cSBMessageMeta = this.LJII;
        return i + (cSBMessageMeta == null ? 0 : cSBMessageMeta.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CSBConversationMeta(conversationId=");
        sb.append(this.LIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZIZ);
        sb.append(", badgeCount=");
        sb.append(this.LIZJ);
        sb.append(", readBadgeCount=");
        sb.append(this.LIZLLL);
        sb.append(", importantBadgeCount=");
        sb.append(this.LJ);
        sb.append(", readImportantBadgeCount=");
        sb.append(this.LJFF);
        sb.append(", countStatus=");
        sb.append(this.LJI);
        sb.append(", lastMsg=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CSBConversationMeta(String conversationId, long j, int i, int i2, int i3, int i4, int i5, CSBMessageMeta cSBMessageMeta) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = cSBMessageMeta;
    }
}
