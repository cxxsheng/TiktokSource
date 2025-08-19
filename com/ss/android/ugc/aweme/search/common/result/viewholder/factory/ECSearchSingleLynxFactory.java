package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.AbstractC1023460cdB;
import X.C0YPV;
import X.C877770YOu;
import X.C879690YWe;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchSingleLynxFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchSingleLynxFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchSingleLynxFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchSingleLynxFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchSingleLynxFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 972;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB;
        ISearchCommodityAdapter iSearchCommodityAdapter;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        Object searchCommoditySingleLynxViewHolder = null;
        if (iCommodityBusinessServiceLIZ != null) {
            if (eCViewHolderParam != null) {
                searchCommoditySingleLynxViewHolder = eCViewHolderParam.LIZLLL;
                abstractC1023460cdB = eCViewHolderParam.LJI;
                iSearchCommodityAdapter = eCViewHolderParam.LJII;
                fragment = eCViewHolderParam.LIZ;
            } else {
                abstractC1023460cdB = null;
                iSearchCommodityAdapter = null;
                fragment = null;
            }
            searchCommoditySingleLynxViewHolder = iCommodityBusinessServiceLIZ.getSearchCommoditySingleLynxViewHolder(parent, parent, searchCommoditySingleLynxViewHolder, layoutType, abstractC1023460cdB, iSearchCommodityAdapter, fragment, true);
        }
        ICommonSearchViewHolder iCommonSearchViewHolder = (ICommonSearchViewHolder) searchCommoditySingleLynxViewHolder;
        if (iCommonSearchViewHolder == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        return iCommonSearchViewHolder;
    }
}
