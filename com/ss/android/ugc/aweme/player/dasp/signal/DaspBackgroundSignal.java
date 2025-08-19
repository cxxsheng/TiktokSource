package com.ss.android.ugc.aweme.player.dasp.signal;

import X.C138D;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;

/* loaded from: classes36.dex */
public final class DaspBackgroundSignal extends C138D {
    public Disposable LIZIZ;

    @Override // X.C138D
    public final void LIZIZ() {
        if (this.LIZIZ != null) {
            return;
        }
        this.LIZIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 193), 68));
    }
}
