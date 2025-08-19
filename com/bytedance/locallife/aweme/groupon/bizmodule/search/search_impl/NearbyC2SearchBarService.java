package com.bytedance.locallife.aweme.groupon.bizmodule.search.search_impl;

import X.C1002190c4s;
import X.C1002590c5W;
import X.C1003890c7c;
import X.C1189550gx4;
import X.C441301gu;
import X.C972830bJW;
import X.C973550bKg;
import X.C974970bMy;
import X.C982030bYM;
import X.C989900bl3;
import X.C993790brK;
import X.InterfaceC987320bgt;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.GrouponHalfPreOpenOpt;
import com.ss.android.ugc.aweme.basic.experiment.PreOpenConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.LifeRealtimeUserActionsHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.container.c2.c2_impl.experiment.NearbyC2BgDismissHeightSetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes17.dex */
public final class NearbyC2SearchBarService implements INearbyC2SearchBarService {
    public static volatile NearbyC2SearchBarService LIZ;

    public static NearbyC2SearchBarService LJIIL() {
        if (LIZ == null) {
            synchronized (NearbyC2SearchBarService.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2SearchBarService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final boolean LIZ() {
        return GrouponRefreshRefactorExp.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final boolean LJII() {
        return ((PreOpenConfig) GrouponHalfPreOpenOpt.LIZIZ.getValue()).getEnableSearchResult();
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final EventBus LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return C1002590c5W.LIZ(pageType);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final View LJIIIIZZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C1003890c7c.LIZ(R.layout.__res_0x7f0d26e4, parent);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final void LJIIJJI(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL != null) {
            c993790brKLJIIL.LJJJJIZL = null;
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final int LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C972830bJW<NearbyC2FeedCacheManager> c972830bJW = NearbyC2FeedCacheManager.LJIJ;
        NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(NearbyPageType.TAB_GROUP_BUY);
        if (nearbyC2FeedCacheManagerLIZ != null) {
            return ((Number) nearbyC2FeedCacheManagerLIZ.LJII.getValue()).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final float LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = NearbyC2BgDismissHeightSetting.LIZ;
        if (NearbyC2BgDismissHeightSetting.LIZIZ) {
            return NearbyC2BgDismissHeightSetting.LIZJ;
        }
        return UIUtils.dip2Px(context, 0.0f);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final View LJIIIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(lifecycleOwner);
        if (interfaceC987320bgtLIZ != null) {
            return interfaceC987320bgtLIZ.xk1("life_search");
        }
        return null;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final C1189550gx4 LJIIJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(pageType);
        if (nearbyC2FmpManagerLIZIZ == null) {
            return null;
        }
        return new C1189550gx4(nearbyC2FmpManagerLIZIZ.LJJJJZ, nearbyC2FmpManagerLIZIZ.LJJJJZI, nearbyC2FmpManagerLIZIZ.LJIIIIZZ(), nearbyC2FmpManagerLIZIZ.LJJIJIIJI, nearbyC2FmpManagerLIZIZ.LJJIIZ, nearbyC2FmpManagerLIZIZ.LJJIJ, nearbyC2FmpManagerLIZIZ.LJJIIJZLJL, nearbyC2FmpManagerLIZIZ.LJJIL, nearbyC2FmpManagerLIZIZ.LJJIZ, nearbyC2FmpManagerLIZIZ.LJIJ);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final void LIZJ(String scene, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (map != null) {
            C441301gu.LIZ("execute_search_refresh_api", scene, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params", map)));
        } else {
            C441301gu.LIZ("execute_search_refresh_api", scene, null);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final Float LJ(NearbyOpenSubPageStruct subPageStruct, NearbyHalfType type) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        Intrinsics.checkNotNullParameter(type, "type");
        return C1002190c4s.LIZ(subPageStruct, type).LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final Object LJFF(String str, NearbyPageType nearbyPageType, Continuation continuation) {
        return LifeRealtimeUserActionsHelper.LIZIZ(nearbyPageType, str, continuation);
    }
}
