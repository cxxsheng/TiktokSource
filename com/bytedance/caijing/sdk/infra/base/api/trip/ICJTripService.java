package com.bytedance.caijing.sdk.infra.base.api.trip;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.trip.bytesync.ITripByteSync;
import com.bytedance.caijing.sdk.infra.base.api.trip.performance.ICJTripPerformance;
import com.bytedance.caijing.sdk.infra.base.api.trip.sidebar.IHostSidebarComponent;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

/* loaded from: classes35.dex */
public interface ICJTripService extends ICJService {
    void blockJSBInvoke(String str, ICJContextProvider iCJContextProvider, Function0<Unit> function0, Function1<? super ICJContextProvider, Unit> function1);

    ITripByteSync getTripByteSync();

    ICJTripPerformance getTripPerformanceHelper(TripPerformanceContext tripPerformanceContext);

    IHostSidebarComponent getTripSidebarComponent();

    void openTripPage(Context context, TripContext tripContext);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void blockJSBInvoke$default(ICJTripService iCJTripService, String str, ICJContextProvider iCJContextProvider, Function0 function0, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    function1 = AFLambdaS389S0000000_31.get$arr$(18);
                }
                iCJTripService.blockJSBInvoke(str, iCJContextProvider, function0, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: blockJSBInvoke");
        }
    }
}
