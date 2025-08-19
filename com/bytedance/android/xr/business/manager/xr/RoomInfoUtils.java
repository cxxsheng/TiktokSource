package com.bytedance.android.xr.business.manager.xr;

import X.C1817110xHG;
import X.C1817510xHu;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.app.PendingIntent;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.business.XRSceneEnv$XRScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ArrayIteratorKt;

/* loaded from: classes31.dex */
public final class RoomInfoUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(93));

    public static XrRoomInfo LIZ() {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        return C1817510xHu.LIZJ();
    }

    public static boolean LIZJ() {
        boolean z;
        boolean z2;
        XrEnvImpl xrEnvImpl = XrEnvImpl.LIZ;
        XRSceneEnv$XRScene xRSceneEnv$XRSceneDetectCurrentScene = xrEnvImpl.detectCurrentScene(ActivityStack.getValidTopActivity());
        if (xRSceneEnv$XRSceneDetectCurrentScene == XRSceneEnv$XRScene.DY_LIVE_ANCHOR) {
            z = true;
        } else {
            z = false;
        }
        if (xRSceneEnv$XRSceneDetectCurrentScene == XRSceneEnv$XRScene.DY_LIVE_SHORT_VIDEO) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zLJ = LJ();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inLiveScene, current scene = ");
        sb.append(xRSceneEnv$XRSceneDetectCurrentScene);
        sb.append(", liveHost=");
        sb.append(z);
        sb.append(", isFeedLive=");
        sb.append(z2);
        sb.append(", isWatchLiveScene=");
        sb.append(zLJ);
        xrRtcLogger.LJI("RoomInfoUtils", StringBuilderCache.release(sb));
        if (z || z2 || zLJ || xrEnvImpl.detectCurrentScene(ActivityStack.getValidTopActivity()) == XRSceneEnv$XRScene.FORMAT) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        boolean z;
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack == null) {
            return false;
        }
        Iterator it = ArrayIteratorKt.iterator(activityStack);
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            if (activity != null && XrHostUtils.LIZLLL().LIZ(activity) && XrHostUtils.LIZLLL().LJ(activity)) {
                z = true;
            } else {
                z = false;
            }
            XRSceneEnv$XRScene xRSceneEnv$XRSceneDetectCurrentScene = XrEnvImpl.LIZ.detectCurrentScene(activity);
            if (z || xRSceneEnv$XRSceneDetectCurrentScene == XRSceneEnv$XRScene.DY_LIVE_AUDIENCE) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJFF() {
        boolean z;
        boolean z2;
        boolean z3;
        XrEnvImpl xrEnvImpl = XrEnvImpl.LIZ;
        XRSceneEnv$XRScene xRSceneEnv$XRSceneDetectCurrentScene = xrEnvImpl.detectCurrentScene(ActivityStack.getValidTopActivity());
        if (xRSceneEnv$XRSceneDetectCurrentScene == XRSceneEnv$XRScene.DY_LIVE_ANCHOR) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJ = LJ();
        if (zLJ && !((Boolean) LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (xRSceneEnv$XRSceneDetectCurrentScene == XRSceneEnv$XRScene.DY_LIVE_SHORT_VIDEO) {
            z3 = true;
        } else {
            z3 = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needBlockNotificationInLive, current scene = ");
        sb.append(xRSceneEnv$XRSceneDetectCurrentScene);
        sb.append(", liveHost=");
        sb.append(z);
        sb.append(", isFeedLive=");
        sb.append(z3);
        sb.append(", isWatchLiveScene=");
        sb.append(zLJ);
        sb.append(", enableShowVoipPushInWatchLive=");
        sb.append(((Boolean) LIZ.getValue()).booleanValue());
        xrRtcLogger.LJI("RoomInfoUtils", StringBuilderCache.release(sb));
        if (z || z2 || z3 || xrEnvImpl.detectCurrentScene(ActivityStack.getValidTopActivity()) == XRSceneEnv$XRScene.FORMAT) {
            return true;
        }
        return false;
    }

    public static XrRoomInfo LIZIZ(String str) {
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        return C1817110xHG.LIZJ(str);
    }

    public static boolean LIZLLL(Long l) {
        if (l != null && l.longValue() != 0 && l.longValue() != -1) {
            return true;
        }
        return false;
    }

    public static void LJI(boolean z, boolean z2, boolean z3, int i) throws PendingIntent.CanceledException {
        boolean z4;
        boolean z5;
        XrRoomInfo xrRoomInfoLIZ;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfoUtils recoveryCall, isFromWindow=");
        sb.append(z);
        sb.append(", voip alive=");
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        boolean z6 = true;
        if (C1817510xHu.LIZJ() != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        sb.append(z4);
        xrRtcLogger.LJI("CallFloatWindow", StringBuilderCache.release(sb));
        XrFeedShareSceneManager.a.getClass();
        if ((!XrFeedShareSceneManager.LJJ() || z2) && !z3 && !XrFeedShareSceneManager.k) {
            z5 = false;
        } else {
            z5 = true;
        }
        boolean zLJJ = XrFeedShareSceneManager.LJJ();
        XrFeedShareSceneManager.k = false;
        if (!z3 || XrFeedShareSceneManager.LJIILLIIL() || (xrRoomInfoLIZ = LIZ()) == null || (xrGameSceneManagerLJIJJLI = xrRoomInfoLIZ.LJIJJLI()) == null || xrGameSceneManagerLJIJJLI.LJII()) {
            z6 = false;
        }
        XrFeedShareSceneManager.l = z6;
        XrFeedShareSceneManager.LJII();
        if (C1817510xHu.LIZJ() != null) {
            C1817510xHu.LJFF(z, zLJJ, false, z5);
        }
    }
}
