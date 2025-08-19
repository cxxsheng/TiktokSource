package com.ss.android.ugc.aweme.permission;

import X.C1088590eKE;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SharePanelDuetController extends BaseDuetPermissionController<C1088590eKE> {
    public static final SharePanelDuetController LJIIJ = new SharePanelDuetController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C1088590eKE>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("长视频页面", AFLambdaS386S0000000_28.get$arr$(112)));
        arrayList.add(new C20722715wE("未成年人模式", AFLambdaS386S0000000_28.get$arr$(113)));
    }
}
