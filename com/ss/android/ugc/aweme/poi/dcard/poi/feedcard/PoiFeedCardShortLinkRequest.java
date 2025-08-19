package com.ss.android.ugc.aweme.poi.dcard.poi.feedcard;

import X.C1002310c54;
import X.C1003570c76;
import X.C1007400cDH;
import X.C1007470cDO;
import X.C1011510cJu;
import X.C238600pJ;
import X.C404760FnD;
import X.InterfaceC1003750c7O;
import Y.AConsumerS110S0100000_23;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.SubmitListener;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.MsgPullApi;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.aweme.PoiDcardStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS50S0100100_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class PoiFeedCardShortLinkRequest {
    public static InterfaceC1003750c7O LIZIZ;
    public static LocationResult LIZLLL;
    public static long LJ;
    public static final C1007400cDH LIZ = new C1007400cDH();
    public static final PoiFeedCardShortLinkRequest$netWorkProvider$1 LIZJ = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest$netWorkProvider$1
        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            return 0;
        }
    };
    public static final C1003570c76 LJFF = new SubmitListener() { // from class: X.0c76
        /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
        @Override // com.ss.android.ugc.aweme.location.SubmitListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onSubmit(final com.ss.android.ugc.aweme.location.LocationResult r9) {
            /*
                r8 = this;
                java.lang.String r0 = "locationResult"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "onLocationSubmit...logId = "
                r1.append(r0)
                java.lang.String r0 = r9.getLogId()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r7 = "NearbyMsgPullManager"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r0)
                X.0cDH r0 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest.LIZ
                boolean r6 = X.C161600ct.LIZ
                X.1IsM r0 = X.C2401111IsM.LIZIZ
                r0.LLJLILLLLZIIL(r9)
                X.0cDH r0 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest.LIZ
                com.bytedance.keva.Keva r1 = r0.LIZ
                java.lang.String r0 = "hasEnteredPoi"
                r5 = 0
                boolean r0 = r1.getBoolean(r0, r5)
                if (r0 == 0) goto L47
                java.lang.String r0 = "needReachingPoiMsg...return true, hasEnterPoi = true"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r0)
            L39:
                r5 = 1
            L3a:
                boolean r0 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest.LIZJ()
                if (r5 != 0) goto L81
                if (r0 == 0) goto L46
                r0 = 0
                com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest.LIZLLL(r6, r9, r0)
            L46:
                return
            L47:
                boolean r0 = r9.isReachingPoi()
                if (r0 != 0) goto L53
                java.lang.String r0 = "needReachingPoiMsg...return false, isReachingPoi = false"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r0)
                goto L3a
            L53:
                kotlin.Lazy r1 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullExperiment.LIZIZ
                java.lang.Object r0 = r1.getValue()
                com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullExperiment$Config r0 = (com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullExperiment.Config) r0
                boolean r0 = r0.isEnable()
                if (r0 != 0) goto L67
                java.lang.String r0 = "needReachingPoiMsg...return false, disable by experiment"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r0)
                goto L3a
            L67:
                java.lang.Object r0 = r1.getValue()
                com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullExperiment$Config r0 = (com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullExperiment.Config) r0
                boolean r0 = r0.getCheckByteSyncInit()
                if (r0 == 0) goto L39
                long r3 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest.LJ
                r1 = 0
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 <= 0) goto L39
                java.lang.String r0 = "needReachingPoiMsg...return false, while ByteSync has init"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r0)
                goto L3a
            L81:
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullSetting.LIZIZ
                java.lang.Object r0 = r0.getValue()
                com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullSetting$Config r0 = (com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullSetting.Config) r0
                long r2 = r0.getWaitPushTime()
                io.reactivex.Scheduler r4 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                X.0c7E r1 = new X.0c7E
                r1.<init>()
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                io.reactivex.disposables.Disposable r0 = r4.scheduleDirect(r1, r2, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1003570c76.onSubmit(com.ss.android.ugc.aweme.location.LocationResult):void");
        }
    };

    public static double LJ(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public static boolean LIZJ() {
        try {
            if (ABManager.getInstance().getIntValue(true, "show_feed_collect_card", 31744, 0) == 1 && !C238600pJ.LIZ()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.p.fee73.ex.col34", "sfecol1car", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZIZ(LifeNoticeStruct lifeNoticeStruct) {
        String actionType;
        String actionType2 = null;
        if (lifeNoticeStruct != null) {
            actionType = lifeNoticeStruct.getActionType();
        } else {
            actionType = null;
        }
        if (!Intrinsics.areEqual(actionType, "enter")) {
            if (lifeNoticeStruct != null) {
                actionType2 = lifeNoticeStruct.getActionType();
            }
            if (!Intrinsics.areEqual(actionType2, "active")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJI(LocationResult locationResult, List list) {
        Integer numValueOf;
        String strCurrentShowTab;
        String str;
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        LocationResult locationResult2 = LIZLLL;
        String json = null;
        if (locationResult2 != null) {
            numValueOf = Integer.valueOf((int) LIZ(locationResult.getLongitude(), locationResult.getLatitude(), locationResult2.getLongitude(), locationResult2.getLatitude()));
        } else {
            numValueOf = null;
        }
        LIZLLL = locationResult;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        String str2 = "homepage_hot";
        Collection collectionValues = DCardServiceImpl.LJIJ().LJIILJJIL("homepage_hot").values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((C1011510cJu) obj).LIZJ.LIZ == DCardExposureState.NOT_EXPOSED) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((C1011510cJu) it.next()).LIZ;
            PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
            if (poiDcardStruct != null) {
                str = poiDcardStruct.scene;
            } else {
                str = null;
            }
            arrayList2.add(new C404760FnD(str, aweme.getAid()));
        }
        MsgPullApi.LIZ.getClass();
        MsgPullApi value = MsgPullApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        MsgPullApi msgPullApi = value;
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(LIZJ).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        String str3 = (String) second;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (TextUtils.equals(strCurrentShowTab, "homepage_nearby")) {
            str2 = "homepage_fresh";
        }
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String json2 = GsonUtil.toJson(arrayList2);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        boolean zLIZJ = LIZJ();
        Integer numValueOf2 = Integer.valueOf(UIUtils.getScreenWidth(ApplicationHolder.getApplication().getApplicationContext()));
        if (list != null) {
            json = GsonUtil.toJson(list);
        }
        msgPullApi.pull(str3, str2, zIsLocationEnabled ? 1 : 0, json2, zLIZJ ? 1 : 0, numValueOf, numValueOf2, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS50S0100100_23(longRef, jCurrentTimeMillis, 6), 70), new AConsumerS110S0100000_23((Function1) new ALambdaS50S0100100_23(jCurrentTimeMillis, longRef, 7), 70));
    }

    public static void LIZLLL(boolean z, LocationResult locationResult, List list) {
        String strCurrentShowTab;
        Object obj;
        Integer numValueOf;
        String str;
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (TextUtils.equals(strCurrentShowTab, "homepage_nearby")) {
            obj = "homepage_fresh";
        } else {
            obj = "homepage_hot";
        }
        if (Intrinsics.areEqual(obj, "homepage_fresh")) {
            LJI(locationResult, list);
            return;
        }
        if (z) {
            LocationResult locationResult2 = LIZLLL;
            if (locationResult2 != null) {
                numValueOf = Integer.valueOf((int) LIZ(locationResult.getLongitude(), locationResult.getLatitude(), locationResult2.getLongitude(), locationResult2.getLatitude()));
            } else {
                numValueOf = null;
            }
            LIZLLL = locationResult;
            Collection collectionValues = DCardServiceImpl.LJIJ().LJIILJJIL("homepage_hot").values();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collectionValues) {
                if (((C1011510cJu) obj2).LIZJ.LIZ == DCardExposureState.NOT_EXPOSED) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((C1011510cJu) it.next()).LIZ;
                PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
                if (poiDcardStruct != null) {
                    str = poiDcardStruct.scene;
                } else {
                    str = null;
                }
                arrayList2.add(new C404760FnD(str, aweme.getAid()));
            }
            HashMap map = new HashMap();
            map.put("location_permission", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            map.put("unexposed_dcards", GsonUtil.toJson(arrayList2));
            map.put("is_collect", Integer.valueOf(LIZJ() ? 1 : 0));
            if (numValueOf != null) {
                map.put("loc_change_in_m", Integer.valueOf(numValueOf.intValue()));
            }
            map.put("screen_width", Integer.valueOf(UIUtils.getScreenWidth(ApplicationHolder.getApplication().getApplicationContext())));
            if (list != null) {
                map.put("reach_data_types", GsonUtil.toJson(list));
            }
            InterfaceC1003750c7O interfaceC1003750c7O = LIZIZ;
            if (interfaceC1003750c7O == null) {
                return;
            }
            interfaceC1003750c7O.onMsgPullInsert(map);
            return;
        }
        LJI(locationResult, list);
    }

    public static void LJFF(long j, long j2, MsgPullApi.MsgPullResponse msgPullResponse, LifeNoticeStruct lifeNoticeStruct) {
        int i;
        C1007470cDO c1007470cDO = new C1007470cDO();
        if (lifeNoticeStruct == null) {
            i = 0;
        } else {
            i = 1;
        }
        c1007470cDO.LIZ(i, "has_msg");
        c1007470cDO.LIZIZ(j2 - j, "cost_time");
        c1007470cDO.LIZ(msgPullResponse.getStatusCode(), "err_code");
        if (msgPullResponse.getStatusCode() != 0) {
            c1007470cDO.LIZLLL("err_desc", msgPullResponse.getStatusMsg());
        }
        Map<String, String> map = c1007470cDO.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C1002310c54.LIZJ("nearby_pull_client_rcvd_result", map);
    }

    public static double LIZ(double d, double d2, double d3, double d4) {
        double dLJ = LJ(d2);
        double dLJ2 = LJ(d4);
        double d5 = 2;
        return Math.round(((d5 * Math.asin(Math.sqrt(Math.pow(Math.sin((dLJ - dLJ2) / d5), 2.0d) + ((Math.cos(dLJ) * Math.cos(dLJ2)) * Math.pow(Math.sin((LJ(d) - LJ(d3)) / d5), 2.0d))))) * 6371000.0d) * 10000) / 10000;
    }
}
