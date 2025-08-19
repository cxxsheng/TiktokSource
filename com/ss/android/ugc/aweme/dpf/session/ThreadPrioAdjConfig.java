package com.ss.android.ugc.aweme.dpf.session;

import X.C554701zC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("thread_prio_adj_config")
/* loaded from: classes21.dex */
public final class ThreadPrioAdjConfig {
    public static final JsonObject LIZ = new JsonObject();

    @Group("debug")
    public static final JsonObject LIZIZ = C554701zC.LIZ(new Gson(), "{\n    \"on_search_slide_start#on_live_slide_start\": {\n      \"thread_config\": \"HeapTaskDaemon,-1,12;Jit thread pool,-1,12;LegoHandler,-1,12;NitaThreadForLi,-1,12;AsyncInflateHan,-1,12\",\n      \"priority\": 10\n    },\n    \"on_search_slide_stop#on_live_slide_stop\": {\n      \"thread_config\": \"HeapTaskDaemon,-1,-10;Jit thread pool,-1,-10;LegoHandler,-1,-10;NitaThreadForLi,-1,10;AsyncInflateHan,-1,10\",\n      \"priority\": 10\n    }\n}");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(577));
}
