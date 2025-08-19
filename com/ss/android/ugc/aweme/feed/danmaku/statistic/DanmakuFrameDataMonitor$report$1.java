package com.ss.android.ugc.aweme.feed.danmaku.statistic;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuFrameDataMonitor$report$1", f = "DanmakuFrameDataMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DanmakuFrameDataMonitor$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<Long> $reportList;
    public final /* synthetic */ long $sumValue;
    public int label;
    public final /* synthetic */ DanmakuFrameDataMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuFrameDataMonitor$report$1(ArrayList<Long> arrayList, DanmakuFrameDataMonitor danmakuFrameDataMonitor, long j, Continuation<? super DanmakuFrameDataMonitor$report$1> continuation) {
        super(2, continuation);
        this.$reportList = arrayList;
        this.this$0 = danmakuFrameDataMonitor;
        this.$sumValue = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuFrameDataMonitor$report$1(this.$reportList, this.this$0, this.$sumValue, continuation);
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
            int size = this.$reportList.size();
            if (size <= 120) {
                return Unit.INSTANCE;
            }
            this.this$0.LJI = true;
            long j = this.$sumValue / size;
            Iterator<Long> it = this.$reportList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Long next = it.next();
                if (next != null && next.longValue() >= 22) {
                    i++;
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_frame_report", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("frame_num", String.valueOf(size)), TuplesKt.to("average_time", String.valueOf(j)), TuplesKt.to("low_frame_num", String.valueOf(i)), TuplesKt.to("low_frame_ratio", String.valueOf(i / size))), "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuFrameDataMonitor", "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuFrameDataMonitor$report$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            this.this$0.LJI = false;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
