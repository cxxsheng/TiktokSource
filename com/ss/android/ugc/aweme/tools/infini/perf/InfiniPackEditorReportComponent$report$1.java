package com.ss.android.ugc.aweme.tools.infini.perf;

import X.C0TMK;
import X.C500380Jd3;
import X.C747870TFe;
import X.C747920TFj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS8S2400000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.perf.InfiniPackEditorReportComponent$report$1", f = "InfiniPackEditorReportComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniPackEditorReportComponent$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, C747920TFj> $reportDataMap;
    public int label;
    public final /* synthetic */ C747870TFe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPackEditorReportComponent$report$1(C747870TFe c747870TFe, Map<String, C747920TFj> map, Continuation<? super InfiniPackEditorReportComponent$report$1> continuation) {
        super(2, continuation);
        this.this$0 = c747870TFe;
        this.$reportDataMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniPackEditorReportComponent$report$1(this.this$0, this.$reportDataMap, continuation);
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
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            Ref.LongRef longRef3 = new Ref.LongRef();
            Ref.LongRef longRef4 = new Ref.LongRef();
            String strLIZIZ = C0TMK.LIZIZ(this.this$0.getCreationData());
            String creationId = this.this$0.getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            for (Map.Entry<String, C747920TFj> entry : this.$reportDataMap.entrySet()) {
                CreativeMonitorExperiment.LJII("pack_editor_operation_detail_in_session", new ALambdaS902S0100000_18(entry, (Map.Entry<String, C747920TFj>) 728));
                longRef.element += entry.getValue().LIZLLL;
                longRef2.element += entry.getValue().LJ;
                longRef3.element += entry.getValue().LJFF;
                longRef4.element++;
                C747870TFe c747870TFe = this.this$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report | ");
                sb.append(entry);
                c747870TFe.s0(StringBuilderCache.release(sb));
            }
            CreativeMonitorExperiment.LJII("pack_editor_operation_total", new ALambdaS8S2400000_16(longRef, longRef2, longRef3, longRef4, strLIZIZ, creationId, 1));
            this.this$0.s0("reportTotal | size=" + longRef.element + ", duration=" + longRef2.element + ", totalCount=" + longRef3.element + ", groupCount=" + longRef4.element + ", shootWay=" + strLIZIZ + ", creationId=" + creationId);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
