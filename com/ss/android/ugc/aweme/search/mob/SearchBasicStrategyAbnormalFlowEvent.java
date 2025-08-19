package com.ss.android.ugc.aweme.search.mob;

/* loaded from: classes20.dex */
public final class SearchBasicStrategyAbnormalFlowEvent extends BaseSearchMobEvent<SearchBasicStrategyAbnormalFlowEvent> {
    public SearchBasicStrategyAbnormalFlowEvent() {
        super("dev_basic_strategy_abnormal_flow");
    }

    public final void LJLJLLL() {
        LIZLLL("feature_name", "create_tab_fragment");
    }

    public final void LJLJL(String str) {
        LIZLLL("error_code", str);
    }

    public final void LJLJLJ(String str) {
        if (str != null) {
            LIZLLL("error_msg", str);
        }
    }

    public final void LJLL(Integer num) {
        if (num != null) {
            LIZLLL("position", String.valueOf(num.intValue()));
        }
    }
}
