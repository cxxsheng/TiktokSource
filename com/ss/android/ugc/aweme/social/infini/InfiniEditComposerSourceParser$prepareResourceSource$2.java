package com.ss.android.ugc.aweme.social.infini;

import com.ss.ugc.aweme.EditorInstance;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareResourceSource$2", f = "InfiniEditComposerSourceParser.kt", i = {}, l = {678, 698}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser$prepareResourceSource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EditorInstance $editorInstance;
    public int label;
    public final /* synthetic */ InfiniEditComposerSourceParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditComposerSourceParser$prepareResourceSource$2(EditorInstance editorInstance, InfiniEditComposerSourceParser infiniEditComposerSourceParser, Continuation<? super InfiniEditComposerSourceParser$prepareResourceSource$2> continuation) {
        super(2, continuation);
        this.$editorInstance = editorInstance;
        this.this$0 = infiniEditComposerSourceParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerSourceParser$prepareResourceSource$2(this.$editorInstance, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x015f, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r5, "https://", r6, 2, null) != r4) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0169  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareResourceSource$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
