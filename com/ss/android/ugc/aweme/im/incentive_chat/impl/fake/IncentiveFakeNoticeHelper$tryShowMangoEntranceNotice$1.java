package com.ss.android.ugc.aweme.im.incentive_chat.impl.fake;

import X.C1855450yH6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1", f = "IncentiveFakeNoticeHelper.kt", i = {1, 2}, l = {56, 57, 70}, m = "invokeSuspend", n = {"conversation", "conversation"}, s = {"L$0", "L$0"})
/* loaded from: classes31.dex */
public final class IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1855450yH6 $config;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ Integer $noticeType;
    public final /* synthetic */ String $scene;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1(String str, Integer num, C1855450yH6 c1855450yH6, String str2, String str3, Continuation<? super IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$noticeType = num;
        this.$config = c1855450yH6;
        this.$enterFrom = str2;
        this.$scene = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1(this.$conversationId, this.$noticeType, this.$config, this.$enterFrom, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0233  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper$tryShowMangoEntranceNotice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
