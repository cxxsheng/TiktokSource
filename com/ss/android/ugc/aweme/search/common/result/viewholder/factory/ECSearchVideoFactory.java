package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C877210YMq;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchVideoCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchVideoCommoditySingleViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchVideoFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchVideoFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchVideoFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchVideoFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchVideoFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) throws Throwable {
        Object obj;
        Object obj2;
        Object obj3;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2;
        Fragment fragment;
        Fragment fragment2;
        ECSearchResultFragment eCSearchResultFragment;
        Object obj4;
        Object obj5;
        Object obj6;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function22;
        Fragment fragment3;
        Fragment fragment4;
        View view;
        ECSearchResultFragment eCSearchResultFragment2;
        ECViewHolderParam eCViewHolderParam2 = eCViewHolderParam;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam2 = this.LIZ;
        }
        String str = null;
        if (Intrinsics.areEqual(layoutType, "double")) {
            int i = ECSearchVideoCommodityDoubleViewHolder.f12073J;
            if (eCViewHolderParam2 != null) {
                obj4 = eCViewHolderParam2.LIZJ;
            } else {
                obj4 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj4;
            if (eCViewHolderParam2 != null) {
                obj5 = eCViewHolderParam2.LIZLLL;
            } else {
                obj5 = null;
            }
            a0 a0Var = (a0) obj5;
            if (eCViewHolderParam2 != null) {
                obj6 = eCViewHolderParam2.LJ;
            } else {
                obj6 = null;
            }
            C0Y11 c0y11 = (C0Y11) obj6;
            if (eCViewHolderParam2 != null) {
                function22 = eCViewHolderParam2.LIZIZ;
                fragment3 = eCViewHolderParam2.LIZ;
                fragment4 = eCViewHolderParam2.LIZ;
            } else {
                function22 = null;
                fragment3 = null;
                fragment4 = null;
            }
            if ((fragment4 instanceof ECSearchResultFragment) && (eCSearchResultFragment2 = (ECSearchResultFragment) fragment4) != null) {
                str = eCSearchResultFragment2.f12039t;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d3199, parent)) == null) {
                view = new View(parent.getContext());
            }
            return new ECSearchVideoCommodityDoubleViewHolder(view, function22, interfaceC872300Y3t, a0Var, c0y11, fragment3, str);
        }
        int i2 = ECSearchVideoCommoditySingleViewHolder.K;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam2 != null) {
            obj2 = eCViewHolderParam2.LIZLLL;
        } else {
            obj2 = null;
        }
        a0 a0Var2 = (a0) obj2;
        if (eCViewHolderParam2 != null) {
            obj3 = eCViewHolderParam2.LJ;
        } else {
            obj3 = null;
        }
        C0Y11 c0y112 = (C0Y11) obj3;
        if (eCViewHolderParam2 != null) {
            function2 = eCViewHolderParam2.LIZIZ;
            fragment = eCViewHolderParam2.LIZ;
            fragment2 = eCViewHolderParam2.LIZ;
        } else {
            function2 = null;
            fragment = null;
            fragment2 = null;
        }
        if ((fragment2 instanceof ECSearchResultFragment) && (eCSearchResultFragment = (ECSearchResultFragment) fragment2) != null) {
            str = eCSearchResultFragment.f12039t;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d319b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchVideoCommoditySingleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2, interfaceC872300Y3t2, a0Var2, c0y112, fragment, str);
    }
}
