package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C877210YMq;
import X.C879690YWe;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchMarketProductDoubleViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchMarketProductFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchMarketProductFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchMarketProductFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchMarketProductFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchMarketProductFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 28;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Fragment fragment;
        ECSearchResultFragment eCSearchResultFragment;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        int i = ECSearchMarketProductDoubleViewHolder.E;
        String str = null;
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        } else {
            fragment = null;
        }
        if ((fragment instanceof ECSearchResultFragment) && (eCSearchResultFragment = (ECSearchResultFragment) fragment) != null) {
            str = eCSearchResultFragment.f12039t;
        }
        ISearchBusinessService.LIZ.getClass();
        return new ECSearchMarketProductDoubleViewHolder(C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d3163, parent), str);
    }
}
