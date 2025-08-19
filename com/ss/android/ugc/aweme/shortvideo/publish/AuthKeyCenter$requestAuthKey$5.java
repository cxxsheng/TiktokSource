package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C1382910lyw;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class AuthKeyCenter$requestAuthKey$5 extends FunctionReferenceImpl implements Function2<UploadAuthKeyConfig, Boolean, Unit> {
    public final /* synthetic */ Function1<UploadAuthKeyConfig, Unit> $onSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuthKeyCenter$requestAuthKey$5(Function1<? super UploadAuthKeyConfig, Unit> function1) {
        super(2, Intrinsics.Kotlin.class, "innerOnSuccess", "requestAuthKey$innerOnSuccess(Lkotlin/jvm/functions/Function1;Lcom/ss/android/ugc/aweme/shortvideo/UploadAuthKeyConfig;Z)V", 0);
        this.$onSuccess = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfig uploadAuthKeyConfig, Boolean bool) {
        invoke(uploadAuthKeyConfig, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(UploadAuthKeyConfig p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1382910lyw.LJIIIIZZ(this.$onSuccess, p0, z);
    }
}
