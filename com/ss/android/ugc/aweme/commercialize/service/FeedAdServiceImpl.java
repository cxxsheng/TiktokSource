package com.ss.android.ugc.aweme.commercialize.service;

import X.C1567480qmd;
import X.C1572920qvP;
import X.C21403218ih;
import X.C938320aPr;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.AdHybridInteractionPreloadServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionPreloadService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedAdServiceImpl implements IFeedAdService {
    public static volatile FeedAdServiceImpl LIZ;

    public static FeedAdServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (FeedAdServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedAdServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IFeedAdService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdService) serviceFromMap;
        }
        return LJ();
    }

    public static void LJFF(Aweme aweme) {
        List<AdLynxContainerModel> adLynxContainerModel;
        IAdHybridInteractionPreloadService iAdHybridInteractionPreloadServiceLIZJ;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        C1572920qvP c1572920qvPLIZ = C1567480qmd.LIZ(aweme);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridInteractionPreloadService.class, false);
        if (serviceFromMap != null) {
            iAdHybridInteractionPreloadServiceLIZJ = (IAdHybridInteractionPreloadService) serviceFromMap;
        } else {
            iAdHybridInteractionPreloadServiceLIZJ = AdHybridInteractionPreloadServiceImpl.LIZJ();
        }
        iAdHybridInteractionPreloadServiceLIZJ.LIZIZ(adLynxContainerModel, c1572920qvPLIZ);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdService
    public final void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && !SplashAdServices.getSplashAdService().LJIIIIZZ(aweme)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme2 = (Aweme) it.next();
            C21403218ih c21403218ih = C21403218ih.LIZ;
            c21403218ih.getClass();
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            if (!TextUtils.isEmpty(aweme2.getAid())) {
                C21403218ih.LIZ(c21403218ih, aweme2, i, -1, false, 8);
                C21403218ih.LIZIZ(aweme2);
            }
            LJFF(aweme2);
        }
        RewardedAdFeedServiceDefault.LIZ().onFeedFetchData(list);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdService
    public final void LIZJ(Integer num, List list) {
        int iIntValue;
        int iIntValue2;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && !SplashAdServices.getSplashAdService().LJIIIIZZ(aweme)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                LJI(iIntValue, aweme2, false);
                List<Aweme> adCandidatesList = aweme2.getAdCandidatesList();
                if (adCandidatesList != null) {
                    for (Aweme aweme3 : adCandidatesList) {
                        Intrinsics.checkNotNull(aweme3);
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        LJI(iIntValue2, aweme3, true);
                    }
                }
                LJFF(aweme2);
            }
            RewardedAdFeedServiceDefault.LIZ().onFeedFetchData(list);
        }
    }

    public static void LJI(int i, Aweme aweme, boolean z) {
        C938320aPr.LIZIZ.LIZJ(2, aweme);
        C21403218ih c21403218ih = C21403218ih.LIZ;
        c21403218ih.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!TextUtils.isEmpty(aweme.getAid())) {
            C21403218ih.LIZ(c21403218ih, aweme, 0, i, z, 2);
            C21403218ih.LIZIZ(aweme);
        }
        CouponServiceImpl.LJ().LIZLLL(aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[PHI: r3
      0x009b: PHI (r3v4 org.json.JSONObject) = (r3v2 org.json.JSONObject), (r3v2 org.json.JSONObject), (r3v5 org.json.JSONObject) binds: [B:40:0x0099, B:33:0x0089, B:39:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Integer r11, java.lang.String r12, java.util.List r13) {
        /*
            r10 = this;
            if (r13 == 0) goto Lf5
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto Lf5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r3 = r13.iterator()
        L11:
            boolean r0 = r3.hasNext()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L3a
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L11
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            if (r0 == 0) goto L11
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashAdService()
            boolean r0 = r0.LJIIIIZZ(r1)
            if (r0 != 0) goto L11
            r6.add(r2)
            goto L11
        L3a:
            java.util.Iterator r9 = r6.iterator()
            r3 = 0
        L3f:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ld4
            java.lang.Object r2 = r9.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r11 == 0) goto Ld1
            int r0 = r11.intValue()
        L51:
            LJI(r0, r2, r4)
            java.util.List r0 = r2.getAdCandidatesList()
            if (r0 == 0) goto L79
            java.util.Iterator r6 = r0.iterator()
        L5e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            if (r11 == 0) goto L77
            int r0 = r11.intValue()
        L73:
            LJI(r0, r1, r5)
            goto L5e
        L77:
            r0 = -1
            goto L73
        L79:
            r2.satiParamForPitaya = r12
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.ab.AdStrategyExtractOptAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L99
            if (r3 != 0) goto L9b
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9e
            if (r12 != 0) goto L95
            java.lang.String r0 = ""
        L91:
            r1.<init>(r0)     // Catch: java.lang.Exception -> L9e
            goto L97
        L95:
            r0 = r12
            goto L91
        L97:
            r3 = r1
            goto L9b
        L99:
            if (r3 == 0) goto Lb1
        L9b:
            r2.satiParamForPitayaJson = r3
            goto Lb1
        L9e:
            r8 = move-exception
            java.lang.String r7 = "c.s.a.u.aw.com1.se.fee305"
            java.lang.String r6 = "prawli"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r1, r0)
            java.lang.String r1 = "FeedAdServiceImpl"
            java.lang.String r0 = "parse satiParamForPitaya error"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LIZLLL(r1, r0, r8)
        Lb1:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.LidarXMockLocalTestSwitch.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.local_test.LocalTestApi r0 = com.ss.android.ugc.aweme.local_test.LocalTest.get()
            com.ss.android.ugc.aweme.local_test.services.lidar.ILidarXMockService r0 = r0.getLidarMockService()
            if (r0 == 0) goto Lcc
            r0.tryToMock(r2)
        Lcc:
            LJFF(r2)
            goto L3f
        Ld1:
            r0 = -1
            goto L51
        Ld4:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.DolphinFeatureSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.13EB r0 = (X.C13EB) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lee
            com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService r0 = com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureServiceImpl.LJ()
            r0.LIZIZ()
            com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureDelegate r0 = com.ss.android.ugc.aweme.rank.impl.feature.AdFeatureDelegate.LIZ
            r0.LIZIZ(r12, r13)
        Lee:
            com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService r0 = com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault.LIZ()
            r0.onFeedFetchData(r13)
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl.LIZIZ(java.lang.Integer, java.lang.String, java.util.List):void");
    }
}
