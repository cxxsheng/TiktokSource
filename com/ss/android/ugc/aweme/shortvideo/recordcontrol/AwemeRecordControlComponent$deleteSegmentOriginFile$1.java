package com.ss.android.ugc.aweme.shortvideo.recordcontrol;

import X.C1339120kqJ;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS14S1110000_16;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent$deleteSegmentOriginFile$1", f = "AwemeRecordControlComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AwemeRecordControlComponent$deleteSegmentOriginFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TimeSpeedModelExtension $it;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ String $trace;
    public int label;
    public final /* synthetic */ AwemeRecordControlComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeRecordControlComponent$deleteSegmentOriginFile$1(TimeSpeedModelExtension timeSpeedModelExtension, AwemeRecordControlComponent awemeRecordControlComponent, String str, long j, Continuation<? super AwemeRecordControlComponent$deleteSegmentOriginFile$1> continuation) {
        super(2, continuation);
        this.$it = timeSpeedModelExtension;
        this.this$0 = awemeRecordControlComponent;
        this.$trace = str;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeRecordControlComponent$deleteSegmentOriginFile$1(this.$it, this.this$0, this.$trace, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TimeSpeedModelExtension timeSpeedModelExtension = this.$it;
            if (timeSpeedModelExtension != null && (str = timeSpeedModelExtension.recordMp4Path) != null) {
                AwemeRecordControlComponent awemeRecordControlComponent = this.this$0;
                String str2 = this.$trace;
                long j = this.$startTime;
                if (FileUtils.LIZJ(str)) {
                    boolean zLJIJI = FileUtils.LJIJI(str);
                    awemeRecordControlComponent.getClass();
                    CreativeMonitorExperiment.LJII("delete_record_file", new ALambdaS14S1110000_16(str2, false, awemeRecordControlComponent, 0));
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("xmq-removeFile async path=");
                    sb.append(str);
                    sb.append(", ret=");
                    sb.append(zLJIJI);
                    sb.append(", time=");
                    sb.append(System.currentTimeMillis() - j);
                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
