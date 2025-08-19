package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0LY7;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.WindowAdaptComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class WindowAdaptComponent extends C1B8J {
    public C0LY7 b = new OnBreakPointChangeListener() { // from class: X.0LY7
        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
        public final void onChange(BreakPointUpdate breakPointUpdate) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
            AnonymousClass0976.LIZ = -1;
            C1B63 c1b63 = this.a.LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                final WindowAdaptComponent windowAdaptComponent = this.a;
                if (!recyclerView.isComputingLayout() && !recyclerView.isAnimating()) {
                    C1B63 c1b632 = windowAdaptComponent.LJIILIIL().getViewContext().LIZ;
                    if (c1b632 != null) {
                        c1b632.LJ();
                        return;
                    }
                    return;
                }
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0LTO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1B63 c1b633 = windowAdaptComponent.LJIILIIL().getViewContext().LIZ;
                        if (c1b633 != null) {
                            c1b633.LJ();
                        }
                    }
                });
            }
        }
    };

    @Override // X.C1B8J
    public final void LJIL() {
        C0LY7 c0ly7 = this.b;
        if (c0ly7 != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJI(c0ly7);
        }
        this.b = null;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0LY7 c0ly7 = this.b;
        if (c0ly7 != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LIZJ(c0ly7);
        }
    }
}
