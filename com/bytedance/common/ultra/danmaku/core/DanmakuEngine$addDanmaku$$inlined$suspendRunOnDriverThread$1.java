package com.bytedance.common.ultra.danmaku.core;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.ultra.danmaku.core.DanmakuEngine;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$addDanmaku$$inlined$suspendRunOnDriverThread$1", f = "DanmakuEngine.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuEngine$addDanmaku$$inlined$suspendRunOnDriverThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IDanmakuItem $danmaku$inlined;
    public int label;
    public final /* synthetic */ DanmakuEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuEngine$addDanmaku$$inlined$suspendRunOnDriverThread$1(Continuation continuation, IDanmakuItem iDanmakuItem, DanmakuEngine danmakuEngine) {
        super(2, continuation);
        this.$danmaku$inlined = iDanmakuItem;
        this.this$0 = danmakuEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuEngine$addDanmaku$$inlined$suspendRunOnDriverThread$1(continuation, this.$danmaku$inlined, this.this$0);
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
            this.$danmaku$inlined.setPosting(true);
            if (this.this$0.renderDanmakus.isEmpty()) {
                this.this$0.getPlayer().prepareRenderCanvas();
            }
            this.this$0.getDriver().cancelIdle();
            Job preparingJob = this.this$0.getPreparingJob();
            if (preparingJob != null) {
                this.label = 1;
                if (preparingJob.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        long jMin = Math.min(this.this$0.getTimer().getDanmakuTime().getVideoTime(), this.this$0.getDataSource().duration() - 1);
        long jMax = Math.max(r1.minPreparedDuration + jMin, this.this$0.preparedRange.getEnd());
        long jVideoTime2PlayTime = this.this$0.videoTime2PlayTime(jMin);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<IDanmakuItem> it = this.this$0.getRunningDanmakus().iterator();
        while (it.hasNext()) {
            IDanmakuItem next = it.next();
            linkedHashMap.put(Boxing.boxInt(next.getLocator().showLine()), next);
        }
        Iterator<IDanmakuItem> it2 = this.this$0.preparedDanmakus.iterator();
        while (it2.hasNext()) {
            IDanmakuItem next2 = it2.next();
            if (!next2.isVisible() && next2.getLocator().beginTime() < jVideoTime2PlayTime) {
                IDanmakuItem iDanmakuItem = (IDanmakuItem) linkedHashMap.get(Boxing.boxInt(next2.getLocator().showLine()));
                if (iDanmakuItem == null || next2.getLocator().beginTime() > iDanmakuItem.getLocator().beginTime()) {
                    linkedHashMap.put(Boxing.boxInt(next2.getLocator().showLine()), next2);
                }
            } else {
                it2.remove();
            }
        }
        DanmakuEngine danmakuEngine = this.this$0;
        DanmakuEngine.PreparedRange preparedRange = danmakuEngine.preparedRange;
        danmakuEngine.preparedRange = preparedRange.copy(preparedRange.begin, jMin, preparedRange.flag);
        DanmakuEngine danmakuEngine2 = this.this$0;
        danmakuEngine2.setPreparingJob(BuildersKt__Builders_commonKt.launch$default(danmakuEngine2.getPrepareScope(), null, null, new DanmakuEngine$addDanmaku$1$3(this.this$0, jMin, jMax, linkedHashMap, this.$danmaku$inlined, null), 3, null));
        return Unit.INSTANCE;
    }
}
