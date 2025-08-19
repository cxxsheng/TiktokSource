package com.bytedance.android.livesdk.widgetdescriptor.loadstrategy;

import com.bytedance.android.live.core.setting.LIVE_DESCRIPTOR_LOAD_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveComponentStrategySwitch {
    public static final LiveComponentStrategySwitch LIZ = new LiveComponentStrategySwitch();
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    @JvmStatic
    public static final boolean enableAnchorStrategy() {
        return LIZLLL;
    }

    @JvmStatic
    public static final boolean enableVSStrategy() {
        return LJFF;
    }

    @JvmStatic
    public static final boolean enable() {
        if (!LIZIZ && !LIZJ && !LIZLLL && !LJ && !LJFF) {
            return false;
        }
        return true;
    }

    static {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.05ss
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.05sr
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZJ = value2.booleanValue();
        Boolean value3 = new SSettingKey<Boolean>() { // from class: X.05sq
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        LIZLLL = value3.booleanValue();
        LJ = LIVE_DESCRIPTOR_LOAD_CONFIG.INSTANCE.getValue().LIZ();
        Boolean value4 = new SSettingKey<Boolean>() { // from class: X.05sp
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        LJFF = value4.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0040 A[ORIG_RETURN, RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean canUseNewStrategy(boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r4 = 1
            if (r8 == 0) goto L13
            com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch r0 = com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch.LIZ
            r0.getClass()
            if (r5 == 0) goto L11
            boolean r0 = enableVSStrategy()
            if (r0 == 0) goto L11
            return r4
        L11:
            r4 = 0
            return r4
        L13:
            if (r7 != 0) goto L3e
            r3 = 1
        L16:
            if (r6 != 0) goto L32
            if (r5 == 0) goto L32
            boolean r0 = com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch.LIZIZ
            if (r0 == 0) goto L32
            r2 = 1
        L1f:
            r1 = 0
            if (r6 == 0) goto L3c
            boolean r0 = enableAnchorStrategy()
            if (r0 == 0) goto L3c
            r0 = 1
        L29:
            if (r3 == 0) goto L40
            if (r2 != 0) goto L31
            if (r1 != 0) goto L31
            if (r0 == 0) goto L40
        L31:
            return r4
        L32:
            r2 = 0
            if (r6 != 0) goto L1f
            if (r5 != 0) goto L1f
            boolean r0 = com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch.LIZJ
            if (r0 == 0) goto L1f
            r1 = 1
        L3c:
            r0 = 0
            goto L29
        L3e:
            r3 = 0
            goto L16
        L40:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch.canUseNewStrategy(boolean, boolean, boolean, boolean):boolean");
    }

    @JvmStatic
    public static final boolean canUseOldStrategy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z && !z2 && !z3 && !z4 && !z5 && LJ) {
            return true;
        }
        return false;
    }
}
