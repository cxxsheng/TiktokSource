package com.bytedance.ies.ugc.nunki.impl.config;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("nunki_trigs")
/* loaded from: classes.dex */
public final class NunkiTriggersMapExperiment {

    @Group(isDefault = true, value = "时机管理器调度配置")
    public static final HashMap<String, ArrayList<String>> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NunkiTriggersMapExperiment$getConfig$2) new Function0<HashMap<String, ArrayList<String>>>() { // from class: com.bytedance.ies.ugc.nunki.impl.config.NunkiTriggersMapExperiment$getConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, ArrayList<String>> invoke() {
            ABManager aBManager = ABManager.getInstance();
            HashMap<String, ArrayList<String>> map = NunkiTriggersMapExperiment.LIZ;
            HashMap<String, ArrayList<String>> map2 = (HashMap) aBManager.getValueSafely(true, "nunki_trigs", 31744, HashMap.class, map);
            if (map2 == null) {
                HashMap<String, ArrayList<String>> map3 = NunkiTriggersMapExperiment.LIZ;
                return map;
            }
            return map2;
        }
    });
}
