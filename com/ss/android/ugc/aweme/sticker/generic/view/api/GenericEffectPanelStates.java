package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C693630R2o;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GenericEffectPanelStates {
    public final C693630R2o<Pair<Boolean, Integer>> LIZ;
    public final C693630R2o<Boolean> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectPanelStates)) {
            return false;
        }
        GenericEffectPanelStates genericEffectPanelStates = (GenericEffectPanelStates) obj;
        return Intrinsics.areEqual(this.LIZ, genericEffectPanelStates.LIZ) && Intrinsics.areEqual(this.LIZIZ, genericEffectPanelStates.LIZIZ);
    }

    public final int hashCode() {
        C693630R2o<Pair<Boolean, Integer>> c693630R2o = this.LIZ;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.LIZIZ;
        return iHashCode + (c693630R2o2 != null ? c693630R2o2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectPanelStates(panelShow=");
        sb.append(this.LIZ);
        sb.append(", topLayoutVisibility=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GenericEffectPanelStates() {
        this(null, null);
    }

    public GenericEffectPanelStates(C693630R2o<Pair<Boolean, Integer>> c693630R2o, C693630R2o<Boolean> c693630R2o2) {
        this.LIZ = c693630R2o;
        this.LIZIZ = c693630R2o2;
    }
}
