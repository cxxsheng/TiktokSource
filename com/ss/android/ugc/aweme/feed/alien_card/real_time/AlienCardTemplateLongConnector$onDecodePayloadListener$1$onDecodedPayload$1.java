package com.ss.android.ugc.aweme.feed.alien_card.real_time;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1", f = "AlienCardTemplateLongConnector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AlienCardTemplateRefreshMessage $message;
    public int label;
    public final /* synthetic */ AlienCardTemplateLongConnector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1(AlienCardTemplateLongConnector alienCardTemplateLongConnector, AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage, Continuation<? super AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1> continuation) {
        super(2, continuation);
        this.this$0 = alienCardTemplateLongConnector;
        this.$message = alienCardTemplateRefreshMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1(this.this$0, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector$onDecodePayloadListener$1$onDecodedPayload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
