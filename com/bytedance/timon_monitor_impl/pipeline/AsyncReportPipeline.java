package com.bytedance.timon_monitor_impl.pipeline;

import X.HandlerThreadC1247410iSO;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes21.dex */
public final class AsyncReportPipeline extends TimonPipeline {
    public static boolean LIZ;
    public static final AsyncReportPipeline LIZIZ = new AsyncReportPipeline();

    public AsyncReportPipeline() {
        super("AsyncReportPipeline");
    }

    /* renamed from: com.bytedance.timon_monitor_impl.pipeline.AsyncReportPipeline$postInvoke$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ TimonEntity a;

        public AnonymousClass1(TimonEntity timonEntity) {
            this.a = timonEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AsyncReportPipeline.LIZIZ.traverseSystem("pipeline_root", new ALambdaS911S0100000_27(this, 18));
        }
    }

    /* renamed from: com.bytedance.timon_monitor_impl.pipeline.AsyncReportPipeline$preInvoke$1, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC2429771 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ TimonEntity a;

        public RunnableC2429771(TimonEntity timonEntity) {
            this.a = timonEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AsyncReportPipeline.LIZIZ.traverseSystem("pipeline_root", new ALambdaS911S0100000_27(this, 19));
        }
    }

    @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        if (LIZ) {
            return true;
        }
        HandlerThreadC1247410iSO.LJ().post(new AnonymousClass1(timonEntity));
        return true;
    }

    @Override // com.bytedance.timonbase.pipeline.TimonPipeline, com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        if (LIZ) {
            return true;
        }
        HandlerThreadC1247410iSO.LJ().post(new RunnableC2429771(timonEntity));
        return true;
    }
}
