package com.ss.android.ugc.aweme.aggregation.story.module;

import X.C2248551Css;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.story.IFamiliarLayoutService;

/* loaded from: classes12.dex */
public final class FamiliarLayoutServiceImpl implements IFamiliarLayoutService {
    public static volatile FamiliarLayoutServiceImpl LIZ;

    public static FamiliarLayoutServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (FamiliarLayoutServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarLayoutServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.IFamiliarLayoutService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.IFamiliarLayoutService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.IFamiliarLayoutService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.IFamiliarLayoutService
    public final int LIZJ() {
        if (C2248551Css.LIZIZ.LJIILL()) {
            return R.layout.__res_0x7f0d10a4;
        }
        return R.layout.__res_0x7f0d10a2;
    }

    public static IFamiliarLayoutService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarLayoutService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarLayoutService) serviceFromMap;
        }
        return LJFF();
    }
}
