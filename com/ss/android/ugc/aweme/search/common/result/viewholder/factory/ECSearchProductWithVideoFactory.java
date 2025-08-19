package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0Y11;
import X.C0YP7;
import X.C0YP8;
import X.C879690YWe;
import X.InterfaceC872300Y3t;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlyDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlySingleViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchProductWithVideoFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchProductWithVideoFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchProductWithVideoFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchProductWithVideoFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchProductWithVideoFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 1002;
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
        Object obj4;
        Object obj5;
        Object obj6;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function22;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        Fragment fragment = null;
        if (Intrinsics.areEqual(layoutType, "double")) {
            int i = ECSearchProductOnlyDoubleViewHolder.p1;
            if (eCViewHolderParam != null) {
                obj4 = eCViewHolderParam.LIZJ;
            } else {
                obj4 = null;
            }
            InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) obj4;
            if (eCViewHolderParam != null) {
                obj5 = eCViewHolderParam.LIZLLL;
            } else {
                obj5 = null;
            }
            a0 a0Var = (a0) obj5;
            if (eCViewHolderParam != null) {
                obj6 = eCViewHolderParam.LJ;
            } else {
                obj6 = null;
            }
            C0Y11 c0y11 = (C0Y11) obj6;
            if (eCViewHolderParam != null) {
                function22 = eCViewHolderParam.LIZIZ;
            } else {
                function22 = null;
            }
            if (eCViewHolderParam != null) {
                fragment = eCViewHolderParam.LIZ;
            }
            return C0YP7.LIZ(parent, interfaceC872300Y3t, a0Var, c0y11, function22, null, fragment, 416);
        }
        int i2 = ECSearchProductOnlySingleViewHolder.L0;
        if (eCViewHolderParam != null) {
            obj = eCViewHolderParam.LIZJ;
        } else {
            obj = null;
        }
        InterfaceC872300Y3t interfaceC872300Y3t2 = (InterfaceC872300Y3t) obj;
        if (eCViewHolderParam != null) {
            obj2 = eCViewHolderParam.LIZLLL;
        } else {
            obj2 = null;
        }
        a0 a0Var2 = (a0) obj2;
        if (eCViewHolderParam != null) {
            obj3 = eCViewHolderParam.LJ;
        } else {
            obj3 = null;
        }
        C0Y11 c0y112 = (C0Y11) obj3;
        if (eCViewHolderParam != null) {
            function2 = eCViewHolderParam.LIZIZ;
        } else {
            function2 = null;
        }
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        }
        return C0YP8.LIZ(parent, interfaceC872300Y3t2, a0Var2, c0y112, function2, null, fragment, BalanceExecutionNormalLow.ID);
    }
}
