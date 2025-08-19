package com.ss.android.ugc.push.permission_dialog.optionalview;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.SettingAction;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.optionalview.OptionalViewModel$setUserSettingBatch$1", f = "OptionalViewModel.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class OptionalViewModel$setUserSettingBatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<SettingAction> $settings;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionalViewModel$setUserSettingBatch$1(List<SettingAction> list, Continuation<? super OptionalViewModel$setUserSettingBatch$1> continuation) {
        super(2, continuation);
        this.$settings = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptionalViewModel$setUserSettingBatch$1(this.$settings, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), this.$settings);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            this.label = 1;
            if (PushPermissionDialogPuller.LIZJ(json, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
