package com.ss.android.ugc.aweme.im.streak.fake.chat;

/* loaded from: classes54.dex */
public final class MessageValidChecker {
    public static final MessageValidChecker LIZ = new MessageValidChecker();

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.im.core.model.Message r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker$isDoubleFollowedOrGroupMsg$1
            if (r0 == 0) goto L5c
            r7 = r10
            com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker$isDoubleFollowedOrGroupMsg$1 r7 = (com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker$isDoubleFollowedOrGroupMsg$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5c
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L27
            if (r0 == r3) goto L6a
            if (r0 != r4) goto L62
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            return r1
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.im.streak.fake.IFakeTest r2 = X.C395970FXs.LIZ()
            if (r2 == 0) goto L51
            long r0 = r9.getConversationShortId()
            boolean r0 = r2.isTestConversation(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L3c:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L53
            java.lang.String r0 = r9.getConversationId()
            r7.L$0 = r9
            r7.label = r3
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r0, r7)
            if (r1 != r6) goto L71
            return r6
        L51:
            r0 = r5
            goto L3c
        L53:
            r7.label = r4
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LJFF(r9, r7)
            if (r1 != r6) goto L26
            return r6
        L5c:
            com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker$isDoubleFollowedOrGroupMsg$1 r7 = new com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker$isDoubleFollowedOrGroupMsg$1
            r7.<init>(r8, r10)
            goto L12
        L62:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L6a:
            java.lang.Object r9 = r7.L$0
            com.bytedance.im.core.model.Message r9 = (com.bytedance.im.core.model.Message) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L71:
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 == 0) goto L7d
            boolean r0 = r1.isGroupChat()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L7d:
            boolean r0 = X.C098S.LIZIZ(r5)
            if (r0 != 0) goto L93
            java.util.Map r1 = r9.getExt()
            java.lang.String r0 = "a:relation_type"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "1:1"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L93:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker.LIZIZ(com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x02ac, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r1, (java.lang.CharSequence) r6, false, 2, (java.lang.Object) null) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02e8, code lost:
    
        if (r15.getMsgStatus() == 5) goto L13;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:41:0x011d. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.bytedance.im.core.model.Message r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.chat.MessageValidChecker.LIZ(com.bytedance.im.core.model.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
