package com.bytedance.im.core.model;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.module.IModuleDepend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PreAsyncInfo {
    public boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public TraceLog LIZLLL;

    public static final class Builder {
        public final PreAsyncInfo LIZ;

        public final PreAsyncInfo LIZ() {
            PreAsyncInfo preAsyncInfo = this.LIZ;
            preAsyncInfo.LIZLLL.LIZIZ(preAsyncInfo.LIZJ, true);
            return this.LIZ;
        }

        public Builder(IModuleDepend moduleDepend) {
            Intrinsics.checkNotNullParameter(moduleDepend, "moduleDepend");
            this.LIZ = new PreAsyncInfo(moduleDepend);
        }

        public final void LIZIZ(String from) {
            Intrinsics.checkNotNullParameter(from, "from");
            PreAsyncInfo preAsyncInfo = this.LIZ;
            preAsyncInfo.getClass();
            preAsyncInfo.LIZJ = from;
        }

        public final void LIZJ(TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            PreAsyncInfo preAsyncInfo = this.LIZ;
            preAsyncInfo.getClass();
            preAsyncInfo.LIZLLL = traceLog;
        }
    }

    public PreAsyncInfo(IModuleDepend moduleDepend) {
        Intrinsics.checkNotNullParameter(moduleDepend, "moduleDepend");
        this.LIZIZ = true;
        this.LIZJ = "";
        this.LIZLLL = new TraceLog(System.currentTimeMillis());
    }
}
