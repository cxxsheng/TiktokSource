package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C2332321GBf;
import X.C2332351GBi;
import X.C2332391GBm;
import com.bytedance.pia.core.worker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrefetchPlugin extends AbstractC2332661GCn {
    public final C2332321GBf LIZJ;
    public C2332351GBi LIZLLL;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "prefetch";
    }

    @Override // X.AbstractC2332661GCn, X.C1FSC
    public final void release() {
        Worker worker;
        C2332351GBi c2332351GBi = this.LIZLLL;
        if (c2332351GBi != null && (worker = c2332351GBi.LIZIZ) != null) {
            worker.LJII(null);
        }
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        C2332321GBf c2332321GBf = this.LIZJ;
        C2332391GBm runtime = this.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(runtime, "runtime");
        this.LIZLLL = new C2332351GBi(runtime, c2332321GBf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchPlugin(C2332391GBm runtime, C2332321GBf manifest) {
        super(runtime);
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        this.LIZJ = manifest;
    }
}
