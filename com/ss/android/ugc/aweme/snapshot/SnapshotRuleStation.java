package com.ss.android.ugc.aweme.snapshot;

import X.C21692219oD;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class SnapshotRuleStation {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(22));

    public static C21692219oD LIZ(SnapshotAction snapshotAction) {
        Intrinsics.checkNotNullParameter(snapshotAction, "<this>");
        C21692219oD c21692219oD = (C21692219oD) ((Map) LIZ.getValue()).get(snapshotAction.getScene());
        if (c21692219oD == null) {
            return snapshotAction.getScene().LIZIZ();
        }
        return c21692219oD;
    }
}
