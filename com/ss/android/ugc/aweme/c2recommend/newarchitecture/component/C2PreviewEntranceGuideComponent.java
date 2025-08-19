package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C14LE;
import X.C1B8J;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class C2PreviewEntranceGuideComponent extends C1B8J {
    public boolean b;
    public final C14LE c = new InterfaceC1234520i7b() { // from class: X.14LE
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (!Intrinsics.areEqual(tabId, "homepage_square")) {
                return;
            }
            this.a.b = true;
        }
    };

    @Override // X.C1B8J
    public final void LJIJ() {
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(this.c, "homepage_hot_container");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r7 == false) goto L30;
     */
    @Override // X.C1B8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(boolean r7) {
        /*
            r6 = this;
            X.14HV r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntryMoveGuideExp.LIZ()
            r2 = 0
            if (r0 == 0) goto L8e
            int r0 = r0.LIZIZ()
            int r5 = r0 * 1000
        Ld:
            X.1BBY r0 = X.C1BBR.LJII(r6)
            X.1BCP r0 = r0.LIZJ()
            java.lang.String r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.REPEAT_CLICK_TOP_TAB
            java.lang.String r0 = r0.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            if (r7 == 0) goto L36
            boolean r0 = r6.b
            if (r0 == 0) goto L36
            android.os.Handler r4 = com.ss.android.ugc.aweme.GoldBoosterKtxKt.getMainThreadHandler()
            X.14HU r3 = new X.14HU
            r3.<init>()
            long r0 = (long) r5
            r4.postDelayed(r3, r0)
        L36:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedTopRecEntryReversedExp.LIZ
            java.lang.Object r0 = r0.getValue()
            X.02vu r0 = (X.C789102vu) r0
            if (r0 == 0) goto L80
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L80
            X.1BBY r0 = X.C1BBR.LJII(r6)
            X.1BCP r0 = r0.LIZJ()
            java.lang.String r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.CLICK_HOME_VIEW
            java.lang.String r0 = r0.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L80
            X.14LF r0 = X.C14LF.LIZIZ
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L80
            if (r7 == 0) goto L82
            boolean r0 = r6.b
            if (r0 == 0) goto L78
            java.lang.Class<com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService> r0 = com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r2)
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService r0 = (com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService) r0
        L75:
            r0.LIZJ()
        L78:
            r6.b = r2
        L7a:
            return
        L7b:
            com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl r0 = com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl.LJFF()
            goto L75
        L80:
            if (r7 != 0) goto L78
        L82:
            X.1D5G r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r1 == 0) goto L7a
            java.lang.String r0 = "homepage_home"
            r1.Bh1(r0)
            return
        L8e:
            r5 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.C2PreviewEntranceGuideComponent.LJJIIJ(boolean):void");
    }
}
