package com.ss.android.ugc.aweme.commercialize.pitaya.ab;

import X.C0IR2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@ABKey("client_ctr_adjust_seconds_config")
/* loaded from: classes4.dex */
public final class ClientCtrAdjustSecondsAB {

    @Group(isDefault = true)
    public static final C0IR2 LIZ = new C0IR2(false, 0.0d, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(392));

    public static C0IR2 LIZ() {
        return (C0IR2) LIZIZ.getValue();
    }
}
