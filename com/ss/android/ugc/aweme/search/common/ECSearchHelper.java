package com.ss.android.ugc.aweme.search.common;

import X.C0OBM;
import X.C0OBN;
import X.C447601hv;
import Y.AConsumerS113S0100000_26;
import Y.AFunctionS459S0100000_26;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.services.IExternalService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class ECSearchHelper {
    public static final ECSearchHelper LIZ = new ECSearchHelper();

    public static float LIZIZ() {
        try {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).benchmarkService().getByteBenchDeviceScore();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs98", "gbytben1devsco", "java/lang/Exception", ProfileManager.VERSION);
            return -1.0f;
        }
    }

    public static Observable LIZ(Observable shopResponse) {
        Intrinsics.checkNotNullParameter(shopResponse, "shopResponse");
        Observable observableFlatMap = shopResponse.flatMap(new AFunctionS459S0100000_26(AFLambdaS379S0000000_21.get$arr$(75), 6));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static boolean LJ(ECSearchParam eCSearchParam) {
        if (eCSearchParam != null) {
            if (Intrinsics.areEqual(eCSearchParam.getEnterFrom(), "search_live_product") || Intrinsics.areEqual(eCSearchParam.getSearchStyle(), "live_commerce_search")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(SearchResultParam searchResultParam) {
        String filterOptionId;
        boolean z;
        boolean z2;
        CommodityResultParam commodityResultParam;
        CommodityResultParam commodityResultParam2;
        String enterMethod = null;
        if (searchResultParam != null && (commodityResultParam2 = searchResultParam.getCommodityResultParam()) != null) {
            filterOptionId = commodityResultParam2.getFilterOptionId();
        } else {
            filterOptionId = null;
        }
        if (filterOptionId != null) {
            z = true;
        } else {
            z = false;
        }
        if (searchResultParam != null) {
            enterMethod = searchResultParam.getEnterMethod();
        }
        boolean zAreEqual = Intrinsics.areEqual(enterMethod, "by_sort");
        if (searchResultParam != null && (commodityResultParam = searchResultParam.getCommodityResultParam()) != null && commodityResultParam.getSortParams() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || zAreEqual || z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(FragmentActivity context, ECSearchParam eCSearchParam) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(context, "context");
        if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        if (C447601hv.LIZ(enterFrom)) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "unknown";
        C0OBN c0obn = C0OBM.LIZIZ;
        c0obn.LIZ().LIZIZ(context);
        c0obn.LIZ().LIZJ((String) objectRef2.element, (String) objectRef.element).subscribeOn(Schedulers.io()).subscribe(new AConsumerS113S0100000_26(new ALambdaS249S0300000_26(eCSearchParam, (ECSearchParam) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) 20), 30));
    }
}
