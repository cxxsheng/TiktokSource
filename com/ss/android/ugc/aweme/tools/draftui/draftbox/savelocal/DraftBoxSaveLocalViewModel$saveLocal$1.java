package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C0GCD;
import X.C0GCI;
import X.C1461105h0;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.services.NitaOptAB;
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
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$1", f = "DraftBoxSaveLocalViewModel.kt", i = {0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4}, l = {112, 587, 125, NitaOptAB.OPEN_ALL, 130}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$withLock_u24default$iv", "$this$flow", "$this$withLock_u24default$iv", "draft", "i", "$this$flow", "$this$withLock_u24default$iv", "i", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$7", "I$0", "L$0", "L$1", "I$0", "L$0"})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$saveLocal$1 extends SuspendLambda implements Function2<FlowCollector<? super C0GCI>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ C0GCD $callback;
    public final /* synthetic */ List<BriefAwemeDraft> $drafts;
    public final /* synthetic */ C1461105h0 $saveLocalTask;
    public final /* synthetic */ String $session;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public final /* synthetic */ DraftBoxSaveLocalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxSaveLocalViewModel$saveLocal$1(DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, C0GCD c0gcd, List<? extends BriefAwemeDraft> list, String str, C1461105h0 c1461105h0, FragmentActivity fragmentActivity, Continuation<? super DraftBoxSaveLocalViewModel$saveLocal$1> continuation) {
        super(2, continuation);
        this.this$0 = draftBoxSaveLocalViewModel;
        this.$callback = c0gcd;
        this.$drafts = list;
        this.$session = str;
        this.$saveLocalTask = c1461105h0;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftBoxSaveLocalViewModel$saveLocal$1 draftBoxSaveLocalViewModel$saveLocal$1 = new DraftBoxSaveLocalViewModel$saveLocal$1(this.this$0, this.$callback, this.$drafts, this.$session, this.$saveLocalTask, this.$activity, continuation);
        draftBoxSaveLocalViewModel$saveLocal$1.L$0 = obj;
        return draftBoxSaveLocalViewModel$saveLocal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C0GCI> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$1$1", f = "DraftBoxSaveLocalViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GCD $callback;
        public final /* synthetic */ List<BriefAwemeDraft> $drafts;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C0GCD c0gcd, List<? extends BriefAwemeDraft> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c0gcd;
            this.$drafts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$drafts, continuation);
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
                this.$callback.LIZJ(this.$drafts);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0106 A[Catch: all -> 0x01f3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01f3, blocks: (B:10:0x0022, B:28:0x0106), top: B:66:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0157 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #1 {all -> 0x01f1, blocks: (B:29:0x010c, B:31:0x0110, B:34:0x0151, B:36:0x0157, B:38:0x0168, B:43:0x0178, B:45:0x01bd, B:48:0x01c6, B:49:0x01f0), top: B:65:0x010c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0178 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #1 {all -> 0x01f1, blocks: (B:29:0x010c, B:31:0x0110, B:34:0x0151, B:36:0x0157, B:38:0x0168, B:43:0x0178, B:45:0x01bd, B:48:0x01c6, B:49:0x01f0), top: B:65:0x010c }] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v18, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0173 -> B:26:0x0102). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
