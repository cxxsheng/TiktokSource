package com.ss.android.ugc.aweme.im.business.publish.preview;

import X.C581270MkE;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishCheckHelper$cloneAndHandleMsgList$2", f = "MsgPublishCheckHelper.kt", i = {0, 1}, l = {55, 60}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u242", "refMsgMap"}, s = {"L$1", "L$0"})
/* loaded from: classes29.dex */
public final class MsgPublishCheckHelper$cloneAndHandleMsgList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Message>>, Object> {
    public final /* synthetic */ int $actionType;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ List<Message> $originalMsgList;
    public final /* synthetic */ C581270MkE $overlayConfig;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgPublishCheckHelper$cloneAndHandleMsgList$2(int i, String str, List<Message> list, C581270MkE c581270MkE, Continuation<? super MsgPublishCheckHelper$cloneAndHandleMsgList$2> continuation) {
        super(2, continuation);
        this.$actionType = i;
        this.$conversationId = str;
        this.$originalMsgList = list;
        this.$overlayConfig = c581270MkE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgPublishCheckHelper$cloneAndHandleMsgList$2(this.$actionType, this.$conversationId, this.$originalMsgList, this.$overlayConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Message>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Message>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Message>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishCheckHelper$cloneAndHandleMsgList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
