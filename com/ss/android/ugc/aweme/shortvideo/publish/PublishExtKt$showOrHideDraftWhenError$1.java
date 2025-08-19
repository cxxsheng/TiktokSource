package com.ss.android.ugc.aweme.shortvideo.publish;

import X.InterfaceC427000Ghz;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1", f = "PublishExt.kt", i = {0, 1, 2}, l = {352, 365, 373}, m = "invokeSuspend", n = {"draft", "draft", "draft"}, s = {"L$3", "L$3", "L$3"})
/* loaded from: classes2.dex */
public final class PublishExtKt$showOrHideDraftWhenError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $draftKey;
    public final /* synthetic */ InterfaceC427000Ghz $draftService;
    public final /* synthetic */ Ref.BooleanRef $showDraft;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishExtKt$showOrHideDraftWhenError$1(String str, Ref.BooleanRef booleanRef, InterfaceC427000Ghz interfaceC427000Ghz, Continuation<? super PublishExtKt$showOrHideDraftWhenError$1> continuation) {
        super(2, continuation);
        this.$draftKey = str;
        this.$showDraft = booleanRef;
        this.$draftService = interfaceC427000Ghz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishExtKt$showOrHideDraftWhenError$1(this.$draftKey, this.$showDraft, this.$draftService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$showOrHideDraftWhenError$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
