package com.ss.android.ugc.aweme.detail.c2recommend;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterUltraVersionExp;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailFeedFragment;

/* loaded from: classes6.dex */
public final class C2RecommendService implements IC2RecommendService {
    public static C2RecommendService LIZIZ() {
        return new C2RecommendService();
    }

    @Override // com.ss.android.ugc.aweme.detail.c2recommend.IC2RecommendService
    public final Class<? extends FragmentActivity> getC2RecommendDetailActivity() {
        if (C2RouterUltraVersionExp.LIZ()) {
            return UltraDetailActivity.class;
        }
        return C2RecommendRelateActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.detail.c2recommend.IC2RecommendService
    public final Class<? extends Fragment> getC2RecommendRelateVideoPlayDetailPageFragment() {
        if (C2RouterUltraVersionExp.LIZ()) {
            return UltraDetailFeedFragment.class;
        }
        return C2RecommendRelateVideoPlayDetailPageFragment.class;
    }

    public static IC2RecommendService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2RecommendService.class, false);
        if (serviceFromMap != null) {
            return (IC2RecommendService) serviceFromMap;
        }
        return new C2RecommendService();
    }
}
