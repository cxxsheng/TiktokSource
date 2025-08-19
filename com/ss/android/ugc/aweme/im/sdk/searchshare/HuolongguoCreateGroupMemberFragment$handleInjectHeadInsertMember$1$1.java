package com.ss.android.ugc.aweme.im.sdk.searchshare;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1", f = "HuolongguoCreateGroupMemberFragment.kt", i = {0, 0, 0}, l = {212}, m = "invokeSuspend", n = {"$this$launch", "result", "resultMap"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes45.dex */
public final class HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ HuolongguoCreateGroupMemberFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1(HuolongguoCreateGroupMemberFragment huolongguoCreateGroupMemberFragment, Continuation<? super HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1> continuation) {
        super(2, continuation);
        this.this$0 = huolongguoCreateGroupMemberFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1 huolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1 = new HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1(this.this$0, continuation);
        huolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1.L$0 = obj;
        return huolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r7 = r17
            int r0 = r7.label
            r8 = 1
            if (r0 == 0) goto L29
            if (r0 != r8) goto Le9
            java.lang.Object r5 = r7.L$2
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r4 = r7.L$1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r11 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r18)
        L1a:
            kotlin.jvm.internal.ALambdaS282S0300000_8 r2 = new kotlin.jvm.internal.ALambdaS282S0300000_8
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment r1 = r7.this$0
            r0 = 23
            r2.<init>(r1, r4, r5, r0)
            com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt.runOnMain(r11, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r11 = r7.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment r0 = r7.this$0
            java.lang.String r0 = r0.Z
            if (r0 == 0) goto L76
            int r0 = r0.length()
            if (r0 == 0) goto L76
            r0 = 0
        L3d:
            r10 = 10
            r12 = 0
            if (r0 != 0) goto L78
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment r0 = r7.this$0
            java.lang.String r0 = r0.Z
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r1 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJIIJ(r0)
            if (r1 == 0) goto L78
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r10)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L5e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r0 = (com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) r0
            long r0 = r0.getUid()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.add(r0)
            goto L5e
        L76:
            r0 = 1
            goto L3d
        L78:
            r3 = r12
        L79:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment r0 = r7.this$0
            java.util.List<java.lang.String> r0 = r0.f10853Y
            if (r0 == 0) goto L1a
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r2 = r0.iterator()
        L92:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r1 = r2.next()
            if (r3 == 0) goto Laa
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Laa
            boolean r0 = r3.contains(r1)
            if (r0 != 0) goto L92
        Laa:
            r9.add(r1)
            goto L92
        Lae:
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment r3 = r7.this$0
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r10)
            r2.<init>(r0)
            java.util.Iterator r1 = r9.iterator()
        Lbd:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1 r14 = new com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1$2$1
            r14.<init>(r3, r0, r5, r12)
            r15 = 3
            r13 = r12
            r16 = r12
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r11, r12, r13, r14, r15, r16)
            r2.add(r0)
            goto Lbd
        Lda:
            r7.L$0 = r11
            r7.L$1 = r4
            r7.L$2 = r5
            r7.label = r8
            java.lang.Object r0 = kotlinx.coroutines.AwaitKt.awaitAll(r2, r7)
            if (r0 != r6) goto L1a
            return r6
        Le9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
