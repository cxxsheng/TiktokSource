package com.ss.android.ugc.aweme.permission;

import X.C1088590eKE;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SharePanelDownloadPermissionController extends BaseDownloadPermissionController<C1088590eKE> {
    public static final SharePanelDownloadPermissionController LJIIJ = new SharePanelDownloadPermissionController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C1088590eKE>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ((ArrayList) list).add(new C20722715wE("长视频页面，下载地址为空，隐藏下载按钮", AFLambdaS401S0000000_42.get$arr$(87)));
    }
}
