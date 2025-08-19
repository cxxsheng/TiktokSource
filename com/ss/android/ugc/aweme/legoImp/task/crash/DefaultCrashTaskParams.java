package com.ss.android.ugc.aweme.legoImp.task.crash;

import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.task.crash.ICrashTaskParams;

/* loaded from: classes21.dex */
public class DefaultCrashTaskParams implements ICrashTaskParams {
    public static volatile DefaultCrashTaskParams LIZ;

    public static DefaultCrashTaskParams LIZ() {
        if (LIZ == null) {
            synchronized (DefaultCrashTaskParams.class) {
                if (LIZ == null) {
                    LIZ = new DefaultCrashTaskParams();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.lego.task.crash.ICrashTaskParams
    public final WorkType getALogWorkType() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.task.crash.ICrashTaskParams
    public final WorkType getCrashAsyncAttachUserDataWorkType() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.task.crash.ICrashTaskParams
    public final WorkType getCrashAsyncInitWorkType() {
        return WorkType.BACKGROUND;
    }
}
