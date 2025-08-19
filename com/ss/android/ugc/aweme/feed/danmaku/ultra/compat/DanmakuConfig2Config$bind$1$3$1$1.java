package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C848080X8p;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$3$1$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$bind$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuConfig $config;
    public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
    public final /* synthetic */ int $displayWidth;
    public final /* synthetic */ long $timeMills;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$bind$1$3$1$1(IDanmakuPlayer iDanmakuPlayer, DanmakuConfig danmakuConfig, int i, long j, Continuation<? super DanmakuConfig2Config$bind$1$3$1$1> continuation) {
        super(2, continuation);
        this.$danmakuPlayer = iDanmakuPlayer;
        this.$config = danmakuConfig;
        this.$displayWidth = i;
        this.$timeMills = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuConfig2Config$bind$1$3$1$1(this.$danmakuPlayer, this.$config, this.$displayWidth, this.$timeMills, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IDanmakuPlayer iDanmakuPlayer = this.$danmakuPlayer;
            final DanmakuConfig danmakuConfig = this.$config;
            final int i = this.$displayWidth;
            final long j = this.$timeMills;
            iDanmakuPlayer.modifyConfig(new Function1<com.bytedance.common.ultra.danmaku.DanmakuConfig, com.bytedance.common.ultra.danmaku.DanmakuConfig>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$3$1$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ com.bytedance.common.ultra.danmaku.DanmakuConfig invoke(com.bytedance.common.ultra.danmaku.DanmakuConfig danmakuConfig2) {
                    com.bytedance.common.ultra.danmaku.DanmakuConfig it = danmakuConfig2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    float f = C848080X8p.LIZ;
                    return it.copy(it.alpha, it.textColor, it.textSize, it.textStrokeColor, it.textStrokeWidth, it.textLetterSpacing, it.borderWidth, it.borderColor, it.backgroundColor, it.itemMarginStart, it.lineHeight, it.maxHeight, it.hasSpecialLine, it.itemMarginTop, it.itemMarginEnd, it.itemMarginBottom, C848080X8p.LIZIZ(danmakuConfig.LJII.LIZLLL, i, j), it.itemPaddingStart, it.itemPaddingTop, it.itemPaddingEnd, it.itemPaddingBottom, it.itemRadius, it.supportSeamless);
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
