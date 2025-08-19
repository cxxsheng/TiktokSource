package com.ss.android.ugc.aweme.profile.ui;

import X.C2283181EIf;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.profile.model.DialogContentStruct;
import com.ss.android.ugc.aweme.profile.model.DialogStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileProtectedNicknameEditFragment$showCertifyToast$2", f = "ProfileProtectedNicknameEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ProfileProtectedNicknameEditFragment$showCertifyToast$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DialogStruct $dialogStruct;
    public int label;
    public final /* synthetic */ C2283181EIf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileProtectedNicknameEditFragment$showCertifyToast$2(DialogStruct dialogStruct, C2283181EIf c2283181EIf, Continuation<? super ProfileProtectedNicknameEditFragment$showCertifyToast$2> continuation) {
        super(2, continuation);
        this.$dialogStruct = dialogStruct;
        this.this$0 = c2283181EIf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileProtectedNicknameEditFragment$showCertifyToast$2(this.$dialogStruct, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        DialogContentStruct dialogContentStructLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DialogStruct dialogStruct = this.$dialogStruct;
            if (dialogStruct != null && (dialogContentStructLIZIZ = dialogStruct.LIZIZ()) != null) {
                strLIZ = dialogContentStructLIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            if (!StringExtKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
                return null;
            }
            DuxToast.showText(this.this$0.requireContext(), strLIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
