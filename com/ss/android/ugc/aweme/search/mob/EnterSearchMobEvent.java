package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.search.helper.SearchColdBootHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class EnterSearchMobEvent extends BaseSearchMobEvent<EnterSearchMobEvent> {
    public EnterSearchMobEvent() {
        super("enter_search");
    }

    public final void LJLJL(SearchEnterParam searchEnterParam) {
        String strValueOf;
        if (searchEnterParam != null) {
            LJJLIIIJJI(searchEnterParam.getSpuId());
            LJJJLL(searchEnterParam.getEnterFromSecond());
            LJJLIIIIJ(searchEnterParam.getHomepageMallSearchStyle());
            String strLIZLLL = null;
            if (searchEnterParam.getHomepageMallSearchButton() == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(searchEnterParam.getHomepageMallSearchButton());
            }
            LJJLI(strValueOf);
            LJJI("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
            String lifeParams = searchEnterParam.getLifeParams();
            if (lifeParams != null) {
                LJJI("life_params", lifeParams);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
            IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
            if (iAdAppendLogServiceLJIIIIZZ != null) {
                strLIZLLL = iAdAppendLogServiceLJIIIIZZ.LIZLLL(searchEnterParam.getGroupId());
            }
            LJJJJZ(strLIZLLL);
        }
    }
}
