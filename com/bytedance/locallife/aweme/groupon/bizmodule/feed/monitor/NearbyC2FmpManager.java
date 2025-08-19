package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import X.C021T;
import X.C972830bJW;
import X.C973550bKg;
import X.C975920bOV;
import X.C976990bQE;
import X.C978470bSc;
import X.C979490bUG;
import X.C987580bhJ;
import X.InterfaceC987530bhE;
import X.InterfaceC987570bhI;
import X.InterfaceC987590bhK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFmpScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class NearbyC2FmpManager implements InterfaceC987590bhK {
    public static final C972830bJW<NearbyC2FmpManager> LJJLIIIJJI = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(47));
    public final NearbyPageType LIZ;
    public Map<String, String> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public C2FullLinkFmpComponent LJIIJ;
    public final Lazy LJIIJJI;
    public Function0<Unit> LJIIL;
    public final boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public long LJIL;
    public long LJJ;
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public boolean LJJIIJ;
    public volatile boolean LJJIIJZLJL;
    public volatile boolean LJJIIZ;
    public volatile boolean LJJIIZI;
    public volatile boolean LJJIJ;
    public volatile boolean LJJIJIIJI;
    public String LJJIJIIJIL;
    public volatile boolean LJJIJIL;
    public volatile boolean LJJIJL;
    public volatile boolean LJJIJLIJ;
    public volatile boolean LJJIL;
    public volatile boolean LJJIZ;
    public volatile long LJJJ;
    public volatile long LJJJI;
    public String LJJJIL;
    public volatile long LJJJJ;
    public volatile long LJJJJI;
    public volatile long LJJJJIZL;
    public volatile long LJJJJJ;
    public volatile long LJJJJJL;
    public volatile long LJJJJL;
    public boolean LJJJJLI;
    public boolean LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public long LJJJLZIJ;
    public boolean LJJJZ;
    public final Map<Integer, Long> LJJL;
    public final CopyOnWriteArrayList<InterfaceC987570bhI> LJJLI;
    public long LJJLIIIIJ;
    public boolean LJJLIIIJ;
    public boolean LJJLIIIJILLIZJL;

    public final String LJIIIIZZ() {
        return C973550bKg.LIZ(this.LJJJJZI, this.LJJJJZ);
    }

    public final C978470bSc LJIIIZ() {
        return (C978470bSc) this.LJI.getValue();
    }

    public final C978470bSc LJIIJ() {
        return (C978470bSc) this.LJFF.getValue();
    }

    public final C978470bSc LJIIJJI() {
        return (C978470bSc) this.LJ.getValue();
    }

    public final C978470bSc LJIIL() {
        return (C978470bSc) this.LIZLLL.getValue();
    }

    public final C978470bSc LJIILIIL() {
        return (C978470bSc) this.LIZJ.getValue();
    }

    public final C978470bSc LJIILJJIL() {
        return (C978470bSc) this.LJII.getValue();
    }

    public final List<InterfaceC987530bhE> LJIILL() {
        return (List) this.LJIIJJI.getValue();
    }

    public final C978470bSc LJIILLIIL() {
        return (C978470bSc) this.LJIIIZ.getValue();
    }

    public final C978470bSc LJIIZILJ() {
        return (C978470bSc) this.LJIIIIZZ.getValue();
    }

    public final void LJI() {
        this.LJJJJZI = true;
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIIZILJ();
                }
            }
        }
    }

    public final void LJII() {
        this.LJJJJLL = true;
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIIZ();
                }
            }
        }
    }

    public final void LJJ() {
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJJJJ();
            }
        }
    }

    public final void LJJI() {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIJIIJI();
                }
            }
        }
    }

    public final void LJJJJIZL() {
        if ((!this.LJJIJ || !this.LJJJZ) && this.LJJJLZIJ <= 0) {
            this.LJJJLZIJ = System.currentTimeMillis();
            this.LJJJZ = true;
        }
    }

    public final void LJJLIIIJJIZ() {
        this.LJJJJZ = true;
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIIIZ();
                }
            }
        }
    }

    public final void LJJIII() {
        if (!this.LJJIJ && this.LJJIFFI <= 0) {
            this.LJJIFFI = System.currentTimeMillis();
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJIL();
                }
            }
        }
    }

    public final void LJJIJLIJ() {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIILLIIL(System.currentTimeMillis());
                }
            }
        }
    }

    public final void LJJIL() {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIIJZLJL(System.currentTimeMillis());
                }
            }
        }
    }

    public final void LJJJJZI() {
        if (this.LJIJI <= 0) {
            this.LJIJI = System.currentTimeMillis();
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJL();
                }
            }
        }
    }

    public final void LJJLIIIJL() {
        if (!this.LJJIIJZLJL && this.LJJJJ <= 0) {
            this.LJJJJ = System.currentTimeMillis();
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJIJJ();
            }
        }
    }

    public final void LJJLIIIJLJLI() {
        if (!this.LJJIJ && this.LJJJJJ <= 0) {
            this.LJJJJJ = System.currentTimeMillis();
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJJI();
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJJLIIIJL();
        }
    }

    public final void LJIJJLI() {
        if (!this.LJJIIJZLJL && this.LJJJJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.LJJJJ;
            if (j >= 0 && this.LJJJJI <= 0) {
                this.LJJJJI = jCurrentTimeMillis;
                LJIILLIIL().LIZIZ("duration_load_diamond_cache", String.valueOf(j), NearbyMonitorParameterType.METRIC);
            }
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJIJ();
            }
        }
    }

    public final void LJIL() {
        if (!this.LJJIJ && this.LJJJJJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.LJJJJJ;
            if (j >= 0 && this.LJJJJJL <= 0) {
                this.LJJJJJL = jCurrentTimeMillis;
                LJIILLIIL().LIZIZ("duration_load_feed_cache", String.valueOf(j), NearbyMonitorParameterType.METRIC);
            }
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJZ();
                }
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJIJJLI();
        }
    }

    public final void LIZIZ(InterfaceC987570bhI onFmpMonitorCallback) {
        Intrinsics.checkNotNullParameter(onFmpMonitorCallback, "onFmpMonitorCallback");
        this.LJJLI.add(onFmpMonitorCallback);
    }

    public final void LJJJLL(InterfaceC987570bhI onFmpMonitorCallback) {
        Intrinsics.checkNotNullParameter(onFmpMonitorCallback, "onFmpMonitorCallback");
        this.LJJLI.remove(onFmpMonitorCallback);
    }

    @Override // X.InterfaceC987590bhK
    public final Long LIZ(String cacheMode) {
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        if (Intrinsics.areEqual(cacheMode, LJIIIIZZ())) {
            long j = this.LJJLIIIIJ;
            if (j > 0) {
                return Long.valueOf(j);
            }
            return null;
        }
        return null;
    }

    public final void LJJJJJL(long j) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIILL(j);
                }
            }
        }
    }

    public final void LJJJJLI(long j) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIL(j);
                }
            }
        }
    }

    public final void LJJJJLL(long j) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJIZL(j);
                }
            }
        }
    }

    public final void LJJJJZ(long j) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJJL(j);
                }
            }
        }
    }

    public final void LJFF(long j) {
        if (this.LJJIJ) {
            return;
        }
        this.LJJIJ = true;
        if (this.LJIILJJIL <= 0) {
            this.LJIILJJIL = j - this.LJIJ;
        }
        LJJL(j, "", false);
        if (this.LJJIIJZLJL) {
            LJJLIIIJJI(j, "2", "", "", false);
        } else {
            LJJLIIIIJ(j, ProfileManager.VERSION, "", false);
        }
    }

    public final void LJJIIJZLJL(long j) {
        if (!this.LJJIIZ) {
            this.LJJIIZ = true;
            if (this.LJIIZILJ <= 0) {
                this.LJIIZILJ = j - this.LJIJ;
            }
            LJJJLZIJ(j, "", false);
            if (this.LJJIJIIJI) {
                LJJLIIIJ(j, ProfileManager.VERSION, "", "", false);
            }
        }
    }

    public final void LJJIJIIJI(long j) {
        if (this.LJJJI <= 0) {
            this.LJJJI = j;
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJII(j);
            }
        }
    }

    public final void LJJJ(long j) {
        if (!this.LJJIJIIJI) {
            this.LJJIJIIJI = true;
            if (this.LJIILL <= 0) {
                this.LJIILL = j - this.LJIJ;
            }
            LJJLI(j, "", false);
            if (this.LJJIIZ) {
                LJJLIIIJ(j, "2", "", "", false);
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJJIIJZLJL(j);
        }
    }

    public final void LJJJIL(long j) {
        if (this.LJJJ <= 0) {
            this.LJJJ = j;
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJIJIIJIL(j);
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJJIJIIJI(j);
        }
    }

    public final void LJJJJJ(boolean z) {
        this.LJJIIJ = z;
        if (this.LJIJ <= 0) {
            this.LJIJ = System.currentTimeMillis();
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJIILJJIL(this.LJIJ);
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        if (z && !this.LJJIIJZLJL && this.LJJJJI > 0 && this.LJJJJIZL <= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJJJI;
            if (jCurrentTimeMillis > 0) {
                this.LJJJJIZL = jCurrentTimeMillis;
            }
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJIJLIJ(z);
            }
        }
    }

    public final void LJJIJIIJIL(boolean z) {
        if (!this.LJJIIJZLJL && this.LJJII <= 0) {
            this.LJJII = System.currentTimeMillis();
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJJJ(z);
            }
        }
        if (this.LJIL > 0 && !z) {
            Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
            while (it.hasNext()) {
                InterfaceC987570bhI next = it.next();
                if (next != null) {
                    next.LIZIZ();
                }
            }
        }
    }

    public final void LJJJI(boolean z) {
        if (!this.LJJIJ && this.LJJ <= 0) {
            this.LJJ = System.currentTimeMillis();
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIFFI(z);
                }
            }
        }
        if (!z) {
            Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
            while (it.hasNext()) {
                InterfaceC987570bhI next = it.next();
                if (next != null) {
                    next.LJJIIJZLJL();
                }
            }
        }
    }

    public final void LJJJJ(boolean z) {
        if (!this.LJJIJ && this.LJIL <= 0) {
            this.LJIL = System.currentTimeMillis();
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJLL(z);
                }
            }
        }
        if (this.LJJII > 0 && !z) {
            Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
            while (it.hasNext()) {
                InterfaceC987570bhI next = it.next();
                if (next != null) {
                    next.LIZIZ();
                }
            }
        }
    }

    public final void LJJLIIJ(boolean z) {
        if (z && !this.LJJIJ && this.LJJJJJL > 0 && this.LJJJJL <= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJJJJL;
            if (jCurrentTimeMillis > 0) {
                this.LJJJJL = jCurrentTimeMillis;
            }
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJ(z);
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJJLIIIJLLLLLLLZ(z);
        }
        Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
        while (it.hasNext()) {
            InterfaceC987570bhI next = it.next();
            if (next != null) {
                next.LJ(z);
            }
        }
    }

    public NearbyC2FmpManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(69));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(68));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(67));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(66));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(65));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(70));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(72));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(71));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 45));
        NearbyExtensionUtils.LIZ.getClass();
        this.LJIILIIL = NearbyExtensionUtils.LJIILJJIL(pageType);
        this.LJIJJLI = 4;
        this.LJJIJIIJIL = "";
        this.LJJJLL = true;
        this.LJJL = new LinkedHashMap();
        this.LJJLI = new CopyOnWriteArrayList<>();
    }

    public final void LJJIIJ(long j, boolean z) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJLL(j, z);
                }
            }
        }
    }

    public final void LJJJJL(Map<String, String> map, Map<String, Long> map2) {
        this.LIZIZ = map;
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIIJ(map, map2);
                }
            }
        }
    }

    public final void LJIJ(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIJI(j, reason);
        LJJJLIIL(j, reason);
        LJIJJ(j, reason);
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJI(j, reason);
                }
            }
        }
    }

    public final void LJJIZ(long j, boolean z) {
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIILIIL(j, z);
                }
            }
        }
        if (this.LJIILIIL && !C975920bOV.LIZ(this.LIZ)) {
            LJJIIJ(j, z);
        }
    }

    public static void LIZLLL(List list, JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("card_list");
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                if (next.isJsonObject()) {
                    JsonObject asJsonObject = next.getAsJsonObject();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MERGE【");
                    sb.append(asJsonObject.get("card_type"));
                    sb.append((char) 12305);
                    ((ArrayList) list).add(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void LIZJ(int i, boolean z) {
        if (!this.LJJIJ && i > 0 && !this.LJJJLIIL) {
            this.LJJJLIIL = true;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, this.LJIJJLI);
            this.LJIJJLI = iCoerceAtMost;
            if (this.LJIJJ >= iCoerceAtMost) {
                LJFF(System.currentTimeMillis());
            }
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIZ(i, z);
                }
            }
        }
        if (!z) {
            this.LJJJLL = false;
        }
    }

    public final void LJ(String area, boolean z) {
        Intrinsics.checkNotNullParameter(area, "area");
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("didDispatchDraw ");
        sb.append(area);
        sb.append(',');
        sb.append(z);
        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJIIIIZZ(area, z);
            }
        }
        Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
        while (it.hasNext()) {
            InterfaceC987570bhI next = it.next();
            if (next != null) {
                next.LJIIIIZZ(area, z);
            }
        }
    }

    public final void LJIJI(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJIJJ(j, reason);
        if (!this.LJJIJ) {
            this.LJJIJ = true;
            if (this.LJIILJJIL <= 0) {
                this.LJIILJJIL = j - this.LJIJ;
            }
            LJJL(j, reason.getValue(), true);
            if (!this.LJJIIJZLJL) {
                LJJLIIIIJ(j, ProfileManager.VERSION, reason.getValue(), true);
                LJJLIIIJJI(j, ProfileManager.VERSION, reason.getValue(), NearbyFmpScene.NONE_SHOW.getValue(), true);
            } else {
                LJJLIIIJJI(j, "2", reason.getValue(), NearbyFmpScene.ONLY_DIAMOND.getValue(), true);
            }
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIJI(j, reason);
                }
            }
        }
    }

    public final void LJIJJ(long j, InterruptedReason interruptedReason) {
        if (this.LJJIJIIJI) {
            return;
        }
        this.LJJIJIIJI = true;
        if (this.LJIILL <= 0) {
            this.LJIILL = j - this.LJIJ;
        }
        LJJLI(j, interruptedReason.getValue(), true);
        if (!this.LJJIIJZLJL) {
            LJJLIIIJ(j, ProfileManager.VERSION, interruptedReason.getValue(), NearbyFmpScene.NONE_SHOW.getValue(), true);
        } else {
            LJJLIIIJ(j, "2", interruptedReason.getValue(), NearbyFmpScene.ONLY_DIAMOND.getValue(), true);
        }
    }

    public final void LJJIIZI(long j, boolean z) {
        List<InterfaceC987530bhE> listLJIILL;
        if (!this.LJJIIJZLJL) {
            this.LJJIIJZLJL = true;
            if (this.LJIILLIIL <= 0) {
                this.LJIILLIIL = j - this.LJIJ;
            }
            LJJJZ(j, "", false);
            if (this.LJJIJ) {
                LJJLIIIJJI(j, ProfileManager.VERSION, "", "", false);
            } else {
                LJJLIIIIJ(j, "2", "", false);
            }
            if (this.LJJIJIIJI && this.LJJIIZ) {
                LJJLIIIJ(j, ProfileManager.VERSION, "", "", false);
            }
        }
        if (!z && (listLJIILL = LJIILL()) != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIIZI(j);
                }
            }
        }
    }

    public final void LJJJLIIL(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJJIIZ) {
            this.LJJIIZ = true;
            if (this.LJIIZILJ <= 0) {
                this.LJIIZILJ = j - this.LJIJ;
            }
            LJJJLZIJ(j, reason.getValue(), true);
            if (!this.LJJIJIIJI) {
                LJJLIIIJ(j, "2", reason.getValue(), NearbyFmpScene.NONE_SHOW.getValue(), true);
            } else {
                LJJLIIIJ(j, ProfileManager.VERSION, reason.getValue(), NearbyFmpScene.ONLY_FEED.getValue(), true);
            }
        }
        String reason2 = reason.getValue();
        Intrinsics.checkNotNullParameter(reason2, "reason");
        LJJIJ(j, reason2, true);
        if (!this.LJJIIJZLJL) {
            this.LJJIIJZLJL = true;
            if (this.LJIILLIIL <= 0) {
                this.LJIILLIIL = j - this.LJIJ;
            }
            LJJJZ(j, reason.getValue(), true);
            if (!this.LJJIJ) {
                LJJLIIIIJ(j, "2", reason.getValue(), true);
                LJJLIIIJJI(j, "2", reason.getValue(), NearbyFmpScene.NONE_SHOW.getValue(), true);
            } else {
                LJJLIIIJJI(j, ProfileManager.VERSION, reason.getValue(), NearbyFmpScene.ONLY_FEED.getValue(), true);
            }
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJJJLI(j, reason);
                }
            }
        }
    }

    public final void LJJIFFI(String schema, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJIJ(schema, z, z2);
            }
        }
    }

    public final void LJJIJL(String resFrom, String str, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJJIII(resFrom, str, z);
                }
            }
        }
    }

    public final void LJJII(Long l, boolean z, boolean z2) {
        long jCurrentTimeMillis;
        if (z2) {
            return;
        }
        if (!z) {
            Function0<Unit> function0 = this.LJIIL;
            if (function0 != null) {
                function0.invoke();
            }
            List<InterfaceC987530bhE> listLJIILL = LJIILL();
            if (listLJIILL != null) {
                for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                    if (interfaceC987530bhE != null) {
                        interfaceC987530bhE.LJIJJLI(l);
                    }
                }
            }
        }
        if (!this.LJJIJ) {
            int i = this.LJIJJ + 1;
            this.LJIJJ = i;
            if (i >= this.LJIJJLI) {
                if (l != null) {
                    jCurrentTimeMillis = l.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                LJFF(jCurrentTimeMillis);
            }
        }
    }

    public final void LJJIIZ(long j, String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJJIIJZLJL) {
            this.LJJIIJZLJL = true;
            this.LJJIJIIJIL = reason;
            if (this.LJIILLIIL <= 0) {
                this.LJIILLIIL = j - this.LJIJ;
            }
            InterruptedReason interruptedReason = InterruptedReason.DIAMOND_SDK_FAILED;
            LJJJZ(j, interruptedReason.getValue(), true);
            if (!this.LJJIJ) {
                LJJLIIIIJ(j, "2", interruptedReason.getValue(), true);
                LJJLIIIJJI(j, "2", interruptedReason.getValue(), NearbyFmpScene.NONE_SHOW.getValue(), true);
            } else {
                LJJLIIIJJI(j, ProfileManager.VERSION, interruptedReason.getValue(), NearbyFmpScene.ONLY_FEED.getValue(), true);
            }
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJJJJZI(j, reason, z);
            }
        }
    }

    public final void LJJIJIL(String str, String str2, boolean z) {
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiamondRequestEnd ");
        sb.append(z);
        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
        if (!this.LJJIIJZLJL && this.LJJIII <= 0) {
            this.LJJIII = System.currentTimeMillis();
        }
        for (InterfaceC987530bhE interfaceC987530bhE : LJIILL()) {
            if (interfaceC987530bhE != null) {
                interfaceC987530bhE.LJIIL(str, str2, z);
            }
        }
    }

    public final void LJJIJ(long j, String str, boolean z) {
        if (this.LJJIIZI) {
            return;
        }
        this.LJJIIZI = true;
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (this.LJJJJZ) {
                    LJIIIZ().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIIZ().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLI) {
                    LJIIIZ().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIIZ().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIIZ().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIIIZ().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (z) {
                    LJIIIZ().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIIIZ().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIIZ().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIIZ().LJ();
            }
        }
    }

    public final void LJJJLZIJ(long j, String str, boolean z) {
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (this.LJJJJZ) {
                    LJIIJ().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJ().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLI) {
                    LJIIJ().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJ().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIJ().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIIJ().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (this.LJJII > 0) {
                    LJIIJ().LIZIZ("request_start_time", String.valueOf(this.LJJII - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    if (this.LJJIII > this.LJJII) {
                        LJIIJ().LIZIZ("data_load_time", String.valueOf(this.LJJIII - this.LJJII), NearbyMonitorParameterType.METRIC);
                    }
                }
                if (z && this.LJJIJIIJIL.length() > 0) {
                    LJIIJ().LIZIZ("diamond_fmp_sdk_result", this.LJJIJIIJIL, NearbyMonitorParameterType.METRIC);
                }
                if (z) {
                    LJIIJ().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIIJ().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJ().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIJ().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIIJ().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIIJ().LJ();
            }
        }
    }

    public final void LJJJZ(long j, String str, boolean z) {
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (this.LJJJJZ) {
                    LJIIJJI().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJJI().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLI) {
                    LJIIJJI().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJJI().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIJJI().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIIJJI().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (this.LJJII > 0) {
                    LJIIJJI().LIZIZ("request_start_time", String.valueOf(this.LJJII - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    if (this.LJJIII > this.LJJII) {
                        LJIIJJI().LIZIZ("data_load_time", String.valueOf(this.LJJIII - this.LJJII), NearbyMonitorParameterType.METRIC);
                    }
                }
                if (z && this.LJJIJIIJIL.length() > 0) {
                    LJIIJJI().LIZIZ("diamond_fmp_sdk_result", this.LJJIJIIJIL, NearbyMonitorParameterType.METRIC);
                }
                if (z) {
                    LJIIJJI().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIIJJI().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIJJI().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIJJI().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIIJJI().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIIJJI().LJ();
            }
        }
    }

    public final void LJJL(long j, String str, boolean z) {
        long jLongValue;
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                LJIILIIL().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIILIIL().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (this.LJJJJLL) {
                    LJIILIIL().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILIIL().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJZI) {
                    LJIILIIL().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILIIL().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJIL > 0) {
                    LJIILIIL().LIZIZ("request_start_time", String.valueOf(this.LJIL - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    if (this.LJJI > this.LJIL) {
                        LJIILIIL().LIZIZ("data_load_time", String.valueOf(this.LJJI - this.LJIL), NearbyMonitorParameterType.METRIC);
                    }
                }
                if (this.LJJIFFI > 0) {
                    LJIILIIL().LIZIZ("is_feed_show", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    if (this.LJJI > 0) {
                        LJIILIIL().LIZIZ("cover_start_time", String.valueOf(this.LJJIFFI - this.LJJI), NearbyMonitorParameterType.METRIC);
                    }
                    LJIILIIL().LIZIZ("cover_load_time", String.valueOf(j - this.LJJIFFI), NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILIIL().LIZIZ("is_feed_show", "0", NearbyMonitorParameterType.METRIC);
                }
                if (StringUtilsKt.isNonNullOrEmpty(this.LJJJIL)) {
                    try {
                        HashMap map = (HashMap) C021T.LIZ(this.LJJJIL, new HashMap().getClass());
                        Intrinsics.checkNotNull(map);
                        for (Map.Entry entry : map.entrySet()) {
                            LJIILIIL().LIZIZ((String) entry.getKey(), (String) entry.getValue(), NearbyMonitorParameterType.METRIC);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.nea53", "rfefm", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                if (z) {
                    LJIILIIL().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIILIIL().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILIIL().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJL.isEmpty()) {
                    int i = this.LJIJJLI;
                    long j4 = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        if (this.LJJL.containsKey(Integer.valueOf(i2))) {
                            Long l = (Long) ((LinkedHashMap) this.LJJL).get(Integer.valueOf(i2));
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j5 = jLongValue - this.LJJJLZIJ;
                            if (j5 >= j4) {
                                j4 = j5;
                            }
                        }
                    }
                    if (j4 > 0) {
                        LJIILIIL().LIZIZ("total_load_to_fcp", String.valueOf(j4), NearbyMonitorParameterType.METRIC);
                    }
                    Map<Integer, Long> map2 = this.LJJL;
                    if (map2 != null) {
                        ((LinkedHashMap) map2).clear();
                    }
                }
                LJIILIIL().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIILIIL().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIILIIL().LJ();
            }
        }
    }

    public final void LJJLI(long j, String str, boolean z) {
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                LJIIL().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIIL().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (this.LJJJJLL) {
                    LJIIL().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIL().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJZI) {
                    LJIIL().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIL().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJIL > 0) {
                    LJIIL().LIZIZ("request_start_time", String.valueOf(this.LJIL - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    if (this.LJJI > this.LJIL) {
                        LJIIL().LIZIZ("data_load_time", String.valueOf(this.LJJI - this.LJIL), NearbyMonitorParameterType.METRIC);
                    }
                }
                long j4 = this.LJJI;
                long j5 = this.LJJ;
                long j6 = j4 - j5;
                if (j5 > 0 && j6 > 0) {
                    LJIIL().LIZIZ("data_parse_time", String.valueOf(j6), NearbyMonitorParameterType.METRIC);
                }
                long j7 = this.LJJI;
                long j8 = j - j7;
                if (j7 > 0 && j8 > 0) {
                    LJIIL().LIZIZ("list_reload_time", String.valueOf(j8), NearbyMonitorParameterType.METRIC);
                }
                if (z) {
                    LJIIL().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIIL().LIZIZ("interrupted_reason", str, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIL().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIL().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIIL().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIIL().LJ();
            }
        }
    }

    public final void LJJJJI(int i, String str, String str2, boolean z) {
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedRequestEnd ");
        sb.append(z);
        NearbyC2LynxCardPreloadManager.LJIILL(StringBuilderCache.release(sb));
        if (!this.LJJIJ && this.LJJI <= 0) {
            this.LJJI = System.currentTimeMillis();
            if (i > 0) {
                this.LJIJJLI = RangesKt___RangesKt.coerceAtMost(i, 4);
            }
            this.LJJJIL = str;
        }
        List<InterfaceC987530bhE> listLJIILL = LJIILL();
        if (listLJIILL != null) {
            for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIL(i, str, str2, z);
                }
            }
        }
    }

    public final void LJJLIIIIJ(long j, String str, String str2, boolean z) {
        if (this.LJJIJIL) {
            return;
        }
        this.LJJIJIL = true;
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                LJIILJJIL().LIZIZ("area_type", str, NearbyMonitorParameterType.METRIC);
                LJIILJJIL().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIILJJIL().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (!this.LJJJJLL && !this.LJJJJLI) {
                    LJIILJJIL().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILJJIL().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJJJZI && !this.LJJJJZ) {
                    LJIILJJIL().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILJJIL().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJZI) {
                    if (this.LJJJJZ) {
                        LJIILJJIL().LIZIZ("cache_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIILJJIL().LIZIZ("cache_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJZ) {
                    LJIILJJIL().LIZIZ("cache_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILJJIL().LIZIZ("cache_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLL) {
                    if (this.LJJJJLI) {
                        LJIILJJIL().LIZIZ("pre_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIILJJIL().LIZIZ("pre_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJLI) {
                    LJIILJJIL().LIZIZ("pre_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILJJIL().LIZIZ("pre_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (z) {
                    LJIILJJIL().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIILJJIL().LIZIZ("interrupted_reason", str2, NearbyMonitorParameterType.METRIC);
                    if (this.LJJIJIIJIL.length() > 0) {
                        LJIILJJIL().LIZIZ("diamond_fmp_sdk_result", this.LJJIJIIJIL, NearbyMonitorParameterType.METRIC);
                    }
                } else {
                    LJIILJJIL().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJIFFI > 0) {
                    LJIILJJIL().LIZIZ("is_feed_show", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILJJIL().LIZIZ("is_feed_show", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIILJJIL().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIILJJIL().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIILJJIL().LJ();
            }
        }
    }

    public final void LJJLIIIJJI(long j, String str, String str2, String str3, boolean z) {
        if (this.LJJIJL) {
            return;
        }
        C979490bUG.LIZ(new Object() { // from class: X.0bhH
            public final String LIZ = "total_fmp";

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("NearbyFmpFinishedEvent:%s", this.LIZ);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C987560bhH)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C987560bhH) obj).LIZ}, new Object[]{this.LIZ});
            }
        }, this.LIZ);
        this.LJJIJL = true;
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                LJIIZILJ().LIZIZ("area_type", str, NearbyMonitorParameterType.METRIC);
                LJIIZILJ().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                LJIIZILJ().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                if (z) {
                    LJIIZILJ().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIIZILJ().LIZIZ("interrupted_reason", str2, NearbyMonitorParameterType.METRIC);
                    LJIIZILJ().LIZIZ("interrupted_scene", str3, NearbyMonitorParameterType.METRIC);
                    if (this.LJJIJIIJIL.length() > 0) {
                        LJIIZILJ().LIZIZ("diamond_fmp_sdk_result", this.LJJIJIIJIL, NearbyMonitorParameterType.METRIC);
                    }
                } else {
                    LJIIZILJ().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJJJZI && !this.LJJJJZ) {
                    LJIIZILJ().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIZILJ().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJZI) {
                    if (this.LJJJJZ) {
                        LJIIZILJ().LIZIZ("cache_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIIZILJ().LIZIZ("cache_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJZ) {
                    LJIIZILJ().LIZIZ("cache_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIZILJ().LIZIZ("cache_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJJJLL && !this.LJJJJLI) {
                    LJIIZILJ().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIZILJ().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLL) {
                    if (this.LJJJJLI) {
                        LJIIZILJ().LIZIZ("pre_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIIZILJ().LIZIZ("pre_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJLI) {
                    LJIIZILJ().LIZIZ("pre_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIZILJ().LIZIZ("pre_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJIILJJIL > 0 && this.LJIILLIIL > 0) {
                    LJIIZILJ().LIZIZ("feed_diamond_time_diff", String.valueOf(Math.abs(this.LJIILJJIL - this.LJIILLIIL)), NearbyMonitorParameterType.METRIC);
                }
                LJIIZILJ().LIZIZ("feed_total_time", String.valueOf(this.LJIILJJIL), NearbyMonitorParameterType.METRIC);
                LJIIZILJ().LIZIZ("diamond_total_time", String.valueOf(this.LJIILLIIL), NearbyMonitorParameterType.METRIC);
                if (this.LJJIFFI > 0) {
                    LJIIZILJ().LIZIZ("is_feed_show", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                } else {
                    LJIIZILJ().LIZIZ("is_feed_show", "0", NearbyMonitorParameterType.METRIC);
                }
                LJIIZILJ().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIIZILJ().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                LJIIZILJ().LJ();
                Iterator<InterfaceC987570bhI> it = this.LJJLI.iterator();
                while (it.hasNext()) {
                    InterfaceC987570bhI next = it.next();
                    if (next != null) {
                        next.LJJI();
                    }
                }
            }
        }
    }

    public final void LJJLIIIJ(long j, String str, String str2, String str3, boolean z) {
        C2FullLinkFmpComponent c2FullLinkFmpComponent;
        Long lLIZ;
        if (this.LJJIJLIJ) {
            return;
        }
        this.LJJIJLIJ = true;
        long j2 = this.LJIJI;
        if (j2 > 0) {
            long j3 = this.LJIJ;
            if (j3 > 0 && j >= j3 && j >= j2) {
                if (z) {
                    LJIILLIIL().LIZIZ("interrupted", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("interrupted_reason", str2, NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("interrupted_scene", str3, NearbyMonitorParameterType.METRIC);
                    if (this.LJJIJIIJIL.length() > 0) {
                        LJIILLIIL().LIZIZ("diamond_fmp_sdk_result", this.LJJIJIIJIL, NearbyMonitorParameterType.METRIC);
                    }
                } else {
                    LJIILLIIL().LIZIZ("interrupted", "0", NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJJJZI && !this.LJJJJZ) {
                    LJIILLIIL().LIZIZ("is_cache_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILLIIL().LIZIZ("is_cache_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJZI) {
                    if (this.LJJJJZ) {
                        LJIILLIIL().LIZIZ("cache_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIILLIIL().LIZIZ("cache_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJZ) {
                    LJIILLIIL().LIZIZ("cache_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILLIIL().LIZIZ("cache_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (!this.LJJJJLL && !this.LJJJJLI) {
                    LJIILLIIL().LIZIZ("is_pre_request", "0", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILLIIL().LIZIZ("is_pre_request", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJLL) {
                    if (this.LJJJJLI) {
                        LJIILLIIL().LIZIZ("pre_mode", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                    } else {
                        LJIILLIIL().LIZIZ("pre_mode", "3", NearbyMonitorParameterType.METRIC);
                    }
                } else if (this.LJJJJLI) {
                    LJIILLIIL().LIZIZ("pre_mode", "2", NearbyMonitorParameterType.METRIC);
                } else {
                    LJIILLIIL().LIZIZ("pre_mode", "0", NearbyMonitorParameterType.METRIC);
                }
                if (this.LJIILL > 0 && this.LJIIZILJ > 0) {
                    LJIILLIIL().LIZIZ("feed_diamond_time_diff", String.valueOf(Math.abs(this.LJIILL - this.LJIIZILJ)), NearbyMonitorParameterType.METRIC);
                    long j4 = this.LJIJI - this.LJIJ;
                    if (this.LJIILL > this.LJIIZILJ) {
                        LJIILLIIL().LIZIZ("area_type", "2", NearbyMonitorParameterType.METRIC);
                        LJIILLIIL().LIZIZ("total_time_create", String.valueOf(this.LJIILL), NearbyMonitorParameterType.METRIC);
                        LJIILLIIL().LIZIZ("total_time_visible", String.valueOf(this.LJIILL - j4), NearbyMonitorParameterType.METRIC);
                        this.LJJLIIIIJ = this.LJIILL;
                    } else {
                        LJIILLIIL().LIZIZ("area_type", ProfileManager.VERSION, NearbyMonitorParameterType.METRIC);
                        LJIILLIIL().LIZIZ("total_time_create", String.valueOf(this.LJIIZILJ), NearbyMonitorParameterType.METRIC);
                        LJIILLIIL().LIZIZ("total_time_visible", String.valueOf(this.LJIIZILJ - j4), NearbyMonitorParameterType.METRIC);
                        this.LJJLIIIIJ = this.LJIIZILJ;
                    }
                } else {
                    LJIILLIIL().LIZIZ("area_type", str, NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("total_time_create", String.valueOf(j - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("total_time_visible", String.valueOf(j - this.LJIJI), NearbyMonitorParameterType.METRIC);
                    this.LJJLIIIIJ = j - this.LJIJ;
                }
                LJIILLIIL().LIZIZ("feed_total_time", String.valueOf(this.LJIILL), NearbyMonitorParameterType.METRIC);
                LJIILLIIL().LIZIZ("diamond_total_time", String.valueOf(this.LJIIZILJ), NearbyMonitorParameterType.METRIC);
                LJIILLIIL().LIZIZ("is_switch", C987580bhJ.LIZ(this.LJJIIJ), NearbyMonitorParameterType.METRIC);
                LJIILLIIL().LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
                if (this.LJJJJL > 0) {
                    LJIILLIIL().LIZIZ("duration_feed_pre_cache_show", String.valueOf(this.LJJJJL), NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJJIZL > 0) {
                    LJIILLIIL().LIZIZ("duration_diamond_pre_cache_show", String.valueOf(this.LJJJJIZL), NearbyMonitorParameterType.METRIC);
                }
                if (this.LJJJ > 0 && this.LJJJI > 0 && this.LJIJ > 0) {
                    LJIILLIIL().LIZIZ("duration_feed_pre_draw", String.valueOf(this.LJJJ - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("duration_diamond_pre_draw", String.valueOf(this.LJJJI - this.LJIJ), NearbyMonitorParameterType.METRIC);
                    LJIILLIIL().LIZIZ("duration_pre_draw", String.valueOf(Math.max(this.LJJJ, this.LJJJI) - this.LJIJ), NearbyMonitorParameterType.METRIC);
                }
                String strLJIIIIZZ = LJIIIIZZ();
                if ((Intrinsics.areEqual(strLJIIIIZZ, "0") || Intrinsics.areEqual(strLJIIIIZZ, ProfileManager.VERSION)) && (c2FullLinkFmpComponent = this.LJIIJ) != null && (lLIZ = c2FullLinkFmpComponent.LIZ(strLJIIIIZZ)) != null) {
                    long jLongValue = lLIZ.longValue();
                    LJIILLIIL().LIZIZ("actual_event_fmp", String.valueOf(jLongValue), NearbyMonitorParameterType.METRIC);
                    if (this.LJJLIIIIJ > 0) {
                        LJIILLIIL().LIZIZ("gap_with_events", String.valueOf(this.LJJLIIIIJ - jLongValue), NearbyMonitorParameterType.METRIC);
                    }
                }
                LJIILLIIL().LIZIZ("groupon_suspend_type", C973550bKg.LIZ(this.LJJLIIIJ, this.LJJLIIIJILLIZJL), NearbyMonitorParameterType.METRIC);
                C972830bJW<C2FullLinkFmpComponent> c972830bJW = C2FullLinkFmpComponent.LJLJL;
                C976990bQE.LIZ(LJIIZILJ(), this.LIZ);
                LJIILLIIL().LJ();
            }
        }
    }
}
