package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.core.DanmakuEngine;
import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$updateConfig$$inlined$suspendRunOnDriverThread$1", f = "DanmakuEngine.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuEngine$updateConfig$$inlined$suspendRunOnDriverThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuConfig $newConfig$inlined;
    public final /* synthetic */ DanmakuConfig $oldConfig$inlined;
    public int label;
    public final /* synthetic */ DanmakuEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuEngine$updateConfig$$inlined$suspendRunOnDriverThread$1(Continuation continuation, DanmakuEngine danmakuEngine, DanmakuConfig danmakuConfig, DanmakuConfig danmakuConfig2) {
        super(2, continuation);
        this.this$0 = danmakuEngine;
        this.$oldConfig$inlined = danmakuConfig;
        this.$newConfig$inlined = danmakuConfig2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuEngine$updateConfig$$inlined$suspendRunOnDriverThread$1(continuation, this.this$0, this.$oldConfig$inlined, this.$newConfig$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.this$0.getRetainer().updateConfig(this.$oldConfig$inlined, this.$newConfig$inlined);
            if (this.this$0.getPlayer().playBackState().getValue().compareTo(IDanmakuPlayback.State.Started) >= 0) {
                if (this.this$0.getRetainer().isDirty()) {
                    DanmakuEngine danmakuEngine = this.this$0;
                    danmakuEngine.reTypesetting = true;
                    danmakuEngine.getRetainer().clearDirtyFlag();
                    if (!this.this$0.getRunningDanmakus().isEmpty()) {
                        Job preparingJob = this.this$0.getPreparingJob();
                        if (preparingJob != null) {
                            this.label = 1;
                            if (JobKt.cancelAndJoin(preparingJob, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    this.this$0.reTypesetting = false;
                } else if (this.$oldConfig$inlined.getAlpha() != this.$newConfig$inlined.getAlpha() && this.this$0.isPauseOrIdle()) {
                    DanmakuEngine danmakuEngine2 = this.this$0;
                    danmakuEngine2.processRunningDanmakus(danmakuEngine2.getTimer().getDanmakuTime());
                }
            }
            return Unit.INSTANCE;
        }
        DanmakuTime danmakuTime = this.this$0.getPlayer().danmakuTime();
        long playTime = danmakuTime.getPlayTime();
        DanmakuEngine danmakuEngine3 = this.this$0;
        danmakuEngine3.preparedRange = new DanmakuEngine.PreparedRange(playTime, 1 + playTime, danmakuEngine3.getRePlayCount());
        this.this$0.preparedDanmakus.clear();
        IDanmakuLayer.DefaultImpls.resetBound$default(this.this$0.getRetainer(), null, 1, null);
        this.this$0.getRunningDanmakus().addAll(this.this$0.hideDanmakus);
        this.this$0.hideDanmakus.clear();
        this.this$0.getRetainer().reTypeset(this.this$0.getRunningDanmakus(), this.this$0.hideDanmakus, danmakuTime);
        if (this.this$0.isPauseOrIdle()) {
            this.this$0.processRunningDanmakus(danmakuTime);
        }
        this.this$0.reTypesetting = false;
        return Unit.INSTANCE;
    }
}
