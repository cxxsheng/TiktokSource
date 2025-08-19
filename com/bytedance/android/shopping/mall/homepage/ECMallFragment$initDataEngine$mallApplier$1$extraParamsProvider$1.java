package com.bytedance.android.shopping.mall.homepage;

import X.InterfaceC582360Mlz;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECMallFragment$initDataEngine$mallApplier$1$extraParamsProvider$1 extends FunctionReferenceImpl implements Function2<Map<String, Object>, String, Unit> {
    public ECMallFragment$initDataEngine$mallApplier$1$extraParamsProvider$1(Object obj) {
        super(2, obj, ECMallFragment.class, "provideExtraParams", "provideExtraParams(Ljava/util/Map;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map, String str) {
        invoke2(map, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, Object> p0, String p1) {
        InterfaceC582360Mlz interfaceC582360MlzLJ;
        String strTD;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ECMallFragment eCMallFragment = (ECMallFragment) this.receiver;
        if (eCMallFragment.c.LJIJI() && Intrinsics.areEqual(p1, "homepage") && (interfaceC582360MlzLJ = eCMallFragment.c.LJ()) != null && (strTD = interfaceC582360MlzLJ.TD()) != null) {
            p0.put("ecom_scene_id", strTD);
        }
        eCMallFragment.Gi(p1, p0);
    }
}
