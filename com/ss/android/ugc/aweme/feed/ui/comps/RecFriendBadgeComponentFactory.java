package com.ss.android.ugc.aweme.feed.ui.comps;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RecFriendBadgeComponentFactory implements IBaseListFragmentComponentFactory {
    public static RecFriendBadgeComponentFactory LJJIIJ() {
        return new RecFriendBadgeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.ui.comps.RecFriendBadgeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecFriendBadgeComponent(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam r10) {
        /*
            r9 = this;
            java.lang.String r0 = "feedParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r1 = r10.getEventType()
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r8 = 0
            if (r0 == 0) goto L81
            X.119Z r0 = X.C119Z.LIZ
            int r0 = X.C119Z.LJII()
            if (r0 > 0) goto L81
            boolean r0 = com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper.LIZIZ()
            if (r0 == 0) goto L81
            X.10lR r4 = new X.10lR
            r4.<init>()
            com.bytedance.keva.Keva r0 = X.C1033120csl.LIZ
            java.lang.String r1 = r4.LIZ
            long r2 = r4.LIZIZ
            int r7 = r4.LIZJ
            if (r1 == 0) goto L81
            int r0 = r1.length()
            if (r0 == 0) goto L81
            if (r7 == 0) goto L81
            if (r7 < 0) goto L82
            java.lang.String r4 = X.C1033120csl.LIZ(r1)
            com.bytedance.keva.Keva r1 = X.C1033120csl.LIZ
            boolean r0 = r1.contains(r4)
            if (r0 == 0) goto L82
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
            java.util.Set r1 = r1.getStringSet(r4, r0)
            int r0 = r1.size()
            if (r0 < r7) goto L82
            long r5 = X.C1033120csl.LIZIZ()
            long r5 = r5 - r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.Iterator r4 = r1.iterator()
            r3 = 0
        L60:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L60
            long r1 = r0.longValue()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 < 0) goto L7f
            int r3 = r3 + 1
        L7f:
            if (r3 < r7) goto L60
        L81:
            return r8
        L82:
            X.0cvM r3 = new X.0cvM
            r3.<init>()
            int r0 = r3.LIZJ
            r5 = 0
            if (r0 <= 0) goto La7
            long r1 = r3.LIZIZ
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto La7
            com.bytedance.keva.Keva r1 = r3.LIZLLL
            java.lang.String r0 = r3.LJ
            long r3 = r1.getLong(r0, r5)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto La7
            long r1 = java.lang.System.currentTimeMillis()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto L81
        La7:
            X.10n2 r1 = X.C19391710n2.LIZIZ
            X.10bm r0 = r1.LJIIIIZZ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L81
            X.10bm r0 = r1.LJIIIIZZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L81
            X.10bm r0 = r1.LJIIIIZZ()
            boolean r0 = r0.LJI()
            if (r0 != 0) goto L81
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
            boolean r0 = r0.isPersonalRecommendOn()
            if (r0 == 0) goto L81
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0W5j r0 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.setting.PrivacySettingManager r0 = r0.LJIIIIZZ()
            int r0 = r0.getDecreaseRecFriend()
            if (r0 != 0) goto L81
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.RecFriendBadgeComponentFactory.LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }
}
