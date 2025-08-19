package com.ss.android.ugc.aweme.tools.infini.serviceimpl;

import X.C0GJR;
import X.C0GJT;
import android.content.Context;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.serviceimpl.CreativeInfiniServiceImpl$launchFromDraft$2", f = "CreativeInfiniServiceImpl.kt", i = {1, 2}, l = {449, 458, 1055}, m = "invokeSuspend", n = {"it", "$this$onError$iv"}, s = {"L$5", "L$0"})
/* loaded from: classes2.dex */
public final class CreativeInfiniServiceImpl$launchFromDraft$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ String $enterMethod;
    public final /* synthetic */ DraftLoadFrom $from;
    public final /* synthetic */ C0GJR $restoreParams;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ C0GJT $targetRestorer;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ CreativeInfiniServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeInfiniServiceImpl$launchFromDraft$2(AwemeDraft awemeDraft, DraftLoadFrom draftLoadFrom, String str, C0GJR c0gjr, CreativeInfiniServiceImpl creativeInfiniServiceImpl, C0GJT c0gjt, long j, Context context, Continuation<? super CreativeInfiniServiceImpl$launchFromDraft$2> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$from = draftLoadFrom;
        this.$enterMethod = str;
        this.$restoreParams = c0gjr;
        this.this$0 = creativeInfiniServiceImpl;
        this.$targetRestorer = c0gjt;
        this.$startTime = j;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeInfiniServiceImpl$launchFromDraft$2(this.$draft, this.$from, this.$enterMethod, this.$restoreParams, this.this$0, this.$targetRestorer, this.$startTime, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.serviceimpl.CreativeInfiniServiceImpl$launchFromDraft$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
