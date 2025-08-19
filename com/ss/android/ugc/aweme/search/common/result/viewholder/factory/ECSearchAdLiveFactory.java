package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C0YPV;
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
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdLiveCommoditySingleViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdLiveFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdLiveFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdLiveFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdLiveFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdLiveFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 991;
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
        Object obj4;
        Object obj5;
        Object obj6;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function22;
        ECViewHolderParam eCViewHolderParam2 = eCViewHolderParam;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam2 = this.LIZ;
        }
        Fragment fragment = null;
        if (Intrinsics.areEqual(layoutType, "double")) {
            int i = ECSearchAdLiveCommodityDoubleViewHolder.V;
            if (eCViewHolderParam2 != null) {
                obj4 = eCViewHolderParam2.LIZJ;
            } else {
                obj4 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj4;
            if (eCViewHolderParam2 != null) {
                obj5 = eCViewHolderParam2.LJ;
            } else {
                obj5 = null;
            }
            C0Y11 c0y11 = (C0Y11) obj5;
            if (eCViewHolderParam2 != null) {
                obj6 = eCViewHolderParam2.LIZLLL;
            } else {
                obj6 = null;
            }
            a0 a0Var = (a0) obj6;
            if (eCViewHolderParam2 != null) {
                function22 = eCViewHolderParam2.LIZIZ;
                fragment = eCViewHolderParam2.LIZ;
            } else {
                function22 = null;
            }
            if (interfaceC872300Y3t == null) {
                return new C0YPV(new View(parent.getContext()));
            }
            if (c0y11 == null) {
                return new C0YPV(new View(parent.getContext()));
            }
            ISearchBusinessService.LIZ.getClass();
            return new ECSearchAdLiveCommodityDoubleViewHolder(C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d3194, parent), fragment, interfaceC872300Y3t, c0y11, a0Var, function22);
        }
        int i2 = ECSearchAdLiveCommoditySingleViewHolder.W;
        if (eCViewHolderParam2 != null) {
            obj = eCViewHolderParam2.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam2 != null) {
            obj2 = eCViewHolderParam2.LJ;
        } else {
            obj2 = null;
        }
        C0Y11 c0y112 = (C0Y11) obj2;
        if (eCViewHolderParam2 != null) {
            obj3 = eCViewHolderParam2.LIZLLL;
        } else {
            obj3 = null;
        }
        a0 a0Var2 = (a0) obj3;
        if (eCViewHolderParam2 != null) {
            function2 = eCViewHolderParam2.LIZIZ;
            fragment = eCViewHolderParam2.LIZ;
        } else {
            function2 = null;
        }
        if (interfaceC872300Y3t2 == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        if (c0y112 == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3196, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchAdLiveCommoditySingleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, interfaceC872300Y3t2, c0y112, a0Var2, function2);
    }
}
