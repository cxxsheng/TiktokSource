package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPassThroughDataForMob implements Serializable {
    public final String fromPropEffectId;
    public final String fromPropEffectParentId;

    public final InfiniPassThroughDataForMob copy(String str, String str2) {
        return new InfiniPassThroughDataForMob(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPassThroughDataForMob)) {
            return false;
        }
        InfiniPassThroughDataForMob infiniPassThroughDataForMob = (InfiniPassThroughDataForMob) obj;
        return Intrinsics.areEqual(this.fromPropEffectId, infiniPassThroughDataForMob.fromPropEffectId) && Intrinsics.areEqual(this.fromPropEffectParentId, infiniPassThroughDataForMob.fromPropEffectParentId);
    }

    public int hashCode() {
        String str = this.fromPropEffectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fromPropEffectParentId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPassThroughDataForMob(fromPropEffectId=");
        sb.append(this.fromPropEffectId);
        sb.append(", fromPropEffectParentId=");
        sb.append(this.fromPropEffectParentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFromPropEffectId() {
        return this.fromPropEffectId;
    }

    public final String getFromPropEffectParentId() {
        return this.fromPropEffectParentId;
    }

    public InfiniPassThroughDataForMob() {
        this("", "");
    }

    public InfiniPassThroughDataForMob(String str, String str2) {
        this.fromPropEffectId = str;
        this.fromPropEffectParentId = str2;
    }
}
