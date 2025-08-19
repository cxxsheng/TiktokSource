package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C0YLZ;
import X.C876910YLm;
import X.C879680YWd;
import X.C879690YWe;
import X.C890440Ypj;
import X.InterfaceC872300Y3t;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchCommodityUserViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchCommodityUserFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchCommodityUserFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchCommodityUserFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchCommodityUserFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchCommodityUserFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) throws Throwable {
        Fragment fragment;
        Integer num;
        Object obj;
        Object obj2;
        Object obj3;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2;
        Fragment fragment2;
        ECSearchResultFragment eCSearchResultFragment;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        String str = null;
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        } else {
            fragment = null;
        }
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(fragment);
        if (c890440YpjLIZ != null && c890440YpjLIZ.b == 1) {
            num = 16;
        } else {
            num = null;
        }
        int i = ECSearchCommodityUserViewHolder.f12066O;
        if (eCViewHolderParam != null) {
            obj = eCViewHolderParam.LIZLLL;
        } else {
            obj = null;
        }
        a0 a0Var = (a0) obj;
        if (eCViewHolderParam != null) {
            obj2 = eCViewHolderParam.LIZJ;
        } else {
            obj2 = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj2;
        if (eCViewHolderParam != null) {
            obj3 = eCViewHolderParam.LJ;
        } else {
            obj3 = null;
        }
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.callback.IPlayVideoObserver");
        C0Y11 playVideoObserver = (C0Y11) obj3;
        if (eCViewHolderParam != null) {
            function2 = eCViewHolderParam.LIZIZ;
            fragment2 = eCViewHolderParam.LIZ;
        } else {
            function2 = null;
            fragment2 = null;
        }
        if ((fragment2 instanceof ECSearchResultFragment) && (eCSearchResultFragment = (ECSearchResultFragment) fragment2) != null) {
            str = eCSearchResultFragment.f12039t;
        }
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        if (interfaceC872300Y3t == null) {
            int i2 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f74, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchCommodityUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2, a0Var, interfaceC872300Y3t, playVideoObserver, num, str);
    }
}
