package com.bytedance.ies.ezlist;

import X.AbstractC565410Lzk;
import X.C847730X7g;
import X.C850040XGd;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzListConfig<Value> {
    public final C847730X7g LIZ;
    public final DiffUtil.ItemCallback<Value> LIZIZ;
    public final Class<? extends EzFooterViewHolder> LIZJ;
    public final Class<? extends AbstractC565410Lzk> LIZLLL;
    public final EzListPerformanceConfig LJ;
    public final C850040XGd LJFF;
    public final String LJI;

    public EzListConfig() {
        this(null, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EzListConfig)) {
            return false;
        }
        EzListConfig ezListConfig = (EzListConfig) obj;
        return Intrinsics.areEqual(this.LIZ, ezListConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, ezListConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ezListConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, ezListConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, ezListConfig.LJ) && Intrinsics.areEqual(this.LJFF, ezListConfig.LJFF) && Intrinsics.areEqual(this.LJI, ezListConfig.LJI);
    }

    public final int hashCode() {
        C847730X7g c847730X7g = this.LIZ;
        int iHashCode = (c847730X7g == null ? 0 : c847730X7g.hashCode()) * 31;
        DiffUtil.ItemCallback<Value> itemCallback = this.LIZIZ;
        int iHashCode2 = (iHashCode + (itemCallback == null ? 0 : itemCallback.hashCode())) * 31;
        Class<? extends EzFooterViewHolder> cls = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (cls == null ? 0 : cls.hashCode())) * 31;
        Class<? extends AbstractC565410Lzk> cls2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (cls2 == null ? 0 : cls2.hashCode())) * 31;
        EzListPerformanceConfig ezListPerformanceConfig = this.LJ;
        return ((((iHashCode4 + (ezListPerformanceConfig != null ? ezListPerformanceConfig.hashCode() : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzListConfig(optimizeConfig=");
        sb.append(this.LIZ);
        sb.append(", itemCallBack=");
        sb.append(this.LIZIZ);
        sb.append(", footerHolderType=");
        sb.append(this.LIZJ);
        sb.append(", headerHolderType=");
        sb.append(this.LIZLLL);
        sb.append(", performanceConfig=");
        sb.append(this.LJ);
        sb.append(", concatConfig=");
        sb.append(this.LJFF);
        sb.append(", monitorSceneName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EzListConfig(C847730X7g c847730X7g, DiffUtil.ItemCallback itemCallback, Class cls, Class cls2, EzListPerformanceConfig ezListPerformanceConfig, C850040XGd concatConfig, String monitorSceneName, int i) {
        c847730X7g = (i & 1) != 0 ? null : c847730X7g;
        itemCallback = (i & 2) != 0 ? null : itemCallback;
        cls = (i & 4) != 0 ? null : cls;
        cls2 = (i & 8) != 0 ? null : cls2;
        ezListPerformanceConfig = (i & 16) != 0 ? null : ezListPerformanceConfig;
        concatConfig = (i & 32) != 0 ? new C850040XGd(0) : concatConfig;
        monitorSceneName = (i & 64) != 0 ? "ezlist_unknown_scene" : monitorSceneName;
        Intrinsics.checkNotNullParameter(concatConfig, "concatConfig");
        Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
        this.LIZ = c847730X7g;
        this.LIZIZ = itemCallback;
        this.LIZJ = cls;
        this.LIZLLL = cls2;
        this.LJ = ezListPerformanceConfig;
        this.LJFF = concatConfig;
        this.LJI = monitorSceneName;
    }
}
