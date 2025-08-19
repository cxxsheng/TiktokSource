package com.ss.android.ugc.aweme.localize.core.recovery;

import X.C376790EjC;
import X.InterfaceC377340Ek5;
import androidx.core.view.MotionEventCompat;
import com.bytedance.keva.Keva;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery$tryReset$4$1", f = "LocalizeRecovery.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$tryReset$4$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $currentTableVersion;
    public final /* synthetic */ String $table;
    public final /* synthetic */ String $tableDeleteVersion;
    public int label;
    public final /* synthetic */ LocalizeRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRecovery$tryReset$4$1(String str, String str2, String str3, LocalizeRecovery localizeRecovery, Continuation<? super LocalizeRecovery$tryReset$4$1> continuation) {
        super(1, continuation);
        this.$table = str;
        this.$currentTableVersion = str2;
        this.$tableDeleteVersion = str3;
        this.this$0 = localizeRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LocalizeRecovery$tryReset$4$1(this.$table, this.$currentTableVersion, this.$tableDeleteVersion, this.this$0, continuation);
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
            sb.append("data_reset, delete table ");
            sb.append(this.$table);
            sb.append(", version ");
            sb.append(this.$currentTableVersion);
            sb.append(" -> ");
            sb.append(this.$tableDeleteVersion);
            LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
            LocalizeRecovery localizeRecovery = this.this$0;
            String str = this.$table;
            this.label = 1;
            obj = LocalizeRecovery.LIZIZ(localizeRecovery, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            String table = this.$table;
            String version = this.$tableDeleteVersion;
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(version, "version");
            Keva kevaLIZ = C376790EjC.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delete_");
            sb2.append(table);
            sb2.append("_version");
            kevaLIZ.storeString(StringBuilderCache.release(sb2), version);
        }
        return Unit.INSTANCE;
    }
}
