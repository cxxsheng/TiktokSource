package com.bytedance.common.jato.boost.sched;

import android.app.Application;
import java.util.concurrent.ExecutorService;

/* loaded from: classes43.dex */
public class AbsPriorityManager {
    public static int sVersion;

    public static void resetRenderThread() {
        int i = sVersion;
        if (i == 1) {
            PriorityManager.resetRenderThread();
        } else {
            if (i != 2) {
                return;
            }
            PriorityManagerV2.resetRenderThread();
        }
    }

    public static void resetPriority() {
        int i = sVersion;
        if (i == 1) {
            PriorityManager.resetPriority();
        } else {
            if (i != 2) {
                return;
            }
            PriorityManagerV2.resetPriority();
        }
    }

    public static void setVersion(int i) {
        if (sVersion == 0) {
            sVersion = i;
        }
    }

    public static void resetPriority(int i) {
        int i2 = sVersion;
        if (i2 == 1) {
            PriorityManager.resetPriority(i);
        } else {
            if (i2 != 2) {
                return;
            }
            PriorityManagerV2.resetPriority(i);
        }
    }

    public static void setPriority(int i) {
        int i2 = sVersion;
        if (i2 == 1) {
            PriorityManager.setPriority(i);
        } else {
            if (i2 != 2) {
                return;
            }
            PriorityManagerV2.setPriority(i);
        }
    }

    public static void init(boolean z, boolean z2) {
        int i = sVersion;
        if (i != 1 && i == 2) {
            PriorityManagerV2.init(z, z2);
        }
    }

    public static void setPriority(int i, int i2) {
        int i3 = sVersion;
        if (i3 == 1) {
            PriorityManager.setPriority(i, i2);
        } else {
            if (i3 != 2) {
                return;
            }
            PriorityManagerV2.setPriority(i, i2);
        }
    }

    public static void promoteRenderThread(Application application, ExecutorService executorService, int i) {
        int i2 = sVersion;
        if (i2 == 1) {
            PriorityManager.promoteRenderThread(application, executorService, i);
        } else {
            if (i2 != 2) {
                return;
            }
            PriorityManagerV2.promoteRenderThread(application, i);
        }
    }
}
