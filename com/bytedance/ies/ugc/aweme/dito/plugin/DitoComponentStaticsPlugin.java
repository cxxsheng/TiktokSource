package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.AbstractC1913480zmh;
import X.C1909560zgN;
import X.C1910320zhb;
import X.C1913520zml;
import X.C1913670zn0;
import X.C1916670zrq;
import X.C506440Jmp;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class DitoComponentStaticsPlugin extends AbsDitoPlugin {
    public final ConcurrentHashMap<String, C1913670zn0> d = new ConcurrentHashMap<>();
    public final AbstractC1913480zmh e;
    public final ArrayList<C1913670zn0> f;
    public final WeakHashMap<View, View.OnLayoutChangeListener> g;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "DitoComponentStatsPlugin";
    }

    public DitoComponentStaticsPlugin() {
        Dito dito = Dito.LIZ;
        this.e = (AbstractC1913480zmh) Dito.LIZ().LIZ(AbstractC1913480zmh.class);
        this.f = new ArrayList<>();
        this.g = new WeakHashMap<>();
    }

    public final void LJII() {
        C1913670zn0 c1913670zn0PutIfAbsent;
        Iterator it = ((LinkedHashMap) LJ().r).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((CopyOnWriteArrayList) it.next()).iterator();
            while (it2.hasNext()) {
                BaseDitoModel baseDitoModel = (BaseDitoModel) it2.next();
                C1910320zhb c1910320zhb = baseDitoModel.LIZIZ;
                String str = c1910320zhb.LIZIZ;
                DitoNode ditoNode = c1910320zhb.LIZ;
                if (ditoNode != null) {
                    ConcurrentHashMap<String, C1913670zn0> concurrentHashMap = this.d;
                    C1913670zn0 c1913670zn0LIZ = concurrentHashMap.get(str);
                    if (c1913670zn0LIZ == null && (c1913670zn0PutIfAbsent = concurrentHashMap.putIfAbsent(str, (c1913670zn0LIZ = C1913520zml.LIZ(str, ditoNode)))) != null) {
                        c1913670zn0LIZ = c1913670zn0PutIfAbsent;
                    }
                    C1913670zn0 c1913670zn0 = c1913670zn0LIZ;
                    c1913670zn0.LJIIJ = baseDitoModel.LJFF;
                    String str2 = c1913670zn0.LJFF;
                    if (str2 == null || str2.length() == 0) {
                        C1910320zhb c1910320zhb2 = baseDitoModel.LIZIZ;
                        c1910320zhb2.getClass();
                        c1913670zn0.LJFF = C1910320zhb.LJIIJ(c1910320zhb2);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 163)));
        LJ().g.LJJ().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 164)));
        LJ().g.LJJI().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 165)));
        LJ().g.LJJIJIIJIL().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 166)));
        LJ().g.LJIIIIZZ().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 167)));
        LJ().g.LJIILLIIL().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 168)));
        LJ().g.LJIIIZ().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 169)));
        LJ().g.LJIJ().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 170)));
        LJ().g.LJIILIIL().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 171)));
        LJ().g.LJJIFFI().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 158)));
        LJ().g.LJJLIIIJJIZ().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 159)));
        LJ().g.LJIILL().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, BalanceExecutionNormalLow.ID)));
        LJ().g.LJJLIIIJL().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 161)));
        LJ().g.LJJLI().observeForever(new C506440Jmp(new ALambdaS921S0100000_37(this, 162)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJI(String str, C1909560zgN c1909560zgN) {
        C1913670zn0 c1913670zn0PutIfAbsent;
        BaseDitoModel<?> baseDitoModel = c1909560zgN.LIZIZ;
        if (baseDitoModel != null) {
            String str2 = baseDitoModel.LIZIZ.LIZIZ;
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (str2 != null && ditoNode != null) {
                ConcurrentHashMap<String, C1913670zn0> concurrentHashMap = this.d;
                C1913670zn0 c1913670zn0LIZ = concurrentHashMap.get(str2);
                if (c1913670zn0LIZ == null && (c1913670zn0PutIfAbsent = concurrentHashMap.putIfAbsent(str2, (c1913670zn0LIZ = C1913520zml.LIZ(str2, ditoNode)))) != null) {
                    c1913670zn0LIZ = c1913670zn0PutIfAbsent;
                }
                C1913670zn0 c1913670zn0 = c1913670zn0LIZ;
                c1913670zn0.LJIIJ = baseDitoModel.LJFF;
                switch (str.hashCode()) {
                    case -1340461439:
                        if (str.equals("component_complete_show")) {
                            c1913670zn0.LIZ(DitoComponentStage.COMPLETE_SHOW);
                            break;
                        }
                        break;
                    case -473484236:
                        if (str.equals("component_pause")) {
                            c1913670zn0.LIZIZ();
                            break;
                        }
                        break;
                    case 522936746:
                        if (str.equals("component_bind_data")) {
                            c1913670zn0.LIZ(DitoComponentStage.BIND_DATA);
                            break;
                        }
                        break;
                    case 1370295551:
                        if (str.equals("component_show")) {
                            if (c1913670zn0.LIZ == null) {
                                c1913670zn0.LIZ = Long.valueOf(SystemClock.uptimeMillis());
                            }
                            c1913670zn0.LIZ(DitoComponentStage.WILL_SHOW);
                            break;
                        }
                        break;
                }
                return;
            }
        }
        C1916670zrq.LIZ.w("DitoCompStatsPlugin", "invalid base dito model or node tag.");
    }
}
