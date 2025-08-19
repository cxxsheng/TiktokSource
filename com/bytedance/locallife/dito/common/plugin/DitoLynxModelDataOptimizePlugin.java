package com.bytedance.locallife.dito.common.plugin;

import X.AbstractC1913470zmg;
import X.C1906210zay;
import X.C1916040zqp;
import Y.AObjectS174S0100000_37;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoLynxModelDataOptimizePlugin extends AbsDitoPlugin {
    public final List<C1906210zay> d = new ArrayList();
    public final AbstractC1913470zmg e;

    public DitoLynxModelDataOptimizePlugin() {
        Dito dito = Dito.LIZ;
        this.e = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final void LIZJ(final DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        super.LIZJ(ditoViewModel);
        ditoViewModel.g.LJJLIIIJJI().observeForever(new Observer<C1916040zqp>() { // from class: X.0zbf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AbstractC1913470zmg abstractC1913470zmg = this.a.e;
                if (abstractC1913470zmg != null && abstractC1913470zmg.LIZ("lynx_model_decode_cost") && !((ArrayList) this.a.d).isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll((ConcurrentHashMap) ditoViewModel.D.getValue());
                    Iterator it = ((ArrayList) this.a.d).iterator();
                    long jLIZLLL = 0;
                    long jLIZ = 0;
                    while (it.hasNext()) {
                        C1906210zay c1906210zay = (C1906210zay) it.next();
                        jLIZLLL += c1906210zay.LIZLLL();
                        jLIZ += c1906210zay.LIZ();
                    }
                    linkedHashMap.put("total_stringify_cost", Long.valueOf(jLIZLLL));
                    linkedHashMap.put("total_decode_cost", Long.valueOf(jLIZ));
                    linkedHashMap.put("total_cost", Long.valueOf(jLIZLLL + jLIZ));
                    linkedHashMap.put("count", Integer.valueOf(((ArrayList) this.a.d).size()));
                    List<C1906210zay> list = this.a.d;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        C1906210zay c1906210zay2 = (C1906210zay) it2.next();
                        arrayList.add(TuplesKt.to(c1906210zay2.LIZIZ(), c1906210zay2));
                    }
                    linkedHashMap.put("details", MapsKt__MapsKt.toMap(arrayList));
                    AbstractC1913470zmg abstractC1913470zmg2 = this.a.e;
                    int i = C1912220zkf.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it3 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        String string = null;
                        if (!it3.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (!(value instanceof Map) && !(value instanceof List)) {
                            if (value != null) {
                                string = value.toString();
                            }
                            linkedHashMap2.put(key, string);
                        } else {
                            Dito dito = Dito.LIZ;
                            linkedHashMap2.put(key, GsonProtectorUtils.toJson(Dito.LIZIZ(), value));
                        }
                    }
                    abstractC1913470zmg2.LJIIIZ("lynx_model_decode_cost", linkedHashMap2, null, ditoViewModel);
                }
                ditoViewModel.g.LJJLIIIJJI().removeObserver(this);
            }
        });
        ditoViewModel.g.LJJLJ(0, "LYNX_DATA_DECODE_ACTION").observeForever(new AObjectS174S0100000_37(this, 18));
    }
}
