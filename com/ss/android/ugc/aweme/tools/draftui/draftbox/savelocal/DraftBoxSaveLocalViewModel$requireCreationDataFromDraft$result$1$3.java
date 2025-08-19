package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C0GC9;
import X.C0GJR;
import X.C0GJT;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3", f = "DraftBoxSaveLocalViewModel.kt", i = {1, 2}, l = {463, 472, 589}, m = "invokeSuspend", n = {"it", "$this$onError$iv"}, s = {"L$4", "L$0"})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<C0GC9> $continuation;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ String $enterMethod;
    public final /* synthetic */ DraftLoadFrom $from;
    public final /* synthetic */ C0GJR $restoreParams;
    public final /* synthetic */ C0GJT $targetRestorer;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3(AwemeDraft awemeDraft, DraftLoadFrom draftLoadFrom, String str, C0GJR c0gjr, C0GJT c0gjt, Continuation<? super C0GC9> continuation, Continuation<? super DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3> continuation2) {
        super(2, continuation2);
        this.$draft = awemeDraft;
        this.$from = draftLoadFrom;
        this.$enterMethod = str;
        this.$restoreParams = c0gjr;
        this.$targetRestorer = c0gjt;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3(this.$draft, this.$from, this.$enterMethod, this.$restoreParams, this.$targetRestorer, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$requireCreationDataFromDraft$result$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
