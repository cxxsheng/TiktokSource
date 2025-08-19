package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import android.graphics.Path;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$9", f = "DanmakuMaskCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuMaskCompat$init$9 extends SuspendLambda implements Function3<Path, Boolean, Continuation<? super Path>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;

    public DanmakuMaskCompat$init$9(Continuation<? super DanmakuMaskCompat$init$9> continuation) {
        super(3, continuation);
    }

    public final Object invoke(Path path, boolean z, Continuation<? super Path> continuation) {
        DanmakuMaskCompat$init$9 danmakuMaskCompat$init$9 = new DanmakuMaskCompat$init$9(continuation);
        danmakuMaskCompat$init$9.L$0 = path;
        danmakuMaskCompat$init$9.Z$0 = z;
        return danmakuMaskCompat$init$9.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Path path, Boolean bool, Continuation<? super Path> continuation) {
        return invoke(path, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDanmakuALog verboseALog;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            boolean z = this.Z$0;
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 2 && (verboseALog = danmakuLogInstanceHolder.getVerboseALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("蒙版开关");
                sb.append(z);
                IDanmakuALog.DefaultImpls.log$default(verboseALog, "DanmakuMaskCompat", StringBuilderCache.release(sb), null, 4, null);
            }
            if (!z) {
                return null;
            }
            return obj2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
