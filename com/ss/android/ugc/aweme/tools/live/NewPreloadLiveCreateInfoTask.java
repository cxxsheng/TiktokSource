package com.ss.android.ugc.aweme.tools.live;

import X.C683960QlT;
import X.InterfaceC694690R6q;
import android.os.Bundle;
import com.ss.android.ugc.aweme.property.ToolOptiRecordLiveTask;
import com.ss.android.ugc.aweme.property.ToolOptiRecordLiveTaskDelayTime;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NewPreloadLiveCreateInfoTask implements ITask {
    public final InterfaceC694690R6q a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        if (ToolOptiRecordLiveTask.LIZ() == 1) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 1075));
        }
        if (ToolOptiRecordLiveTask.LIZ() == 2) {
            InterfaceC694690R6q interfaceC694690R6q = this.a;
            Bundle bundle = new Bundle();
            bundle.putLong("duration", C683960QlT.LIZIZ);
            interfaceC694690R6q.LJIIIZ(bundle);
        }
        if (ToolOptiRecordLiveTask.LIZ() == 3) {
            ThreadExtensionKt.LIZLLL(((Number) ToolOptiRecordLiveTaskDelayTime.LIZ.getValue()).longValue(), new ALambdaS847S0100000_16(this, 1076));
        }
    }

    public NewPreloadLiveCreateInfoTask(InterfaceC694690R6q liveModule) {
        Intrinsics.checkNotNullParameter(liveModule, "liveModule");
        this.a = liveModule;
    }
}
