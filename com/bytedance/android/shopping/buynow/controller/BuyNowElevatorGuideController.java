package com.bytedance.android.shopping.buynow.controller;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowElevatorGuideController {
    public final View LIZ;
    public final BuyNowViewModel LIZIZ;
    public final YaTaInstance LIZJ;
    public boolean LIZLLL;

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

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0E6Y LIZIZ() {
        /*
            r5 = this;
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r5.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r1 = r0.e
            r4 = 0
            if (r1 == 0) goto L66
            java.lang.String r0 = "guide_elevator"
            java.lang.Object r3 = r1.LJIIIIZZ(r0)
        Ld:
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L63
            java.util.Map r3 = (java.util.Map) r3
            if (r3 == 0) goto L64
            java.lang.String r0 = "target_component_name"
            java.lang.Object r2 = r3.get(r0)
        L1b:
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L61
            java.lang.String r2 = (java.lang.String) r2
        L21:
            if (r3 == 0) goto L5f
            java.lang.String r0 = "target_yata_key"
            java.lang.Object r1 = r3.get(r0)
        L29:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L5d
            java.lang.String r1 = (java.lang.String) r1
        L2f:
            if (r3 == 0) goto L68
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L68
            if (r2 == 0) goto L68
            int r0 = r2.length()
            if (r0 == 0) goto L68
            if (r1 == 0) goto L68
            int r0 = r1.length()
            if (r0 == 0) goto L68
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r5.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r0 = r0.e
            X.0E6Y r3 = X.C352880Dlj.LIZ(r0, r2, r1)
            if (r3 != 0) goto L5c
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r5.LIZIZ
            X.0Dn7 r2 = r0.c
            java.lang.String r1 = "yata_error"
            java.lang.String r0 = "elevator_render_object is null"
            X.C352810Dlc.LIZ(r2, r1, r0)
        L5c:
            return r3
        L5d:
            r1 = r4
            goto L2f
        L5f:
            r1 = r4
            goto L29
        L61:
            r2 = r4
            goto L21
        L63:
            r3 = r4
        L64:
            r2 = r4
            goto L1b
        L66:
            r3 = r4
            goto Ld
        L68:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.controller.BuyNowElevatorGuideController.LIZIZ():X.0E6Y");
    }

    public static double LIZ(View view) {
        if (view == null) {
            return 0.0d;
        }
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect)) {
            return 0.0d;
        }
        double dHeight = rect.height();
        double height = view.getHeight();
        if (height <= 0.0d) {
            return 0.0d;
        }
        return dHeight / height;
    }

    public BuyNowElevatorGuideController(View elevatorGuideContainer, BuyNowViewModel buyNowViewModel, YaTaInstance yaTaInstance) {
        Intrinsics.checkNotNullParameter(elevatorGuideContainer, "elevatorGuideContainer");
        Intrinsics.checkNotNullParameter(buyNowViewModel, "buyNowViewModel");
        this.LIZ = elevatorGuideContainer;
        this.LIZIZ = buyNowViewModel;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = true;
    }
}
