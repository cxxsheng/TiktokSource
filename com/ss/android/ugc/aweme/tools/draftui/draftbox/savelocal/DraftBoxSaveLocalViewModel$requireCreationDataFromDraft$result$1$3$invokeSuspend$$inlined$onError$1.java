package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C0GC9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.draft.exception.DraftQueryException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3$invokeSuspend$$inlined$onError$1", f = "DraftBoxSaveLocalViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation $continuation$inlined;
    public final /* synthetic */ Throwable $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, Continuation continuation2) {
        super(2, continuation);
        this.$it = th;
        this.$continuation$inlined = continuation2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.$continuation$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strRelease;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = this.$it;
            if (th instanceof DraftQueryException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("require creation_data failed: ");
                sb.append(th.getClass().getSimpleName());
                sb.append(" | ");
                sb.append(((DraftQueryException) th).getCode());
                sb.append(" | ");
                sb.append(th.getMessage());
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("require creation_data failed: ");
                sb2.append(th.getClass().getSimpleName());
                sb2.append(" | ");
                sb2.append(th.getMessage());
                strRelease = StringBuilderCache.release(sb2);
            }
            Continuation continuation = this.$continuation$inlined;
            C0GC9 c0gc9 = new C0GC9(null, strRelease);
            Result.m1866constructorimpl(c0gc9);
            continuation.resumeWith(c0gc9);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
