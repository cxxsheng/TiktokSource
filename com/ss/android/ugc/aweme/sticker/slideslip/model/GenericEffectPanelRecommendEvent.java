package com.ss.android.ugc.aweme.sticker.slideslip.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GenericEffectPanelRecommendEvent {
    public final boolean LIZ;
    public final List<SlipEffect> LIZIZ;
    public final List<SlipEffect> LIZJ;

    public GenericEffectPanelRecommendEvent() {
        this(7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectPanelRecommendEvent)) {
            return false;
        }
        GenericEffectPanelRecommendEvent genericEffectPanelRecommendEvent = (GenericEffectPanelRecommendEvent) obj;
        return this.LIZ == genericEffectPanelRecommendEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, genericEffectPanelRecommendEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, genericEffectPanelRecommendEvent.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<SlipEffect> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<SlipEffect> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectPanelRecommendEvent(success=");
        sb.append(this.LIZ);
        sb.append(", recommendData=");
        sb.append(this.LIZIZ);
        sb.append(", slideData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SlipEffect> getRecommendData() {
        return this.LIZIZ;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public /* synthetic */ GenericEffectPanelRecommendEvent(int i) {
        this(false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenericEffectPanelRecommendEvent(boolean z, List<? extends SlipEffect> list, List<? extends SlipEffect> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
