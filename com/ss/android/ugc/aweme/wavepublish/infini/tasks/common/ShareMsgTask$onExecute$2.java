package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0KP3;
import X.C0KP4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.publish.AbsTask;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$onExecute$2", f = "ShareMsgTask.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareMsgTask$onExecute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0KP3<Boolean>>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMsgTask$onExecute$2(ShareMsgTask shareMsgTask, Continuation<? super ShareMsgTask$onExecute$2> continuation) {
        super(2, continuation);
        this.this$0 = shareMsgTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMsgTask$onExecute$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0KP3<Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj3 = this.L$1;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = AbsTask.n;
            obj3 = C0KP4.LIZ;
            ShareMsgTask shareMsgTask = this.this$0;
            P p = shareMsgTask.c;
            Intrinsics.checkNotNull(p, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.internal.ShareMsgParam");
            this.L$0 = obj2;
            this.L$1 = obj3;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareMsgTask$onSend$4$1((ShareMsgParam) p, shareMsgTask, safeContinuation, null), 3, null);
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        obj2.getClass();
        Intrinsics.checkNotNullParameter(obj3, "<this>");
        return new C0KP3(obj);
    }
}
