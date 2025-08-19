package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YPV;
import X.C876930YLo;
import X.C879680YWd;
import X.C879690YWe;
import X.C879820YWr;
import X.C890440Ypj;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.SearchResultTitleViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchTitleFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchTitleFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchTitleFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchTitleFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchTitleFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 11;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) throws Throwable {
        Fragment fragment;
        Fragment fragment2;
        ECSearchParam eCSearchParam;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        Integer num = null;
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        } else {
            fragment = null;
        }
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(fragment);
        if (eCViewHolderParam != null && (fragment2 = eCViewHolderParam.LIZ) != null) {
            ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
            if (c890440YpjLIZ != null) {
                eCSearchParam = c890440YpjLIZ.e;
            } else {
                eCSearchParam = null;
            }
            eCSearchHelper.getClass();
            if (ECSearchHelper.LJ(eCSearchParam)) {
                int i = SearchResultTitleViewHolder.V;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fc3, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new SearchResultTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment2, 16);
            }
            if (c890440YpjLIZ != null && c890440YpjLIZ.b == 1) {
                num = 16;
            }
            int i2 = C879820YWr.y;
            return C876930YLo.LIZ(parent, fragment2, num);
        }
        return new C0YPV(new View(parent.getContext()));
    }
}
