package com.ss.android.ugc.aweme.video.simcommon;

import X.C1237890iD2;
import X.C1C7B;
import com.ss.android.ugc.playerkit.api.IEngineThreadPoolExecutor;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes21.dex */
public class EngineThreadPoolExecutor implements IEngineThreadPoolExecutor {
    @Override // com.ss.android.ugc.playerkit.api.IEngineThreadPoolExecutor
    public void init() {
        Set<String> set = C1237890iD2.LIZ;
        ThreadPoolExecutor threadPoolExecutorLIZ = C1237890iD2.LIZ();
        if (threadPoolExecutorLIZ != null) {
            ThreadPoolExecutor threadPoolExecutor = C1C7B.LIZ;
            synchronized (C1C7B.class) {
                C1C7B.LIZ = threadPoolExecutorLIZ;
            }
        }
    }
}
