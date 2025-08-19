package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPS;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdCommodityShopViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdBrandShopFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdBrandShopFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdBrandShopFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdBrandShopFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdBrandShopFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 31;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        String str3 = "";
        Object obj = null;
        if (C879690YWe.LIZ()) {
            int i = ECSearchAdCommodityShopViewHolder.f12064J;
            if (eCViewHolderParam != null) {
                obj = eCViewHolderParam.LIZJ;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj;
            if (eCViewHolderParam != null && (str2 = eCViewHolderParam.LJFF) != null) {
                str3 = str2;
            }
            return C0YPS.LIZ(parent, interfaceC872300Y3t, str3);
        }
        int i2 = ECSearchAdCommodityShopViewHolder.f12064J;
        ECViewHolderParam eCViewHolderParam2 = this.LIZ;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam2 != null && (str = eCViewHolderParam2.LJFF) != null) {
            str3 = str;
        }
        return C0YPS.LIZ(parent, interfaceC872300Y3t2, str3);
    }
}
