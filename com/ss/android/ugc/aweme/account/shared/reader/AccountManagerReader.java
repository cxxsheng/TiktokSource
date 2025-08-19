package com.ss.android.ugc.aweme.account.shared.reader;

import X.C0VE7;
import X.C0VED;
import X.C0VEK;
import X.C0VEL;
import X.C0VEN;
import X.C0VEP;
import X.C0VXD;
import X.InterfaceC461280HwB;
import android.text.TextUtils;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.account.shared.reader.AccountManagerReader;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS82S0210000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountManagerReader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(328));

    public static void LIZIZ(C0VED c0ved) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountReader read result, info: userName(");
        sb.append(c0ved.LIZIZ);
        sb.append(") userSession: ");
        sb.append(c0ved.LIZLLL);
        sb.append("errMsg: ");
        sb.append(c0ved.LJIIIIZZ);
        sb.append(", extra: ");
        sb.append(c0ved.LJII);
        AccountLog.LIZJ("AccountManagerReader", StringBuilderCache.release(sb));
    }

    public final void LIZ(final C0VEK c0vek) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (C0VEL.LIZIZ(appContextManager.getApplicationContext()) && C0VEL.LIZ(appContextManager.getApplicationContext())) {
            ((C0VEP) this.LIZ.getValue()).LIZ("com.ss.android.ugc.aweme", new InterfaceC461280HwB() { // from class: X.0VEO
                @Override // X.InterfaceC461280HwB
                public final void LIZ(C0VED c0ved) {
                    this.LIZ.getClass();
                    AccountManagerReader.LIZIZ(c0ved);
                    if (!TextUtils.isEmpty(c0ved.LJIIIIZZ)) {
                        this.LIZ.LIZLLL("com.ss.android.ugc.aweme.lite", c0vek);
                        return;
                    }
                    AccountManagerReader accountManagerReader = this.LIZ;
                    C0VEK c0vek2 = c0vek;
                    accountManagerReader.getClass();
                    if (Intrinsics.areEqual("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme")) {
                        c0ved.LJ = 1128;
                    } else {
                        c0ved.LJ = 2329;
                    }
                    C0VO9.LIZ(new C0VE8(c0ved, c0vek2));
                }
            });
            return;
        }
        if (C0VEL.LIZIZ(appContextManager.getApplicationContext())) {
            LIZLLL("com.ss.android.ugc.aweme", c0vek);
        } else if (C0VEL.LIZ(appContextManager.getApplicationContext())) {
            LIZLLL("com.ss.android.ugc.aweme.lite", c0vek);
        } else {
            c0vek.LIZJ.invoke(new C0VE7("Main Douyin and dyLite not installed", 4));
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, kotlin.Unit] */
    public final void LIZJ(C0VEK params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        LIZLLL("com.ss.android.ugc.aweme.lite", params);
        ?? r5 = Unit.INSTANCE;
        callResult.value = r5;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult2 = callScope.getCallResult();
            C0VEN.LIZIZ.LJIILL(params, new ALambdaS82S0210000_19(true, this, params, 1));
            callResult2.value = r5;
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            CallResult callResult3 = callScope.getCallResult();
            LIZ(params);
            callResult3.value = r5;
        }
        callScope.getCallResult();
    }

    public final void LIZLLL(final String str, final C0VEK c0vek) {
        ((C0VEP) this.LIZ.getValue()).LIZ(str, new InterfaceC461280HwB() { // from class: X.0VEM
            @Override // X.InterfaceC461280HwB
            public final void LIZ(C0VED c0ved) {
                this.LIZ.getClass();
                AccountManagerReader.LIZIZ(c0ved);
                if (!TextUtils.isEmpty(c0ved.LJIIIIZZ)) {
                    Function1<C0VE7, Unit> function1 = c0vek.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SDK failure: ");
                    sb.append(c0ved.LJIIIIZZ);
                    function1.invoke(new C0VE7(StringBuilderCache.release(sb), 4));
                    return;
                }
                AccountManagerReader accountManagerReader = this.LIZ;
                String str2 = str;
                C0VEK c0vek2 = c0vek;
                accountManagerReader.getClass();
                if (Intrinsics.areEqual(str2, "com.ss.android.ugc.aweme")) {
                    c0ved.LJ = 1128;
                } else {
                    c0ved.LJ = 2329;
                }
                C0VO9.LIZ(new C0VE8(c0ved, c0vek2));
            }
        });
    }
}
