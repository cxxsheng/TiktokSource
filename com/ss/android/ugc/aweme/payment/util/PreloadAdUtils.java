package com.ss.android.ugc.aweme.payment.util;

import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C1697090u9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.adcharge.ADCenter;
import com.ss.android.ugc.aweme.payment.experiment.PlayletGrowthIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.experiment.PlayletIAAPreloadExp;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PreloadAdUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Fragment fragment, VideoItemParams videoItemParams) {
        String eventType;
        int iHashCode;
        FeedParam feedParamLJJ;
        StringBuilder sb = StringBuilderCache.get();
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        sb.append(eventType);
        sb.append('_');
        if (fragment != null) {
            iHashCode = fragment.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
        if (adChargeConfig == null) {
            return true;
        }
        boolean z = ADCenter.LIZ;
        String str = adChargeConfig.adFrom;
        if (str == null) {
            str = "PLAYLET_DEFAULT";
        }
        String strValueOf = adChargeConfig.creatorIdStr;
        if (strValueOf == null) {
            strValueOf = String.valueOf(adChargeConfig.creatorId);
        }
        String str2 = null;
        Map<String, String> mapLJII = C1697090u9g.LJII(feedContext.getFeedParamP().getEventType(), "get_adId_for_iaa_preload", null, aweme, null, Boolean.FALSE);
        String strRelease = null;
        if (mapLJII != null) {
            str2 = mapLJII.get("playlet_origin_ad_id");
        }
        if (AwemeRawAdExtensions.LJIIZILJ(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('_');
            sb.append(C1695730u7U.LJJJIL(aweme));
            strRelease = StringBuilderCache.release(sb);
        }
        if (ADCenter.LIZIZ(str, strValueOf, strRelease) || ADCenter.LIZ(str, strValueOf, strRelease)) {
            return true;
        }
        return false;
    }

    public static void LJI(InterfaceC1659530tB6 feedContext, C1691350u0Q ceButtonInfo) {
        Aweme aweme;
        List<String> list;
        List<EntertainmentButtonInfo> list2;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(ceButtonInfo, "ceButtonInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadAD, paid_entrance: ");
        sb.append(ceButtonInfo.LIZJ);
        Log.i("PreloadAdUtils", StringBuilderCache.release(sb));
        String eventType = feedContext.getFeedParamP().getEventType();
        IFeedViewHolder currentViewHolderP = feedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
            EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
            String str = null;
            if (entertainmentUIConfig != null && (list2 = entertainmentUIConfig.flowBottomButtons) != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((EntertainmentButtonInfo) next).type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                        if (next != null) {
                            Log.i("PreloadAdUtils", "tryPreloadAD, 免费看本集, return");
                            return;
                        }
                    }
                }
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(eventType, "get_adId_for_iaa_preload", null, aweme, null, Boolean.FALSE);
            if (mapLJII != null) {
                str = mapLJII.get("playlet_origin_ad_id");
            }
            if (AwemeRawAdExtensions.LJIIZILJ(str) && !PlayletIAAPreloadExp.LIZ().LIZIZ() && !PlayletIAAPreloadExp.LIZ().LIZ()) {
                Log.i("PreloadAdUtils", "tryPreloadAD, isAdvertising, return");
                return;
            }
            Map<String, List<String>> mapLJ = PlayletIAAPreloadExp.LIZ().LJ();
            if (mapLJ.keySet().contains(eventType) && (list = mapLJ.get(eventType)) != null && list.contains(ceButtonInfo.LIZJ.getValue())) {
                LJ(feedContext, aweme, ceButtonInfo);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a0 A[PHI: r13
      0x01a0: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String) binds: [B:88:0x019c, B:17:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a5 A[PHI: r13 r14
      0x01a5: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String) binds: [B:91:0x01a1, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:91:0x01a1, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ae  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.InterfaceC1685090tqK LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r16, com.ss.android.ugc.aweme.feed.model.VideoItemParams r17) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.util.PreloadAdUtils.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams):X.0tqK");
    }

    public static void LJ(InterfaceC1659530tB6 interfaceC1659530tB6, Aweme aweme, C1691350u0Q c1691350u0Q) {
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        IFeedViewHolder viewHolderByAwemeId;
        if (!PlayletGrowthIAAPreloadExp.LIZ().LIZJ() && C1693090u3E.LJIILIIL(aweme)) {
            Log.i("PreloadAdUtils", "reject preload: isGrowthIAAContent");
            return;
        }
        if (LIZJ(aweme, interfaceC1659530tB6)) {
            Log.i("PreloadAdUtils", "reject preload: isLoad");
            return;
        }
        if ((PlayletIAAPreloadExp.LIZ().LIZLLL() && (!C1693080u3D.LJFF(aweme) ? (true ^ C1692800u2l.LIZLLL(aweme)) : (C1693080u3D.LIZJ(aweme) || C1693080u3D.LIZIZ(2, aweme) || C1693080u3D.LIZIZ(7, aweme)) && !C1693080u3D.LJII(aweme))) || (!PlayletIAAPreloadExp.LIZ().LIZLLL() && !C1692800u2l.LIZLLL(aweme))) {
            Log.i("PreloadAdUtils", "preloadAD");
            Log.i("PreloadAdUtils", "startToPreload");
            FeedParam feedParamLJJ = null;
            if (interfaceC1659530tB6 != null && (viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aweme.getAid())) != null) {
                videoItemParams = viewHolderByAwemeId.getVideoItemParams();
            } else {
                videoItemParams = null;
            }
            InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = LIZIZ(aweme, videoItemParams);
            IFeedViewHolder currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null) {
                feedParamLJJ = videoItemParams2.LJJ();
            }
            Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme, feedParamLJJ, CeButtonClickType.AUTO, c1691350u0Q, "PreloadAdUtils").LIZIZ();
            if (interfaceC1685090tqKLIZIZ != null) {
                interfaceC1685090tqKLIZIZ.LJJIIJ(mapLIZIZ, Boolean.FALSE, false, AFLambdaS391S0000000_33.get$arr$(217));
            }
        }
    }

    @JvmStatic
    public static final void LJFF(InterfaceC1659530tB6 feedContext, int i, float f) {
        Fragment fragmentP;
        FragmentActivity activity;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (Intrinsics.areEqual(feedContext.getFeedParamP().getEventType(), "playlet") && (fragmentP = feedContext.getFragmentP()) != null && (activity = fragmentP.getActivity()) != null) {
            List<Aweme> listV3 = feedContext.feedDataContext().v3();
            if (i >= 0 && i < listV3.size()) {
                Aweme aweme = listV3.get(i);
                int i2 = i + 1;
                if (i2 >= 0 && i2 < listV3.size()) {
                    Aweme aweme2 = listV3.get(i2);
                    if (C1693090u3E.LJIILIIL(aweme2)) {
                        Log.i("auto_slide_inner", "reject preload: isGrowthIAAContent");
                        return;
                    }
                    if (AdsPaymentStatusUtilsService.LIZ().LJI(aweme) || (C1693080u3D.LJIIL(aweme) && !C1693080u3D.LIZJ(aweme))) {
                        if (C1692800u2l.LIZLLL(aweme2)) {
                            Log.i("auto_slide_inner", "reject preload: next unlock");
                            return;
                        }
                        if (!FeedPaymentIAASlideModeExp.LIZJ(activity, aweme2)) {
                            Log.i("auto_slide_inner", "reject preload: !isSlideModeOpen");
                            return;
                        }
                        long jLJFF = FeedPaymentIAASlideModeExp.LIZIZ().LJFF();
                        int iLJ = FeedPaymentIAASlideModeExp.LIZIZ().LJ();
                        if ((FeedPaymentIAASlideModeExp.LIZLLL(aweme2) && f >= iLJ) || (FeedPaymentIAASlideModeExp.LIZIZ().LJI() && f >= jLJFF)) {
                            if (LIZJ(aweme2, feedContext)) {
                                Log.i("auto_slide_inner", "reject preload: isLoad");
                                return;
                            }
                            Log.i("auto_slide_inner", "preloadAD");
                            IFeedViewHolder currentViewHolderP = feedContext.getCurrentViewHolderP();
                            VideoItemParams videoItemParams2 = null;
                            if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null) {
                                feedParamLJJ = videoItemParams.LJJ();
                            } else {
                                feedParamLJJ = null;
                            }
                            Map<String, String> mapLIZIZ = C1691380u0T.LIZ(aweme2, feedParamLJJ, CeButtonClickType.AUTO, new C1691350u0Q(CeButtonStatus.AUTO_SLIDE_INNER, CeWatchStatus.AUTO_SLIDE_INNER, CePaidEntrance.AUTO_SLIDE_INNER, true), "FeedAdsPaymentSlideBlockPresenterV2").LIZIZ();
                            mapLIZIZ.put("ce_total_second", "0");
                            mapLIZIZ.put("ce_left_second", "0");
                            Log.i("auto_slide_inner", "startToPreload");
                            Log.i("auto_slide_inner", "start new preloadAD");
                            IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(aweme2.getAid());
                            if (viewHolderByAwemeId != null) {
                                videoItemParams2 = viewHolderByAwemeId.getVideoItemParams();
                            }
                            InterfaceC1685090tqK interfaceC1685090tqKLIZIZ = LIZIZ(aweme2, videoItemParams2);
                            if (interfaceC1685090tqKLIZIZ != null) {
                                interfaceC1685090tqKLIZIZ.LJJIIJ(mapLIZIZ, Boolean.FALSE, false, AFLambdaS391S0000000_33.get$arr$(218));
                                return;
                            }
                            return;
                        }
                        Log.i("auto_slide_inner", "reject preload: !progressAllow");
                        return;
                    }
                    Log.i("auto_slide_inner", "reject preload: !currentUnlock");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, androidx.fragment.app.FragmentActivity r6, X.C1681250tk8 r7, X.C1691750u14 r8) {
        /*
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            if (r8 == 0) goto L60
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r1 = r8.i
            if (r1 == 0) goto L60
            if (r4 == 0) goto L5e
            java.lang.String r0 = r4.getAid()
        L12:
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L60
            boolean r2 = r0.booleanValue()
        L1e:
            java.lang.String r0 = "play_video_method"
            java.lang.String r1 = com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain.Companion.LJI(r5, r0)
            java.lang.String r0 = "up_slide"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L41
            r1 = 1
            if (r4 == 0) goto L42
            boolean r0 = X.C1692800u2l.LIZLLL(r4)
            if (r0 == r1) goto L41
            boolean r0 = X.C1693080u3D.LIZLLL(r4)
            if (r0 == r1) goto L41
            boolean r0 = X.C1693090u3E.LJIILIIL(r4)
            if (r0 != r1) goto L42
        L41:
            return r3
        L42:
            if (r2 != 0) goto L41
            boolean r0 = com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp.LIZJ(r6, r4)
            if (r0 == 0) goto L41
            if (r7 == 0) goto L41
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r7.i
            if (r0 == 0) goto L41
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L41
            r3 = 1
            return r3
        L5e:
            r0 = 0
            goto L12
        L60:
            r2 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.util.PreloadAdUtils.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, androidx.fragment.app.FragmentActivity, X.0tk8, X.0u14):boolean");
    }
}
