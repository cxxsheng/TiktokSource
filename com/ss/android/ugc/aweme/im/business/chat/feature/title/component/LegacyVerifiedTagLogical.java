package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C0UUR;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;

/* loaded from: classes29.dex */
public final class LegacyVerifiedTagLogical extends BasicRipsLogic<C0UUR> {
    public final boolean shouldShowEnterpriseVerifyTag;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        setState(new ALambdaS918S0100000_34(this, 469));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LegacyVerifiedTagLogical(com.ss.android.ugc.aweme.rips.InjectionAware r5) {
        /*
            r4 = this;
            java.lang.String r0 = "injectionAware"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.<init>(r5)
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r4.getInjectionAware()
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo> r0 = com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo.class
            r3 = 0
            java.lang.Object r2 = r1.get(r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r2 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r2
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo
            if (r0 == 0) goto L35
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0uoM r1 = r0.getEnterprise()
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r2 = (com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo) r2
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r2.getFromUser()
            if (r0 == 0) goto L2b
            java.lang.String r3 = r0.getEnterpriseVerifyReason()
        L2b:
            boolean r0 = r1.LJFF(r3)
            if (r0 == 0) goto L35
            r0 = 1
        L32:
            r4.shouldShowEnterpriseVerifyTag = r0
            return
        L35:
            r0 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LegacyVerifiedTagLogical.<init>(com.ss.android.ugc.aweme.rips.InjectionAware):void");
    }
}
