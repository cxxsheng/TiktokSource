package com.bytedance.locallife.service;

import X.C1903320zWJ;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LocalLifePoiMonitorService implements IPoiMonitorService {
    public static volatile LocalLifePoiMonitorService LIZ;

    public static LocalLifePoiMonitorService LJIIIZ() {
        if (LIZ == null) {
            synchronized (LocalLifePoiMonitorService.class) {
                if (LIZ == null) {
                    LIZ = new LocalLifePoiMonitorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LIZJ() {
        C1903320zWJ.LJI = null;
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LJ() {
        C1903320zWJ.LJII = null;
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final Long LIZIZ() {
        return C1903320zWJ.LJI;
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final Long LJI() {
        return C1903320zWJ.LJII;
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LJFF() {
        C1903320zWJ.LIZLLL.remove();
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final String getUUID() {
        return C1903320zWJ.LIZLLL.get();
    }

    public static IPoiMonitorService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiMonitorService.class, false);
        if (serviceFromMap != null) {
            return (IPoiMonitorService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void setUUID(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C1903320zWJ.LIZLLL(uuid);
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LIZ(long j) {
        C1903320zWJ.LJIIIIZZ = Long.valueOf(j);
        C1903320zWJ.LJIIJ = Long.valueOf(System.currentTimeMillis());
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LIZLLL(long j) {
        if (C1903320zWJ.LJI == null) {
            C1903320zWJ.LJI = Long.valueOf(j);
            C1903320zWJ.LJIIIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // com.bytedance.locallife.service.IPoiMonitorService
    public final void LJII(long j) {
        if (C1903320zWJ.LJII == null) {
            C1903320zWJ.LJII = Long.valueOf(j);
            C1903320zWJ.LJIIIZ = Long.valueOf(System.currentTimeMillis());
        }
    }
}
