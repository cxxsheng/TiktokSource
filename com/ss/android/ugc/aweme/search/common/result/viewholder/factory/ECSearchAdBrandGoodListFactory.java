package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPT;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdCommodityBrandGoodListViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdBrandGoodListFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdBrandGoodListFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdBrandGoodListFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdBrandGoodListFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdBrandGoodListFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 19;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = null;
        if (C879690YWe.LIZ()) {
            int i = ECSearchAdCommodityBrandGoodListViewHolder.H;
            if (eCViewHolderParam != null) {
                obj2 = eCViewHolderParam.LIZJ;
            } else {
                obj2 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj2;
            if (eCViewHolderParam != null) {
                function2 = eCViewHolderParam.LIZIZ;
            }
            return C0YPT.LIZ(parent, interfaceC872300Y3t, function2);
        }
        int i2 = ECSearchAdCommodityBrandGoodListViewHolder.H;
        ECViewHolderParam eCViewHolderParam2 = this.LIZ;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam2 != null) {
            function2 = eCViewHolderParam2.LIZIZ;
        }
        return C0YPT.LIZ(parent, interfaceC872300Y3t2, function2);
    }
}
