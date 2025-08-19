package com.ss.android.ugc.aweme.c2page.impl.viewmodel;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.impl.dislike.model.C2RecDislikeApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM$dislikeCancel$2$1$1", f = "DislikeVM.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DislikeVM$dislikeCancel$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FeedDislikeParam $p;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeVM$dislikeCancel$2$1$1(FeedDislikeParam feedDislikeParam, Continuation<? super DislikeVM$dislikeCancel$2$1$1> continuation) {
        super(2, continuation);
        this.$p = feedDislikeParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DislikeVM$dislikeCancel$2$1$1(this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.$p.LIZ(Boxing.boxInt(2), "block_type");
                C2RecDislikeApi.RealApi realApi = C2RecDislikeApi.LIZ;
                FeedDislikeParam feedDislikeParam = this.$p;
                this.label = 1;
                if (C2RecDislikeApi.LIZ(feedDislikeParam, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.vie1.DislikeVM$dislikeCancel$2$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
