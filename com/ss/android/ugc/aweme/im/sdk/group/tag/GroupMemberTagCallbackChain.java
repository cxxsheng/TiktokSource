package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.InterfaceC1749520vWF;

/* loaded from: classes29.dex */
public final class GroupMemberTagCallbackChain implements InterfaceC1749520vWF {
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    @Override // X.InterfaceC1749520vWF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1749500vWD r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$1
            if (r0 == 0) goto Lb9
            r6 = r13
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$1 r6 = (com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb9
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 1
            if (r0 == 0) goto L48
            if (r0 != r7) goto Lc0
            java.lang.Object r4 = r6.L$1
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams r4 = (com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams) r4
            java.lang.Object r3 = r6.L$0
            X.0Ehf r3 = (X.C375840Ehf) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            boolean r0 = r4.LJIIJJI
            if (r0 == 0) goto L45
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager.LIZ
            java.lang.String r2 = r4.LIZIZ
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.internal.ALambdaS210S1100000_34 r1 = new kotlin.jvm.internal.ALambdaS210S1100000_34
            r0 = 7
            r1.<init>(r2, r3, r0)
            com.bytedance.ies.popviewmanager.utils.CommonUtilsKt.LIZ(r1)
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.System.currentTimeMillis()
            X.0Ehf r3 = new X.0Ehf
            r2 = 0
            r3.<init>(r2)
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams r4 = r12.LIZIZ
            X.0vVl r10 = r12.LIZJ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$ResultType r1 = r4.LJIIIIZZ
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams$ResultType r0 = com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams.ResultType.MEMBER
            if (r1 != r0) goto L8d
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember> r1 = r10.LIZIZ
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3.LIZ = r1
            java.util.Iterator r9 = r1.iterator()
        L6b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r8 = r9.next()
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r8 = (com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) r8
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.bd.im.model.group.tag.UserTagModel>> r1 = r10.LIZJ
            java.lang.String r0 = r8.getSecUid()
            if (r0 != 0) goto L81
            java.lang.String r0 = ""
        L81:
            java.lang.Object r0 = r1.get(r0)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L6b
            r8.setTagModelMap(r0)
            goto L6b
        L8d:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.bd.im.model.group.tag.UserTagModel>> r1 = r3.LIZIZ
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.bd.im.model.group.tag.UserTagModel>> r0 = r10.LIZJ
            r1.putAll(r0)
        L94:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams r0 = r12.LIZIZ
            boolean r0 = r0.LJIIJ
            if (r0 == 0) goto Lb0
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$3 r0 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$3
            r0.<init>(r4, r3, r2)
            r6.L$0 = r3
            r6.L$1 = r4
            r6.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r0 != r5) goto L2a
            return r5
        Lb0:
            X.0EhZ r0 = r4.LJIIIZ
            if (r0 == 0) goto L2a
            r0.LIZ(r3)
            goto L2a
        Lb9:
            com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$1 r6 = new com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain$process$1
            r6.<init>(r11, r13)
            goto L12
        Lc0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagCallbackChain.LIZ(X.0vWD, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
