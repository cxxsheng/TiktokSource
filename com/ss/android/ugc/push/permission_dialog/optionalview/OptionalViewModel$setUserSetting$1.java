package com.ss.android.ugc.push.permission_dialog.optionalview;

import androidx.core.view.MotionEventCompat;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.optionalview.OptionalViewModel$setUserSetting$1", f = "OptionalViewModel.kt", i = {0}, l = {31, MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {"map"}, s = {"L$1"})
/* loaded from: classes45.dex */
public final class OptionalViewModel$setUserSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Integer> $pushGuideActions;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionalViewModel$setUserSetting$1(Map<String, Integer> map, Continuation<? super OptionalViewModel$setUserSetting$1> continuation) {
        super(2, continuation);
        this.$pushGuideActions = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptionalViewModel$setUserSetting$1(this.$pushGuideActions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L4d
            if (r0 == r2) goto L43
            if (r0 != r4) goto L77
            java.lang.Object r6 = r7.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r2 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)
        L18:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r3 = r6.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
            java.lang.Object r1 = r3.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r7.L$0 = r2
            r7.L$1 = r6
            r7.label = r4
            java.lang.Object r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r0, r1, r7)
            if (r0 != r5) goto L18
            return r5
        L43:
            java.lang.Object r1 = r7.L$1
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r2 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L4d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r7.$pushGuideActions
            if (r1 == 0) goto L7f
            com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller$PushPermissionInterface r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZ
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r2
            java.lang.String r0 = "receive_push_range"
            java.lang.Object r8 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller.LIZIZ(r3, r0, r7)
            if (r8 != r5) goto L65
            return r5
        L65:
            r2 = r1
        L66:
            com.ss.android.ugc.aweme.base.api.BaseResponse r8 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r8
            if (r8 == 0) goto L7f
            int r0 = r8.error_code
            if (r0 != 0) goto L7f
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r6 = r0.iterator()
            goto L18
        L77:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.optionalview.OptionalViewModel$setUserSetting$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
