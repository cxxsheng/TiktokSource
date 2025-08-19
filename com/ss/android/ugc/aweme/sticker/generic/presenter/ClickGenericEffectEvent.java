package com.ss.android.ugc.aweme.sticker.generic.presenter;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ClickGenericEffectEvent {
    public final GenericEffectPanelModel LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public ClickGenericEffectEvent() {
        this(null, 0, 0, false, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickGenericEffectEvent)) {
            return false;
        }
        ClickGenericEffectEvent clickGenericEffectEvent = (ClickGenericEffectEvent) obj;
        return Intrinsics.areEqual(this.LIZ, clickGenericEffectEvent.LIZ) && this.LIZIZ == clickGenericEffectEvent.LIZIZ && this.LIZJ == clickGenericEffectEvent.LIZJ && this.LIZLLL == clickGenericEffectEvent.LIZLLL && this.LJ == clickGenericEffectEvent.LJ && Intrinsics.areEqual(this.LJFF, clickGenericEffectEvent.LJFF);
    }

    public final int hashCode() {
        GenericEffectPanelModel genericEffectPanelModel = this.LIZ;
        int iHashCode = (((((((((genericEffectPanelModel == null ? 0 : genericEffectPanelModel.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickGenericEffectEvent(effect=");
        sb.append(this.LIZ);
        sb.append(", tabIndex=");
        sb.append(this.LIZIZ);
        sb.append(", myPosition=");
        sb.append(this.LIZJ);
        sb.append(", isCancelSelect=");
        sb.append(this.LIZLLL);
        sb.append(", isChildSticker=");
        sb.append(this.LJ);
        sb.append(", tabName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ClickGenericEffectEvent(GenericEffectPanelModel genericEffectPanelModel, int i, int i2, boolean z, boolean z2, int i3) {
        genericEffectPanelModel = (i3 & 1) != 0 ? null : genericEffectPanelModel;
        i = (i3 & 2) != 0 ? -1 : i;
        i2 = (i3 & 4) != 0 ? -1 : i2;
        z = (i3 & 8) != 0 ? true : z;
        z2 = (i3 & 16) != 0 ? false : z2;
        this.LIZ = genericEffectPanelModel;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = null;
    }
}
