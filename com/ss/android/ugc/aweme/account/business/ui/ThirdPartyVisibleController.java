package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VLX;
import X.InterfaceC1068803zv;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdPartyVisibleController implements InterfaceC1068803zv {
    public final String LIZ;
    public Map LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 376));
    public final List<Function0<Unit>> LIZLLL = new ArrayList();

    @Override // X.InterfaceC1068803zv
    public final boolean isDataReady() {
        if (this.LIZJ != null) {
            return true;
        }
        return false;
    }

    public ThirdPartyVisibleController(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC1068803zv
    public final void LIZIZ(Function0<Unit> onReadyCallback) {
        Intrinsics.checkNotNullParameter(onReadyCallback, "onReadyCallback");
        if (this.LIZJ != null) {
            onReadyCallback.invoke();
        } else {
            ((ArrayList) this.LIZLLL).add(onReadyCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1068803zv
    public final boolean LIZ(String platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Map map = this.LIZJ;
            boolean z = false;
            if (map == null || !map.containsKey(platform)) {
                Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
                if (C0VLX.LIZ().LIZ(platform)) {
                    z = true;
                }
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
