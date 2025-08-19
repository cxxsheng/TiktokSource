package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$checkTimePreConnect$2", f = "PreConnectService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectHandler$checkTimePreConnect$2 extends SuspendLambda implements Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public PreConnectHandler$checkTimePreConnect$2(Continuation<? super PreConnectHandler$checkTimePreConnect$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreConnectHandler$checkTimePreConnect$2 preConnectHandler$checkTimePreConnect$2 = new PreConnectHandler$checkTimePreConnect$2(continuation);
        preConnectHandler$checkTimePreConnect$2.L$0 = obj;
        return preConnectHandler$checkTimePreConnect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HashMap<String, C0GBZ> map, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap map = (HashMap) this.L$0;
            for (String str : map.keySet()) {
                C0GBZ c0gbz = (C0GBZ) map.get(str);
                if (c0gbz != null) {
                    if (c0gbz.LIZIZ() == 0 && c0gbz.LIZIZ > 0 && System.currentTimeMillis() - c0gbz.LIZJ >= c0gbz.LIZIZ) {
                        c0gbz.LIZIZ = 0L;
                    }
                    if (!c0gbz.LIZJ()) {
                        map.remove(str);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("连接状态检查 url:");
                    sb.append(str);
                    sb.append("; need_close:");
                    sb.append(!c0gbz.LIZJ());
                    sb.append(",count:");
                    sb.append(c0gbz.LIZIZ());
                    sb.append(",duration:");
                    sb.append(c0gbz.LIZ());
                    PreConnectServiceKt.LIZ(StringBuilderCache.release(sb));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
