package com.bytedance.android.shopping.store.utils;

import X.C0NYN;
import X.C0NYP;
import X.C0NYX;
import X.C0NYY;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.ies.utility.SharedPrefHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreCommonIntercept implements C0NYN {
    public final C0NYX LIZ;
    public final Lazy LIZIZ;
    public final long LIZJ;

    public ECStoreCommonIntercept(C0NYX storeIntercept) {
        Intrinsics.checkNotNullParameter(storeIntercept, "storeIntercept");
        this.LIZ = storeIntercept;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(442));
        this.LIZJ = 86400000L;
    }

    @Override // X.C0NYN
    public final boolean LIZ(ECStoreViewModel viewModel, Context context) {
        String strLJ;
        C0NYY c0nyy;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ == null) {
            return true;
        }
        if (this.LIZ.LJI() == null || Intrinsics.areEqual(viewModel.P0.getValue(), this.LIZ.LJI())) {
            Integer numLIZ = this.LIZ.LIZ();
            if (numLIZ != null) {
                numLIZ.intValue();
                String strLJII = ((SharedPrefHelper) this.LIZIZ.getValue()).LJII(viewModel.f.getInterceptBackProcessType(), "");
                if (strLJII != null && strLJII.length() != 0) {
                    c0nyy = (C0NYY) GsonUtil.fromJson(strLJII, C0NYY.class);
                } else {
                    c0nyy = new C0NYY();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.LIZ.LJFF() != null && c0nyy.LIZIZ() + (this.LIZJ * this.LIZ.LJFF().intValue()) < jCurrentTimeMillis) {
                    c0nyy.LIZJ(1);
                    c0nyy.LIZLLL(jCurrentTimeMillis);
                    SharedPrefHelper sharedPrefHelper = (SharedPrefHelper) this.LIZIZ.getValue();
                    sharedPrefHelper.LJIIIZ(GsonUtil.toJson(c0nyy), viewModel.f.getInterceptBackProcessType());
                    sharedPrefHelper.LIZ();
                } else if (c0nyy.LIZ() < this.LIZ.LIZ().intValue()) {
                    c0nyy.LIZJ(c0nyy.LIZ() + 1);
                    SharedPrefHelper sharedPrefHelper2 = (SharedPrefHelper) this.LIZIZ.getValue();
                    sharedPrefHelper2.LJIIIZ(GsonUtil.toJson(c0nyy), viewModel.f.getInterceptBackProcessType());
                    sharedPrefHelper2.LIZ();
                }
            }
            ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(strLIZJ);
            Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
            if (activityFindActivity != null) {
                strLJ = C0NYP.LJ(activityFindActivity);
            } else {
                strLJ = null;
            }
            eCUrlBuilder.addParam("entrance_info", strLJ);
            eCUrlBuilder.addParam("shop_id", viewModel.f.getShopId());
            eCUrlBuilder.addParam("sec_shop_id", viewModel.f.getSecShopId());
            eCUrlBuilder.addParam("author_id", viewModel.f.getStoreAccountParam().getUserId());
            ECRouterService.INSTANCE.openSchema(context, eCUrlBuilder.build());
            return false;
        }
        return true;
    }
}
