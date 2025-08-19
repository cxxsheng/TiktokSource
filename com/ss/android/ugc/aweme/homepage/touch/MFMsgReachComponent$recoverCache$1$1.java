package com.ss.android.ugc.aweme.homepage.touch;

import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$recoverCache$1$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MFMsgReachComponent$recoverCache$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MsgReachCacheUtil $cacheUtil;
    public final /* synthetic */ MsgReachHandlerRecord $host;
    public final /* synthetic */ long $start;
    public final /* synthetic */ String $tabId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFMsgReachComponent$recoverCache$1$1(String str, long j, MsgReachCacheUtil msgReachCacheUtil, MsgReachHandlerRecord msgReachHandlerRecord, Continuation<? super MFMsgReachComponent$recoverCache$1$1> continuation) {
        super(2, continuation);
        this.$tabId = str;
        this.$start = j;
        this.$cacheUtil = msgReachCacheUtil;
        this.$host = msgReachHandlerRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFMsgReachComponent$recoverCache$1$1(this.$tabId, this.$start, this.$cacheUtil, this.$host, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f2 A[PHI: r3
      0x01f2: PHI (r3v13 X.0ca3) = (r3v11 X.0ca3), (r3v17 X.0ca3) binds: [B:68:0x01f1, B:37:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$recoverCache$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
