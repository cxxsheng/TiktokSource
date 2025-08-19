package com.ss.android.ugc.aweme.tools.infini.serviceimpl;

import X.C2268221DjV;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.exception.DraftQueryException;
import com.ss.android.ugc.aweme.setting.EnableDebugDraftFailed;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.serviceimpl.CreativeInfiniServiceImpl$launchFromDraft$2$invokeSuspend$$inlined$onError$1", f = "CreativeInfiniServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CreativeInfiniServiceImpl$launchFromDraft$2$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context$inlined;
    public final /* synthetic */ AwemeDraft $draft$inlined;
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ long $startTime$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeInfiniServiceImpl$launchFromDraft$2$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, Context context, AwemeDraft awemeDraft, long j) {
        super(2, continuation);
        this.$it = th;
        this.$context$inlined = context;
        this.$draft$inlined = awemeDraft;
        this.$startTime$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeInfiniServiceImpl$launchFromDraft$2$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.$context$inlined, this.$draft$inlined, this.$startTime$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = this.$it;
            if (!EnableDebugDraftFailed.isInfiniLoadFailed() && (th instanceof DraftQueryException)) {
                DraftQueryException draftQueryException = (DraftQueryException) th;
                CreativeInfiniServiceImpl.LJJJJI(this.$draft$inlined, draftQueryException.getCode(), this.$startTime$inlined);
                switch (draftQueryException.getCode()) {
                    case -40002:
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112662, C2268221DjV.LIZIZ().getApplicationContext());
                        break;
                    case -40001:
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112668, C2268221DjV.LIZIZ().getApplicationContext());
                        break;
                    default:
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114f09, C2268221DjV.LIZIZ().getApplicationContext());
                        break;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
