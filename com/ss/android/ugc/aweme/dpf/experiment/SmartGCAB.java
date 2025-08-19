package com.ss.android.ugc.aweme.dpf.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.JsonObject;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class SmartGCAB {
    public static final LinkedHashSet<String> LIZ = SetsKt__SetsKt.linkedSetOf("heap_gc_step_config", "heap_gc_type_config", "rs_live_ratio", "system_gc", "clear_interpreter_enable", "heap_gc_cpu_config", "heap_los_exclusion_threshold");

    @ABKey("douyin_heap_smart_gc_adjust_ab")
    public static final class HeapGCAdjustAB {

        @Group(isDefault = true, value = "关")
        public static final JsonObject LIZ = new JsonObject();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(565));
    }
}
