package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C879680YWd;
import X.C879690YWe;
import X.C890440Ypj;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchCommodityRelatedWordsViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchCommodityRelatedWordsFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchCommodityRelatedWordsFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchCommodityRelatedWordsFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchCommodityRelatedWordsFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchCommodityRelatedWordsFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 15;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) throws Throwable {
        Integer num;
        Fragment fragment;
        C890440Ypj c890440YpjLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        if (eCViewHolderParam == null || (fragment = eCViewHolderParam.LIZ) == null || ((c890440YpjLIZ = C879680YWd.LIZ(fragment)) != null && c890440YpjLIZ.b == 0)) {
            num = null;
        } else {
            num = 16;
        }
        int i = ECSearchCommodityRelatedWordsViewHolder.F;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f67, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ECSearchCommodityRelatedWordsViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, num);
    }
}
