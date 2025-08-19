package com.ss.android.ugc.aweme.discover.ui.feedcontainer.core;

import X.C896420YzN;
import com.alibaba.android.vlayout.LayoutHelper;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes12.dex */
public final class StaggeredGridAutoLayout implements LayoutHelperFactory {
    public static volatile StaggeredGridAutoLayout LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "12";

    public static StaggeredGridAutoLayout LIZIZ() {
        if (LIZJ == null) {
            synchronized (StaggeredGridAutoLayout.class) {
                if (LIZJ == null) {
                    LIZJ = new StaggeredGridAutoLayout();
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
        return new C896420YzN(AFLambdaS353S0000000_1.get$arr$(139));
    }
}
