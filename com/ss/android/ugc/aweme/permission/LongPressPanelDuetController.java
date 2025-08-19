package com.ss.android.ugc.aweme.permission;

import X.C1093390eRy;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LongPressPanelDuetController extends BaseDuetPermissionController<C1093390eRy> {
    public static final LongPressPanelDuetController LJIIJ = new LongPressPanelDuetController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C1093390eRy>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("长视频页面", AFLambdaS382S0000000_24.get$arr$(105)));
        arrayList.add(new C20722715wE("未成年人模式", AFLambdaS382S0000000_24.get$arr$(106)));
    }
}
