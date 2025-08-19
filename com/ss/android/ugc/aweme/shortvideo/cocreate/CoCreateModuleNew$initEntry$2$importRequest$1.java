package com.ss.android.ugc.aweme.shortvideo.cocreate;

import com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsFetcher;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.GetCoInfoResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew$initEntry$2$importRequest$1", f = "CoCreateModuleNew.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CoCreateModuleNew$initEntry$2$importRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetCoInfoResponse>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $roomId;
    public int label;
    public final /* synthetic */ CoCreateModuleNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateModuleNew$initEntry$2$importRequest$1(CoCreateModuleNew coCreateModuleNew, Ref.ObjectRef<String> objectRef, Continuation<? super CoCreateModuleNew$initEntry$2$importRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = coCreateModuleNew;
        this.$roomId = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoCreateModuleNew$initEntry$2$importRequest$1(this.this$0, this.$roomId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetCoInfoResponse> continuation) {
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
            CoSettingsFetcher coSettingsFetcher = this.this$0.LJIIIIZZ;
            String str = this.$roomId.element;
            this.label = 1;
            obj = coSettingsFetcher.LIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
