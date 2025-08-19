package com.bytedance.crash.runtime.assembly;

import X.C1265440ivT;
import X.C1266400ix1;
import X.C1266570ixI;

/* loaded from: classes21.dex */
public class ActivityDataManager {
    public static volatile ActivityDataManager LIZ;

    public static ActivityDataManager getInstance() {
        if (LIZ == null) {
            synchronized (ActivityDataManager.class) {
                if (LIZ == null) {
                    LIZ = new ActivityDataManager();
                }
            }
        }
        return LIZ;
    }

    public String getLastResumeActivity() {
        C1266400ix1 c1266400ix1;
        C1266570ixI c1266570ixI = C1265440ivT.LIZJ().LJFF[2];
        if (c1266570ixI != null && (c1266400ix1 = c1266570ixI.LIZ) != null) {
            return c1266400ix1.LIZ;
        }
        return String.valueOf((char[]) null);
    }
}
