package com.bytedance.android.shopping.abscontainer.commonbiz.helper;

import X.C337620D5h;
import X.C354710Dog;
import X.C354970Dp6;
import X.C356730Drw;
import X.InterfaceC355980Dqj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderLoadingHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(InterfaceC355980Dqj platformContainerDelegate, Boolean bool, boolean z, Map map, C356730Drw loadingObservableData) {
        Map mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(loadingObservableData, "loadingObservableData");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (z) {
                loadingObservableData.LIZJ(new C354970Dp6(true, false, true, true, 2));
                return;
            } else {
                loadingObservableData.LIZJ(new C354970Dp6(false, false, false, false, 14));
                return;
            }
        }
        if (z) {
            try {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("service", 61);
                pairArr[1] = TuplesKt.to("sdk_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loading_status", 1)));
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                pairArr[2] = TuplesKt.to("ext", C337620D5h.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_show_info", mapEmptyMap))));
                C354710Dog.LIZIZ(platformContainerDelegate, MapsKt__MapsKt.mapOf(pairArr), AFLambdaS417S0000000_4.get$arr$(13));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.abscontainer.commonbiz.h.OrderLoadingHelper", "tog1loa", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        try {
            C354710Dog.LIZIZ(platformContainerDelegate, MapsKt__MapsKt.mapOf(TuplesKt.to("service", 61), TuplesKt.to("sdk_info", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loading_status", 0)))), AFLambdaS417S0000000_4.get$arr$(14));
            loadingObservableData.LIZJ(new C354970Dp6(false, false, false, false, 14));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.abscontainer.commonbiz.h.OrderLoadingHelper", "tog1loa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
