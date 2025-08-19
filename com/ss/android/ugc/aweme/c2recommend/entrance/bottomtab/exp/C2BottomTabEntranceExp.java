package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.exp;

import X.C1275550jBm;
import X.C855570Xaa;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabStyleConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

@NoCache
@ABKey("c2_homepage_button_config")
/* loaded from: classes14.dex */
public final class C2BottomTabEntranceExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C855570Xaa LIZ;
    public static final Lazy LIZIZ;

    static {
        EventBusWrapper.register(new C2BottomTabEntranceExp());
        LIZ = new C855570Xaa(null, null);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(179));
    }

    @Subscribe
    public final void onABRequestReturnEvent(C1275550jBm event) {
        int iHashCode;
        BaseEntranceConfig baseEntranceConfigLIZIZ;
        BaseEntranceConfig baseEntranceConfigLIZ;
        BaseEntranceConfig baseEntranceConfigLIZIZ2;
        BaseEntranceConfig baseEntranceConfigLIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.d("C2BottomTabEntranceExp", "onABRequestReturnEvent start");
        C855570Xaa c855570Xaa = (C855570Xaa) ABManager.getInstance().getValueSafely(false, "c2_homepage_button_config", 31744, C855570Xaa.class, LIZ);
        ALog.d("C2BottomTabEntranceExp", "onABRequestReturnEvent config: " + c855570Xaa);
        if (c855570Xaa != null) {
            iHashCode = c855570Xaa.hashCode();
        } else {
            iHashCode = 0;
        }
        Lazy lazy = LIZIZ;
        int iHashCode2 = ((C855570Xaa) lazy.getValue()).hashCode();
        if (c855570Xaa != null && Intrinsics.areEqual(c855570Xaa.LIZ(), Boolean.TRUE)) {
            if (iHashCode == iHashCode2) {
                ALog.d("C2BottomTabEntranceExp", "onABRequestReturnEvent newConfig not change");
                C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ = ((C855570Xaa) lazy.getValue()).LIZIZ();
                if (c2BottomTabStyleConfigLIZIZ != null && c2BottomTabStyleConfigLIZIZ.LIZLLL() && (baseEntranceConfigLIZ2 = c2BottomTabStyleConfigLIZIZ.LIZ()) != null) {
                    baseEntranceConfigLIZ2.LJFF();
                }
                C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ2 = ((C855570Xaa) lazy.getValue()).LIZIZ();
                if (c2BottomTabStyleConfigLIZIZ2 != null && c2BottomTabStyleConfigLIZIZ2.LIZLLL() && (baseEntranceConfigLIZIZ2 = c2BottomTabStyleConfigLIZIZ2.LIZIZ()) != null) {
                    baseEntranceConfigLIZIZ2.LJFF();
                    return;
                }
                return;
            }
            ALog.d("C2BottomTabEntranceExp", "onABRequestReturnEvent newConfig change");
            C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ3 = c855570Xaa.LIZIZ();
            if (c2BottomTabStyleConfigLIZIZ3 != null && c2BottomTabStyleConfigLIZIZ3.LIZLLL() && (baseEntranceConfigLIZ = c2BottomTabStyleConfigLIZIZ3.LIZ()) != null) {
                baseEntranceConfigLIZ.LJFF();
            }
            C2BottomTabStyleConfig c2BottomTabStyleConfigLIZIZ4 = c855570Xaa.LIZIZ();
            if (c2BottomTabStyleConfigLIZIZ4 == null || !c2BottomTabStyleConfigLIZIZ4.LIZLLL() || (baseEntranceConfigLIZIZ = c2BottomTabStyleConfigLIZIZ4.LIZIZ()) == null) {
                return;
            }
            baseEntranceConfigLIZIZ.LJFF();
        }
    }
}
