package com.ss.android.ugc.aweme.helper.ambient.config;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public final class AmbientClientConfig {
    public Integer LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public Boolean LJ;
    public Integer LJFF;
    public final Function1<? super Integer, Boolean> LJI;

    public AmbientClientConfig() {
        this(false, null, 255);
    }

    public final Integer getContentFooterResId() {
        return this.LJFF;
    }

    public final Boolean getEnableContentFooter() {
        return this.LJ;
    }

    public final Function1<Integer, Boolean> getKeepHeaderShow() {
        return this.LJI;
    }

    public final boolean getResetHeight() {
        return this.LIZIZ;
    }

    public final boolean getResetPropertyManager() {
        return this.LIZJ;
    }

    public final boolean isAlwaysShowWhenScroll() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extraHeight=");
        sb.append(this.LIZ);
        sb.append(", resetHeight=");
        sb.append(this.LIZIZ);
        sb.append(", resetPropertyManager=");
        sb.append(this.LIZJ);
        sb.append(", isAlwaysShowWhenScroll=");
        sb.append(this.LIZLLL);
        sb.append(", enableContentFooter=");
        sb.append(this.LJ);
        sb.append(", contentFooterResId=");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final void setContentFooterResId(Integer num) {
        this.LJFF = num;
    }

    public final void setEnableContentFooter(Boolean bool) {
        this.LJ = bool;
    }

    public final void setExtraHeight(Integer num) {
        this.LIZ = num;
    }

    public AmbientClientConfig(boolean z, Function1 function1, int i) {
        boolean z2;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = (i & 4) != 0;
        z = (i & 8) != 0 ? false : z;
        function1 = (i & 64) != 0 ? null : function1;
        this.LIZ = null;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = function1;
    }
}
