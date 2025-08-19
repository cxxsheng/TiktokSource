package com.ss.android.ugc.aweme.feed.skylight.container;

import X.C141Y;
import X.C19826012at;
import X.C939740aS9;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FollowSkyLiveMonitor {
    public static final Companion LIZ = new Companion();

    public static final class Companion {
        @JvmStatic
        public final void monitorSkyEmpty() {
            C19826012at c19826012atLJIILIIL;
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (c19826012atLJIILIIL = iLiveOuterServiceLLLLLLIL.LJIILIIL()) != null) {
                c19826012atLJIILIIL.LIZJ("ttlive_follow_sky_all", 2, new JSONObject());
            }
            ALog.e("ttlive_follow_sky_monitor", "follow_sky_empty");
        }

        @JvmStatic
        public final void monitorSkyFail(Throwable throwable) {
            C19826012at c19826012atLJIILIIL;
            C19826012at c19826012atLJIILIIL2;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            try {
                new JSONObject().put("error_msg", throwable.toString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.fol36", "moskyfa", "org/json/JSONException", ProfileManager.VERSION);
                ALog.e("ttlive_follow_sky_monitor", "json", e);
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (c19826012atLJIILIIL2 = iLiveOuterServiceLLLLLLIL.LJIILIIL()) != null) {
                c19826012atLJIILIIL2.LIZJ("ttlive_follow_sky_all", 1, new JSONObject());
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 != null && (c19826012atLJIILIIL = iLiveOuterServiceLLLLLLIL2.LJIILIIL()) != null) {
                c19826012atLJIILIIL.LIZJ("ttlive_follow_sky_error", 1, new JSONObject());
            }
            ALog.e("ttlive_follow_sky_monitor", "follow_sky_error", throwable);
        }

        @JvmStatic
        public final void monitorSkySuccess(List<? extends C141Y> roomList) {
            Room roomLIZJ;
            C19826012at c19826012atLJIILIIL;
            Intrinsics.checkNotNullParameter(roomList, "roomList");
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (c19826012atLJIILIIL = iLiveOuterServiceLLLLLLIL.LJIILIIL()) != null) {
                c19826012atLJIILIIL.LIZJ("ttlive_follow_sky_all", 0, new JSONObject());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = roomList.iterator();
            while (it.hasNext()) {
                C939740aS9 c939740aS9 = ((C141Y) it.next()).LIZIZ;
                if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                    arrayList.add(String.valueOf(roomLIZJ.getId()));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("follow_sky_success_roomids:");
            sb.append(arrayList);
            ALog.e("ttlive_follow_sky_monitor", StringBuilderCache.release(sb));
        }
    }
}
