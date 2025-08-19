package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPU;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdCommodityBrandImageViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdBrandImageFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdBrandImageFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdBrandImageFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdBrandImageFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdBrandImageFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 30;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Object obj = null;
        if (C879690YWe.LIZ()) {
            int i = ECSearchAdCommodityBrandImageViewHolder.L;
            if (eCViewHolderParam != null) {
                obj = eCViewHolderParam.LIZJ;
            }
            return C0YPU.LIZ(parent, (InterfaceC872300Y3t) obj);
        }
        int i2 = ECSearchAdCommodityBrandImageViewHolder.L;
        ECViewHolderParam eCViewHolderParam2 = this.LIZ;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        }
        return C0YPU.LIZ(parent, (InterfaceC872300Y3t) obj);
    }
}
