package com.ss.android.ugc.aweme.miniapp_distribute;

import X.C0JRW;
import X.C19868312hi;
import X.C19868612hl;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MiniAppDistributeService implements IMiniAppDistributeService {
    public static volatile MiniAppDistributeService LIZ;

    public static MiniAppDistributeService LJFF() {
        if (LIZ == null) {
            synchronized (MiniAppDistributeService.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppDistributeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService
    public final boolean LIZJ() {
        C19868612hl c19868612hl = C0JRW.LIZ;
        BdpManager.getInst();
        return C0JRW.LIZ.LJ();
    }

    public static IMiniAppDistributeService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppDistributeService.class, false);
        if (serviceFromMap != null) {
            return (IMiniAppDistributeService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService
    public final a LIZIZ(C19868312hi sceneParams) {
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        String str = a.LJ;
        return new a(sceneParams);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService
    public final boolean LIZLLL(String str) {
        if (str == null) {
            return false;
        }
        C19868612hl c19868612hl = C0JRW.LIZ;
        List<String> listLIZJ = C0JRW.LIZ.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ.contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005b A[PHI: r11
      0x005b: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:27:0x0059, B:25:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061 A[PHI: r11
      0x0061: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:27:0x0059, B:29:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0102  */
    @Override // com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r18, java.lang.String r19, com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType r20) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService.LIZ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType):java.lang.String");
    }
}
