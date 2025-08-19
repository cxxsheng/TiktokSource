package com.ss.android.ugc.aweme.discover.ui.feedcontainer.core;

import X.C900730ZFc;
import com.alibaba.android.vlayout.LayoutHelper;
import com.ss.android.ugc.aweme.discover.absettings.StaggeredLayoutFixAB;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutClearSpanCacheExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutEnableStaggeredEndAlignOptExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutEnableStaggeredEndAlignOptExtExp;
import com.ss.ugc.android.cachalot.core.ab.StaggerOffsetForCacheAdditionShiftOptimize;
import com.ss.ugc.android.cachalot.core.ab.StaggerSingleCardSnapOptimize;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;

/* loaded from: classes44.dex */
public final class StaggeredGridLayout implements LayoutHelperFactory {
    public static volatile StaggeredGridLayout LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "2";

    public static StaggeredGridLayout LIZIZ() {
        if (LIZJ == null) {
            synchronized (StaggeredGridLayout.class) {
                if (LIZJ == null) {
                    LIZJ = new StaggeredGridLayout();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
    public final String getBusinessName() {
        return this.LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory
    public final LayoutHelper create() {
        C900730ZFc c900730ZFc = new C900730ZFc();
        c900730ZFc.enableClearWhenDataChanged = ((Boolean) StaggeredLayoutFixAB.LIZ.getValue()).booleanValue();
        c900730ZFc.enableItemChangeClearSpanData = ((Boolean) StaggerLayoutClearSpanCacheExp.LIZ.getValue()).booleanValue();
        c900730ZFc.enableStaggeredEndAlignExt = ((Boolean) StaggerLayoutEnableStaggeredEndAlignOptExtExp.LIZ.getValue()).booleanValue();
        c900730ZFc.enableStaggeredEndAlign = ((Boolean) StaggerLayoutEnableStaggeredEndAlignOptExp.LIZ.getValue()).booleanValue();
        c900730ZFc.enableOffsetForCacheAdditionShiftOptimize = ((Boolean) StaggerOffsetForCacheAdditionShiftOptimize.LIZ.getValue()).booleanValue();
        c900730ZFc.enableStaggerSingleCardSnapOptimize = ((Boolean) StaggerSingleCardSnapOptimize.LIZ.getValue()).booleanValue();
        return c900730ZFc;
    }
}
