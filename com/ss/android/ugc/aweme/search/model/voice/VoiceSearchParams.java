package com.ss.android.ugc.aweme.search.model.voice;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VoiceSearchParams {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceSearchParams)) {
            return false;
        }
        VoiceSearchParams voiceSearchParams = (VoiceSearchParams) obj;
        return Intrinsics.areEqual(this.LIZ, voiceSearchParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, voiceSearchParams.LIZIZ) && this.LIZJ == voiceSearchParams.LIZJ && Intrinsics.areEqual(this.LIZLLL, voiceSearchParams.LIZLLL) && Intrinsics.areEqual(this.LJ, voiceSearchParams.LJ) && Intrinsics.areEqual(this.LJFF, voiceSearchParams.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceSearchParams(bizType=");
        sb.append(this.LIZ);
        sb.append(", btm=");
        sb.append(this.LIZIZ);
        sb.append(", fromOuter=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", enterType=");
        sb.append(this.LJ);
        sb.append(", groupId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizType() {
        return this.LIZ;
    }

    public VoiceSearchParams(String bizType, boolean z, String enterFrom, String str, String groupId) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LIZ = bizType;
        this.LIZIZ = "a1128.b6573.c730934.d0";
        this.LIZJ = z;
        this.LIZLLL = enterFrom;
        this.LJ = str;
        this.LJFF = groupId;
    }
}
