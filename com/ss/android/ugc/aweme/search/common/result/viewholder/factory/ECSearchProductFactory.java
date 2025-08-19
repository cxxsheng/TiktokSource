package com.ss.android.ugc.aweme.search.common.result.viewholder.factory;

import X.C0YP7;
import X.C0YP8;
import X.C879680YWd;
import X.C879690YWe;
import X.C890440Ypj;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlyDoubleViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlySingleViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECSearchProductFactory implements ICardFactoryRegistry, ICommonSearchViewHolderFactory {
    public static volatile ECSearchProductFactory LIZIZ;
    public ECViewHolderParam LIZ;

    public static ECSearchProductFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchProductFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchProductFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final int getItemType() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
        this.LIZ = eCViewHolderParam;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
    public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
        Fragment fragment;
        ECSearchParam eCSearchParam;
        Lifecycle lifecycle;
        Fragment fragment2;
        Lifecycle lifecycle2;
        Fragment fragment3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (!C879690YWe.LIZ()) {
            eCViewHolderParam = this.LIZ;
        }
        Fragment fragment4 = null;
        if (eCViewHolderParam != null) {
            fragment = eCViewHolderParam.LIZ;
        } else {
            fragment = null;
        }
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(fragment);
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        if (c890440YpjLIZ != null) {
            eCSearchParam = c890440YpjLIZ.e;
        } else {
            eCSearchParam = null;
        }
        eCSearchHelper.getClass();
        if (ECSearchHelper.LJ(eCSearchParam)) {
            int i = ECSearchProductOnlyDoubleViewHolder.p1;
            return C0YP7.LIZ(parent, null, null, null, null, null, null, 382);
        }
        if (Intrinsics.areEqual(layoutType, "double")) {
            int i2 = ECSearchProductOnlyDoubleViewHolder.p1;
            if (eCViewHolderParam != null && (fragment3 = eCViewHolderParam.LIZ) != null) {
                lifecycle2 = fragment3.getLifecycle();
            } else {
                lifecycle2 = null;
                if (eCViewHolderParam != null) {
                }
                return C0YP7.LIZ(parent, null, null, null, null, lifecycle2, fragment4, 158);
            }
            fragment4 = eCViewHolderParam.LIZ;
            return C0YP7.LIZ(parent, null, null, null, null, lifecycle2, fragment4, 158);
        }
        int i3 = ECSearchProductOnlySingleViewHolder.L0;
        if (eCViewHolderParam != null && (fragment2 = eCViewHolderParam.LIZ) != null) {
            lifecycle = fragment2.getLifecycle();
        } else {
            lifecycle = null;
            if (eCViewHolderParam != null) {
            }
            return C0YP8.LIZ(parent, null, null, null, null, lifecycle, fragment4, 30);
        }
        fragment4 = eCViewHolderParam.LIZ;
        return C0YP8.LIZ(parent, null, null, null, null, lifecycle, fragment4, 30);
    }
}
