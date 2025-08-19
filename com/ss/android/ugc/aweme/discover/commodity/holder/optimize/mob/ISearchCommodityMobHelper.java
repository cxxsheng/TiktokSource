package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob;

import X.InterfaceC869950Xxm;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public interface ISearchCommodityMobHelper extends InterfaceC869950Xxm {
    void LLJJJ(SearchAggregateCommodity searchAggregateCommodity, int i, String str, String str2);

    void Q0(List<String> list);

    void mobClick(String str, String str2, Map<String, ? extends Object> map);

    void x0(List<String> list);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void mobClick$default(ISearchCommodityMobHelper iSearchCommodityMobHelper, String str, String str2, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "click_info";
                }
                if ((i & 2) != 0) {
                    str2 = null;
                }
                if ((i & 4) != 0) {
                    map = null;
                }
                iSearchCommodityMobHelper.mobClick(str, str2, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobClick");
        }
    }
}
