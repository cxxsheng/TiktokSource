package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchStrongBannerViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSearchStrongBannerFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchStrongBannerFactory LIZ;

    public static ECSearchStrongBannerFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (ECSearchStrongBannerFactory.class) {
                if (LIZ == null) {
                    LIZ = new ECSearchStrongBannerFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 16;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        int i = ECSearchStrongBannerViewHolder.D;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31d8, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchStrongBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
