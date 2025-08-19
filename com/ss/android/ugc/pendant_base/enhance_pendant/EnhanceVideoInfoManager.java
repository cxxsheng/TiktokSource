package com.ss.android.ugc.pendant_base.enhance_pendant;

import O.O;
import X.AbstractC21647719h2;
import X.C01PW;
import X.C1129430fO6;
import X.C1131490fRQ;
import X.C1132640fTH;
import X.C1133650fUu;
import X.C1135420fXl;
import X.C20034313Kg;
import X.C565630M0g;
import X.C776900USv;
import X.InterfaceC1129310fNu;
import X.InterfaceC1129440fO7;
import X.InterfaceC1129480fOB;
import X.InterfaceC1132130fSS;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhanceVideoData;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class EnhanceVideoInfoManager {
    public static final ConcurrentHashMap<String, EnhanceVideoData> LIZ = new ConcurrentHashMap<>();
    public static final Gson LIZIZ;
    public static volatile String LIZJ;

    public static boolean LJFF() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null || !(validTopActivity instanceof InterfaceC1129310fNu)) {
            return false;
        }
        return true;
    }

    static {
        new ArrayList();
        LIZIZ = new Gson();
        LIZJ = "";
    }

    public static boolean LIZJ() {
        if (LIZ.containsKey(LIZJ) && LIZLLL(LIZJ)) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        String strCurrentShowTab;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && (validTopActivity instanceof IMainActivity) && (validTopActivity instanceof FragmentActivity)) {
            AbstractC21647719h2.w.getClass();
            if (!Intrinsics.areEqual(C565630M0g.LIZ((FragmentActivity) validTopActivity).getCurrentPagerName(), "page_feed")) {
                return false;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            String strCurrentShowTab2 = null;
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                }
                if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List LIZ(String treatment) {
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        try {
            return ((C01PW) LIZIZ.fromJson(treatment, C01PW.class)).LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.EnhanceVideoInfoManager", "getEnhanceVideoGoldRateFromTreatment", "java/lang/Exception", ProfileManager.VERSION);
            C1135420fXl.LIZ(O.C("getEnhanceVideoGoldRateFromTreatment, ", treatment, ", ", e.getMessage()));
            return null;
        }
    }

    public static boolean LIZLLL(String awemeId) {
        int iLIZ;
        C776900USv c776900USv;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        EnhanceVideoData enhanceVideoData = LIZ.get(awemeId);
        if (enhanceVideoData == null) {
            return true;
        }
        int i = enhanceVideoData.LIZLLL;
        List<C776900USv> list = enhanceVideoData.LIZIZ;
        if (list != null && (c776900USv = (C776900USv) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            iLIZ = c776900USv.LIZ();
        } else {
            iLIZ = -1;
        }
        if (i <= iLIZ) {
            return true;
        }
        return false;
    }

    public static void LJI(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        int length = stackTrace.length;
        int i = 0;
        for (int i2 = 0; i2 < length && i < 10; i2++) {
            i++;
        }
    }

    public static void LJII(boolean z) {
        VideoCountPresenter videoCountPresenter;
        C1129430fO6 c1129430fO6;
        InterfaceC1129480fOB interfaceC1129480fOB;
        IVideoPendant iVideoPendantLIZIZ;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ("watchVideo");
        if (iPendantLIZ instanceof VideoCountPresenter) {
            videoCountPresenter = (VideoCountPresenter) iPendantLIZ;
        } else {
            videoCountPresenter = null;
        }
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        for (Map.Entry<String, EnhanceVideoData> entry : LIZ.entrySet()) {
            if (entry.getValue().LJ != 0) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("start_time", Integer.valueOf(entry.getValue().LJ));
                jsonObject2.addProperty("end_time", Integer.valueOf(entry.getValue().LIZLLL));
                jsonObject2.addProperty("aweme_id", entry.getValue().LIZ);
                jsonObject2.addProperty("treatment", entry.getValue().LIZJ);
                jsonObject2.addProperty("video_type", "entmt");
                jsonArray.add(jsonObject2);
                entry.getValue().LJ = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read_items_data, ");
        sb.append(jsonArray);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        jsonObject.add("read_items", jsonArray);
        Lazy lazy = VideoPendantAwardManager.LIZ;
        jsonObject.addProperty("client_gold_num", Integer.valueOf(VideoPendantAwardManager.LIZJ));
        jsonObject.addProperty("enhance_done_type", Integer.valueOf(!z ? 1 : 0));
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
            interfaceC1129440fO7.LJJ();
        }
        if (VideoPendantAwardManager.LIZJ > 0 && videoCountPresenter != null && (c1129430fO6 = videoCountPresenter.p) != null && (interfaceC1129480fOB = c1129430fO6.LIZLLL) != null) {
            interfaceC1129480fOB.LIZLLL(DoneReadAwardType.ENHANCE, jsonObject);
        }
    }

    public static void LIZIZ(List list) {
        boolean z;
        boolean z2;
        boolean z3;
        InterfaceC1132130fSS interfaceC1132130fSS;
        String strOptString;
        String strOptString2;
        int iIntValue;
        String type;
        String jSONString;
        List listLIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEnhanceInfoFromAwemeList, listsize=");
        sb.append(list.size());
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        JsonArray jsonArray = new JsonArray();
        Iterator it = list.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it.next();
            try {
                String aid = aweme.getAid();
                if (aid != null) {
                    JSONObject extraInfoJson = aweme.getExtraInfoJson();
                    if (extraInfoJson == null || (strOptString = extraInfoJson.optString("growth_aweme_gold", "")) == null) {
                        strOptString = "";
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString2 = "";
                    } else {
                        strOptString2 = new JSONObject(strOptString).optString("incentive_treatment");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("aweme_id", aid);
                    jsonObject.addProperty("incentive_info", strOptString2);
                    JSONObject jSONObject = new JSONObject();
                    Integer num = aweme.duration;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    jSONObject.put("duration", iIntValue);
                    if (aweme.isSeriesAweme()) {
                        type = FeedVVType.PLAYLET.getType();
                    } else if (C20034313Kg.LIZ(aweme)) {
                        type = FeedVVType.LIFE.getType();
                    } else if (!aweme.isAd()) {
                        type = "";
                    } else {
                        type = FeedVVType.AD.getType();
                    }
                    jSONObject.put("video_type", type);
                    SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                    if (seriesStructV2 == null || (jSONString = FormatExtensionKtKt.toJSONString(seriesStructV2)) == null) {
                        jSONString = "";
                    }
                    jSONObject.put("playlet_video_info", jSONString);
                    jsonObject.addProperty("video_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    jsonArray.add(jsonObject);
                    if (!TextUtils.isEmpty(strOptString2) && (listLIZ = LIZ(strOptString2)) != null) {
                        LJIIIIZZ(aid, strOptString2, listLIZ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.EnhanceVideoInfoManager", "handleEnhanceInfoFromAwemeList", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleEnhanceInfoFromAwemeList , e=");
                sb2.append(e.getMessage());
                C1135420fXl.LIZ(StringBuilderCache.release(sb2));
            }
        }
        JsonObject jsonObject2 = new JsonObject();
        C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
        try {
            jsonObject2.add("video_infos", jsonArray);
            if (barResponse != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            jsonObject2.addProperty("after_process_bar", Boolean.valueOf(z2));
            GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
            InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
            if (interfaceC1132130fSS2 != null && interfaceC1132130fSS2.LLIIIZ() && ((interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class)) == null || !interfaceC1132130fSS.LLZILL())) {
                z3 = true;
            } else {
                z3 = false;
            }
            jsonObject2.addProperty("enhance_pendant_can_show", Boolean.valueOf(z3));
            jsonObject2.addProperty("pendant_hidden_status", Integer.valueOf(C1131490fRQ.LIZ));
            InterfaceC1132130fSS interfaceC1132130fSS3 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
            if (interfaceC1132130fSS3 == null || !interfaceC1132130fSS3.LLJJI()) {
                z = false;
            }
            jsonObject2.addProperty("enhance_manual_reach_max_amount", Boolean.valueOf(z));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.enhance_pendant.EnhanceVideoInfoManager", "handleEnhanceInfoFromAwemeList", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleEnhanceInfoFromAwemeList server, e=");
            sb3.append(e2.getMessage());
            C1135420fXl.LIZ(StringBuilderCache.release(sb3));
        }
        C1132640fTH.LIZ.getEnhanceInfo("/luckycat/aweme/v1/enhance_pendant/enhance_info", jsonObject2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(630), 153), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(631), 153));
    }

    public static void LJIIIIZZ(String awemeId, String treatment, List enhanceVideoGoldRateList) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        Intrinsics.checkNotNullParameter(enhanceVideoGoldRateList, "enhanceVideoGoldRateList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEnhanceVideoData, ");
        sb.append(awemeId);
        sb.append(", ");
        sb.append(treatment);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = LIZ;
        EnhanceVideoData enhanceVideoData = concurrentHashMap.get(awemeId);
        if (enhanceVideoData == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateEnhanceVideoData, first add ");
            sb2.append(awemeId);
            C1135420fXl.LIZ(StringBuilderCache.release(sb2));
            concurrentHashMap.put(awemeId, new EnhanceVideoData(awemeId, treatment, enhanceVideoGoldRateList, 56));
            return;
        }
        if (!enhanceVideoData.LJFF) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateEnhanceVideoData, isConsuming ");
            sb3.append(awemeId);
            C1135420fXl.LIZ(StringBuilderCache.release(sb3));
            concurrentHashMap.put(awemeId, new EnhanceVideoData(awemeId, treatment, enhanceVideoGoldRateList, 56));
        }
    }
}
