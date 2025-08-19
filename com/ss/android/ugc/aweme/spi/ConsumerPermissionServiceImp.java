package com.ss.android.ugc.aweme.spi;

import X.C1088590eKE;
import X.C1093390eRy;
import X.C1975607hn;
import X.C20690315r0;
import X.C20690415r1;
import X.C20723115wI;
import X.C21629519e6;
import X.C821320W3r;
import X.C821330W3s;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.permission.BaseDownloadPermissionController;
import com.ss.android.ugc.aweme.permission.BaseDuetPermissionController;
import com.ss.android.ugc.aweme.permission.ChallengeDuetController;
import com.ss.android.ugc.aweme.permission.LongPressPanelDownloadPermissionController;
import com.ss.android.ugc.aweme.permission.LongPressPanelDuetController;
import com.ss.android.ugc.aweme.permission.SharePanelDownloadPermissionController;
import com.ss.android.ugc.aweme.permission.SharePanelDuetController;
import com.ss.android.ugc.aweme.permission.ThirdShareDownloadPermissionController;
import com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.PrivacyMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ConsumerPermissionServiceImp implements IConsumerPermissionService {
    public static volatile ConsumerPermissionServiceImp LIZ;

    public static ConsumerPermissionServiceImp LJIIJ() {
        if (LIZ == null) {
            synchronized (ConsumerPermissionServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new ConsumerPermissionServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZ(C1093390eRy longPressPanelCheckParams) {
        Intrinsics.checkNotNullParameter(longPressPanelCheckParams, "longPressPanelCheckParams");
        return LongPressPanelDownloadPermissionController.LJIIJ.LJIIJ(longPressPanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZJ(C20690415r1 challengeCheckParams) {
        Intrinsics.checkNotNullParameter(challengeCheckParams, "challengeCheckParams");
        return ChallengeDuetController.LJIIJ.LJIIJ(challengeCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LIZLLL(C20690315r0 thirdShareCheckParams) {
        Intrinsics.checkNotNullParameter(thirdShareCheckParams, "thirdShareCheckParams");
        return ThirdShareDownloadPermissionController.LJIIJ.LJIIJ(thirdShareCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJFF(C20690415r1 checkParams) {
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        return new BaseDuetPermissionController<C20690415r1>() { // from class: X.0l77
        }.LJIIJ(checkParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJI(C1088590eKE sharePanelCheckParams) {
        Intrinsics.checkNotNullParameter(sharePanelCheckParams, "sharePanelCheckParams");
        return SharePanelDuetController.LJIIJ.LJIIJ(sharePanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final C20723115wI LJII(C1088590eKE sharePanelCheckParams) {
        Intrinsics.checkNotNullParameter(sharePanelCheckParams, "sharePanelCheckParams");
        return SharePanelDownloadPermissionController.LJIIJ.LIZLLL(sharePanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final boolean LJIIIIZZ(C1093390eRy longPressPanelCheckParams) {
        Intrinsics.checkNotNullParameter(longPressPanelCheckParams, "longPressPanelCheckParams");
        return LongPressPanelDuetController.LJIIJ.LJIIJ(longPressPanelCheckParams);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final C20723115wI LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new BaseDownloadPermissionController<C20690415r1>() { // from class: X.15wA
        }.LIZLLL(new C20690415r1(aweme, "下载通用场景"));
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    public final void LIZIZ(Aweme aweme, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean z2 = !C21629519e6.LJJJJLL(aweme);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LIZ(aweme) && !C1975607hn.LIZJ(aweme)) {
            z = false;
        } else {
            z = true;
        }
        if (!aweme.isDownloadIgnoreVisibility() && z2 && z) {
            C821320W3r c821320W3r = new C821320W3r("awe_privacy_function_legacy_check", 1, "11");
            c821320W3r.LJFF = str;
            PrivacyMonitor.LIZ(new C821330W3s(c821320W3r));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    @Override // com.ss.android.ugc.aweme.privacy.service.IConsumerPermissionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C21629519e6.LJJJJLL(r5)
            r3 = 1
            r2 = r0 ^ 1
            boolean r0 = r5.isDuetIgnoreVisibility()
            if (r0 != 0) goto L4d
            boolean r0 = X.C1975607hn.LIZJ(r5)
            if (r0 != 0) goto L2c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LIZ(r5)
            if (r0 != 0) goto L2c
            boolean r0 = r1.LJII(r5)
            if (r0 != 0) goto L2c
            boolean r0 = r1.LJIIJJI(r5)
            if (r0 == 0) goto L4d
        L2c:
            r1 = 1
        L2d:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LIZ(r5)
            if (r1 != 0) goto L37
            if (r0 == 0) goto L4c
        L37:
            if (r2 == 0) goto L4c
            X.0W3r r2 = new X.0W3r
            java.lang.String r1 = "awe_privacy_function_legacy_check"
            java.lang.String r0 = "12"
            r2.<init>(r1, r3, r0)
            r2.LJFF = r6
            X.0W3s r0 = new X.0W3s
            r0.<init>(r2)
            com.ss.android.ugc.aweme.utils.PrivacyMonitor.LIZ(r0)
        L4c:
            return
        L4d:
            r1 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.spi.ConsumerPermissionServiceImp.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
