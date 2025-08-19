package com.ss.android.ugc.aweme.legoImp.task.kmp.account;

import X.C971080bGh;
import X.InterfaceC971140bGn;
import X.InterfaceC971200bGt;
import X.InterfaceC971240bGx;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class KmpAccountActionServiceImpl implements InterfaceC971140bGn {
    public static final KmpAccountActionServiceImpl LIZ = new KmpAccountActionServiceImpl();
    public static final List<InterfaceC971200bGt> LIZIZ = new ArrayList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(736));

    @Override // X.InterfaceC971140bGn
    public final void LIZ(InterfaceC971200bGt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) LIZIZ).add(callback);
    }

    @Override // X.InterfaceC971140bGn
    public final void LJ(C971080bGh config, final InterfaceC971240bGx interfaceC971240bGx) {
        Intrinsics.checkNotNullParameter(config, "config");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            String str = config.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = config.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            AccountProxyService.showLogin(currentActivity, str, str2, null, new AccountProxyService.OnLoginCallback() { // from class: X.0bGy
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    InterfaceC971240bGx interfaceC971240bGx2 = interfaceC971240bGx;
                    if (interfaceC971240bGx2 != null) {
                        interfaceC971240bGx2.onResult(true);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    InterfaceC971240bGx interfaceC971240bGx2 = interfaceC971240bGx;
                    if (interfaceC971240bGx2 != null) {
                        interfaceC971240bGx2.onResult(false);
                    }
                }
            });
        }
    }
}
