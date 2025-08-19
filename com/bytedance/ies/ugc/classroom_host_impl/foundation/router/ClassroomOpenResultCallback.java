package com.bytedance.ies.ugc.classroom_host_impl.foundation.router;

import X.C1HMZ;
import com.bytedance.router.OpenResultCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS60S2100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ClassroomOpenResultCallback implements OpenResultCallback {
    public final C1HMZ LIZ;
    public boolean LIZIZ;

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMatched(String str) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onSuccess() {
        LIZ(new ALambdaS935S0100000_51(this, 144));
    }

    public ClassroomOpenResultCallback(C1HMZ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public final void LIZ(Function1<? super C1HMZ, Unit> function1) {
        if (this.LIZIZ) {
            return;
        }
        function1.invoke(this.LIZ);
        this.LIZIZ = true;
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onActionResult(Object obj) {
        LIZ(new ALambdaS935S0100000_51(this, 142));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onIntercept(String str) {
        LIZ(new ALambdaS935S0100000_51(this, 143));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMissed(String str) {
        LIZ(new ALambdaS175S1100000_51(str, this, 2));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onFail(String str, String str2) {
        LIZ(new ALambdaS60S2100000_51(str, str2, this, 1));
    }
}
