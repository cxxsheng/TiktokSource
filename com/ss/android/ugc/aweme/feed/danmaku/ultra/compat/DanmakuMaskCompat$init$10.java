package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import android.graphics.Path;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Reflection;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$10", f = "DanmakuMaskCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuMaskCompat$init$10 extends SuspendLambda implements Function2<Path, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IDanmakuPlayer $player;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuMaskCompat$init$10(IDanmakuPlayer iDanmakuPlayer, Continuation<? super DanmakuMaskCompat$init$10> continuation) {
        super(2, continuation);
        this.$player = iDanmakuPlayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuMaskCompat$init$10 danmakuMaskCompat$init$10 = new DanmakuMaskCompat$init$10(this.$player, continuation);
        danmakuMaskCompat$init$10.L$0 = obj;
        return danmakuMaskCompat$init$10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Path path, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(path, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDanmakuALog verboseALog;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Path path = (Path) this.L$0;
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 2 && (verboseALog = danmakuLogInstanceHolder.getVerboseALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("蒙版更新: ");
                sb.append(path);
                IDanmakuALog.DefaultImpls.log$default(verboseALog, "DanmakuMaskCompat", StringBuilderCache.release(sb), null, 4, null);
            }
            this.$player.invoke(Reflection.getOrCreateKotlinClass(IDanmakuMask.class), new ALambdaS481S0200000_8(path, this.$player, 51));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
