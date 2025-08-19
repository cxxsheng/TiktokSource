package com.ss.android.ugc.aweme.feed.location;

import com.ss.android.ugc.aweme.feed.service.ILocationService;

/* loaded from: classes21.dex */
public final class LocationService implements ILocationService {
    public static volatile LocationService LIZ;

    public static LocationService LIZIZ() {
        if (LIZ == null) {
            synchronized (LocationService.class) {
                if (LIZ == null) {
                    LIZ = new LocationService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    @Override // com.ss.android.ugc.aweme.feed.service.ILocationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r7, com.bytedance.bpea.cert.token.TokenCert r8) {
        /*
            r6 = this;
            java.lang.String r0 = "cert"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.location.ForbidLocateSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L57
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.location.locate.ColdBootLocateExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.location.locate.ColdBootLocateExperiment$Config r0 = (com.ss.android.ugc.aweme.location.locate.ColdBootLocateExperiment.Config) r0
            boolean r0 = r0.isEnable()
            r3 = 1
            r5 = 0
            r4 = 0
            if (r0 != 0) goto Leb
            com.bytedance.ies.abmock.ConfigCenter r1 = com.bytedance.ies.abmock.ConfigCenter.getInstance()
            java.lang.String r0 = "LegoPreload_ahead_locate"
            java.lang.Object r1 = r1.getValueByKey(r0, r3)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L3c
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L3c
            int r0 = r1.length()
            if (r0 != 0) goto Leb
        L3c:
            r0 = 0
        L3d:
            r2 = 31744(0x7c00, float:4.4483E-41)
            if (r0 == 0) goto L58
            X.0iZI r0 = X.C1251660iZF.LIZ
            if (r0 == 0) goto L4b
            int r0 = r0.getBootType()
            if (r0 != r3) goto L58
        L4b:
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "cold_boot_remove_feed_locate"
            boolean r0 = r1.getBooleanValue(r3, r0, r2, r5)
            if (r0 == 0) goto L58
        L57:
            return
        L58:
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "location_try_hot_boot_locate"
            boolean r0 = r0.getBooleanValue(r3, r1, r2, r5)
            if (r0 == 0) goto L6e
            X.0iZI r0 = X.C1251660iZF.LIZ
            if (r0 == 0) goto L6e
            int r0 = r0.getBootType()
            if (r0 != r3) goto L57
        L6e:
            int r0 = X.C1269920j2h.LIZ
            int r0 = r0 + 1
            X.C1269920j2h.LIZ = r0
            boolean r0 = X.C1269920j2h.LIZIZ
            if (r0 != 0) goto Lb2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment$Config r0 = (com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.Config) r0
            int r0 = r0.getVideoIndex()
            if (r0 < 0) goto Lb2
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            boolean r0 = r0.getBooleanValue(r3, r1, r2, r5)
            if (r0 != 0) goto Lb2
            X.C1269920j2h.LIZIZ = r3
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r1 = r0.getAppEnterBackgroundOb()
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            r0 = 68
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r2 = kotlin.jvm.internal.AFLambdaS385S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r2 = (kotlin.jvm.internal.AFLambdaS385S0000000_27) r2
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 43
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        Lb2:
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.LIZ
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment$Config r0 = (com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.Config) r0
            int r0 = r0.getVideoIndex()
            if (r0 == r7) goto Lce
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment$Config r0 = (com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.Config) r0
            int r1 = r0.getVideoIndex()
            int r0 = X.C1269920j2h.LIZ
            if (r1 != r0) goto L57
        Lce:
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            com.ss.android.ugc.aweme.location.SimpleLocationHelper r2 = r0.getINSTANCE()
            X.0cOV r1 = new X.0cOV
            r1.<init>()
            java.lang.Object r0 = r3.getValue()
            com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment$Config r0 = (com.ss.android.ugc.aweme.feed.location.FeedLocateExperiment.Config) r0
            boolean r0 = r0.getOnlyNetworkLocate()
            r0 = r0 ^ 1
            r1.LIZ = r0
            r2.tryToLocate(r8, r4, r1)
            return
        Leb:
            r0 = 1
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.location.LocationService.LIZ(int, com.bytedance.bpea.cert.token.TokenCert):void");
    }
}
