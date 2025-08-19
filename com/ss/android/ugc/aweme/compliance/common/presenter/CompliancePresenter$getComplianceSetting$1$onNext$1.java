package com.ss.android.ugc.aweme.compliance.common.presenter;

import X.C819790Vz4;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter$getComplianceSetting$1$onNext$1", f = "CompliancePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class CompliancePresenter$getComplianceSetting$1$onNext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ComplianceSetting $setting;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompliancePresenter$getComplianceSetting$1$onNext$1(ComplianceSetting complianceSetting, Continuation<? super CompliancePresenter$getComplianceSetting$1$onNext$1> continuation) {
        super(2, continuation);
        this.$setting = complianceSetting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompliancePresenter$getComplianceSetting$1$onNext$1(this.$setting, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceSetting setting = this.$setting;
            Intrinsics.checkNotNullParameter(setting, "setting");
            ComplianceManager.LJIILJJIL(setting);
            ComplianceManager.LIZJ.getClass();
            C819790Vz4.LIZLLL(setting);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
