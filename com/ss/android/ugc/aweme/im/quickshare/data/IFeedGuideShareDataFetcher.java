package com.ss.android.ugc.aweme.im.quickshare.data;

import X.C0KA1;
import Y.AConsumerS123S0100000_36;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface IFeedGuideShareDataFetcher {
    int LIZ();

    void LIZIZ(Aweme aweme, Function1<? super List<FastShareTarget>, Unit> function1, Function1<? super Throwable, Unit> function12);

    public static final class DefaultImpls {
        public static int LIZIZ() {
            if (IMFeedShareGuideBarExperiment.LIZIZ().LJIIIZ() == 2) {
                return 1;
            }
            return IMFeedShareGuideBarExperiment.LIZIZ().LJIIIIZZ();
        }

        public static void LIZJ(IFeedGuideShareDataFetcher iFeedGuideShareDataFetcher, Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
            List listLIZ;
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
            int iLIZ = iFeedGuideShareDataFetcher.LIZ();
            ALambdaS125S0201000_36 aLambdaS125S0201000_36 = new ALambdaS125S0201000_36(iLIZ, (int) successCallback, (Function1<? super List<FastShareTarget>, Unit>) errorCallback, (Function1<? super Throwable, Unit>) 3);
            if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJI(), Boolean.TRUE) && IncentiveChatEntranceSetting.LIZIZ() && (listLIZ = C0KA1.LIZ()) != null && listLIZ.size() >= iLIZ) {
                C0KA1.LIZIZ(iLIZ, listLIZ).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS485S0200000_12((Function0) aLambdaS125S0201000_36, (Function0<Unit>) successCallback, (Function1<? super List<FastShareTarget>, Unit>) 124), 38), new AConsumerS123S0100000_36((Function1) new ALambdaS888S0100000_4(aLambdaS125S0201000_36, (Function0<Unit>) 284), 38));
            } else {
                aLambdaS125S0201000_36.invoke();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher r5, java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.feedguide.FastShareTarget> r6, kotlin.jvm.functions.Function1<? super java.util.List<com.ss.android.ugc.aweme.im.feedguide.FastShareTarget>, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r8) {
            /*
                java.lang.String r0 = "successCallback"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.lang.String r0 = "errorCallback"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                if (r6 == 0) goto L12
                boolean r0 = r6.isEmpty()
                if (r0 == 0) goto L3b
            L12:
                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.QUICK_SHARE
                java.lang.String r1 = "no contact, reset gone"
                r0 = 0
                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
                r8.invoke(r0)
                if (r6 != 0) goto L3b
                java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            L23:
                java.util.concurrent.CopyOnWriteArrayList r4 = new java.util.concurrent.CopyOnWriteArrayList
                r4.<init>(r0)
                boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImBeSharedGuidePresenterSetting.LIZ()
                if (r0 == 0) goto L66
                r2 = 0
                kotlin.jvm.internal.ALambdaS537S0200000_12 r1 = new kotlin.jvm.internal.ALambdaS537S0200000_12
                r0 = 38
                r1.<init>(r7, r4, r0)
                com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r5, r2, r1)
                return
            L3b:
                java.util.HashSet r4 = new java.util.HashSet
                r4.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r3 = r6.iterator()
            L49:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L23
                java.lang.Object r2 = r3.next()
                r1 = r2
                com.ss.android.ugc.aweme.im.feedguide.FastShareTarget r1 = (com.ss.android.ugc.aweme.im.feedguide.FastShareTarget) r1
                com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r1.LIZ
                java.lang.String r1 = r1.getSingleId()
                boolean r1 = r4.add(r1)
                if (r1 == 0) goto L49
                r0.add(r2)
                goto L49
            L66:
                r7.invoke(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher.DefaultImpls.LIZ(com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher, java.util.concurrent.CopyOnWriteArrayList, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
        }
    }
}
