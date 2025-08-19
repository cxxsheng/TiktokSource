package com.ss.android.ugc.aweme.discover.ui.feedcontainer.core;

import X.C900720ZFb;
import com.alibaba.android.vlayout.LayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.ugc.android.cachalot.common.abtest.experiment.LinearLayoutHelperWithItemGapAB;
import com.ss.ugc.android.cachalot.core.layout.LayoutHelperFactory;
import kotlin.Lazy;

/* loaded from: classes12.dex */
public final class LinearLayoutHelperFactory implements LayoutHelperFactory {
    public static volatile LinearLayoutHelperFactory LIZJ;
    public final String LIZ = "cachalot.business.common";
    public final String LIZIZ;

    public static LinearLayoutHelperFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (LinearLayoutHelperFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new LinearLayoutHelperFactory();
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
        return new C900720ZFb();
    }

    public LinearLayoutHelperFactory() {
        String str;
        Lazy lazy = LinearLayoutHelperWithItemGapAB.LIZ;
        if (((Boolean) LinearLayoutHelperWithItemGapAB.LIZ.getValue()).booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        this.LIZIZ = str;
    }
}
