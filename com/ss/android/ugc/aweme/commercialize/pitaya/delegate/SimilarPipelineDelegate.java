package com.ss.android.ugc.aweme.commercialize.pitaya.delegate;

import X.C13HS;
import X.InterfaceC20022313Fq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.SimilarAdQueryInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdStatus;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimilarPipelineDelegate implements InterfaceC20022313Fq {
    public static final SimilarPipelineDelegate LIZ = new SimilarPipelineDelegate();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(199));
    public static final TransmitHandler LIZJ;
    public static final Lazy LIZLLL;
    public static volatile String LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimilarPipelineDelegate_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    }

    @Override // X.InterfaceC20022313Fq
    public final void LIZ(final Aweme gap0Aweme) {
        Intrinsics.checkNotNullParameter(gap0Aweme, "gap0Aweme");
        LIZJ.post(new Runnable() { // from class: X.13Fs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> lokiComponents;
                Iterator<String> it;
                SimilarAdInfo similarAdInfo;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(gap0Aweme);
                if (awemeRawAdLIZIZ != null && (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) != null) {
                    similarAdInfo.setAsyncSimilarStatus(SimilarAdStatus.GAP_0_FAILED);
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(gap0Aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    awemeRawAdLIZIZ2.setEnableSimilarAd(false);
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(gap0Aweme);
                if (awemeRawAdLIZIZ3 != null && (lokiComponents = awemeRawAdLIZIZ3.getLokiComponents()) != null && (it = lokiComponents.iterator()) != null) {
                    while (it.hasNext()) {
                        if (C13HS.LIZJ(it.next())) {
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    public static void LIZJ(SimilarAdQueryInfo similarAdQueryInfo, SimilarAdModel similarAdModel, long j) {
        if (similarAdQueryInfo != null && similarAdModel != null) {
            AdDislikeModel adDislikeModelLIZIZ = similarAdQueryInfo.LIZIZ();
            int iLIZJ = similarAdQueryInfo.LIZJ();
            List<AdFeedbackTag> listLIZLLL = similarAdQueryInfo.LIZLLL();
            String strLJII = similarAdQueryInfo.LJII();
            String str = "";
            if (strLJII == null) {
                strLJII = "";
            }
            List<String> listLJIIIIZZ = similarAdQueryInfo.LJIIIIZZ();
            String strLJ = similarAdQueryInfo.LJ();
            if (strLJ != null) {
                str = strLJ;
            }
            List<? extends Aweme> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C13HS.LIZ(adDislikeModelLIZIZ, iLIZJ, listLIZLLL, strLJII, listLJIIIIZZ, j, str, similarAdModel));
            CommercializeFeedServiceImpl.LJJJJZI().LJJJJL().LIZ(listMutableListOf);
            FeedAdServiceImpl.LIZLLL().LIZJ(999, listMutableListOf);
            UnShowAdMobHelper.LIZ.LIZ(999, listMutableListOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    @Override // X.InterfaceC20022313Fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.feed.model.SimilarAdModel r11, long r12, com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            r10 = this;
            java.lang.String r0 = "gap0Aweme"
            r3 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            r7 = 0
            if (r0 == 0) goto L57
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L57
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r2 = r0.tryGetCurVideoItemParams(r1)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r2 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r2
            if (r2 == 0) goto L58
            X.0cfr r1 = r2.feedItemFragment
        L25:
            r0 = 1
            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r1, r7, r0)
            if (r1 == 0) goto L55
            java.lang.Class<X.0tXz> r0 = X.C1673720tXz.class
            androidx.lifecycle.ViewModel r8 = r1.get(r0)
            X.0tXz r8 = (X.C1673720tXz) r8
        L34:
            if (r2 == 0) goto L53
            X.0cfr r1 = r2.feedItemFragment
        L38:
            r0 = 1
            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r1, r7, r0)
            if (r1 == 0) goto L47
            java.lang.Class<X.13HO> r0 = X.C13HO.class
            androidx.lifecycle.ViewModel r7 = r1.get(r0)
            X.13HO r7 = (X.C13HO) r7
        L47:
            kotlin.jvm.internal.ALambdaS16S0400100_40 r2 = new kotlin.jvm.internal.ALambdaS16S0400100_40
            r9 = 0
            r5 = r12
            r4 = r11
            r2.<init>(r3, r4, r5, r7, r8, r9)
            com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt.runOnUIThread(r2)
            return
        L53:
            r1 = r7
            goto L38
        L55:
            r8 = r7
            goto L34
        L57:
            r2 = r7
        L58:
            r1 = r7
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.delegate.SimilarPipelineDelegate.LIZIZ(com.ss.android.ugc.aweme.feed.model.SimilarAdModel, long, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static Map LIZLLL(List unshowList, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(unshowList, "unshowList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cur_item_list", CollectionsKt___CollectionsKt.joinToString$default(unshowList, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(214), 31, null));
        linkedHashMap.put("has_ad_in_unshow_list", String.valueOf(z));
        linkedHashMap.put("cur_index", String.valueOf(i));
        linkedHashMap.put("item_count", String.valueOf(i2));
        linkedHashMap.put("is_same_ad", ProfileManager.VERSION);
        linkedHashMap.put("async_get_ad_type", "2");
        return linkedHashMap;
    }
}
