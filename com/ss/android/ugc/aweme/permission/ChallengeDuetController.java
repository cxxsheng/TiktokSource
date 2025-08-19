package com.ss.android.ugc.aweme.permission;

import X.C20690415r1;
import X.C20722715wE;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeDuetController extends BaseDuetPermissionController<C20690415r1> {
    public static final ChallengeDuetController LJIIJ = new ChallengeDuetController();

    @Override // com.ss.android.ugc.aweme.permission.AbsPermissionChecker
    public final void LIZIZ(List<C20722715wE<C20690415r1>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ((ArrayList) list).add(new C20722715wE("非自己的非公开作品,不考虑解耦", AFLambdaS386S0000000_28.get$arr$(111)));
    }
}
