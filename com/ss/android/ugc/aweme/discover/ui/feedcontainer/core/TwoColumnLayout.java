package com.ss.android.ugc.aweme.discover.ui.feedcontainer.core;

import X.C900740ZFd;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.StickyLayoutHelper;
import com.alibaba.android.vlayout.settings.StickySupportItemGapSettings;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;

/* loaded from: classes15.dex */
public final class TwoColumnLayout implements LayoutHelperFactory {
    public static volatile TwoColumnLayout LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ = "10";

    public static TwoColumnLayout LIZIZ() {
        if (LIZJ == null) {
            synchronized (TwoColumnLayout.class) {
                if (LIZJ == null) {
                    LIZJ = new TwoColumnLayout();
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
        if (StickySupportItemGapSettings.isOpen()) {
            return new C900740ZFd();
        }
        return new StickyLayoutHelper();
    }
}
