package com.ss.android.ugc.aweme.experiment;

import X.C2272511DqQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@ABKey("setting_live_kit_leak_opt_config")
/* loaded from: classes46.dex */
public final class SettingLiveKitLeakOptControlExp {

    @Group(isDefault = true, value = "配置")
    public static final C2272511DqQ LIZ = new C2272511DqQ(-1, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, 30, 30000, Boolean.FALSE, 100, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 20000, -1, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LivePlayActivity", "DetailActivity", "LiveBroadcastActivity"}), null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(96));

    public static C2272511DqQ LIZ() {
        return (C2272511DqQ) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        C2272511DqQ c2272511DqQLIZ = LIZ();
        if (c2272511DqQLIZ == null) {
            c2272511DqQLIZ = LIZ;
        }
        if (c2272511DqQLIZ.LJFF() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Boolean boolLJIILLIIL;
        if (!LIZIZ()) {
            return false;
        }
        C2272511DqQ c2272511DqQLIZ = LIZ();
        if (((c2272511DqQLIZ == null || (boolLJIILLIIL = c2272511DqQLIZ.LJIILLIIL()) == null) && (boolLJIILLIIL = LIZ.LJIILLIIL()) == null) || !boolLJIILLIIL.booleanValue()) {
            return false;
        }
        return true;
    }
}
