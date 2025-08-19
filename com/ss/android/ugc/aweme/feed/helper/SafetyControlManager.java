package com.ss.android.ugc.aweme.feed.helper;

import O.O;
import X.C08E3;
import X.C114H;
import X.C114I;
import X.C1240930iHw;
import X.C16EO;
import X.C20201013uH;
import X.C20201113uI;
import X.C20209513ve;
import X.C21019085e;
import X.C21571819Np;
import X.C385001Uv;
import X.InterfaceC1659530tB6;
import X.InterfaceC20032613Jp;
import Y.AConsumerS106S0100000_19;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.experiment.OfflineModeExperiment;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.recall.FeedRecallControl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.VideoSafetyControl;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS67S1300000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SafetyControlManager {
    public static final SafetyControlManager LIZ = new SafetyControlManager();
    public static final SafetyControlApi LIZIZ = (SafetyControlApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(SafetyControlApi.class);
    public static final HashMap<String, HashMap<String, Long>> LIZJ = new HashMap<>();
    public static final SafetyVideoExpireCacheController LIZLLL = new SafetyVideoExpireCacheController();
    public static final String LJ = "SafetyControlManager";
    public static final SafetyControlManager$mBDNetworkTagContextProviderAdapter$1 LJFF = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$mBDNetworkTagContextProviderAdapter$1
        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            return 0;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static boolean LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(OfflineModeExperiment.LIZIZ());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static Map LIZLLL(List list) {
        if (!RelationService.INSTANCE.appArchService().LIZLLL()) {
            return MapsKt__MapsKt.emptyMap();
        }
        return C114I.LIZIZ.LIZ(list, C21019085e.LIZIZ("play_check"));
    }

    public static int LIZIZ(Aweme aweme) {
        List<BitRate> bitRate;
        BitRate bitRate2;
        UrlModel playAddr;
        List<String> urlList;
        String str;
        String queryParameter;
        Integer numValueOf;
        VideoUrlModel playAddrOrigin;
        List<String> urlList2;
        String str2;
        String queryParameter2;
        Integer numValueOf2;
        if ((aweme == null || !Intrinsics.areEqual(aweme.getOtherParam("cache_feed_skip_video_play_check"), Boolean.TRUE) || C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "feed_cache_skip_video_play_check", "com/ss/android/ugc/aweme/feed/experiment/FeedCacheSkipVideoPlayCheckExperiment", "default") <= 0) && aweme != null) {
            try {
                Video video = aweme.getVideo();
                if (video != null && (playAddrOrigin = video.getPlayAddrOrigin()) != null && (urlList2 = playAddrOrigin.getUrlList()) != null && (str2 = urlList2.get(0)) != null && (queryParameter2 = Uri.parse(str2).getQueryParameter("dy_q")) != null && (numValueOf2 = Integer.valueOf(Integer.parseInt(queryParameter2))) != null) {
                    return numValueOf2.intValue();
                }
                Video video2 = aweme.getVideo();
                if (video2 != null && (bitRate = video2.getBitRate()) != null && (bitRate2 = (BitRate) CollectionsKt___CollectionsKt.getOrNull(bitRate, 0)) != null && (playAddr = bitRate2.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && (queryParameter = Uri.parse(str).getQueryParameter("dy_q")) != null && (numValueOf = Integer.valueOf(Integer.parseInt(queryParameter))) != null) {
                    return numValueOf.intValue();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.saf29", "gdyq", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return 0;
    }

    public static void LJII(String log, String str) {
        Intrinsics.checkNotNullParameter(log, "log");
        C1240930iHw.LIZIZ.i(LJ, log, str);
    }

    public static C08E3 LJ(String eventType, List requestItemList) {
        Intrinsics.checkNotNullParameter(requestItemList, "requestItemList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String json = GsonUtil.toJson(requestItemList);
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(LJFF).second;
        SafetyControlApi safetyControlApi = LIZIZ;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(json);
        C08E3 c08e3Body = safetyControlApi.requestVideoSafetyCheckCall(str, json, eventType).execute().body();
        Intrinsics.checkNotNullExpressionValue(c08e3Body, "body(...)");
        return c08e3Body;
    }

    public static String LJIIJ(InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        IFeedDataContext iFeedDataContextFeedDataContext;
        List<Aweme> listV3;
        Object next;
        String authorUid;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && (listV3 = iFeedDataContextFeedDataContext.v3()) != null) {
            Iterator<T> it = listV3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = (Aweme) next;
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                return authorUid;
            }
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean LJFF(Aweme aweme, String str) {
        if (str == null) {
            return false;
        }
        List<String> listLIZ = ((C20201013uH) FeedRecallControl.LIZIZ.getValue()).LIZ();
        if (listLIZ != null && listLIZ.contains(str)) {
            return true;
        }
        switch (str.hashCode()) {
            case -1822942593:
                if (str.equals("offline_mode")) {
                    return LJI();
                }
                return false;
            case -1289597002:
                if (str.equals("homepage_familiar")) {
                    return SafetyControlExperiment.LIZ();
                }
                return false;
            case -441738137:
                if (str.equals("related_video_page")) {
                    IRelatedVideoService.Companion.get().LJJIJIL();
                    return C21571819Np.LIZ.LIZJ();
                }
                return false;
            case -96179835:
                if (str.equals("offline_mode_timer")) {
                    return LJI();
                }
                return false;
            case -83837281:
                if (str.equals("homepage_discovery")) {
                    return C20209513ve.LIZIZ.LIZ();
                }
                return false;
            case 203613745:
                if (!str.equals("offline_center")) {
                    return false;
                }
                return true;
            case 788469009:
                if (str.equals("close_friends_moment")) {
                    return MomentService.INSTANCE.LJJIJLIJ(aweme);
                }
                return false;
            case 836621491:
                if (!str.equals("homepage_video_hotsoon")) {
                    return false;
                }
                return true;
            case 1691937916:
                if (str.equals("homepage_hot")) {
                    return SafetyControlExperiment.LIZIZ();
                }
                return false;
            default:
                return false;
        }
    }

    public static List LIZ(int i, int i2, InterfaceC1659530tB6 feedContext) {
        String aid;
        int i3;
        String str;
        VideoSafetyControl videoSafetyControl;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (i < 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int iMin = Math.min(i2 + i, feedContext.feedDataContext().getItemCount());
        ArrayList arrayList = new ArrayList();
        while (i < iMin) {
            Aweme item = feedContext.feedDataContext().getItem(i);
            if (item == null || (aid = item.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            int i4 = -1;
            if (item != null && (videoSafetyControl = item.videoSafetyCheckControl) != null) {
                i3 = videoSafetyControl.potentialRiskLevel;
            } else {
                i3 = -1;
            }
            int iLIZIZ = LIZIZ(item);
            if (item != null) {
                if (item.isAd() && item.isLive()) {
                    i4 = 3;
                } else if (item.isAd()) {
                    i4 = 2;
                } else if (item.isLive()) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
            }
            if (item != null) {
                str = item.authenticationToken;
            } else {
                str = null;
            }
            arrayList.add(new C20201113uI(aid, i3, iLIZIZ, i4, str, null));
            i++;
        }
        FeedCacheLoader.LIZ.getClass();
        Iterator it = FeedCacheLoader.LJ().iterator();
        while (it.hasNext()) {
            arrayList.add(new C20201113uI((String) it.next(), 0, 0, 0, null, null));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(long r3, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "requestId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment r0 = com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment.LIZJ()
            if (r0 == 0) goto L17
            int r0 = r5.hashCode()
            switch(r0) {
                case -1289597002: goto L18;
                case -83837281: goto L25;
                case 836621491: goto L43;
                case 1691937916: goto L34;
                default: goto L17;
            }
        L17:
            return
        L18:
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment.LIZ()
            goto L40
        L25:
            java.lang.String r0 = "homepage_discovery"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            X.13ve r0 = X.C20209513ve.LIZIZ
            boolean r0 = r0.LIZ()
            goto L40
        L34:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.SafetyControlExperiment.LIZIZ()
        L40:
            if (r0 != 0) goto L4c
            return
        L43:
            java.lang.String r0 = "homepage_video_hotsoon"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L4c
            return
        L4c:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L75
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L75
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.Long>> r2 = com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LIZJ
            boolean r0 = r2.containsKey(r5)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r2.get(r5)
            if (r0 == 0) goto L76
            java.lang.Object r1 = r2.get(r5)
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L75
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.put(r6, r0)
        L75:
            return
        L76:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.put(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r2.put(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LJIIIZ(long, java.lang.String, java.lang.String):void");
    }

    public static void LJIIJJI(List list, SafetyControlManager$videoPlaySafetyCheck$1 safetyControlManager$videoPlaySafetyCheck$1, InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        if (list.isEmpty()) {
            LJII("sendVideoCheck requestItems isEmpty", null);
            return;
        }
        String json = GsonUtil.toJson(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C20201113uI) it.next()).LIZ());
        }
        LJII(O.C("sendVideoCheck = ", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)), null);
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(LJFF).second;
        SafetyControlApi safetyControlApi = LIZIZ;
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(json);
        safetyControlApi.requestVideoSafetyCheck(str2, json, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS67S1300000_40(list, (List<C20201113uI>) safetyControlManager$videoPlaySafetyCheck$1, (InterfaceC20032613Jp) interfaceC1659530tB6, (InterfaceC1659530tB6) str, (String) 0), 131), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(298), 131));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10, int r11, X.C08E8 r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, X.08E8):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0200  */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(final com.ss.android.ugc.aweme.feed.model.Aweme r14, final java.lang.String r15, int r16, final X.InterfaceC1659530tB6 r17) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, X.0tB6):void");
    }

    public static boolean LIZJ(String str, String str2, Map map, String str3, boolean z) {
        if (str.length() == 0 || str2.length() == 0 || str3.length() == 0) {
            return false;
        }
        boolean zContainsKey = map.containsKey(str3);
        C114I.LIZIZ.LIZJ(new C114H(str, null, str3, str2, z, zContainsKey, (List) map.get(str3), 2));
        return zContainsKey;
    }

    public static void LJIILIIL(Aweme aweme, String eventType, FeedItemList feedItemList, boolean z, InterfaceC20032613Jp interfaceC20032613Jp) {
        boolean z2;
        String aid;
        String aid2;
        String aid3;
        int i;
        VideoSafetyControl videoSafetyControl;
        Aweme aweme2;
        Long l;
        VideoSafetyControl videoSafetyControl2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!LJFF(aweme, eventType)) {
            return;
        }
        LJII("isNeedVideoPlayCheck = true", null);
        boolean z3 = true;
        if (!TextUtils.equals(eventType, "homepage_learn") && !TextUtils.equals(eventType, "offline_mode_timer")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            z2 = true;
        }
        SafetyControlExperiment.LIZ.getClass();
        if (SafetyControlExperiment.LIZJ() && ((aweme != null && (videoSafetyControl2 = aweme.videoSafetyCheckControl) != null && !videoSafetyControl2.needPlayCheck) || TextUtils.equals(eventType, "homepage_familiar"))) {
            String strLJJIIZ = C16EO.LJJIIZ(33000, aweme);
            HashMap<String, Long> map = LIZJ.get(eventType);
            if (map != null && (l = map.get(strLJJIIZ)) != null) {
                long jLongValue = l.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jLongValue > 0 && jCurrentTimeMillis - jLongValue > ((Number) SafetyControlExperiment.LJ.getValue()).intValue() * 1000) {
                    z2 = true;
                }
            }
        }
        if (aweme != null) {
            VideoSafetyControl videoSafetyControl3 = aweme.videoSafetyCheckControl;
            if (videoSafetyControl3 == null || !videoSafetyControl3.needPlayCheck) {
                z3 = z2;
                if (aweme == null) {
                    return;
                }
            }
            if (!TextUtils.isEmpty(aweme.getAid()) && z3) {
                ArrayList arrayList = new ArrayList();
                if (feedItemList != null) {
                    if (feedItemList.getItems() == null) {
                        return;
                    }
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    List<Aweme> items = feedItemList.getItems();
                    if (items == null || (aweme2 = items.get(0)) == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    if (!TextUtils.equals(aid, aid2)) {
                        LJII("renderFirstFrameAweme ！= currentItemAweme", null);
                    }
                    List<Aweme> items2 = feedItemList.getItems();
                    Intrinsics.checkNotNull(items2);
                    int size = items2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        List<Aweme> items3 = feedItemList.getItems();
                        Intrinsics.checkNotNull(items3);
                        Aweme aweme3 = items3.get(i2);
                        if (aweme3 == null || (aid3 = aweme3.getAid()) == null) {
                            aid3 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        if (aweme3 != null && (videoSafetyControl = aweme3.videoSafetyCheckControl) != null) {
                            i = videoSafetyControl.potentialRiskLevel;
                        } else {
                            i = -1;
                        }
                        arrayList.add(new C20201113uI(aid3, i, 0, 0, null, null));
                    }
                }
                String json = GsonUtil.toJson(arrayList);
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(LJFF).second;
                SafetyControlApi safetyControlApi = LIZIZ;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(json);
                safetyControlApi.requestVideoSafetyCheck(str, json, eventType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS67S1300000_40(arrayList, (ArrayList<C20201113uI>) interfaceC20032613Jp, (InterfaceC20032613Jp) null, (InterfaceC1659530tB6) eventType, (String) 1), 131), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(300), 131));
            }
        }
    }
}
