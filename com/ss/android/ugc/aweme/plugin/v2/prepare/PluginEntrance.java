package com.ss.android.ugc.aweme.plugin.v2.prepare;

import X.C2319491Fk0;
import X.C2319651FkG;
import X.C2319661FkH;
import X.C2320111Fl0;
import X.C457880Hqh;
import X.InterfaceC2319181FjV;
import Y.AConsumerS137S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class PluginEntrance implements IPluginEntrance {
    public static volatile PluginEntrance LJFF;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(791));
    public final String LIZJ = "plugin/call";
    public final ConcurrentHashSet<String> LIZLLL = new ConcurrentHashSet<>();
    public volatile boolean LJ;

    public static PluginEntrance LIZJ() {
        if (LJFF == null) {
            synchronized (PluginEntrance.class) {
                if (LJFF == null) {
                    LJFF = new PluginEntrance();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance
    public final MiraPluginLoadPresenter LIZIZ(LoadStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new MiraPluginLoadPresenter(strategy);
    }

    public final void LJFF(LoadStrategy loadStrategy) {
        boolean z;
        LJ(loadStrategy);
        this.LIZLLL.add(loadStrategy.LIZ);
        if (this.LJ) {
            return;
        }
        synchronized (loadStrategy) {
            if (this.LJ) {
                return;
            }
            if (AppBackgroundSwitchAB.LIZ().subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 187), 41)) != null) {
                z = true;
            } else {
                z = false;
            }
            this.LJ = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
    @Override // com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy r7) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.v2.prepare.PluginEntrance.LIZ(com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy):void");
    }

    public final void LJ(LoadStrategy loadStrategy) {
        ALambdaS934S0100000_50 aLambdaS934S0100000_50;
        if (loadStrategy.LIZJ) {
            PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
            List<String> listLIZ = loadStrategy.LIZ();
            pluginOrderAlgo.getClass();
            PluginOrderAlgo.LJ(listLIZ);
        }
        List<String> listLIZ2 = loadStrategy.LIZ();
        if (!(listLIZ2 instanceof Collection) || !listLIZ2.isEmpty()) {
            Iterator<T> it = listLIZ2.iterator();
            while (it.hasNext()) {
                if (!Mira.LIZIZ((String) it.next())) {
                    for (String str : loadStrategy.LIZ()) {
                        PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
                        PluginStateRegistry.LIZLLL(loadStrategy.LJIILJJIL, str, PluginStateRegistry.Phase.LOAD, loadStrategy.LIZJ);
                    }
                    String str2 = this.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(loadStrategy.LIZLLL);
                    sb.append("] immediately=");
                    sb.append(loadStrategy.LIZJ);
                    sb.append(", updateMethod=");
                    sb.append(loadStrategy.LJ);
                    PluginLogger.LIZLLL(str2, StringBuilderCache.release(sb));
                    List<String> listLIZ3 = loadStrategy.LIZ();
                    if (!(listLIZ3 instanceof Collection) || !listLIZ3.isEmpty()) {
                        Iterator<T> it2 = listLIZ3.iterator();
                        while (it2.hasNext()) {
                            if (!C457880Hqh.LIZ((String) it2.next())) {
                                if (!C2320111Fl0.LJ().LJIIIIZZ) {
                                    String str3 = this.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append('[');
                                    sb2.append(loadStrategy.LIZLLL);
                                    sb2.append("] configuration not yet requested");
                                    PluginLogger.LIZLLL(str3, StringBuilderCache.release(sb2));
                                    InterfaceC2319181FjV interfaceC2319181FjV = loadStrategy.LJFF;
                                    if (interfaceC2319181FjV != null) {
                                        interfaceC2319181FjV.LIZJ(0, loadStrategy.LJI);
                                    }
                                    C2319491Fk0.LIZIZ(false, true);
                                } else {
                                    InterfaceC2319181FjV interfaceC2319181FjV2 = loadStrategy.LJFF;
                                    if (interfaceC2319181FjV2 != null) {
                                        interfaceC2319181FjV2.LIZJ(1, loadStrategy.LJI);
                                    }
                                }
                                List<String> listLIZ4 = loadStrategy.LIZ();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : listLIZ4) {
                                    if (!C457880Hqh.LIZ((String) obj)) {
                                        arrayList.add(obj);
                                    }
                                }
                                String str4 = loadStrategy.LIZLLL;
                                if (loadStrategy.LJFF != null) {
                                    aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(loadStrategy, 186);
                                } else {
                                    aLambdaS934S0100000_50 = null;
                                }
                                new C2319661FkH(arrayList, str4, aLambdaS934S0100000_50, new ALambdaS575S0200000_50(this, loadStrategy, 46), new PluginEntrance$notUpdate$8(loadStrategy), loadStrategy.LJIIIZ).LIZIZ(loadStrategy.LIZJ);
                                return;
                            }
                        }
                    }
                    String str5 = this.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('[');
                    sb3.append(loadStrategy.LIZLLL);
                    sb3.append("] all targets were installed, load it now");
                    PluginLogger.LIZLLL(str5, StringBuilderCache.release(sb3));
                    InterfaceC2319181FjV interfaceC2319181FjV3 = loadStrategy.LJFF;
                    if (interfaceC2319181FjV3 != null) {
                        interfaceC2319181FjV3.LIZJ(7, loadStrategy.LJI);
                    }
                    LIZLLL(loadStrategy, loadStrategy.LIZ());
                    return;
                }
            }
        }
        PluginLogger.LIZLLL(this.LIZJ, "[" + loadStrategy.LIZLLL + "] loadPlugin success: all plugin loaded");
        loadStrategy.LIZLLL(true);
    }

    public final void LJI(LoadStrategy loadStrategy) {
        ALambdaS934S0100000_50 aLambdaS934S0100000_50;
        if (loadStrategy.LIZJ) {
            PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
            List<String> listLIZ = loadStrategy.LIZ();
            pluginOrderAlgo.getClass();
            PluginOrderAlgo.LJ(listLIZ);
        }
        for (String str : loadStrategy.LIZ()) {
            PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
            PluginStateRegistry.LIZLLL(loadStrategy.LJIILJJIL, str, PluginStateRegistry.Phase.LOAD, loadStrategy.LIZJ);
        }
        if (!C2320111Fl0.LJ().LJIIIIZZ) {
            String str2 = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(loadStrategy.LIZLLL);
            sb.append("] configuration not yet requested");
            PluginLogger.LIZLLL(str2, StringBuilderCache.release(sb));
            InterfaceC2319181FjV interfaceC2319181FjV = loadStrategy.LJFF;
            if (interfaceC2319181FjV != null) {
                interfaceC2319181FjV.LIZJ(0, loadStrategy.LJI);
            }
            C2319491Fk0.LIZIZ(false, true);
        } else {
            InterfaceC2319181FjV interfaceC2319181FjV2 = loadStrategy.LJFF;
            if (interfaceC2319181FjV2 != null) {
                interfaceC2319181FjV2.LIZJ(1, loadStrategy.LJI);
            }
        }
        List<String> listLIZ2 = loadStrategy.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZ2) {
            String str3 = (String) obj;
            if (!C2319651FkG.LIZLLL(str3) || C2319651FkG.LJII(str3)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            List<String> listLIZ3 = loadStrategy.LIZ();
            if (!(listLIZ3 instanceof Collection) || !listLIZ3.isEmpty()) {
                Iterator<T> it = listLIZ3.iterator();
                while (it.hasNext()) {
                    if (!Mira.LIZIZ((String) it.next())) {
                        LIZLLL(loadStrategy, loadStrategy.LIZ());
                        return;
                    }
                }
            }
            PluginLogger.LIZLLL(this.LIZJ, "[" + loadStrategy.LIZLLL + "] loadPlugin success: all plugin loaded");
            loadStrategy.LIZLLL(false);
            return;
        }
        String str4 = loadStrategy.LIZLLL;
        if (loadStrategy.LJFF != null) {
            aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(loadStrategy, 188);
        } else {
            aLambdaS934S0100000_50 = null;
        }
        new C2319661FkH(arrayList, str4, aLambdaS934S0100000_50, new ALambdaS575S0200000_50(this, loadStrategy, 47), new PluginEntrance$updateFirst$6(loadStrategy), loadStrategy.LJIIIZ).LIZIZ(loadStrategy.LIZJ);
    }

    public final void LIZLLL(LoadStrategy loadStrategy, List<String> list) {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(loadStrategy.LIZLLL);
        sb.append("] start to load all");
        PluginLogger.LIZLLL(str, StringBuilderCache.release(sb));
        InterfaceC2319181FjV interfaceC2319181FjV = loadStrategy.LJFF;
        boolean z = true;
        if (interfaceC2319181FjV != null) {
            interfaceC2319181FjV.LIZIZ(95);
            Iterator<String> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (!Mira.LIZIZ(next) && !Mira.loadPlugin(next)) {
                    String str2 = this.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(loadStrategy.LIZLLL);
                    sb2.append("] load plugin failed with ui, please search logcat with tag: mira/load");
                    PluginLogger.e(str2, StringBuilderCache.release(sb2));
                    loadStrategy.LIZIZ(-1, next, 202, null);
                    break;
                }
                i++;
                interfaceC2319181FjV.LIZIZ(RangesKt___RangesKt.coerceIn((int) ((5 * i) / list.size()), 0, 5) + 95);
            }
            interfaceC2319181FjV.LIZ(0);
            String str3 = this.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(loadStrategy.LIZLLL);
            sb3.append("] success: load success with ui");
            PluginLogger.LIZLLL(str3, StringBuilderCache.release(sb3));
            loadStrategy.LIZLLL(false);
            return;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str4 = (String) it2.next();
                if (!Mira.LIZIZ(str4) && !Mira.loadPlugin(str4)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            PluginLogger.LIZLLL(this.LIZJ, "[" + loadStrategy.LIZLLL + "] success: load success");
            loadStrategy.LIZLLL(false);
            return;
        }
        PluginLogger.e(this.LIZJ, "[" + loadStrategy.LIZLLL + "] load plugin failed, please search logcat with tag: mira/load");
        loadStrategy.LIZIZ(-1, null, 202, null);
    }
}
