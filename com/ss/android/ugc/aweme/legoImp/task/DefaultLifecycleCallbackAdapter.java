package com.ss.android.ugc.aweme.legoImp.task;

import X.C1259950imc;
import X.C1289400jY7;
import X.C2208591BPi;
import X.C709802j7;
import X.C997103oM;
import android.app.Activity;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultLifecycleCallbackAdapter implements ILifecycleCallbackFlavorAdapter {
    public static volatile DefaultLifecycleCallbackAdapter LIZIZ;

    public static DefaultLifecycleCallbackAdapter LIZ() {
        if (LIZIZ == null) {
            synchronized (DefaultLifecycleCallbackAdapter.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DefaultLifecycleCallbackAdapter();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.ILifecycleCallbackFlavorAdapter
    public final void onActivityCreated(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJII = false;
        c1259950imc.LJ = false;
        C1289400jY7.LIZ();
        if (C709802j7.LIZIZ()) {
            C2208591BPi.LIZIZ.LIZLLL("cancelDelay", "cancel Delay by onActivityCreated");
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILL("not main");
        }
    }
}
