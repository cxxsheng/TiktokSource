package com.ss.android.ugc.aweme.performanceopti.asynccompile;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C0TLQ;
import X.C1FEY;
import X.C748080TFz;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveLocalTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0TLQ) {
                if (next != null) {
                    C0TLQ c0tlq = (C0TLQ) next;
                    C748080TFz.LJIIL(c0tlq.LIZ, true);
                    FileUtils.LJIJ(C1FEY.LJIIJJI);
                    AsyncCompileController.LJII("clear watermark dir new");
                    if (c0tlq.LIZ.isSaveLocal()) {
                        CreativeMonitorExperiment.LJII("download_publish_finish", new ALambdaS902S0100000_18(c0tlq, 70));
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                        return;
                    } else {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.performanceopti.asynccompile.PublishDoneMsg");
    }
}
