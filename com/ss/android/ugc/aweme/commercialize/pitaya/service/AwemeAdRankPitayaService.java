package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C13F5;
import X.C13FP;
import X.C13S7;
import X.C1544500qBZ;
import X.C20021413Fh;
import X.InterfaceC1232480i4J;
import X.InterfaceC20021313Fg;
import X.InterfaceC951840alf;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.api.bean.PTYModelInfo;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2;
import com.ss.android.ugc.aweme.commercialize.pitaya.delegate.SimilarPipelineDelegate;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.PitayaPipelineThread;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS128S0201000_40;
import kotlin.jvm.internal.ALambdaS16S0002000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeAdRankPitayaService implements InterfaceC951840alf, InterfaceC1232480i4J, InterfaceC20021313Fg<Aweme> {
    public static final AwemeAdRankPitayaService LIZ = new AwemeAdRankPitayaService();
    public static final TransmitHandler LIZIZ;
    public static volatile int LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static long LJFF;
    public static long LJI;
    public static volatile boolean LJII;
    public static final String LJIIIIZZ;
    public static int LJIIIZ;
    public static C13F5 LJIIJ;

    @Override // X.InterfaceC1232480i4J
    public final void LIZ(Integer num, List list) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
        QmiHandler.removeCallbacksAndMessages2(LIZIZ, null);
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(AFLambdaS338S0000000_40.get$arr$(212));
    }

    public final AdPitayaReRankClientAbModel LJIIIIZZ() {
        return (AdPitayaReRankClientAbModel) LIZLLL.getValue();
    }

    @Override // X.InterfaceC20021313Fg
    public final List<Aweme> getItems() {
        C13F5 c13f5 = LJIIJ;
        if (c13f5 != null) {
            return c13f5.LIZ();
        }
        return null;
    }

    public final List<Aweme> LJIIIZ() {
        List<Aweme> listLIZ;
        C13F5 c13f5 = LJIIJ;
        if (c13f5 != null && (listLIZ = c13f5.LIZ()) != null) {
            return new ArrayList(listLIZ);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final int LJIIJ() {
        if (FeedAwemeShrinkFixAB.LIZ()) {
            C13F5 c13f5 = LJIIJ;
            if (c13f5 != null) {
                return c13f5.LIZJ();
            }
            return -1;
        }
        return LIZJ;
    }

    @Override // X.InterfaceC20021313Fg
    public final C20021413Fh getContext() {
        Integer curIndex;
        C13F5 c13f5 = LJIIJ;
        Integer itemCount = null;
        if (c13f5 != null) {
            curIndex = c13f5.getCurIndex();
        } else {
            curIndex = null;
        }
        C13F5 c13f52 = LJIIJ;
        if (c13f52 != null) {
            itemCount = c13f52.getItemCount();
        }
        return new C20021413Fh(curIndex, itemCount);
    }

    @Override // X.InterfaceC951840alf
    public final void LIZIZ() {
        if (LJIIIIZZ().LJIIJ() && LJIIIIZZ().LJIIJJI() && LJIIIIZZ().LJIILL()) {
            Task.callInBackground(new Callable() { // from class: X.13Ei
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    Integer curIndex;
                    String strLJJII = AwemeAdRankPitayaService.LIZ.LJIIIIZZ().LJJII();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("function_name", "report");
                    RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                    C13F5 c13f5 = AwemeAdRankPitayaService.LJIIJ;
                    if (c13f5 != null) {
                        curIndex = c13f5.getCurIndex();
                    } else {
                        curIndex = null;
                    }
                    jSONObject.put("param_json", recentFeedRecorderService.LJIJ(0, curIndex));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    SmartClientPackageExtraParam smartClientPackageExtraParam = new SmartClientPackageExtraParam(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null);
                    SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                    if (strLJJII == null) {
                        strLJJII = "";
                    }
                    smartClientManager.runPackageByBusinessName(strLJJII, "", smartClientPackageExtraParam, new SmartClientTaskResultCallback() { // from class: X.0Uck
                        @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
                        public final void onTaskResult(String str, int i, String str2, List<SmartClientPackageBuffer> list, JSONObject jSONObject2) {
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final List<Aweme> LJIIJJI() {
        if (LJIIJ != null) {
            AwemeAdRankPitayaService awemeAdRankPitayaService = LIZ;
            int iLJIIJ = awemeAdRankPitayaService.LJIIJ();
            List<Aweme> listLJIIIZ = awemeAdRankPitayaService.LJIIIZ();
            if ((!listLJIIIZ.isEmpty()) && iLJIIJ < listLJIIIZ.size()) {
                return listLJIIIZ.subList(0, iLJIIJ + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final List<Aweme> LJIIL() {
        if (LJIIJ != null) {
            AwemeAdRankPitayaService awemeAdRankPitayaService = LIZ;
            List<Aweme> listLJIIIZ = awemeAdRankPitayaService.LJIIIZ();
            int iLJIIJ = awemeAdRankPitayaService.LJIIJ() + 1;
            int size = listLJIIIZ.size();
            if (iLJIIJ >= size) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return listLJIIIZ.subList(iLJIIJ, size);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AwemeAdRankPitayaService_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = -1;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(209));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(210));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("function_name", "prepareData");
        jsonObject.addProperty("param_json", "{}");
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJIIIIZZ = string;
        LJIIIZ = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce A[PHI: r14
      0x00ce: PHI (r14v2 float) = (r14v1 float), (r14v4 float), (r14v4 float) binds: [B:53:0x00cd, B:18:0x0052, B:20:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r15 = this;
            com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel r0 = r15.LJIIIIZZ()
            boolean r0 = r0.LJIJJ()
            if (r0 != 0) goto Lb
            return
        Lb:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r11 = com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService.LIZIZ
            r10 = 0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r11, r10)
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel r0 = r15.LJIIIIZZ()
            long r0 = r0.LJJIIZ()
            long r1 = r9.toMillis(r0)
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.commercialize.rank.FeedPitayaReRankRunPeriodSettings.LIZIZ
            java.lang.Object r0 = r3.getValue()
            X.13FE r0 = (X.C13FE) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L7a
            java.lang.Object r8 = r3.getValue()
            X.13FE r8 = (X.C13FE) r8
            int r4 = r8.LIZ()
            r7 = 1
            r3 = 0
            if (r4 == 0) goto Lbc
            if (r4 == r7) goto Lab
            r0 = 2
            if (r4 == r0) goto L9a
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZ()
        L50:
            int r0 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lce
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 > 0) goto Lce
        L5a:
            float r13 = r8.LJ()
            long r5 = r8.LIZJ()
            float r12 = r8.LJII()
            long r3 = r8.LJI()
            if (r7 == 0) goto L7a
            boolean r0 = r8.LIZLLL()
            if (r0 == 0) goto L8b
            int r0 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            if (r0 < 0) goto L8b
            long r1 = r9.toMillis(r5)
        L7a:
            X.13F5 r0 = com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService.LJIIJ
            if (r0 == 0) goto L82
            java.lang.Integer r10 = r0.getCurIndex()
        L82:
            X.13Ej r0 = new X.13Ej
            r0.<init>()
            r11.postDelayed(r0, r1)
            return
        L8b:
            boolean r0 = r8.LJFF()
            if (r0 == 0) goto L7a
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r0 > 0) goto L7a
            long r1 = r9.toMillis(r3)
            goto L7a
        L9a:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZ()
            goto L50
        Lab:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZIZ()
            goto L50
        Lbc:
            X.0jHR r0 = X.AnonymousClass1373.LIZ()
            if (r0 == 0) goto Lcd
            X.0bhT r0 = (X.C987680bhT) r0
            X.0cMX r0 = r0.LIZ
            if (r0 == 0) goto Lcd
            float r14 = r0.LIZJ()
            goto L50
        Lcd:
            r14 = 0
        Lce:
            r7 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService.LJIIZILJ():void");
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(AFLambdaS338S0000000_40.get$arr$(211));
    }

    public final boolean LJIILJJIL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LJIIIIZZ().LJIILIIL()) {
            if (LJIIIIZZ().LJIILJJIL()) {
                if (Intrinsics.areEqual(status, "request_failed") || Intrinsics.areEqual(status, "replace_item_failed") || Intrinsics.areEqual(status, "result_deduplication_result") || Intrinsics.areEqual(status, "find_result_deduplication") || Intrinsics.areEqual(status, "do_result_deduplication") || Intrinsics.areEqual(status, "live_item_gap_observe")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean j4(int i, Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C13F5 c13f5 = LJIIJ;
        if (c13f5 != null && c13f5.LJ(i, item)) {
            return true;
        }
        return false;
    }

    public static final void LJIILIIL(List list, boolean z) {
        if (z) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C13S7.LJIIJ(LIZ.LJIIIIZZ().LIZ().LIZ(), (Aweme) it.next());
            }
        }
    }

    public final void LJIJJ(final int i, final JSONObject jSONObject) {
        Integer curIndex;
        C13F5 c13f5;
        final Integer curIndex2;
        final Integer itemCount;
        String bindAwemeId;
        String str;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runPitayaReRankPepline, triggerSource=");
        sb.append(i);
        sb.append(",index=");
        C13F5 c13f52 = LJIIJ;
        if (c13f52 != null) {
            curIndex = c13f52.getCurIndex();
        } else {
            curIndex = null;
        }
        sb.append(curIndex);
        sb.append(",maxIndex=");
        sb.append(LJIIJ());
        StringBuilderCache.release(sb);
        if (!LJIIIIZZ().LJIIJ() && !LJIIIIZZ().LJIIJJI()) {
            return;
        }
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        if (!RecentFeedRecorderService.LIZIZ && (c13f5 = LJIIJ) != null && (curIndex2 = c13f5.getCurIndex()) != null) {
            curIndex2.intValue();
            C13F5 c13f53 = LJIIJ;
            if (c13f53 != null && (itemCount = c13f53.getItemCount()) != null) {
                itemCount.intValue();
                if (itemCount.intValue() - curIndex2.intValue() < 2 || curIndex2.intValue() < LJIIJ()) {
                    return;
                }
                LJIIZILJ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - LJFF < LJIIIIZZ().LJIL() * 1000 && i != 5 && i != 7 && i != 8) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LJIIIZ);
                    sb2.append(' ');
                    sb2.append(i);
                    LJIILLIIL(i, "try_start_failed", StringBuilderCache.release(sb2), null);
                    return;
                }
                LJFF = jCurrentTimeMillis;
                LJIIIZ = i;
                final String strLJJII = LJIIIIZZ().LJJII();
                if (i == 5) {
                    SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                    if (strLJJII == null) {
                        str = "";
                    } else {
                        str = strLJJII;
                    }
                    JSONObject jSONObjectQueryBusinessInfo = smartClientManager.queryBusinessInfo(str);
                    if (jSONObjectQueryBusinessInfo != null) {
                        numValueOf = Integer.valueOf(jSONObjectQueryBusinessInfo.optInt("business_version"));
                    } else {
                        numValueOf = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(LJIIIIZZ().LIZJ(), numValueOf)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("有刷请求被驳回，当前算法包版本");
                        sb3.append(numValueOf);
                        sb3.append(" 匹配版本");
                        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(LJIIIIZZ().LIZJ(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        LJIILLIIL(i, "try_start_failed", StringBuilderCache.release(sb3), null);
                        return;
                    }
                }
                final HashMap map = new HashMap();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final List<Aweme> listLJIIL = LJIIL();
                for (Aweme aweme : listLJIIL) {
                    if (aweme != null) {
                        if (aweme.isAd()) {
                            booleanRef.element = true;
                        }
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        map.put(aid, aweme);
                    }
                }
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIL);
                if (i == 5 && aweme2 != null && aweme2.isAd()) {
                    LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                    ExtraInfoModel extraInfoModel = aweme2.getExtraInfoModel();
                    if (extraInfoModel != null) {
                        bindAwemeId = extraInfoModel.getBindAwemeId();
                    } else {
                        bindAwemeId = null;
                    }
                    if (loaderUtil.isNotNullOrEmpty(bindAwemeId)) {
                        LJIILLIIL(i, "try_start_failed", "重复有刷必映请求，驳回", null);
                        return;
                    }
                }
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                Task.callInBackground(new Callable() { // from class: X.13Eb
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str2 = AwemeAdRankPitayaService.LJIIIIZZ;
                        AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
                        awemeAdRankPitayaService.LJIILLIIL(i, "start_prepare", "", null);
                        if (awemeAdRankPitayaService.LJIIIIZZ().LJIJI()) {
                            int i2 = i;
                            String str3 = strLJJII;
                            long j = jCurrentTimeMillis2;
                            HashMap<String, Aweme> map2 = map;
                            int iIntValue = curIndex2.intValue();
                            int iIntValue2 = itemCount.intValue();
                            awemeAdRankPitayaService.LJIJ(i2, j, iIntValue, jSONObject, booleanRef.element, str3, listLJIIL, iIntValue2, map2);
                        } else {
                            SmartClientManager smartClientManager2 = SmartClientManager.INSTANCE;
                            String str4 = strLJJII;
                            if (str4 == null) {
                                str4 = "";
                            }
                            SmartClientPackageExtraParam smartClientPackageExtraParam = new SmartClientPackageExtraParam(str2, null, null);
                            final int i3 = i;
                            final String str5 = strLJJII;
                            final long j2 = jCurrentTimeMillis2;
                            final HashMap<String, Aweme> map3 = map;
                            final Integer num = curIndex2;
                            final Integer num2 = itemCount;
                            final Ref.BooleanRef booleanRef2 = booleanRef;
                            final List<Aweme> list = listLJIIL;
                            final JSONObject jSONObject2 = jSONObject;
                            smartClientManager2.runPackageByBusinessName(str4, "", smartClientPackageExtraParam, new SmartClientTaskResultCallback() { // from class: X.0aPY
                                @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
                                public final void onTaskResult(String str6, int i4, String str7, List<SmartClientPackageBuffer> list2, JSONObject jSONObject3) {
                                    JsonObject jsonObject;
                                    JsonObject asJsonObject;
                                    JsonElement jsonElement;
                                    if (i4 == 0) {
                                        try {
                                            if (!TextUtils.isEmpty(str7)) {
                                                JsonElement jsonElement2 = new JsonParser().parse(str7);
                                                if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("rst")) == null || (jsonObject = jsonElement.getAsJsonObject()) == null) {
                                                    jsonObject = new JsonObject();
                                                }
                                                if (jsonObject.has("function_name") && Intrinsics.areEqual(jsonObject.get("function_name").getAsString(), "prepareData")) {
                                                    JsonElement jsonElement3 = jsonObject.get("result_json");
                                                    if (jsonElement3 != null) {
                                                        RecentFeedRecorderService recentFeedRecorderService2 = RecentFeedRecorderService.LIZ;
                                                        String asString = jsonElement3.getAsString();
                                                        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                                        recentFeedRecorderService2.LJJ(asString);
                                                    }
                                                    AwemeAdRankPitayaService awemeAdRankPitayaService2 = AwemeAdRankPitayaService.LIZ;
                                                    int i5 = i3;
                                                    String str8 = str5;
                                                    awemeAdRankPitayaService2.LJIJ(i5, j2, num.intValue(), jSONObject2, booleanRef2.element, str8, list, num2.intValue(), map3);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.AwemeAdRankPitayaService$runPitayaReRankPepline$4$1", "onTaskResult", "java/lang/Throwable", ProfileManager.VERSION);
                                            AwemeAdRankPitayaService awemeAdRankPitayaService3 = AwemeAdRankPitayaService.LIZ;
                                            int i6 = i3;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(th.getClass());
                                            sb4.append(' ');
                                            sb4.append(th.getMessage());
                                            awemeAdRankPitayaService3.LJIILLIIL(i6, "request_failed", "failed", MapsKt__MapsKt.mapOf(TuplesKt.to("err_code", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("err_msg", StringBuilderCache.release(sb4)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j2))));
                                            EnsureManager.ensureNotReachHere(th);
                                        }
                                    }
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
        String aid;
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS128S0201000_40(c13f5, aweme, i, 0));
        SimilarPipelineDelegate similarPipelineDelegate = SimilarPipelineDelegate.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        SimilarPipelineDelegate.LJ = aid;
    }

    @Override // X.InterfaceC20021313Fg
    public final boolean LJ(int i, List<Aweme> item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (LJIIIIZZ().LIZ().LJ()) {
            LJIILIIL(item, z);
        } else {
            C13F5 c13f5 = LJIIJ;
            if (c13f5 != null && c13f5.LIZLLL(i, item)) {
                LJIILIIL(item, z);
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(int i, int i2, int i3, boolean z) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS16S0002000_40(i2, i, 1));
    }

    public final void LJIILLIIL(int i, String status, String message, Map<String, String> map) {
        String strLJJIIZI;
        List<Aweme> listEmptyList;
        int size;
        Integer curIndex;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        if (i == 5) {
            strLJJIIZI = "pitaya_context_target_trace";
        } else if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(LJIIIIZZ().LJJIIZI())) {
            strLJJIIZI = "aweme_ad_pitaya_time_gap_trace";
        } else {
            strLJJIIZI = LJIIIIZZ().LJJIIZI();
        }
        if (!LJIILJJIL(status) && Intrinsics.areEqual(strLJJIIZI, "aweme_ad_pitaya_time_gap_trace")) {
            return;
        }
        if (LJIIIIZZ().LJIILLIIL()) {
            listEmptyList = LJIIIZ();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.size() > 30) {
            size = listEmptyList.size() - 30;
        } else {
            size = 0;
        }
        List<Aweme> listSubList = listEmptyList.subList(size, listEmptyList.size());
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("trigger_source", String.valueOf(i));
        pairArr[1] = TuplesKt.to("status", status);
        pairArr[2] = TuplesKt.to("message", message);
        pairArr[3] = TuplesKt.to("item_count", String.valueOf(listEmptyList.size()));
        pairArr[4] = TuplesKt.to("cur_item_list", CollectionsKt___CollectionsKt.joinToString$default(listSubList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(215), 30, null));
        C13F5 c13f5 = LJIIJ;
        if (c13f5 != null) {
            curIndex = c13f5.getCurIndex();
        } else {
            curIndex = null;
        }
        pairArr[5] = TuplesKt.to("cur_index", String.valueOf(curIndex));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        if (CandidateAwemeManagerV2.LIZJ()) {
            mapHashMapOf.put("new_cache_count", String.valueOf(candidateAwemeManagerV2.LIZIZ().size()));
        }
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(strLJJIIZI, mapHashMapOf);
        }
    }

    public final void LJIILL(int i, boolean z, long j, int i2, int i3, int i4, int i5, List<String> list, boolean z2) {
        String strJoinToString$default;
        if (z) {
            LJIILLIIL(i, "request_success_no_diff", "no diff", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("has_ad_in_unshow_list", String.valueOf(z2))));
            return;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j));
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        pairArr[1] = TuplesKt.to("return_item_list", strJoinToString$default);
        pairArr[2] = TuplesKt.to("hide_count", String.valueOf(i2));
        pairArr[3] = TuplesKt.to("replace_count", String.valueOf(i3));
        pairArr[4] = TuplesKt.to("insert_count", String.valueOf(i4));
        pairArr[5] = TuplesKt.to("remove_count", String.valueOf(i5));
        pairArr[6] = TuplesKt.to("has_ad_in_unshow_list", String.valueOf(z2));
        LJIILLIIL(i, "request_success", "success", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x009f: INVOKE 
      (r15v0 ?? I:com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService)
      (r5 I:int)
      (r1 I:java.lang.String)
      (r0 I:java.lang.String)
      (r2 I:java.util.Map)
     VIRTUAL call: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService.LJIILLIIL(int, java.lang.String, java.lang.String, java.util.Map):void A[MD:(int, java.lang.String, java.lang.String, java.util.Map<java.lang.String, java.lang.String>):void (m)] (LINE:151388319), block:B:14:0x0048 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0089: ARITH (r0 I:long) = (r0v9 ?? I:long) - (r6 I:long) (LINE:151388297), block:B:14:0x0048 */
    public final void LJIJ(final int i, final long j, final int i2, final JSONObject jSONObject, final boolean z, final String str, final List list, final int i3, final Map map) {
        long jCurrentTimeMillis;
        int iLJIILLIIL;
        try {
            if (LJIIIIZZ().LIZIZ() && !LJII) {
                IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                String strLJJII = LJIIIIZZ().LJJII();
                if (strLJJII == null) {
                    strLJJII = "";
                }
                core.queryPackage(strLJJII, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService$runPitayaInternal$1
                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                    public void onResult(boolean z2, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                        boolean z3;
                        Integer numValueOf;
                        String summary;
                        if (z2) {
                            AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
                            AwemeAdRankPitayaService.LJII = true;
                            AwemeAdRankPitayaService.LJIJI(i, j, i2, jSONObject, z, str, list, i3, map);
                            return;
                        }
                        if (pTYError != null && pTYError.getCode() == PTYErrorCode.PACKAGE_NOT_READY.getCode()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        String str2 = "";
                        if (z3) {
                            IPitayaCore core2 = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                            String strLJJII2 = AwemeAdRankPitayaService.LIZ.LJIIIIZZ().LJJII();
                            if (strLJJII2 == null) {
                                strLJJII2 = "";
                            }
                            core2.downloadPackage(strLJJII2, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService$runPitayaInternal$1$onResult$1
                                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                public void onResult(boolean z4, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                                }
                            });
                        }
                        AwemeAdRankPitayaService awemeAdRankPitayaService2 = AwemeAdRankPitayaService.LIZ;
                        int i4 = i;
                        Pair[] pairArr = new Pair[3];
                        StringBuilder sb = StringBuilderCache.get();
                        Integer numValueOf2 = null;
                        if (pTYError != null) {
                            numValueOf = Integer.valueOf(pTYError.getCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append('-');
                        if (pTYError != null) {
                            numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                        }
                        sb.append(numValueOf2);
                        pairArr[0] = TuplesKt.to("err_code", StringBuilderCache.release(sb));
                        if (pTYError != null && (summary = pTYError.getSummary()) != null) {
                            str2 = summary;
                        }
                        pairArr[1] = TuplesKt.to("err_msg", str2);
                        pairArr[2] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j));
                        awemeAdRankPitayaService2.LJIILLIIL(i4, "request_failed", "packageError-intercept", MapsKt__MapsKt.mapOf(pairArr));
                    }
                });
                return;
            }
            LJIJI(i, j, i2, jSONObject, z, str, list, i3, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.awe24", "rupiint1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(th.getClass());
            sb.append(' ');
            sb.append(th.getMessage());
            LJIILLIIL(iLJIILLIIL, "request_failed", "failed", MapsKt__MapsKt.mapOf(TuplesKt.to("err_code", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("err_msg", StringBuilderCache.release(sb)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public static final void LJIJI(final int i, final long j, final int i2, JSONObject jSONObject, final boolean z, String str, final List list, final int i3, final Map map) throws JSONException {
        Object objCreateFailure;
        Iterator<String> itKeys;
        JSONObject jSONObject2;
        String str2 = str;
        JSONObject jSONObject3 = new JSONObject();
        AwemeAdRankPitayaService awemeAdRankPitayaService = LIZ;
        if (awemeAdRankPitayaService.LJIIIIZZ().LJIIJJI()) {
            jSONObject3.put("function_name", "server_rerank_info_collect");
        } else {
            jSONObject3.put("function_name", "adjust_aweme_list");
        }
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        if (CandidateAwemeManagerV2.LIZJ()) {
            jSONObject3.put("idl_version", "2.0");
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONArray jSONArrayLJIJ = RecentFeedRecorderService.LIZ.LJIJ(i, Integer.valueOf(i2));
        if (!((C13FP) LJ.getValue()).LIZ()) {
            int length = jSONArrayLJIJ.length();
            for (int i4 = 0; i4 < length; i4++) {
                JSONObject jSONObject5 = (JSONObject) jSONArrayLJIJ.get(i4);
                if (jSONObject5 == null || (jSONObject2 = jSONObject5.optJSONObject("aweme_action_data")) == null) {
                    jSONObject2 = new JSONObject();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
        }
        jSONObject4.put("recent_aweme_list", jSONArrayLJIJ);
        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
        jSONObject4.put("server_side_params", RecentFeedRecorderService.LJFF);
        jSONObject4.put("trigger_source", i);
        try {
            objCreateFailure = FastJSONObject.LIZIZ((JsonElement) RecentFeedRecorderService.LJI.getValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.awe24", "rupiint28", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
            objCreateFailure = new JSONObject();
        }
        jSONObject4.put("ab_params", objCreateFailure);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject4.put(next, jSONObject.get(next));
            }
        }
        jSONObject3.put("param_json", jSONObject4);
        awemeAdRankPitayaService.LJIILLIIL(i, "start_request", "start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("has_ad_in_unshow_list", String.valueOf(z))));
        String str3 = "";
        if (ABManager.getInstance().getBooleanValue(true, "ad_change_rank_method", 31744, false)) {
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            if (str2 != null) {
                str3 = str2;
            }
            IPitayaCore.DefaultImpls.runTask$default(core, str3, new PTYTaskData(jSONObject3), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService$runRealPitayaTaskInner$1
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) throws JSONException {
                    JSONObject jSONObjectPut;
                    int code;
                    JSONObject params;
                    JSONObject jSONObject6 = new JSONObject();
                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6.put("rst", params));
                    }
                    if (pTYError != null) {
                        jSONObject6.put("err_info", pTYError.toString());
                    }
                    if (pTYPackageInfo != null) {
                        JSONArray jSONArray = new JSONArray();
                        List<PTYModelInfo> models = pTYPackageInfo.getModels();
                        if (models != null) {
                            for (PTYModelInfo pTYModelInfo : models) {
                                jSONArray.put(new JSONObject().put("model_name", pTYModelInfo.getName()).put("model_version", pTYModelInfo.getVersion()).put("model_path", pTYModelInfo.getOriginModelPath()));
                            }
                        }
                        jSONObjectPut = new JSONObject().put("business_name", pTYPackageInfo.getName()).put("business_version", pTYPackageInfo.getVersion()).put("models", jSONArray);
                    } else {
                        jSONObjectPut = null;
                    }
                    int i5 = i;
                    long j2 = j;
                    boolean z3 = z;
                    List<Aweme> list2 = list;
                    int i6 = i2;
                    int i7 = i3;
                    Map<String, Aweme> map2 = map;
                    if (pTYError != null) {
                        code = pTYError.getCode();
                    } else {
                        code = 0;
                    }
                    AwemeAdRankPitayaService.LJIJJLI(i5, j2, z3, list2, i6, i7, map2, code, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6), jSONObjectPut);
                }
            }, 4, null);
            return;
        }
        SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
        if (str2 == null) {
            str2 = "";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        smartClientManager.runPackageByBusinessName(str2, "", new SmartClientPackageExtraParam(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null), new SmartClientTaskResultCallback() { // from class: X.0Znk
            @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
            public final void onTaskResult(String str4, int i5, String str5, List<SmartClientPackageBuffer> list2, JSONObject jSONObject6) throws JSONException {
                AwemeAdRankPitayaService.LJIJJLI(i, j, z, list, i2, i3, map, i5, str5, jSONObject6);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0355 A[PHI: r3 r28 r33
      0x0355: PHI (r3v19 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r3v17 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r3v17 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r3v17 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r3v18 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r3v21 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r3v21 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:191:0x03b5, B:193:0x03b8, B:194:0x03ba, B:196:0x03c2, B:189:0x03af, B:169:0x0352] A[DONT_GENERATE, DONT_INLINE]
      0x0355: PHI (r28v4 int) = (r28v3 int), (r28v3 int), (r28v3 int), (r28v3 int), (r28v2 int), (r28v5 int) binds: [B:191:0x03b5, B:193:0x03b8, B:194:0x03ba, B:196:0x03c2, B:189:0x03af, B:169:0x0352] A[DONT_GENERATE, DONT_INLINE]
      0x0355: PHI (r33v5 boolean) = (r33v4 boolean), (r33v4 boolean), (r33v4 boolean), (r33v4 boolean), (r33v3 boolean), (r33v6 boolean) binds: [B:191:0x03b5, B:193:0x03b8, B:194:0x03ba, B:196:0x03c2, B:189:0x03af, B:169:0x0352] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b1 A[PHI: r28 r33
      0x03b1: PHI (r28v3 int) = (r28v2 int), (r28v2 int), (r28v2 int), (r28v5 int) binds: [B:150:0x0304, B:157:0x031c, B:189:0x03af, B:168:0x0350] A[DONT_GENERATE, DONT_INLINE]
      0x03b1: PHI (r33v4 boolean) = (r33v3 boolean), (r33v3 boolean), (r33v3 boolean), (r33v6 boolean) binds: [B:150:0x0304, B:157:0x031c, B:189:0x03af, B:168:0x0350] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0483 A[PHI: r6
      0x0483: PHI (r6v4 com.ss.android.ugc.aweme.feed.model.Aweme) = (r6v3 com.ss.android.ugc.aweme.feed.model.Aweme), (r6v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:219:0x0472, B:223:0x047e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.13Fa] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.13FW] */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103, types: [T, X.13F4] */
    /* JADX WARN: Type inference failed for: r1v117, types: [com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy] */
    /* JADX WARN: Type inference failed for: r1v144, types: [com.ss.android.ugc.aweme.rank.api.feed.IFeedFetchAdStrategy] */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJJLI(final int r38, final long r39, boolean r41, final java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r42, final int r43, final int r44, java.util.Map<java.lang.String, ? extends com.ss.android.ugc.aweme.feed.model.Aweme> r45, int r46, java.lang.String r47, org.json.JSONObject r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService.LJIJJLI(int, long, boolean, java.util.List, int, int, java.util.Map, int, java.lang.String, org.json.JSONObject):void");
    }
}
