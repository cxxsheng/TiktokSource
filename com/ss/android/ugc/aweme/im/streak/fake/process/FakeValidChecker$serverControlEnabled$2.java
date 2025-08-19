package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C20583015Zh;
import X.InterfaceC20582815Zf;
import com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$2", f = "FakeValidChecker.kt", i = {2, 3}, l = {57, 58, 66, 68, 71}, m = "invokeSuspend", n = {"result", "result"}, s = {"Z$0", "Z$0"})
/* loaded from: classes38.dex */
public final class FakeValidChecker$serverControlEnabled$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cid;
    public final /* synthetic */ CommonFakeStore<Object> $clearStore;
    public final /* synthetic */ long $currentTime;
    public final /* synthetic */ C20583015Zh $lastRequestInfo;
    public final /* synthetic */ List<InterfaceC20582815Zf> $updateListener;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FakeValidChecker$serverControlEnabled$2(String str, C20583015Zh c20583015Zh, CommonFakeStore<Object> commonFakeStore, List<? extends InterfaceC20582815Zf> list, long j, Continuation<? super FakeValidChecker$serverControlEnabled$2> continuation) {
        super(2, continuation);
        this.$cid = str;
        this.$lastRequestInfo = c20583015Zh;
        this.$clearStore = commonFakeStore;
        this.$updateListener = list;
        this.$currentTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FakeValidChecker$serverControlEnabled$2(this.$cid, this.$lastRequestInfo, this.$clearStore, this.$updateListener, this.$currentTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5 A[LOOP:0: B:36:0x00ef->B:38:0x00f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112 A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0cOF] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
