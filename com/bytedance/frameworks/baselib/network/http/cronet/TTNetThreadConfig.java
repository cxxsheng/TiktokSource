package com.bytedance.frameworks.baselib.network.http.cronet;

/* loaded from: classes36.dex */
public final class TTNetThreadConfig {
    public ThreadType LIZ;
    public int LIZIZ = 20;
    public int LIZJ;

    /* loaded from: classes41.dex */
    public enum ThreadStackInitReason {
        CALLED_MULIT_TIMES,
        PROCESS_NAME_NULL,
        TNC_DISABLED,
        CRASH_HAPPENED,
        OPT_EFFECTIVE,
        FALLBACK_FIX,
        HAS_EXCEPTION
    }

    public enum ThreadType {
        INIT_THREAD,
        NETWORK_THREAD,
        FILE_THREAD,
        THREAD_POOL_SERVICE_THREAD,
        WORKER_THREAD
    }
}
