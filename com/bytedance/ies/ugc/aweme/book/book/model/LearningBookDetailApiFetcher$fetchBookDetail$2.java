package com.bytedance.ies.ugc.aweme.book.book.model;

import X.AnonymousClass1040;
import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.C103H;
import X.C105Y;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher$fetchBookDetail$2", f = "LearningBookDetailApi.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class LearningBookDetailApiFetcher$fetchBookDetail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I5<? extends AnonymousClass1040>>, Object> {
    public final /* synthetic */ String $bookId;
    public final /* synthetic */ String $cid;
    public final /* synthetic */ String $defaultTab;
    public final /* synthetic */ int $isSplit;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningBookDetailApiFetcher$fetchBookDetail$2(String str, String str2, String str3, int i, Continuation<? super LearningBookDetailApiFetcher$fetchBookDetail$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$defaultTab = str2;
        this.$cid = str3;
        this.$isSplit = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LearningBookDetailApiFetcher$fetchBookDetail$2 learningBookDetailApiFetcher$fetchBookDetail$2 = new LearningBookDetailApiFetcher$fetchBookDetail$2(this.$bookId, this.$defaultTab, this.$cid, this.$isSplit, continuation);
        learningBookDetailApiFetcher$fetchBookDetail$2.L$0 = obj;
        return learningBookDetailApiFetcher$fetchBookDetail$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I5<? extends AnonymousClass1040>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C09I5<AnonymousClass1040>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C09I5<AnonymousClass1040>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchBookDetail: ");
                sb.append(System.currentTimeMillis());
                sb.append(" +  ");
                sb.append(ThreadMethodProxy.currentThread());
                C105Y.LIZ(obj2, StringBuilderCache.release(sb));
                LearningBookDetailApi.LIZ.getClass();
                LearningBookDetailApi learningBookDetailApiLIZ = C103H.LIZ();
                String str = this.$bookId;
                String str2 = this.$defaultTab;
                String str3 = this.$cid;
                int i2 = this.$isSplit;
                this.label = 1;
                obj = learningBookDetailApiLIZ.fetchBookDetail(str, str2, str3, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new C09I9((AnonymousClass1040) obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.mo.LearningBookDetailApiFetcher$fetchBookDetail$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return new C09IA(e);
        }
    }
}
