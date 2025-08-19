package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.AbstractC1138030fby;
import X.C112J;
import X.C856600XcF;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushHighPopViewTask extends AbstractC1138030fby {
    public static final Companion Companion = new Companion();
    public static AtomicLong idGenerator = new AtomicLong(0);
    public String id;

    public static final class Companion {
    }

    public final String getId() {
        return this.id;
    }

    @Override // X.AbstractC1138030fby, X.AbstractC19821912aE
    public void dismiss() {
        InnerPushTriggerManager.INSTANCE.dismiss(this.id);
    }

    public InnerPushHighPopViewTask() {
        this.id = "";
        this.id = String.valueOf(idGenerator.incrementAndGet());
    }

    @Override // X.InterfaceC19820312Zy
    public void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        InnerPushLog2.i(InnerPushModuleTag.MILESTONE, "InnerPushHighPopViewTask showPopView", null);
        InnerPushTriggerManager.INSTANCE.show(true, this.id, wrapper);
    }
}
