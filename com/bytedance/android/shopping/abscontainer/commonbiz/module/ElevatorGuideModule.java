package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.AbstractC356380DrN;
import X.AbstractC356710Dru;
import X.C02TR;
import X.C355290Dpc;
import X.C355550Dq2;
import X.C355770DqO;
import X.C355810DqS;
import X.C356480DrX;
import X.InterfaceC354600DoV;
import X.InterfaceC354840Dot;
import X.InterfaceC355370Dpk;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.WidgetName;
import com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ElevatorGuideModule<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;
    public boolean LIZJ;
    public C355770DqO LIZLLL;
    public C355290Dpc LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StrategyAppear {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StrategyAppear[] $VALUES;
        public static final StrategyAppear TARGET_INVISIBLE;
        public final String strategy = "target_invisible";

        public static EnumEntries<StrategyAppear> getEntries() {
            return $ENTRIES;
        }

        public final String getStrategy() {
            return this.strategy;
        }

        public static StrategyAppear[] values() {
            return (StrategyAppear[]) $VALUES.clone();
        }

        static {
            StrategyAppear strategyAppear = new StrategyAppear();
            TARGET_INVISIBLE = strategyAppear;
            StrategyAppear[] strategyAppearArr = {strategyAppear};
            $VALUES = strategyAppearArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyAppearArr);
        }

        public static StrategyAppear valueOf(String str) {
            return (StrategyAppear) Enum.valueOf(StrategyAppear.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StrategyDisappear {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StrategyDisappear[] $VALUES;
        public static final StrategyDisappear SCROLL;
        public static final StrategyDisappear TARGET_SHOW;
        public final String strategy;

        public static EnumEntries<StrategyDisappear> getEntries() {
            return $ENTRIES;
        }

        public final String getStrategy() {
            return this.strategy;
        }

        public static StrategyDisappear[] values() {
            return (StrategyDisappear[]) $VALUES.clone();
        }

        static {
            StrategyDisappear strategyDisappear = new StrategyDisappear("SCROLL", 0, "scroll");
            SCROLL = strategyDisappear;
            StrategyDisappear strategyDisappear2 = new StrategyDisappear("TARGET_SHOW", 1, "target_show");
            TARGET_SHOW = strategyDisappear2;
            StrategyDisappear[] strategyDisappearArr = {strategyDisappear, strategyDisappear2};
            $VALUES = strategyDisappearArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyDisappearArr);
        }

        public static StrategyDisappear valueOf(String str) {
            return (StrategyDisappear) Enum.valueOf(StrategyDisappear.class, str);
        }

        public StrategyDisappear(String str, int i, String str2) {
            this.strategy = str2;
        }
    }

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        C355770DqO c355770DqO;
        AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.GUIDE.getValue());
        if (abstractC356380DrN instanceof C355770DqO) {
            c355770DqO = (C355770DqO) abstractC356380DrN;
        } else {
            c355770DqO = null;
        }
        this.LIZLLL = c355770DqO;
        AbstractC356380DrN abstractC356380DrN2 = this.LIZ.LJ.LJI.get(WidgetName.BODY.getValue());
        Intrinsics.checkNotNull(abstractC356380DrN2, "null cannot be cast to non-null type com.bytedance.android.shopping.abscontainer.arch.core.widget.BodyContainerWidget");
        this.LJ = (C355290Dpc) abstractC356380DrN2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC354600DoV LJIJJLI() {
        /*
            r5 = this;
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r5.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r1 = r0.LIZJ()
            java.lang.String r0 = "guide_elevator"
            java.lang.Object r4 = r1.LIZIZ(r0)
            boolean r0 = r4 instanceof java.util.Map
            r3 = 0
            if (r0 == 0) goto L5c
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L5d
            java.lang.String r0 = "target_component_name"
            java.lang.Object r2 = r4.get(r0)
        L1d:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L5a
            java.lang.String r2 = (java.lang.String) r2
        L23:
            if (r4 == 0) goto L58
            java.lang.String r0 = "target_yata_key"
            java.lang.Object r1 = r4.get(r0)
        L2b:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L56
            java.lang.String r1 = (java.lang.String) r1
        L31:
            if (r4 == 0) goto L5f
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5f
            if (r2 == 0) goto L5f
            int r0 = r2.length()
            if (r0 == 0) goto L5f
            if (r1 == 0) goto L5f
            int r0 = r1.length()
            if (r0 == 0) goto L5f
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r5.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r0 = r0.LIZJ()
            X.0DoV r0 = com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder.LIZ(r0, r2, r1)
            return r0
        L56:
            r1 = r3
            goto L31
        L58:
            r1 = r3
            goto L2b
        L5a:
            r2 = r3
            goto L23
        L5c:
            r4 = r3
        L5d:
            r2 = r3
            goto L1d
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.module.ElevatorGuideModule.LJIJJLI():X.0DoV");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    @Override // X.AbstractC356710Dru
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.module.ElevatorGuideModule.LIZIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElevatorGuideModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "ElevatorGuideModule";
        this.LIZJ = true;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIIL(int i, int i2) {
        InterfaceC354600DoV interfaceC354600DoVLJIJJLI;
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        Map map;
        Object obj4;
        Object obj5;
        if (i2 == 0 || !this.LIZJ || (interfaceC354600DoVLJIJJLI = LJIJJLI()) == null) {
            return;
        }
        Map<String, Object> mapLIZIZ = interfaceC354600DoVLJIJJLI.LIZIZ();
        Object obj6 = null;
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("target_yata_key");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (mapLIZIZ != null) {
            obj2 = mapLIZIZ.get("target_component_name");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (!C02TR.LIZJ(str) && !C02TR.LIZJ(str2)) {
            Map<String, Object> mapLIZIZ2 = interfaceC354600DoVLJIJJLI.LIZIZ();
            if (mapLIZIZ2 != null) {
                obj3 = mapLIZIZ2.get("strategy");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof Map) {
                map = (Map) obj3;
            } else {
                map = null;
            }
            if (map != null) {
                obj4 = map.get("disappear");
            } else {
                obj4 = null;
            }
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            if (Intrinsics.areEqual(obj4, StrategyDisappear.SCROLL.getStrategy())) {
                C355770DqO c355770DqO = this.LIZLLL;
                if (c355770DqO != null) {
                    c355770DqO.LIZIZ(new C356480DrX(false));
                }
                this.LIZJ = false;
                return;
            }
            if (map != null) {
                obj5 = map.get("disappear");
            } else {
                obj5 = null;
            }
            if (obj5 instanceof String) {
                obj6 = obj5;
            }
            if (!Intrinsics.areEqual(obj6, StrategyDisappear.TARGET_SHOW.getStrategy())) {
                return;
            }
            InterfaceC355370Dpk interfaceC355370DpkLIZJ = this.LIZ.LIZLLL.LIZJ();
            if (str2 == null) {
                str2 = "";
            }
            if (str == null) {
                str = "";
            }
            int iLJFF = this.LIZ.LIZLLL.LIZJ().LJFF(TargetViewFinder.LIZ(interfaceC355370DpkLIZJ, str2, str));
            C355290Dpc c355290Dpc = this.LJ;
            if (c355290Dpc == null || iLJFF > c355290Dpc.LIZJ.findLastVisibleItemPosition()) {
                return;
            }
            C355770DqO c355770DqO2 = this.LIZLLL;
            if (c355770DqO2 != null) {
                c355770DqO2.LIZIZ(new C356480DrX(false));
            }
            this.LIZJ = false;
        }
    }
}
