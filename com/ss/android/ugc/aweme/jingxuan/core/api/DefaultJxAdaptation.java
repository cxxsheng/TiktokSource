package com.ss.android.ugc.aweme.jingxuan.core.api;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class DefaultJxAdaptation implements IJxAdaptation {
    public static volatile DefaultJxAdaptation LIZ;

    public static DefaultJxAdaptation LJFF() {
        if (LIZ == null) {
            synchronized (DefaultJxAdaptation.class) {
                if (LIZ == null) {
                    LIZ = new DefaultJxAdaptation();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IJxAdaptation
    public final int LIZ(int i) {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IJxAdaptation
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IJxAdaptation
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.jingxuan.core.api.IJxAdaptation
    public final void LIZLLL() {
    }

    public static IJxAdaptation LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IJxAdaptation.class, false);
        if (serviceFromMap != null) {
            return (IJxAdaptation) serviceFromMap;
        }
        return LJFF();
    }
}
