package com.ss.android.ugc.aweme.account.shared.reader;

import X.C0VE7;
import X.C0VEK;
import X.C0VEL;
import X.C0VEN;
import X.C0VXD;
import X.C800140VKf;
import X.HandlerC789710Ure;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.shared.ChainLoginSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountReader {
    public static HandlerC789710Ure<C0VE7> LIZIZ;
    public static final AccountReader LIZ = new AccountReader();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(329));

    /* JADX WARN: Type inference failed for: r5v0, types: [T, kotlin.Unit] */
    public static void LIZ(C0VEK params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        C800140VKf c800140VKf = (C800140VKf) ChainLoginSettings.LIZIZ.getValue();
        if (c800140VKf != null && c800140VKf.LIZIZ() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z && C0VEN.LIZIZ.LJI()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            LIZ.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!C0VEL.LIZ(appContextManager.getApplicationContext())) {
                params.LIZJ.invoke(new C0VE7("dylite not installed", 4));
            } else {
                ((AccountManagerReader) LIZJ.getValue()).LIZJ(params);
            }
            ?? r5 = Unit.INSTANCE;
            callResult.value = r5;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
                if (!C0VEL.LIZIZ(appContextManager.getApplicationContext()) && !C0VEL.LIZ(appContextManager.getApplicationContext())) {
                    params.LIZJ.invoke(new C0VE7("Main Douyin and dyLite not installed", 4));
                } else {
                    ((AccountManagerReader) LIZJ.getValue()).LIZJ(params);
                }
                callResult2.value = r5;
            }
            callScope.getCallResult();
            return;
        }
        params.LIZJ.invoke(new C0VE7("SharedOneLoginSettings read disabled", 4));
    }

    public static void LIZIZ(BaseAccountFlowFragment baseAccountFlowFragment, final C0VEK params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (baseAccountFlowFragment == null) {
            params.LIZJ.invoke(new C0VE7("Activity is null", 4));
            return;
        }
        final long j = 1000;
        HandlerC789710Ure<C0VE7> handlerC789710Ure = new HandlerC789710Ure<>(baseAccountFlowFragment, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.account.shared.reader.AccountReader$safeRead$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AccountReader timed out after ");
                sb.append(j);
                sb.append(" millis");
                AccountLog.LIZJ("AccountReader", StringBuilderCache.release(sb));
                params.LIZJ.invoke(new C0VE7(null, 7));
                return Unit.INSTANCE;
            }
        }, new ALambdaS903S0100000_19(params, 390));
        QmiHandler.setName2(handlerC789710Ure, "AccountReader_safeRead_resultHandler");
        LIZIZ = handlerC789710Ure;
        C0VEK c0vek = new C0VEK(params.LIZ, AFLambdaS377S0000000_19.get$arr$(263), params.LIZIZ);
        HandlerC789710Ure<C0VE7> handlerC789710Ure2 = LIZIZ;
        Intrinsics.checkNotNull(handlerC789710Ure2);
        handlerC789710Ure2.LJII(1000L);
        LIZ(c0vek);
    }
}
