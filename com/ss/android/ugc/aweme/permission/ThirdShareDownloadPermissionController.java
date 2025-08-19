package com.ss.android.ugc.aweme.permission;

import X.C20690315r0;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ThirdShareDownloadPermissionController extends BaseDownloadPermissionController<C20690315r0> {
    public static final ThirdShareDownloadPermissionController LJIIJ = new ThirdShareDownloadPermissionController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C20690315r0>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new C20722715wE("长视频页面，不能下载", AFLambdaS401S0000000_42.get$arr$(88)));
        arrayList.add(new C20722715wE("图集，不能下载", AFLambdaS401S0000000_42.get$arr$(89)));
    }
}
