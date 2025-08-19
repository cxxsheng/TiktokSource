package com.ss.android.ugc.aweme.commercialize.service;

import X.C21415718ki;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.log.AdComponentMonitorLog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdComponentMonitorLogService implements IAdComponentMonitorLogService {
    public static volatile AdComponentMonitorLogService LIZ;

    public static AdComponentMonitorLogService LJFF() {
        if (LIZ == null) {
            synchronized (AdComponentMonitorLogService.class) {
                if (LIZ == null) {
                    LIZ = new AdComponentMonitorLogService();
                }
            }
        }
        return LIZ;
    }

    public static IAdComponentMonitorLogService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdComponentMonitorLogService.class, false);
        if (serviceFromMap != null) {
            return (IAdComponentMonitorLogService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // X.InterfaceC1293450jee
    public final void LIZ(List<Aweme> list) {
        AdComponentMonitorLog.LIZ.LIZ(list);
    }

    @Override // X.InterfaceC1293450jee
    public final void LIZJ(List<Aweme> list) {
        AdComponentMonitorLog.LIZ.LIZJ(list);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService
    public final void LIZIZ(C21415718ki param) {
        Intrinsics.checkNotNullParameter(param, "param");
        AdComponentMonitorLog.LIZ.LIZIZ(param);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService
    public final void LIZLLL(int i, Long l, String label, String str, String str2) {
        String string;
        Intrinsics.checkNotNullParameter(label, "label");
        AdComponentMonitorLog adComponentMonitorLog = AdComponentMonitorLog.LIZ;
        if (l == null || (string = l.toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        C21415718ki c21415718ki = new C21415718ki("redpacket", label, i);
        c21415718ki.LIZLLL = str2;
        c21415718ki.LJ = string;
        c21415718ki.LJFF = str;
        adComponentMonitorLog.LIZIZ(c21415718ki);
    }
}
