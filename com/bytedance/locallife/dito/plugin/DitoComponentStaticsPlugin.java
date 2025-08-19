package com.bytedance.locallife.dito.plugin;

import X.AbstractC1913470zmg;
import X.C1909570zgO;
import X.C1910330zhc;
import X.C1913540zmn;
import X.C1913680zn1;
import X.C1916390zrO;
import Y.AObserverS259S0100000_29;
import Y.AObserverS267S0100000_37;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes32.dex */
public final class DitoComponentStaticsPlugin extends AbsDitoPlugin {
    public final ConcurrentHashMap<String, C1913680zn1> d = new ConcurrentHashMap<>();
    public final AbstractC1913470zmg e;
    public final ArrayList<C1913680zn1> f;
    public final WeakHashMap<View, View.OnLayoutChangeListener> g;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "DitoComponentStatsPlugin";
    }

    public DitoComponentStaticsPlugin() {
        Dito dito = Dito.LIZ;
        this.e = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
        this.f = new ArrayList<>();
        this.g = new WeakHashMap<>();
    }

    public final void LJIIIZ() {
        C1913680zn1 c1913680zn1PutIfAbsent;
        Iterator it = ((LinkedHashMap) LJI().q).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((CopyOnWriteArrayList) it.next()).iterator();
            while (it2.hasNext()) {
                BaseDitoModel baseDitoModel = (BaseDitoModel) it2.next();
                C1910330zhc c1910330zhc = baseDitoModel.LIZIZ;
                String str = c1910330zhc.LIZIZ;
                DitoNode ditoNode = c1910330zhc.LIZ;
                if (ditoNode != null) {
                    ConcurrentHashMap<String, C1913680zn1> concurrentHashMap = this.d;
                    C1913680zn1 c1913680zn1LIZ = concurrentHashMap.get(str);
                    if (c1913680zn1LIZ == null && (c1913680zn1PutIfAbsent = concurrentHashMap.putIfAbsent(str, (c1913680zn1LIZ = C1913540zmn.LIZ(str, ditoNode)))) != null) {
                        c1913680zn1LIZ = c1913680zn1PutIfAbsent;
                    }
                    C1913680zn1 c1913680zn1 = c1913680zn1LIZ;
                    c1913680zn1.LJIIJ = baseDitoModel.LJI;
                    String str2 = c1913680zn1.LJFF;
                    if (str2 == null || str2.length() == 0) {
                        C1910330zhc c1910330zhc2 = baseDitoModel.LIZIZ;
                        c1910330zhc2.getClass();
                        c1913680zn1.LJFF = C1910330zhc.LJIIIIZZ(c1910330zhc2);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 76));
        LJI().g.LJJ().observeForever(new AObserverS259S0100000_29(this, 9));
        LJI().g.LJJI().observeForever(new AObserverS259S0100000_29(this, 10));
        LJI().g.LJJIJIIJIL().observeForever(new AObserverS259S0100000_29(this, 11));
        LJI().g.LJIIIIZZ().observeForever(new AObserverS267S0100000_37(this, 77));
        LJI().g.LJIILLIIL().observeForever(new AObserverS267S0100000_37(this, 78));
        LJI().g.LJIIIZ().observeForever(new AObserverS267S0100000_37(this, 79));
        LJI().g.LJIJ().observeForever(new AObserverS267S0100000_37(this, 80));
        LJI().g.LJIILIIL().observeForever(new AObserverS267S0100000_37(this, 81));
        LJI().g.LJJIFFI().observeForever(new AObserverS267S0100000_37(this, 73));
        LJI().g.LJJLIIIJL().observeForever(new AObserverS259S0100000_29(this, 7));
        LJI().g.LJIILL().observeForever(new AObserverS267S0100000_37(this, 74));
        LJI().g.LJJLIIIJLJLI().observeForever(new AObserverS259S0100000_29(this, 8));
        LJI().g.LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 75));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIIIZZ(String str, C1909570zgO c1909570zgO) {
        C1913680zn1 c1913680zn1PutIfAbsent;
        BaseDitoModel<?> baseDitoModel = c1909570zgO.LIZIZ;
        if (baseDitoModel != null) {
            String str2 = baseDitoModel.LIZIZ.LIZIZ;
            DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
            if (str2 != null && ditoNode != null) {
                ConcurrentHashMap<String, C1913680zn1> concurrentHashMap = this.d;
                C1913680zn1 c1913680zn1LIZ = concurrentHashMap.get(str2);
                if (c1913680zn1LIZ == null && (c1913680zn1PutIfAbsent = concurrentHashMap.putIfAbsent(str2, (c1913680zn1LIZ = C1913540zmn.LIZ(str2, ditoNode)))) != null) {
                    c1913680zn1LIZ = c1913680zn1PutIfAbsent;
                }
                C1913680zn1 c1913680zn1 = c1913680zn1LIZ;
                c1913680zn1.LJIIJ = baseDitoModel.LJI;
                switch (str.hashCode()) {
                    case -1340461439:
                        if (str.equals("component_complete_show")) {
                            c1913680zn1.LIZ(DitoComponentStage.COMPLETE_SHOW);
                            break;
                        }
                        break;
                    case -473484236:
                        if (str.equals("component_pause")) {
                            c1913680zn1.LIZIZ();
                            break;
                        }
                        break;
                    case 522936746:
                        if (str.equals("component_bind_data")) {
                            c1913680zn1.LIZ(DitoComponentStage.BIND_DATA);
                            break;
                        }
                        break;
                    case 1370295551:
                        if (str.equals("component_show")) {
                            if (c1913680zn1.LIZ == null) {
                                c1913680zn1.LIZ = Long.valueOf(SystemClock.uptimeMillis());
                            }
                            c1913680zn1.LIZ(DitoComponentStage.WILL_SHOW);
                            break;
                        }
                        break;
                }
                return;
            }
        }
        C1916390zrO.LIZ.w("DitoCompStatsPlugin", "invalid base dito model or node tag.");
    }
}
