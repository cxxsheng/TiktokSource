package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1254950ieY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.ISurfaceSnapShotService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SurfaceSnapShotServiceImpl implements ISurfaceSnapShotService {
    public static volatile SurfaceSnapShotServiceImpl LIZ;

    public static SurfaceSnapShotServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SurfaceSnapShotServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SurfaceSnapShotServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.ISurfaceSnapShotService
    public final boolean isV3Enable() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isV3Enable: ");
        if (SurfaceSnapShotAB.LIZIZ() && SurfaceSnapShotAB.LIZ().getPlayStrategy() == 3) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(',');
        sb.append(!C1254950ieY.LIZIZ);
        sb.append(',');
        sb.append(!SnapShotManager.LIZ().LIZIZ());
        sb.append(',');
        sb.append(!SnapShotManager.LIZ().LIZIZ());
        sb.append(',');
        Lazy lazy = SnapShotFeedDataMonitor.LIZLLL;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        ALog.e("SnapShotLogger", StringBuilderCache.release(sb), new Throwable());
        if (C1254950ieY.LIZIZ || !SurfaceSnapShotAB.LIZIZ() || SurfaceSnapShotAB.LIZ().getPlayStrategy() != 3 || ((Boolean) SnapShotAdUtil.LIZLLL.getValue()).booleanValue() || SnapShotManager.LIZ().LIZIZ() || !((Boolean) lazy.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.ISurfaceSnapShotService
    public final void appendInfo(HashMap<String, String> map, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(map, "map");
        String str3 = map.get("is_first");
        String str4 = ProfileManager.VERSION;
        if (Intrinsics.areEqual(str3, ProfileManager.VERSION) && Intrinsics.areEqual(str, String.valueOf(SnapShotFeedDataMonitor.LIZ))) {
            if (!SnapShotPlayer.LIZ) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("snapshot_try_play", str2);
            if (!SnapShotPlayer.LIZJ) {
                str4 = "0";
            }
            map.put("snapshot_play_status", str4);
            map.put("snapshot_play_strategy", String.valueOf(SurfaceSnapShotAB.LIZ().getPlayStrategy()));
            map.put("snapshot_play_source_id", String.valueOf(SnapShotFeedDataMonitor.LIZ));
        }
    }
}
