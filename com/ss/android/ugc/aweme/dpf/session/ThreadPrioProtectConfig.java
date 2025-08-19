package com.ss.android.ugc.aweme.dpf.session;

import X.C554701zC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("thread_prio_protect_config")
/* loaded from: classes21.dex */
public final class ThreadPrioProtectConfig {
    public static final JsonObject LIZ = new JsonObject();

    @Group("debug")
    public static final JsonObject LIZIZ = C554701zC.LIZ(new Gson(), "{\n    \"on_search_slide_start#on_live_slide_start\": {\n      \"thread_config\": \"HeapTaskDaemon,4,19;Jit thread pool,4,19;LegoHandler,4,19;NitaThreadForLi,4,19;AsyncInflateHan,4,19\"    },\n    \"on_search_slide_stop#on_live_slide_stop\": {\n      \"thread_config\": \"HeapTaskDaemon,-20,0;Jit thread pool,-20,0;LegoHandler,-20,0;NitaThreadForLi,0,19;AsyncInflateHan,0,19\"    }\n}");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(579));
}
