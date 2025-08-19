package com.ss.android.ugc.aweme.tools.live;

import X.InterfaceC694690R6q;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreloadLiveCreateInfoTask implements ITask {
    public final InterfaceC694690R6q a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 1077));
    }

    public PreloadLiveCreateInfoTask(InterfaceC694690R6q liveModule) {
        Intrinsics.checkNotNullParameter(liveModule, "liveModule");
        this.a = liveModule;
    }
}
