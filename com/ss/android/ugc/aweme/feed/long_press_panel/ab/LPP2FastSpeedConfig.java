package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import X.C779540UbF;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("lpp_to_fast_speed_config")
/* loaded from: classes13.dex */
public final class LPP2FastSpeedConfig {

    @Group(isDefault = true, value = "默认关闭")
    public static final C779540UbF LIZ = new C779540UbF(false, 400, 10);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(566));

    public static long LIZIZ() {
        return RangesKt___RangesKt.coerceAtLeast(((C779540UbF) LIZIZ.getValue()).LIZIZ(), 0L);
    }

    public static boolean LIZ() {
        if (((C779540UbF) LIZIZ.getValue()).LIZ() && !PadCommonServiceImpl.LIZJ().isPad() && !FoldCommonServiceImpl.LJFF().isFoldDevice()) {
            return true;
        }
        return false;
    }
}
