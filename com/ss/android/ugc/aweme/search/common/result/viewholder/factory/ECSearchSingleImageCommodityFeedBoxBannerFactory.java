package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPV;
import X.C828360WUt;
import X.C879690YWe;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityFeedBoxBannerViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchSingleImageCommodityFeedBoxBannerViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchSingleImageCommodityFeedBoxBannerFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchSingleImageCommodityFeedBoxBannerFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchSingleImageCommodityFeedBoxBannerFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchSingleImageCommodityFeedBoxBannerFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchSingleImageCommodityFeedBoxBannerFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 970;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        if (eCViewHolderParam != null && (fragment = eCViewHolderParam.LIZ) != null) {
            int i = ECSearchSingleImageCommodityFeedBoxBannerViewHolder.f12072X;
            int i2 = SearchCommodityFeedBoxBannerViewHolder.V;
            return new ECSearchSingleImageCommodityFeedBoxBannerViewHolder(fragment, C828360WUt.LIZ(parent));
        }
        return new C0YPV(new View(parent.getContext()));
    }
}
