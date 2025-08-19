package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AbstractC197420125v;
import X.AnonymousClass1013;
import X.AnonymousClass1258;
import X.AnonymousClass1260;
import X.AnonymousClass1279;
import X.C124W;
import X.C126M;
import X.C1921690zzw;
import X.C197349123c;
import X.C197376124d;
import X.C197408125j;
import X.C197424125z;
import X.C197445126u;
import X.C19758012Bz;
import X.C19759212Cl;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class DynamicConfigHelper extends AbstractC197420125v {
    public final ClientABTestKey<C126M> c;
    public final Lazy d;
    public final ConcurrentHashMap<AnonymousClass1279, Integer> e;
    public boolean f;
    public int g;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class ModifyOutputReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ModifyOutputReason[] $VALUES;
        public static final ModifyOutputReason REASON_BY_FEATURE_MANAGER;
        public static final ModifyOutputReason REASON_BY_PEAK_PERIOD;

        public static EnumEntries<ModifyOutputReason> getEntries() {
            return $ENTRIES;
        }

        public static ModifyOutputReason[] values() {
            return (ModifyOutputReason[]) $VALUES.clone();
        }

        static {
            ModifyOutputReason modifyOutputReason = new ModifyOutputReason("REASON_BY_FEATURE_MANAGER", 0);
            REASON_BY_FEATURE_MANAGER = modifyOutputReason;
            ModifyOutputReason modifyOutputReason2 = new ModifyOutputReason("REASON_BY_PEAK_PERIOD", 1);
            REASON_BY_PEAK_PERIOD = modifyOutputReason2;
            ModifyOutputReason[] modifyOutputReasonArr = {modifyOutputReason, modifyOutputReason2};
            $VALUES = modifyOutputReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modifyOutputReasonArr);
        }

        public static ModifyOutputReason valueOf(String str) {
            return (ModifyOutputReason) Enum.valueOf(ModifyOutputReason.class, str);
        }

        public ModifyOutputReason(String str, int i) {
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.f = false;
        this.g = 0;
        this.e.clear();
    }

    public final C126M LJIIJ() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C126M) value;
    }

    public final int LJIIJJI() {
        C19758012Bz c19758012BzLJJJJLI;
        PerConfigProvider perConfigProvider;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (perConfigProvider = (PerConfigProvider) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null) {
            return perConfigProvider.LJJJLIIL();
        }
        return 0;
    }

    public final int LJIIL() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C19759212Cl c19759212ClLIZLLL;
        C19758012Bz c19758012BzLJJJJLI;
        C197408125j c197408125j;
        XplayDebugComponent xplayDebugComponent;
        Integer num;
        if (C1921690zzw.LIZ.getValue().booleanValue()) {
            return this.a.LJIJJ.LJIIJJI();
        }
        int i = this.g;
        if (i > 0) {
            return i;
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (c197408125j = (C197408125j) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null && (xplayDebugComponent = c197408125j.b) != null && (num = xplayDebugComponent.LIZLLL) != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(AnonymousClass1260.LIZIZ.optInt("expect_fps", 0));
        if (numValueOf.intValue() <= 0 && 0 == 0) {
            Integer numValueOf2 = Integer.valueOf(FeatureHelper.k.optInt("expect_fps", 0));
            if (numValueOf2.intValue() > 0) {
                return numValueOf2.intValue();
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null && (c19759212ClLIZLLL = iXPlayApiForLiveLJFF.LIZLLL()) != null) {
                return c19759212ClLIZLLL.LIZ();
            }
            return 30;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicConfigHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new ClientABTestKey<>("live_gmcp_performance_optimization_config", C126M.class, new C126M(), "云游戏性能配置实验");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, middleWire, 68));
        this.e = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c6  */
    @Override // X.AbstractC197420125v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPerformanceEvent(X.C197415125q r15) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.performance.DynamicConfigHelper.onPerformanceEvent(X.125q):void");
    }

    public final void LJIILIIL(ModifyOutputReason modifyOutputReason, C197445126u c197445126u) {
        InterfaceC197421125w interfaceC197421125w;
        C19758012Bz c19758012BzLJJJJLI;
        PerConfigProvider perConfigProvider;
        Double dLJJJJZI;
        Object obj;
        C124W c124wLIZJ;
        C197376124d c197376124d;
        Integer num;
        Integer num2;
        Integer num3;
        Map map;
        int iIntValue;
        Number number;
        int i = AnonymousClass1013.LIZ[modifyOutputReason.ordinal()];
        LinkedHashMap linkedHashMap = null;
        if (i != 1) {
            if (i == 2 && new SettingKey<Boolean>() { // from class: X.0FqJ
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                IFeatureService iFeatureService = FeatureHelper.h;
                Map mapLIZLLL = C197424125z.LIZLLL(this.a.LJJII, "cg_game_dynamic_bitrate_output", null);
                if (mapLIZLLL != null && !mapLIZLLL.isEmpty()) {
                    if (c197445126u.LIZ() == 2) {
                        obj = mapLIZLLL.get("up");
                    } else {
                        obj = mapLIZLLL.get("down");
                    }
                    if ((obj instanceof Map) && (map = (Map) obj) != null) {
                        linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if ((value instanceof Number) && (number = (Number) value) != null) {
                                iIntValue = number.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            linkedHashMap.put(key, Integer.valueOf(iIntValue));
                        }
                    }
                    if (linkedHashMap != null && (num3 = (Integer) linkedHashMap.get("dlt")) != null && num3.intValue() > 0) {
                        c197445126u.LJFF(num3.intValue());
                    }
                    if (linkedHashMap != null && (num2 = (Integer) linkedHashMap.get("max")) != null && num2.intValue() > 0) {
                        c197445126u.LJI(num2.intValue());
                    }
                    if (linkedHashMap != null && (num = (Integer) linkedHashMap.get("min")) != null && num.intValue() > 0) {
                        c197445126u.LJII(num.intValue());
                    }
                    InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
                    if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null && (c197376124d = c124wLIZJ.o) != null) {
                        c197376124d.LIZ.LJL("dygame_tech_cg_dynamic_strategy_bitrate_factor", MapsKt__MapsKt.mapOf(TuplesKt.to("direction", String.valueOf(c197445126u.LIZ())), TuplesKt.to("max", String.valueOf(c197445126u.LIZJ())), TuplesKt.to("min", String.valueOf(c197445126u.LIZLLL())), TuplesKt.to("dlt", String.valueOf(c197445126u.LIZIZ()))));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(c197445126u.LJ(), "bitrate") && (interfaceC197421125w = this.a.LIZ) != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (perConfigProvider = (PerConfigProvider) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(PerConfigProvider.class))) != null && (dLJJJJZI = perConfigProvider.LJJJJZI()) != null && dLJJJJZI.doubleValue() > 0.0d && dLJJJJZI.doubleValue() < 1.0d) {
            c197445126u.LJI((int) (c197445126u.LIZJ() * dLJJJJZI.doubleValue()));
            c197445126u.LJII((int) (c197445126u.LIZLLL() * dLJJJJZI.doubleValue()));
        }
    }
}
