package com.ss.android.ugc.aweme.permission;

import X.C1093390eRy;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LongPressPanelDownloadPermissionController extends BaseDownloadPermissionController<C1093390eRy> {
    public static final LongPressPanelDownloadPermissionController LJIIJ = new LongPressPanelDownloadPermissionController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C1093390eRy>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ((ArrayList) list).add(new C20722715wE("长按学习页封面，长按面板中不支持下载", AFLambdaS382S0000000_24.get$arr$(104)));
    }
}
