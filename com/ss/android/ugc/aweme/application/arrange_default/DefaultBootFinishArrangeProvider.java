package com.ss.android.ugc.aweme.application.arrange_default;

import com.ss.android.ugc.aweme.application.AppTask;
import com.ss.android.ugc.aweme.application.BootFinishArrangeProvider;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultBootFinishArrangeProvider implements BootFinishArrangeProvider {
    public static volatile DefaultBootFinishArrangeProvider LIZ;

    public static DefaultBootFinishArrangeProvider LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultBootFinishArrangeProvider.class) {
                if (LIZ == null) {
                    LIZ = new DefaultBootFinishArrangeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1239720iFz
    public final void LIZ() {
    }

    @Override // X.InterfaceC1239730iG0
    public final boolean LIZIZ(AppTask task, List<LegoComponent> tasks) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        return false;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextAfterTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateAfterTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateBeforeTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateEndTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateTasks() {
        return null;
    }
}
