package com.bytedance.jedi.ext.adapter.internal;

import X.C0D52;
import X.C0DWB;
import X.C0DWC;
import X.C0DWD;
import X.C0DWF;
import X.C0DWI;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediViewHolderProxyManager {
    public static final C0DWD LJ = new C0DWD();
    public final Lifecycle LIZ;
    public C0DWC LIZIZ;
    public C0DWB LIZJ;
    public final CopyOnWriteArraySet<C0DWI> LIZLLL;

    public final void LIZ(JediViewHolderProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ.removeObserver(proxy);
        int i = C0DWF.LIZ[this.LIZ.getCurrentState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 4 || i == 5) {
                    proxy.onStop();
                    proxy.onDestroy();
                }
            } else {
                proxy.onDestroy();
            }
        } else if (!proxy.e) {
            proxy.onDestroy();
        }
        this.LIZLLL.remove(proxy);
    }

    public JediViewHolderProxyManager(Lifecycle parentLifecycle, C0D52 host) {
        Intrinsics.checkNotNullParameter(parentLifecycle, "parentLifecycle");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = parentLifecycle;
        host.e.add(new Function0<Unit>() { // from class: com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyManager.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                JediViewHolderProxyManager.this.getClass();
                C0DWC c0dwc = JediViewHolderProxyManager.this.LIZIZ;
                if (c0dwc != null && ((ArrayList) c0dwc.LIZ).size() != 0) {
                    ((ArrayList) c0dwc.LIZ).clear();
                }
                C0DWB c0dwb = JediViewHolderProxyManager.this.LIZJ;
                if (c0dwb != null) {
                    c0dwb.LIZ();
                }
                return Unit.INSTANCE;
            }
        });
        this.LIZLLL = new CopyOnWriteArraySet<>();
    }
}
