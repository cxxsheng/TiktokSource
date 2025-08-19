package com.bytedance.nita;

import X.InterfaceC2305591F6k;
import android.content.Context;
import android.os.Handler;
import com.bytedance.nita.api.INitaMonitor;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes47.dex */
public interface INitaConfigService {
    boolean disablePreCreate();

    Map<String, Object> getConfigMap();

    Context getContext();

    Boolean getDebug();

    boolean getForceAutoClear();

    Handler getInflateHandler();

    INitaMonitor getNitaMonitor();

    InterfaceC2305591F6k getViewTagInterceptor();

    Executor getWorkers();

    int isOpt();
}
