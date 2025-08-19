package com.ss.android.ugc.aweme.social.modelparser;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1", f = "EditComposerModelParser.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1(EditComposerModelParser editComposerModelParser, Continuation<? super EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1$prepareSelectMediaListSourceAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
