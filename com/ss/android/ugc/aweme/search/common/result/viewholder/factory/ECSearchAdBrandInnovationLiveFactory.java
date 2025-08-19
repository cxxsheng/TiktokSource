package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C0YPX;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdBrandInnovationLiveViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchAdBrandInnovationLiveFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchAdBrandInnovationLiveFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchAdBrandInnovationLiveFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchAdBrandInnovationLiveFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchAdBrandInnovationLiveFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 33;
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
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = null;
        if (C879690YWe.LIZ()) {
            int i = ECSearchAdBrandInnovationLiveViewHolder.z;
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
                function2 = eCViewHolderParam.LIZIZ;
            }
            return C0YPX.LIZ(parent, interfaceC872300Y3t, c0y11, a0Var, function2);
        }
        int i2 = ECSearchAdBrandInnovationLiveViewHolder.z;
        ECViewHolderParam eCViewHolderParam2 = this.LIZ;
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
        }
        return C0YPX.LIZ(parent, interfaceC872300Y3t2, c0y112, a0Var2, function2);
    }
}
