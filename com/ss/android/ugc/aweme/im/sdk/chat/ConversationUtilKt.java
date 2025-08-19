package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1723450uqC;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes54.dex */
public final class ConversationUtilKt {
    public static final Object LIZ(long j, Continuation<? super Conversation> continuation) {
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Boxing.boxLong(j));
        if (conversationLJI == null) {
            return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ConversationUtilKt$findConversation$4(j, null), continuation);
        }
        return conversationLJI;
    }

    public static final Object LIZIZ(String str, Continuation<? super Conversation> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, conversationLJII);
        } else {
            C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0FOq
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, conversation);
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.im.service.model.IMContact r7, kotlin.coroutines.Continuation<? super com.bytedance.im.core.model.Conversation> r8) {
        /*
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$makeSureConversation$1
            if (r0 == 0) goto La1
            r4 = r8
            com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$makeSureConversation$1 r4 = (com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$makeSureConversation$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 3
            r1 = 2
            r6 = 1
            if (r0 == 0) goto L29
            if (r0 == r6) goto Lb0
            if (r0 == r1) goto L62
            if (r0 != r2) goto La8
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.im.service.model.IMConversation r7 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r7
            java.lang.String r2 = r7.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = r7.getConversationShortId()
            r4.label = r6
            java.lang.Object r3 = LIZJ(r0, r2, r4)
            if (r3 != r5) goto Lb3
            return r5
        L48:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto Lb4
            r0 = r7
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r0 = r0.getUid()
            java.lang.String r0 = X.C1754620veT.LIZJ(r0)
            r4.L$0 = r7
            r4.label = r1
            java.lang.Object r3 = LIZIZ(r0, r4)
            if (r3 != r5) goto L69
            return r5
        L62:
            java.lang.Object r7 = r4.L$0
            com.ss.android.ugc.aweme.im.service.model.IMContact r7 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r7
            kotlin.ResultKt.throwOnFailure(r3)
        L69:
            if (r3 != 0) goto Lb5
            r4.L$0 = r7
            r4.label = r2
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r3.<init>(r0, r6)
            r3.initCancellability()
            X.14qf r2 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.service.model.IMUser r7 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r7
            java.lang.String r1 = r7.getUid()
            if (r1 != 0) goto L89
            java.lang.String r1 = ""
        L89:
            X.0FOr r0 = new X.0FOr
            r0.<init>()
            r2.LIZJ(r1, r0)
            java.lang.Object r3 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L9e
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L9e:
            if (r3 != r5) goto L28
            return r5
        La1:
            com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$makeSureConversation$1 r4 = new com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$makeSureConversation$1
            r4.<init>(r8)
            goto L12
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb0:
            kotlin.ResultKt.throwOnFailure(r3)
        Lb3:
            return r3
        Lb4:
            r3 = 0
        Lb5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZLLL(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(long r6, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversationFull$1
            if (r0 == 0) goto L79
            r5 = r9
            com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversationFull$1 r5 = (com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversationFull$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L79
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L26
            if (r0 == r1) goto L36
            if (r0 != r2) goto L7f
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            return r4
        L26:
            kotlin.ResultKt.throwOnFailure(r4)
            r5.L$0 = r8
            r5.J$0 = r6
            r5.label = r1
            java.lang.Object r4 = LIZIZ(r8, r5)
            if (r4 != r3) goto L3f
            return r3
        L36:
            long r6 = r5.J$0
            java.lang.Object r8 = r5.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r4)
        L3f:
            if (r4 != 0) goto L25
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r4 = r0.LJIILJJIL(r6)
            if (r4 != 0) goto L25
            r5.L$0 = r8
            r5.J$0 = r6
            r5.label = r2
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r2.<init>(r0, r1)
            r2.initCancellability()
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0FOs r0 = new X.0FOs
            r0.<init>()
            r1.LJIIJJI(r6, r0, r8)
            java.lang.Object r4 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L76
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L76:
            if (r4 != r3) goto L25
            return r3
        L79:
            com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversationFull$1 r5 = new com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt$findConversationFull$1
            r5.<init>(r9)
            goto L12
        L7f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZJ(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
