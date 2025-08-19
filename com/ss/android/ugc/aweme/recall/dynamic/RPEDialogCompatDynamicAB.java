package com.ss.android.ugc.aweme.recall.dynamic;

import X.C098S;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService;
import com.ss.android.ugc.aweme.homepage.popview.service.DynamicPopViewServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("message_reach_replace_feed_recommend_alert")
/* loaded from: classes35.dex */
public final class RPEDialogCompatDynamicAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(729));

    public static boolean LIZ() {
        IDynamicPopViewService iDynamicPopViewServiceLIZ;
        Boolean boolValueOf;
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDynamicPopViewService.class, false);
        if (serviceFromMap != null) {
            iDynamicPopViewServiceLIZ = (IDynamicPopViewService) serviceFromMap;
        } else {
            iDynamicPopViewServiceLIZ = DynamicPopViewServiceImpl.LIZ();
        }
        if (iDynamicPopViewServiceLIZ != null) {
            boolValueOf = Boolean.valueOf(iDynamicPopViewServiceLIZ.LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            return false;
        }
        return true;
    }
}
