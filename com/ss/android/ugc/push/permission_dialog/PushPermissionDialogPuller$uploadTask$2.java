package com.ss.android.ugc.push.permission_dialog;

import X.C2338508zE;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$uploadTask$2", f = "PushPermissionDialogPuller.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PushPermissionDialogPuller$uploadTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2338508zE>, Object> {
    public final /* synthetic */ String $activityId;
    public final /* synthetic */ Map<String, Object> $fieldMap;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionDialogPuller$uploadTask$2(String str, String str2, Map<String, ? extends Object> map, Continuation<? super PushPermissionDialogPuller$uploadTask$2> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$activityId = str2;
        this.$fieldMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushPermissionDialogPuller$uploadTask$2(this.$taskId, this.$activityId, this.$fieldMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2338508zE> continuation) {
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
                String str = this.$taskId;
                String str2 = this.$activityId;
                Map<String, Object> map = this.$fieldMap;
                this.label = 1;
                obj = pushPermissionInterface.uploadTask(str, str2, map, this);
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
