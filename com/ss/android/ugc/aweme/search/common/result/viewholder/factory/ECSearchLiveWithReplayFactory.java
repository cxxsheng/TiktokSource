package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C0YPO;
import X.C0YPP;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchLiveCommoditySingleViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchLiveWithReplayFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchLiveWithReplayFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchLiveWithReplayFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchLiveWithReplayFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchLiveWithReplayFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 1001;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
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
        ECSearchResultFragment eCSearchResultFragment2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        String str = null;
        if (Intrinsics.areEqual(layoutType, "double")) {
            int i = ECSearchLiveCommodityDoubleViewHolder.S;
            if (eCViewHolderParam != null) {
                obj4 = eCViewHolderParam.LIZJ;
            } else {
                obj4 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj4;
            if (eCViewHolderParam != null) {
                obj5 = eCViewHolderParam.LJ;
            } else {
                obj5 = null;
            }
            C0Y11 c0y11 = (C0Y11) obj5;
            if (eCViewHolderParam != null) {
                obj6 = eCViewHolderParam.LIZLLL;
            } else {
                obj6 = null;
            }
            a0 a0Var = (a0) obj6;
            if (eCViewHolderParam != null) {
                function22 = eCViewHolderParam.LIZIZ;
                fragment3 = eCViewHolderParam.LIZ;
            } else {
                function22 = null;
                fragment3 = null;
            }
            Boolean bool = Boolean.TRUE;
            if (eCViewHolderParam != null) {
                fragment4 = eCViewHolderParam.LIZ;
            } else {
                fragment4 = null;
            }
            if ((fragment4 instanceof ECSearchResultFragment) && (eCSearchResultFragment2 = (ECSearchResultFragment) fragment4) != null) {
                str = eCSearchResultFragment2.f12039t;
            }
            return C0YPO.LIZ(parent, interfaceC872300Y3t, c0y11, a0Var, function22, fragment3, bool, str);
        }
        int i2 = ECSearchLiveCommoditySingleViewHolder.T;
        if (eCViewHolderParam != null) {
            obj = eCViewHolderParam.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam != null) {
            obj2 = eCViewHolderParam.LJ;
        } else {
            obj2 = null;
        }
        C0Y11 c0y112 = (C0Y11) obj2;
        if (eCViewHolderParam != null) {
            obj3 = eCViewHolderParam.LIZLLL;
        } else {
            obj3 = null;
        }
        a0 a0Var2 = (a0) obj3;
        if (eCViewHolderParam != null) {
            function2 = eCViewHolderParam.LIZIZ;
            fragment = eCViewHolderParam.LIZ;
        } else {
            function2 = null;
            fragment = null;
        }
        Boolean bool2 = Boolean.TRUE;
        if (eCViewHolderParam != null) {
            fragment2 = eCViewHolderParam.LIZ;
        } else {
            fragment2 = null;
        }
        if ((fragment2 instanceof ECSearchResultFragment) && (eCSearchResultFragment = (ECSearchResultFragment) fragment2) != null) {
            str = eCSearchResultFragment.f12039t;
        }
        return C0YPP.LIZ(parent, interfaceC872300Y3t2, c0y112, a0Var2, function2, fragment, bool2, str);
    }
}
