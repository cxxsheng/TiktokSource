package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C0GCD;
import X.C0GCI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$2", f = "DraftBoxSaveLocalViewModel.kt", i = {0}, l = {137}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$saveLocal$2 extends SuspendLambda implements Function2<C0GCI, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GCD $callback;
    public final /* synthetic */ List<BriefAwemeDraft> $drafts;
    public final /* synthetic */ List<C0GCI> $results;
    public final /* synthetic */ String $session;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DraftBoxSaveLocalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxSaveLocalViewModel$saveLocal$2(List<C0GCI> list, DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, String str, C0GCD c0gcd, List<? extends BriefAwemeDraft> list2, Continuation<? super DraftBoxSaveLocalViewModel$saveLocal$2> continuation) {
        super(2, continuation);
        this.$results = list;
        this.this$0 = draftBoxSaveLocalViewModel;
        this.$session = str;
        this.$callback = c0gcd;
        this.$drafts = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftBoxSaveLocalViewModel$saveLocal$2 draftBoxSaveLocalViewModel$saveLocal$2 = new DraftBoxSaveLocalViewModel$saveLocal$2(this.$results, this.this$0, this.$session, this.$callback, this.$drafts, continuation);
        draftBoxSaveLocalViewModel$saveLocal$2.L$0 = obj;
        return draftBoxSaveLocalViewModel$saveLocal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0GCI c0gci, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0gci, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$2$1", f = "DraftBoxSaveLocalViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GCD $callback;
        public final /* synthetic */ List<BriefAwemeDraft> $drafts;
        public final /* synthetic */ List<C0GCI> $results;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C0GCD c0gcd, List<C0GCI> list, List<? extends BriefAwemeDraft> list2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c0gcd;
            this.$results = list;
            this.$drafts = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$results, this.$drafts, continuation);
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
                this.$callback.LIZIZ(this.$results, this.$drafts);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = this.L$0;
            this.$results.add(obj2);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, this.$results, this.$drafts, null);
            this.L$0 = obj2;
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.$session);
        sb.append(" | result=");
        sb.append(obj2);
        String strRelease = StringBuilderCache.release(sb);
        draftBoxSaveLocalViewModel.getClass();
        DraftBoxSaveLocalViewModel.Zk1(strRelease);
        return Unit.INSTANCE;
    }
}
