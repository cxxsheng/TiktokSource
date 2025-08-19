package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import com.bytedance.im.core.model.Conversation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager$shareTaskSuccessContact$2", f = "ShareVideoTaskManager.kt", i = {0}, l = {244}, m = "invokeSuspend", n = {"shareRecord"}, s = {"L$0"})
/* loaded from: classes29.dex */
public final class ShareVideoTaskManager$shareTaskSuccessContact$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $con;
    public final /* synthetic */ String $conId;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoTaskManager$shareTaskSuccessContact$2(Conversation conversation, String str, Continuation<? super ShareVideoTaskManager$shareTaskSuccessContact$2> continuation) {
        super(2, continuation);
        this.$con = conversation;
        this.$conId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareVideoTaskManager$shareTaskSuccessContact$2(this.$con, this.$conId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cc, code lost:
    
        if (r1 == null) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L94
            if (r0 != r4) goto Ldb
            java.lang.Object r7 = r8.L$0
            com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord r7 = (com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord) r7
            kotlin.ResultKt.throwOnFailure(r9)
        L13:
            com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager r0 = com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager.LIZ
            com.bytedance.im.core.model.Conversation r3 = r8.$con
            r0.getClass()
            com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ImTaskShareFeed2IMConfig r0 = com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ImTaskShareFeed2IMSettings.LIZ()
            boolean r0 = r0.getCanInsertNotice()
            if (r0 == 0) goto L83
            X.0uvd r0 = com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager.LIZIZ
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.LJFF
            if (r0 == 0) goto L83
            int r0 = r0.length()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r2 = new com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent
            r2.<init>()
            X.0uvd r0 = com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager.LIZIZ
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.LJFF
        L3d:
            r2.setTips(r0)
            r0 = 9993(0x2709, float:1.4003E-41)
            r2.setType(r0)
            X.0MPA r0 = X.InterfaceC557060LmH.LIZ
            r0.getClass()
            X.C0MPA.LIZ()
            X.14rG r0 = X.C20437114rG.LIZIZ
            com.bytedance.im.core.model.Message$Builder r1 = r0.LIZ()
            r1.conversation(r3)
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIL(r2)
            r1.content(r0)
            r1.msgType(r4)
            com.bytedance.im.core.model.Message r3 = r1.build()
            r0 = 5
            r3.setMsgStatus(r0)
            com.ss.android.ugc.aweme.im.compatible.CommonExtKt.addMessage(r3, r5)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r3.getConversationId()
            java.lang.String r0 = r3.getUuid()
            r2.<init>(r1, r0)
            java.util.List r0 = r7.getInsertNoticeMsgId()
            boolean r0 = r0.add(r2)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L83:
            X.15Lx r0 = com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig r0 = X.C20548215Lx.LIZ()
            r0.setShareVideoTask(r7)
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L92:
            r0 = r5
            goto L3d
        L94:
            kotlin.ResultKt.throwOnFailure(r9)
            X.15Lx r0 = com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig r0 = X.C20548215Lx.LIZ()
            com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord r7 = r0.getShareVideoTask()
            if (r7 != 0) goto Lab
            com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord r7 = new com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord
            r7.<init>()
        Lab:
            java.util.List r0 = r7.getInsertNoticeMsgId()
            java.lang.String r3 = r8.$conId
            java.util.Iterator r2 = r0.iterator()
        Lb5:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r1 = r2.next()
            r0 = r1
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getFirst()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lb5
            if (r1 != 0) goto L8f
        Lce:
            r8.L$0 = r7
            r8.label = r4
            r0 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
            if (r0 != r6) goto L13
            return r6
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager$shareTaskSuccessContact$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
