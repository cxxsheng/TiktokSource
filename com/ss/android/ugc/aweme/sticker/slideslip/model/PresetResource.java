package com.ss.android.ugc.aweme.sticker.slideslip.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PresetResource {
    public final String LIZ;
    public final Effect LIZIZ;
    public final String LIZJ;
    public final Effect LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresetResource)) {
            return false;
        }
        PresetResource presetResource = (PresetResource) obj;
        return Intrinsics.areEqual(this.LIZ, presetResource.LIZ) && Intrinsics.areEqual(this.LIZIZ, presetResource.LIZIZ) && Intrinsics.areEqual(this.LIZJ, presetResource.LIZJ) && Intrinsics.areEqual(this.LIZLLL, presetResource.LIZLLL) && this.LJ == presetResource.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Effect effect = this.LIZIZ;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Effect effect2 = this.LIZLLL;
        return ((iHashCode3 + (effect2 != null ? effect2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PresetResource(effectId=");
        sb.append(this.LIZ);
        sb.append(", effect=");
        sb.append(this.LIZIZ);
        sb.append(", customizedPropId=");
        sb.append(this.LIZJ);
        sb.append(", customizedProp=");
        sb.append(this.LIZLLL);
        sb.append(", autoApplyEffect=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAutoApplyEffect() {
        return this.LJ;
    }

    public PresetResource() {
        this(null, null, null, null, true);
    }

    public final boolean containsEffect() {
        if (this.LIZIZ == null && this.LIZLLL == null) {
            return false;
        }
        return true;
    }

    public final boolean LIZ() {
        String str;
        String str2 = this.LIZ;
        if ((str2 == null || str2.length() == 0) && this.LIZIZ == null && (((str = this.LIZJ) == null || str.length() == 0) && this.LIZLLL == null)) {
            return false;
        }
        return true;
    }

    public PresetResource(String str, Effect effect, String str2, Effect effect2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = effect;
        this.LIZJ = str2;
        this.LIZLLL = effect2;
        this.LJ = z;
    }
}
