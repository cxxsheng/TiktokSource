package com.ss.android.ugc.aweme.sticker.generic.mob;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectPanelInfoData {
    public Long LIZ;
    public Long LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public final HashMap<String, Long> LIZLLL;
    public final HashMap<String, Long> LJ;
    public final HashMap<String, Boolean> LJFF;

    public GenericEffectPanelInfoData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericEffectPanelInfoData)) {
            return false;
        }
        GenericEffectPanelInfoData genericEffectPanelInfoData = (GenericEffectPanelInfoData) obj;
        return Intrinsics.areEqual(this.LIZ, genericEffectPanelInfoData.LIZ) && Intrinsics.areEqual(this.LIZIZ, genericEffectPanelInfoData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, genericEffectPanelInfoData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, genericEffectPanelInfoData.LIZLLL) && Intrinsics.areEqual(this.LJ, genericEffectPanelInfoData.LJ) && Intrinsics.areEqual(this.LJFF, genericEffectPanelInfoData.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return ((((((((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectPanelInfoData(categoryInfoFetchTime=");
        sb.append(this.LIZ);
        sb.append(", categoryInfoLoadTime=");
        sb.append(this.LIZIZ);
        sb.append(", categoryClickTime=");
        sb.append(this.LIZJ);
        sb.append(", panelListFetchTime=");
        sb.append(this.LIZLLL);
        sb.append(", panelListLoadTime=");
        sb.append(this.LJ);
        sb.append(", isCache=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, Long> getCategoryClickTime() {
        return this.LIZJ;
    }

    public final Long getCategoryInfoFetchTime() {
        return this.LIZ;
    }

    public final Long getCategoryInfoLoadTime() {
        return this.LIZIZ;
    }

    public final HashMap<String, Long> getPanelListFetchTime() {
        return this.LIZLLL;
    }

    public final HashMap<String, Boolean> isCache() {
        return this.LJFF;
    }

    public final void resetData() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ.clear();
        this.LIZLLL.clear();
        this.LJ.clear();
        this.LJFF.clear();
    }

    public final void setCategoryInfoFetchTime(Long l) {
        this.LIZ = l;
    }

    public GenericEffectPanelInfoData(Long l, Long l2, HashMap categoryClickTime, HashMap panelListFetchTime, HashMap panelListLoadTime, HashMap isCache, int i, DefaultConstructorMarker defaultConstructorMarker) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        categoryClickTime = (i & 4) != 0 ? new HashMap() : categoryClickTime;
        panelListFetchTime = (i & 8) != 0 ? new HashMap() : panelListFetchTime;
        panelListLoadTime = (i & 16) != 0 ? new HashMap() : panelListLoadTime;
        isCache = (i & 32) != 0 ? new HashMap() : isCache;
        Intrinsics.checkNotNullParameter(categoryClickTime, "categoryClickTime");
        Intrinsics.checkNotNullParameter(panelListFetchTime, "panelListFetchTime");
        Intrinsics.checkNotNullParameter(panelListLoadTime, "panelListLoadTime");
        Intrinsics.checkNotNullParameter(isCache, "isCache");
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = categoryClickTime;
        this.LIZLLL = panelListFetchTime;
        this.LJ = panelListLoadTime;
        this.LJFF = isCache;
    }
}
