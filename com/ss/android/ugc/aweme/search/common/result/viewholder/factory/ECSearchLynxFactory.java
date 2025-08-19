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
public final class ECSearchLynxFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchLynxFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchLynxFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchLynxFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchLynxFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Object obj;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB;
        ISearchCommodityAdapter iSearchCommodityAdapter;
        Object obj2;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB2;
        ISearchCommodityAdapter iSearchCommodityAdapter2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        Object searchCommoditySingleLynxViewHolder = null;
        Fragment fragment = null;
        Object searchCommodityDoubleLynxViewHolder = null;
        Fragment fragment2 = null;
        if (Intrinsics.areEqual(layoutType, "double")) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                if (eCViewHolderParam != null) {
                    obj2 = eCViewHolderParam.LIZLLL;
                    abstractC1023460cdB2 = eCViewHolderParam.LJI;
                    iSearchCommodityAdapter2 = eCViewHolderParam.LJII;
                    fragment = eCViewHolderParam.LIZ;
                } else {
                    obj2 = null;
                    abstractC1023460cdB2 = null;
                    iSearchCommodityAdapter2 = null;
                }
                searchCommodityDoubleLynxViewHolder = iCommodityBusinessServiceLIZ.getSearchCommodityDoubleLynxViewHolder(parent, parent, obj2, layoutType, abstractC1023460cdB2, iSearchCommodityAdapter2, fragment, true);
            }
            ICommonSearchViewHolder iCommonSearchViewHolder = (ICommonSearchViewHolder) searchCommodityDoubleLynxViewHolder;
            if (iCommonSearchViewHolder == null) {
                return new C0YPV(new View(parent.getContext()));
            }
            return iCommonSearchViewHolder;
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ2 != null) {
            if (eCViewHolderParam != null) {
                obj = eCViewHolderParam.LIZLLL;
                abstractC1023460cdB = eCViewHolderParam.LJI;
                iSearchCommodityAdapter = eCViewHolderParam.LJII;
                fragment2 = eCViewHolderParam.LIZ;
            } else {
                obj = null;
                abstractC1023460cdB = null;
                iSearchCommodityAdapter = null;
            }
            searchCommoditySingleLynxViewHolder = iCommodityBusinessServiceLIZ2.getSearchCommoditySingleLynxViewHolder(parent, parent, obj, layoutType, abstractC1023460cdB, iSearchCommodityAdapter, fragment2, true);
        }
        ICommonSearchViewHolder iCommonSearchViewHolder2 = (ICommonSearchViewHolder) searchCommoditySingleLynxViewHolder;
        if (iCommonSearchViewHolder2 == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        return iCommonSearchViewHolder2;
    }
}
