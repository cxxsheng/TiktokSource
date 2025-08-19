package com.ss.android.ugc.aweme.privacy;

import Y.AConsumerS92S0100000_4;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2", f = "PublishPermissionDialog.kt", i = {}, l = {2987}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ PublishPermissionDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2(PublishPermissionDialog publishPermissionDialog, Continuation<? super PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2> continuation) {
        super(2, continuation);
        this.this$0 = publishPermissionDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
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
            PublishPermissionDialog publishPermissionDialog = this.this$0;
            this.L$0 = publishPermissionDialog;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Aweme aweme = publishPermissionDialog.mAweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(CommonPanelApiManager.LIZ(aid).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 645), 33), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.PublishPermissionDialog$startDontShareActivity$dontShareSources$1$getSortUser$2$1$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    CancellableContinuation<List<String>> cancellableContinuation = cancellableContinuationImpl;
                    Intrinsics.checkNotNull(th2);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                    return Unit.INSTANCE;
                }
            }, 33)), 644));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
