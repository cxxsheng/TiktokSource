package com.ss.android.ugc.aweme.discover.ui.feedcontainer.core;

import X.C0ZF7;
import com.alibaba.android.vlayout.LayoutHelper;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;

/* loaded from: classes12.dex */
public final class AutoHideAndShowFreeHeaderLayout implements LayoutHelperFactory {
    public static volatile AutoHideAndShowFreeHeaderLayout LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "101";

    public static AutoHideAndShowFreeHeaderLayout LIZIZ() {
        if (LIZJ == null) {
            synchronized (AutoHideAndShowFreeHeaderLayout.class) {
                if (LIZJ == null) {
                    LIZJ = new AutoHideAndShowFreeHeaderLayout();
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
        return new C0ZF7();
    }
}
