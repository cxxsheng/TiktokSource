package com.ss.android.ugc.aweme.im.sdk.group.utils;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil$appendGroupMemberActiveInfo$1", f = "MemberListUtil.kt", i = {0}, l = {268}, m = "invokeSuspend", n = {"responseList"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MemberListUtil$appendGroupMemberActiveInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $callback;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ List<IMMember> $memberList;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MemberListUtil$appendGroupMemberActiveInfo$1(List<? extends IMMember> list, Function0<Unit> function0, String str, Continuation<? super MemberListUtil$appendGroupMemberActiveInfo$1> continuation) {
        super(2, continuation);
        this.$memberList = list;
        this.$callback = function0;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberListUtil$appendGroupMemberActiveInfo$1(this.$memberList, this.$callback, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0018, code lost:
    
        if (r2 != r5) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030 A[PHI: r6 r9
      0x0030: PHI (r6v3 java.util.List) = (r6v0 java.util.List), (r6v4 java.util.List) binds: [B:31:0x00dd, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r9v1 long) = (r9v0 long), (r9v3 long) binds: [B:31:0x00dd, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil$appendGroupMemberActiveInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
