package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserList$4", f = "IMUserRepository.kt", i = {}, l = {653, 686}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUserList$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<? extends IMUser>, Unit> $callback;
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ Set<String> $pendingSecUidSet;
    public final /* synthetic */ Set<String> $pendingUidSet;
    public final /* synthetic */ ArrayList<IMUser> $result;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$getUserList$4(Set<String> set, Set<String> set2, ArrayList<IMUser> arrayList, UserRequestParam userRequestParam, long j, Function1<? super List<? extends IMUser>, Unit> function1, boolean z, String str, Continuation<? super IMUserRepository$getUserList$4> continuation) {
        super(2, continuation);
        this.$pendingUidSet = set;
        this.$pendingSecUidSet = set2;
        this.$result = arrayList;
        this.$p = userRequestParam;
        this.$startTime = j;
        this.$callback = function1;
        this.$isMainThread = z;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUserList$4(this.$pendingUidSet, this.$pendingSecUidSet, this.$result, this.$p, this.$startTime, this.$callback, this.$isMainThread, this.$currentUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserList$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
