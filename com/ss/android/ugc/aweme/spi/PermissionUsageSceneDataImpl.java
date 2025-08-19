package com.ss.android.ugc.aweme.spi;

import X.C21629519e6;
import X.C3302019t;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.permission.IPermissionUsageSceneDataProvider;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;

/* loaded from: classes44.dex */
public final class PermissionUsageSceneDataImpl implements IPermissionUsageSceneDataProvider {
    public static volatile PermissionUsageSceneDataImpl LIZ;

    public static PermissionUsageSceneDataImpl LJ() {
        if (LIZ == null) {
            synchronized (PermissionUsageSceneDataImpl.class) {
                if (LIZ == null) {
                    LIZ = new PermissionUsageSceneDataImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPermissionUsageSceneDataProvider LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPermissionUsageSceneDataProvider.class, false);
        if (serviceFromMap != null) {
            return (IPermissionUsageSceneDataProvider) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.permission.IPermissionUsageSceneDataProvider
    public final PermissionAwemeType LIZ(Aweme aweme) {
        if (C21629519e6.LJJJLZIJ(aweme)) {
            return PermissionAwemeType.STORY;
        }
        if (C21629519e6.LJJIL(aweme)) {
            return PermissionAwemeType.MOMENT;
        }
        return PermissionAwemeType.NORMAL;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.permission.IPermissionUsageSceneDataProvider
    public final int LIZIZ(String str) {
        Integer num = C3302019t.LIZ.get(str);
        if (num != null) {
            return num.intValue();
        }
        return R.drawable.__res_0x7f082fca;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0149, code lost:
    
        continue;
     */
    @Override // com.ss.android.ugc.aweme.privacy.service.permission.IPermissionUsageSceneDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends X.AbstractC1389580m9h> T LIZJ(X.C1348230l50 r12, X.C1389610m9k r13, java.lang.Class<T> r14) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl.LIZJ(X.0l50, X.0m9k, java.lang.Class):X.0m9h");
    }
}
