package com.ss.android.ugc.aweme.search.mob;

import X.C1171180gTR;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchResultSessionFinishMobEvent extends BaseSearchMobEvent<ECSearchResultSessionFinishMobEvent> {
    public static long LJJII;
    public static long LJJIII;
    public static final ECSearchResultSessionFinishMobEvent LJJIFFI = new ECSearchResultSessionFinishMobEvent();
    public static final String LJJIIJ = "duration";

    public ECSearchResultSessionFinishMobEvent() {
        super("search_session_finish");
    }

    public final void LJLJL(ECSearchParam eCSearchParam, TabFeedModel tabFeedModel) {
        String str;
        String str2;
        if (LJJII != 0) {
            LJJIII = System.currentTimeMillis();
            String groupId = null;
            if (eCSearchParam != null && eCSearchParam.getSearchFrom() != null) {
                LJJJLZIJ(eCSearchParam.getSearchFrom());
                LJJIJIIJI(eCSearchParam.getEnterFrom());
                String str3 = "";
                if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                    str = "";
                }
                LJLIIIL(str);
                if (tabFeedModel != null && (str2 = tabFeedModel.tabName) != null) {
                    str3 = str2;
                }
                LJJI("tab_name", str3);
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
                LJJLL(C1171180gTR.LIZIZ(0));
                LJJZ(eCSearchParam.getKeyword());
                LJJI(LJJIIJ, String.valueOf(Integer.valueOf((int) (LJJIII - LJJII))));
                SearchEnterParam searchEnterParam = eCSearchParam.getSearchEnterParam();
                if (searchEnterParam != null) {
                    groupId = searchEnterParam.getGroupId();
                }
                LJJIJIL(groupId);
            }
            LJJI(LJJIIJ, String.valueOf(Integer.valueOf((int) (LJJIII - LJJII))));
            LJJIFFI.post();
            LJJII = 0L;
        }
    }
}
