package com.bytedance.locallife.host.tempo;

import X.C1905740zaD;
import X.C1906260zb3;
import X.InterfaceC1909200zfn;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.host.tempo.plugin.DitoTempoPlugin;
import com.bytedance.locallife.host.tempo.plugin.PoiTempoPreloadPlugin;
import com.bytedance.locallife.host.tempo2.plugin.DitoTempo2Plugin;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;

/* loaded from: classes32.dex */
public final class LifeTempoService implements InterfaceC1909200zfn {
    public static final LifeTempoService LIZ = new LifeTempoService();
    public static final C1905740zaD LIZIZ = new C1905740zaD();

    @Override // X.InterfaceC1019070cW6
    public final List<String> LJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(AbilityEnum.TEMPO_SERVICE.getValues());
    }

    @Override // X.InterfaceC1909200zfn
    public final List<AbsDitoPlugin> LJIILIIL() {
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PoiTempoPreloadPlugin(), new DitoTempoPlugin());
        if (PoiTempo2JsonConfig.LIZIZ().LIZJ() == 1) {
            listMutableListOf.add(new DitoTempo2Plugin());
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC1909200zfn
    public final Map<String, C1906260zb3> LJJJIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tempo", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(16), AFLambdaS450S0000000_37.get$arr$(17)));
        if (PoiTempo2JsonConfig.LIZIZ().LIZJ() == 1) {
            linkedHashMap.put("tempo2", new C1906260zb3(AFLambdaS450S0000000_37.get$arr$(18), AFLambdaS450S0000000_37.get$arr$(19)));
        }
        return linkedHashMap;
    }
}
