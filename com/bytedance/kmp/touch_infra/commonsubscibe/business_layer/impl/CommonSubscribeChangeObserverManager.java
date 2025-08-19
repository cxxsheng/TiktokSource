package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl;

import X.C0F9S;
import X.C389380F8j;
import X.C389860FAf;
import X.InterfaceC389740F9t;
import Y.AObjectS17S0000000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.DisturbStatus;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubcategorySubscribeInfo;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class CommonSubscribeChangeObserverManager {
    public static final CommonSubscribeChangeObserverManager LIZ = new CommonSubscribeChangeObserverManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(9));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(10));

    public static void LIZ(InterfaceC389740F9t listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CommonSubscribeChangeObserverManager$addSubscribeChangeObserver$1(listener, null), 3, null);
    }

    public static void LIZJ(InterfaceC389740F9t listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CommonSubscribeChangeObserverManager$removeSubscribeChangeObserver$1(listener, null), 3, null);
    }

    public static C0F9S LIZIZ(SubscribeSetRequest request) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.LIZ;
        Integer num = request.LIZIZ;
        ArrayList arrayList = null;
        if (num != null) {
            boolValueOf = Boolean.valueOf(C389380F8j.LJII(Integer.valueOf(num.intValue())));
        } else {
            boolValueOf = null;
        }
        Integer num2 = request.LIZJ;
        if (num2 != null) {
            Integer numValueOf = Integer.valueOf(num2.intValue());
            int value = DisturbStatus.UN_DISTURB.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf2 = Boolean.valueOf(z);
        } else {
            boolValueOf2 = null;
        }
        List<SubcategorySubscribeInfo> list = request.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList();
            for (SubcategorySubscribeInfo subcategorySubscribeInfo : list) {
                arrayList.add(new C389860FAf(subcategorySubscribeInfo.LIZ, subcategorySubscribeInfo.LIZIZ, subcategorySubscribeInfo.LIZJ, C389380F8j.LJII(Integer.valueOf(subcategorySubscribeInfo.LIZLLL))));
            }
        }
        return new C0F9S(str, boolValueOf, boolValueOf2, arrayList);
    }
}
