package com.ss.android.ugc.aweme.search.common;

import X.InterfaceC890150YpG;
import X.InterfaceC891790Yru;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;

/* loaded from: classes15.dex */
public interface ICommonSearchViewHolder extends InterfaceC890150YpG, InterfaceC891790Yru {

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static void onAdapterViewRecycled(ICommonSearchViewHolder iCommonSearchViewHolder) {
        }
    }

    void LJLZ(String str, int i, SearchAggregateCommodity searchAggregateCommodity);

    boolean LLLLLLZZ(String str);

    void onAdapterViewRecycled();

    @Override // X.InterfaceC890150YpG
    /* synthetic */ void setMobParam(ECSearchMobParam eCSearchMobParam, ECSearchParam eCSearchParam);
}
