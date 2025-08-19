package com.ss.android.ugc.aweme.socialnotice.detail;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension$loadLatest$1$result$1", f = "NoticeDetailDataExtension.kt", i = {}, l = {BuildConfig.VERSION_CODE, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NoticeDetailDataExtension$loadLatest$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ NoticeDetailDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeDetailDataExtension$loadLatest$1$result$1(NoticeDetailDataExtension noticeDetailDataExtension, Continuation<? super NoticeDetailDataExtension$loadLatest$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = noticeDetailDataExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeDetailDataExtension$loadLatest$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NoticeDetailDataExtension noticeDetailDataExtension;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            noticeDetailDataExtension = (NoticeDetailDataExtension) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            noticeDetailDataExtension = this.this$0;
            this.L$0 = noticeDetailDataExtension;
            this.label = 1;
            obj = noticeDetailDataExtension.doLoadLatest(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = null;
        this.label = 2;
        obj = noticeDetailDataExtension.buildFullLoadLatestData((List) obj, this);
        if (obj != coroutine_suspended) {
            return obj;
        }
        return coroutine_suspended;
    }
}
