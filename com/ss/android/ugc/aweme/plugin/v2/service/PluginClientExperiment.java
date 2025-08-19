package com.ss.android.ugc.aweme.plugin.v2.service;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PluginClientExperiment {
    public final String LIZ;
    public final HashMap<Integer, Integer> LIZIZ;
    public final List<Integer> LIZJ;
    public final Keva LIZLLL;
    public final Lazy LJ;

    public final int LIZ() {
        return ((Number) this.LJ.getValue()).intValue();
    }

    public PluginClientExperiment(String name, Map<Integer, Integer> groupId2groupsRatio) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(groupId2groupsRatio, "groupId2groupsRatio");
        this.LIZ = name;
        HashMap<Integer, Integer> map = new HashMap<>();
        this.LIZIZ = map;
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("PluginClientExperimentKevaRepo", 1);
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.plugin.v2.service.PluginClientExperiment$currentGroup$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                PluginClientExperiment pluginClientExperiment = this.this$0;
                if (!pluginClientExperiment.LIZIZ.isEmpty()) {
                    int iNextInt = pluginClientExperiment.LIZLLL.getInt(pluginClientExperiment.LIZ, -1);
                    if (iNextInt == -1) {
                        iNextInt = new SecureRandom().nextInt(1000);
                        pluginClientExperiment.LIZLLL.storeInt(pluginClientExperiment.LIZ, iNextInt);
                    }
                    for (Number number : pluginClientExperiment.LIZJ) {
                        if (iNextInt < number.intValue()) {
                            Integer num = pluginClientExperiment.LIZIZ.get(Integer.valueOf(number.intValue()));
                            Intrinsics.checkNotNull(num);
                            return Integer.valueOf(num.intValue());
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                throw new RuntimeException("Internal Error. Call `currentGroup` before `buildThresholdMap`");
            }
        });
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : groupId2groupsRatio.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if (iIntValue2 > 0) {
                i += iIntValue2;
                map.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
            }
        }
        Set<Integer> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        this.LIZJ = CollectionsKt___CollectionsKt.sorted(setKeySet);
    }
}
