package com.ss.android.ugc.push.permission_dialog;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$setUserSetting$2", f = "PushPermissionDialogPuller.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PushPermissionDialogPuller$setUserSetting$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse>, Object> {
    public final /* synthetic */ String $field;
    public final /* synthetic */ int $value;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionDialogPuller$setUserSetting$2(String str, int i, Continuation<? super PushPermissionDialogPuller$setUserSetting$2> continuation) {
        super(2, continuation);
        this.$field = str;
        this.$value = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushPermissionDialogPuller$setUserSetting$2(this.$field, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BaseResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
            if (pushPermissionInterface != null) {
                String str = this.$field;
                int i2 = this.$value;
                this.label = 1;
                obj = pushPermissionInterface.setUserSettingV3(str, i2, 1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
