package com.ss.android.ugc.aweme.localize.core.recovery;

import X.C376790EjC;
import X.InterfaceC377340Ek5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$tryReset$2", f = "LocalizeRecovery.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$tryReset$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $currentDbDeleteVersion;
    public final /* synthetic */ String $dbDeleteVersion;
    public int label;
    public final /* synthetic */ LocalizeRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRecovery$tryReset$2(String str, String str2, LocalizeRecovery localizeRecovery, Continuation<? super LocalizeRecovery$tryReset$2> continuation) {
        super(1, continuation);
        this.$currentDbDeleteVersion = str;
        this.$dbDeleteVersion = str2;
        this.this$0 = localizeRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LocalizeRecovery$tryReset$2(this.$currentDbDeleteVersion, this.$dbDeleteVersion, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data_reset, delete database, version ");
            sb.append(this.$currentDbDeleteVersion);
            sb.append(" -> ");
            sb.append(this.$dbDeleteVersion);
            LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
            LocalizeRecovery localizeRecovery = this.this$0;
            this.label = 1;
            localizeRecovery.getClass();
            if (LocalizeRecovery.LIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String version = this.$dbDeleteVersion;
        Intrinsics.checkNotNullParameter(version, "version");
        C376790EjC.LIZ().storeString("delete_db_version", version);
        return Unit.INSTANCE;
    }
}
