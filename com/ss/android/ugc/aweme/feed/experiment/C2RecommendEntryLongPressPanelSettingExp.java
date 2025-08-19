package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2feed.api.FeedC2RecommendEntryServiceImpl;
import com.ss.android.ugc.aweme.feed.c2service.IFeedC2RecommendEntryService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("c2_recommend_entry_long_press_setting")
/* loaded from: classes37.dex */
public final class C2RecommendEntryLongPressPanelSettingExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(279));

    @JvmStatic
    public static final boolean LIZ() {
        IFeedC2RecommendEntryService iFeedC2RecommendEntryServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedC2RecommendEntryService.class, false);
        if (serviceFromMap != null) {
            iFeedC2RecommendEntryServiceLIZJ = (IFeedC2RecommendEntryService) serviceFromMap;
        } else {
            iFeedC2RecommendEntryServiceLIZJ = FeedC2RecommendEntryServiceImpl.LIZJ();
        }
        boolean zLIZIZ = iFeedC2RecommendEntryServiceLIZJ.LIZIZ();
        if (!((Boolean) LIZ.getValue()).booleanValue() || !zLIZIZ) {
            return false;
        }
        return true;
    }
}
