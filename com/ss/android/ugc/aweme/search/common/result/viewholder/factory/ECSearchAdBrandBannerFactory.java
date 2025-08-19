package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPN;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdCommodityBrandBannerViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdBrandBannerFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdBrandBannerFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdBrandBannerFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdBrandBannerFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdBrandBannerFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 23;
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
        String str = "";
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = null;
        if (C879690YWe.LIZ()) {
            int i = ECSearchAdCommodityBrandBannerViewHolder.C;
            if (eCViewHolderParam != null) {
                obj2 = eCViewHolderParam.LIZJ;
            } else {
                obj2 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj2;
            if (eCViewHolderParam != null) {
                String str2 = eCViewHolderParam.LJFF;
                if (str2 != null) {
                    str = str2;
                }
                function2 = eCViewHolderParam.LIZIZ;
            }
            return C0YPN.LIZ(parent, interfaceC872300Y3t, str, function2);
        }
        int i2 = ECSearchAdCommodityBrandBannerViewHolder.C;
        ECViewHolderParam eCViewHolderParam2 = this.LIZ;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam2 != null) {
            String str3 = eCViewHolderParam2.LJFF;
            if (str3 != null) {
                str = str3;
            }
            function2 = eCViewHolderParam2.LIZIZ;
        }
        return C0YPN.LIZ(parent, interfaceC872300Y3t2, str, function2);
    }
}
