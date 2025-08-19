package com.bytedance.android.livesdk.utils;

import X.C1892107Mm;
import X.C1892707Ms;
import X.C274780Aj3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePanelsOptUtil {
    public static long LIZ = -1;
    public static boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(347));

    @JvmStatic
    public static final void LJ() {
        LIZ = System.currentTimeMillis();
        LIZIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longPanel startTime:");
        sb.append(LIZ);
        ALogger.i("LivePanelsOptUtil", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ALogger.i("LivePanelsOptUtil", str);
    }

    public static boolean LIZIZ(DataCenter dataCenter) {
        boolean zAreEqual;
        if (dataCenter != null) {
            zAreEqual = Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return !zAreEqual;
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        C1892107Mm c1892107MmLIZ;
        if (!LIZIZ(dataCenter) || (c1892107MmLIZ = ((C1892707Ms) LIZJ.getValue()).LIZ()) == null || !c1892107MmLIZ.LIZ() || !c1892107MmLIZ.LIZIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(DataCenter dataCenter) {
        long liveRoomMode;
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("longPanel startTime:");
        sb.append(LIZ);
        sb.append(" endTime:");
        sb.append(jCurrentTimeMillis);
        sb.append(", duration:");
        sb.append(j);
        ALogger.i("LivePanelsOptUtil", StringBuilderCache.release(sb));
        if (LIZIZ) {
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("duration", String.valueOf(j));
            if (iRoom != null) {
                liveRoomMode = iRoom.getLiveRoomMode();
            } else {
                liveRoomMode = -1;
            }
            pairArr[1] = TuplesKt.to("live_mode", String.valueOf(liveRoomMode));
            middlewareLiveLoggerInst.sendLog("livesdk_lp_panel_duration", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, C274780Aj3.class);
        }
        LIZIZ = false;
    }
}
