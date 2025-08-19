package com.ss.android.ugc.aweme.sticker.slideslip.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageTemplateRecommendEvent {
    public final boolean LIZ;
    public final String LIZIZ;
    public final List<Effect> LIZJ;
    public final Set<String> LIZLLL;
    public final ImageTemplateRecommendMobConfig LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageTemplateRecommendEvent() {
        this(false, null, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageTemplateRecommendEvent)) {
            return false;
        }
        ImageTemplateRecommendEvent imageTemplateRecommendEvent = (ImageTemplateRecommendEvent) obj;
        return this.LIZ == imageTemplateRecommendEvent.LIZ && Intrinsics.areEqual(this.LIZIZ, imageTemplateRecommendEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, imageTemplateRecommendEvent.LIZJ) && Intrinsics.areEqual(this.LIZLLL, imageTemplateRecommendEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, imageTemplateRecommendEvent.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Effect> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Set<String> set = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        ImageTemplateRecommendMobConfig imageTemplateRecommendMobConfig = this.LJ;
        return iHashCode3 + (imageTemplateRecommendMobConfig != null ? imageTemplateRecommendMobConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateRecommendEvent(showBottomStickerView=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", effectData=");
        sb.append(this.LIZJ);
        sb.append(", recommendData=");
        sb.append(this.LIZLLL);
        sb.append(", recommendMobConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Effect> getEffectData() {
        return this.LIZJ;
    }

    public final Set<String> getRecommendData() {
        return this.LIZLLL;
    }

    public final ImageTemplateRecommendMobConfig getRecommendMobConfig() {
        return this.LJ;
    }

    public final boolean getShowBottomStickerView() {
        return this.LIZ;
    }

    public /* synthetic */ ImageTemplateRecommendEvent(boolean z, String str, ImageTemplateRecommendMobConfig imageTemplateRecommendMobConfig, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, null, null, (i & 16) == 0 ? imageTemplateRecommendMobConfig : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageTemplateRecommendEvent(boolean z, String str, List<? extends Effect> list, Set<String> set, ImageTemplateRecommendMobConfig imageTemplateRecommendMobConfig) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = set;
        this.LJ = imageTemplateRecommendMobConfig;
    }
}
