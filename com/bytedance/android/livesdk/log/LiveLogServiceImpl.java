package com.bytedance.android.livesdk.log;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C971020bGb;
import X.C971030bGc;
import X.C971040bGd;
import X.C971050bGe;
import X.C971060bGf;
import X.C971070bGg;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.kmp.live.service.ILiveLogServiceApi;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LiveLogServiceImpl implements ILiveLogServiceApi {
    public static volatile LiveLogServiceImpl LIZ;

    public static LiveLogServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (LiveLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.live.service.ILiveLogServiceApi
    public final Map<String, String> LJJIJIIJI(List<? extends C971050bGe> logFilterParams) {
        ILiveLogFilter filter;
        Intrinsics.checkNotNullParameter(logFilterParams, "logFilterParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C971050bGe c971050bGe : logFilterParams) {
            if (c971050bGe instanceof C971040bGd) {
                ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(LiveShareLog.class);
                if (filter2 != null) {
                    LiveShareLog liveShareLog = new LiveShareLog();
                    liveShareLog.LIZ = ((C971040bGd) c971050bGe).LIZ;
                    filter2.filter(linkedHashMap, liveShareLog);
                }
            } else if (c971050bGe instanceof C971070bGg) {
                ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(FollowLog.class);
                if (filter3 != null) {
                    C971070bGg c971070bGg = (C971070bGg) c971050bGe;
                    filter3.filter(linkedHashMap, new FollowLog(c971070bGg.LIZ, c971070bGg.LIZIZ, c971070bGg.LIZJ));
                }
            } else if (c971050bGe instanceof C971060bGf) {
                ILiveLogFilter filter4 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter4 != null) {
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    C971060bGf c971060bGf = (C971060bGf) c971050bGe;
                    c274780Aj3.LIZIZ = c971060bGf.LIZIZ;
                    c274780Aj3.LIZ = c971060bGf.LIZ;
                    filter4.filter(linkedHashMap, c274780Aj3);
                }
            } else if (c971050bGe instanceof C971030bGc) {
                ILiveLogFilter filter5 = C2359291HGy.LIZLLL().getFilter(RecommendSourceLog.class);
                if (filter5 != null) {
                    filter5.filter(linkedHashMap);
                }
            } else if ((c971050bGe instanceof C971020bGb) && (filter = C2359291HGy.LIZLLL().getFilter(LiveAdLog.class)) != null) {
                filter.filter(linkedHashMap, LiveAdLog.inst());
            }
        }
        ILiveLogFilter filter6 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter6 != null) {
            filter6.filter(linkedHashMap);
        }
        return linkedHashMap;
    }
}
