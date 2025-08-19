package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPV;
import X.C878750YSo;
import X.C879680YWd;
import X.C879690YWe;
import X.C890440Ypj;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchDoubleAnniexLynxFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchDoubleAnniexLynxFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchDoubleAnniexLynxFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchDoubleAnniexLynxFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchDoubleAnniexLynxFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 1102;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Fragment fragment;
        DynamicDocument dynamicDocument;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        ECCommodityDynamicCard eCCommodityDynamicCardLJJIIZ = null;
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        } else {
            fragment = null;
        }
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(fragment);
        if (c890440YpjLIZ != null) {
            dynamicDocument = c890440YpjLIZ.j;
        } else {
            dynamicDocument = null;
        }
        ICommodityAnniexService.LIZ.getClass();
        ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
        if (iCommodityAnniexServiceLIZ != null) {
            eCCommodityDynamicCardLJJIIZ = iCommodityAnniexServiceLIZ.LJJIIZ(dynamicDocument, eCViewHolderParam, false);
        }
        if (!(eCCommodityDynamicCardLJJIIZ instanceof ICommonSearchViewHolder) || eCCommodityDynamicCardLJJIIZ == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        return eCCommodityDynamicCardLJJIIZ;
    }
}
