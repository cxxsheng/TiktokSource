package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import O.O;
import X.C13DR;
import X.C13F5;
import X.C13FM;
import X.C13FP;
import X.C13HS;
import X.C20020813Fb;
import X.C20020913Fc;
import X.C20021113Fe;
import X.C938320aPr;
import X.InterfaceC1232480i4J;
import X.InterfaceC1293360jeV;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ab.BgTaskOptAB;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.PitayaPipelineThread;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.experiment.FeedDolphinRerankRefactoringV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.rank.api.utils.WriteThreadSafeLinkedHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS128S0201000_40;
import kotlin.jvm.internal.ALambdaS16S0002000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RecentFeedRecorderService implements InterfaceC1293360jeV, InterfaceC1232480i4J {
    public static final RecentFeedRecorderService LIZ;
    public static volatile boolean LIZIZ;
    public static volatile int LIZJ;
    public static volatile String LIZLLL;
    public static JsonElement LJ;
    public static JSONObject LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final HashMap<String, Integer> LJIIJJI;
    public static final Lazy LJIIL;
    public static final int LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static final Lazy LJIIZILJ;
    public static String LJIJ;

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
    }

    /* loaded from: classes2.dex */
    public static final class AwemeAdReorderUploadModel implements Serializable {

        @SerializedName("ad_id")
        public String adId;

        @SerializedName("item_type")
        public String awemeType;

        @SerializedName("item_id")
        public String itemId;

        public final String getAdId() {
            return this.adId;
        }

        public final String getAwemeType() {
            return this.awemeType;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public AwemeAdReorderUploadModel() {
            this.adId = "";
            this.itemId = "";
            this.awemeType = "";
        }

        public final void setAdId(String str) {
            this.adId = str;
        }

        public final void setAwemeType(String str) {
            this.awemeType = str;
        }

        public final void setItemId(String str) {
            this.itemId = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AwemeAdReorderUploadModel(Aweme aweme) {
            String string;
            Long adId;
            this();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
                string = adId.toString();
            } else {
                string = null;
            }
            this.adId = string;
            this.itemId = aweme.getAid();
            this.awemeType = String.valueOf(aweme.getAwemeType());
        }
    }

    public static RecentFeedRecorderService$mAwemeMap$2$1 LJIILJJIL() {
        return (RecentFeedRecorderService$mAwemeMap$2$1) LJIILL.getValue();
    }

    public static RecentFeedRecorderService$mCacheAwemeJsonMap$2$1 LJIILL() {
        return (RecentFeedRecorderService$mCacheAwemeJsonMap$2$1) LJIIL.getValue();
    }

    public static RecentFeedRecorderService$mRecordJsonMap$2$1 LJIILLIIL() {
        return (RecentFeedRecorderService$mRecordJsonMap$2$1) LJIIJ.getValue();
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(AFLambdaS338S0000000_40.get$arr$(224));
    }

    public final C13FP LJIIJJI() {
        return (C13FP) LJIIIIZZ.getValue();
    }

    public final List<Aweme> LJIIL() {
        if (FeedDolphinRerankRefactoringV2.LIZ()) {
            return AwemeAdPitayaRefactorService.LIZ.LJIIIZ();
        }
        return AwemeAdRankPitayaService.LIZ.LJIIIZ();
    }

    public static void LJIL() {
        new JSONArray();
        LJIIJJI.clear();
        LJIILL().clear();
        ((LinkedHashMap) LJIILLIIL.getValue()).clear();
        LJIILJJIL().clear();
        LIZJ = -1;
    }

    public final int LJIIZILJ() {
        if (FeedAwemeShrinkFixAB.LIZ()) {
            if (FeedDolphinRerankRefactoringV2.LIZ()) {
                AwemeAdPitayaRefactorService awemeAdPitayaRefactorService = AwemeAdPitayaRefactorService.LIZ;
                C13F5 c13f5 = AwemeAdPitayaRefactorService.LIZJ;
                if (c13f5 == null) {
                    return -1;
                }
                return c13f5.LIZJ();
            }
            AwemeAdRankPitayaService awemeAdRankPitayaService = AwemeAdRankPitayaService.LIZ;
            C13F5 c13f52 = AwemeAdRankPitayaService.LJIIJ;
            if (c13f52 == null) {
                return -1;
            }
            return c13f52.LIZJ();
        }
        return LIZJ;
    }

    static {
        RecentFeedRecorderService recentFeedRecorderService = new RecentFeedRecorderService();
        LIZ = recentFeedRecorderService;
        LIZJ = -1;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("aweme_id", "");
        LJ = jsonObject;
        LJFF = new JSONObject();
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(225));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(216));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(217));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(218));
        new JSONArray();
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(223));
        LJIIJJI = new HashMap<>();
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(220));
        LJIILIIL = recentFeedRecorderService.LJIIJJI().LIZJ();
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(221));
        LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(219));
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(222));
        LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(721));
        LJIJ = "";
    }

    @Override // X.InterfaceC1293360jeV
    public final String LIZIZ() {
        int size;
        JsonElement jsonElementLJIIJ;
        boolean z;
        JsonArray jsonArray = new JsonArray();
        List<Aweme> listLJIIL = LJIIL();
        int size2 = listLJIIL.size();
        RecentFeedRecorderService recentFeedRecorderService = LIZ;
        if (size2 < recentFeedRecorderService.LJIIJJI().LIZIZ()) {
            size = 0;
        } else {
            size = listLJIIL.size() - recentFeedRecorderService.LJIIJJI().LIZIZ();
        }
        HashMap map = new HashMap();
        int size3 = listLJIIL.size();
        while (size < size3) {
            Aweme aweme = listLJIIL.get(size);
            if (aweme != null) {
                RecentFeedRecorderService$mAwemeMap$2$1 recentFeedRecorderService$mAwemeMap$2$1LJIILJJIL = LJIILJJIL();
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                if (recentFeedRecorderService$mAwemeMap$2$1LJIILJJIL.containsKey((Object) aid)) {
                    RecentFeedRecorderService$mAwemeMap$2$1 recentFeedRecorderService$mAwemeMap$2$1LJIILJJIL2 = LJIILJJIL();
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    jsonElementLJIIJ = (JsonElement) recentFeedRecorderService$mAwemeMap$2$1LJIILJJIL2.get((Object) aid2);
                } else {
                    jsonElementLJIIJ = LJIIJ(new AwemeAdReorderUploadModel(aweme));
                }
                if (jsonElementLJIIJ != null) {
                    String aid3 = aweme.getAid();
                    if (aid3 != null) {
                        str = aid3;
                    }
                    map.put(str, jsonElementLJIIJ);
                    try {
                        JsonObject asJsonObject = jsonElementLJIIJ.getAsJsonObject();
                        if (size <= recentFeedRecorderService.LJIIZILJ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        asJsonObject.addProperty("h_s", Boolean.valueOf(z));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "gferec5itj", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (TextUtils.equals(aweme.getAid(), LIZLLL)) {
                        try {
                            JsonObject jsonObjectDeepCopy = jsonElementLJIIJ.getAsJsonObject().deepCopy();
                            if (jsonObjectDeepCopy != null) {
                                jsonObjectDeepCopy.addProperty("current_item", Boolean.TRUE);
                                jsonArray.add(jsonObjectDeepCopy);
                            } else {
                                jsonArray.add(jsonElementLJIIJ);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.se.rec9", "gferec5itj", "java/lang/Exception", ProfileManager.VERSION);
                            jsonArray.add(jsonElementLJIIJ);
                        }
                        LIZLLL = null;
                    } else {
                        jsonArray.add(jsonElementLJIIJ);
                    }
                }
            }
            size++;
        }
        LJIILJJIL().clear();
        LJIILJJIL().putAll(map);
        String string = jsonArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static JsonElement LJIIJ(Object obj) {
        JsonElement jsonObject;
        try {
            Gson gson = CommercializeFeedDependImpl.LJFF().getGson();
            if (gson == null || (jsonObject = gson.toJsonTree(obj)) == null) {
                jsonObject = new JsonObject();
            }
        } finally {
            try {
                return jsonObject;
            } finally {
            }
        }
        return jsonObject;
    }

    @Override // X.InterfaceC1293360jeV
    public final void LJ(String pitayaFeature) {
        Intrinsics.checkNotNullParameter(pitayaFeature, "pitayaFeature");
        try {
            LJFF = new JSONObject(pitayaFeature);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "seadran1pifea", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final JSONObject LJIIIIZZ(Aweme aweme) {
        JSONObject jSONObjectLJIIIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        RecentFeedRecorderService$mCacheAwemeJsonMap$2$1 recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL = LJIILL();
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        if (recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL.containsKey((Object) aid)) {
            RecentFeedRecorderService$mCacheAwemeJsonMap$2$1 recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL2 = LJIILL();
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            jSONObjectLJIIIZ = (JSONObject) recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL2.get((Object) aid2);
        } else {
            jSONObjectLJIIIZ = LJIIIZ(LJ, aweme);
        }
        if (((Boolean) LJIIIZ.getValue()).booleanValue() && jSONObjectLJIIIZ != null && !jSONObjectLJIIIZ.has("client_ctr")) {
            String aid3 = aweme.getAid();
            if (aid3 == null) {
                aid3 = "";
            }
            if (C13DR.LIZIZ(aid3)) {
                String aid4 = aweme.getAid();
                if (aid4 == null) {
                    aid4 = "";
                }
                JSONObject jSONObjectLIZ = C13DR.LIZ(aid4);
                if (jSONObjectLIZ != null) {
                    jSONObjectLJIIIZ.putOpt("client_ctr", Double.valueOf(jSONObjectLIZ.optDouble("result")));
                }
            }
        }
        RecentFeedRecorderService$mCacheAwemeJsonMap$2$1 recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL3 = LJIILL();
        String aid5 = aweme.getAid();
        if (aid5 != null) {
            str = aid5;
        }
        recentFeedRecorderService$mCacheAwemeJsonMap$2$1LJIILL3.put(str, jSONObjectLJIIIZ);
        return jSONObjectLJIIIZ;
    }

    public final void LJJ(String template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (!((AdPitayaReRankClientAbModel) LJII.getValue()).LJIJI() && !Intrinsics.areEqual(LJ.toString(), template)) {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), template);
            Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
            LJ = jsonElement;
            LJIILL().clear();
            for (Aweme aweme : AwemeAdRankPitayaService.LIZ.LJIIJJI()) {
                if (aweme != null) {
                    JSONObject jSONObjectLJIIIZ = LIZ.LJIIIZ(LJ, aweme);
                    RecentFeedRecorderService$mRecordJsonMap$2$1 recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL = LJIILLIIL();
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    JSONObject jSONObject = (JSONObject) recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL.get((Object) aid);
                    if (jSONObject != null) {
                        jSONObject.put("aweme_data", jSONObjectLJIIIZ);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1232480i4J
    public final void LIZ(Integer num, List list) {
        ?? EmptyList;
        if (list != null) {
            EmptyList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(it.next());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS871S0100000_40((List) EmptyList, (List<? extends Aweme>) 91));
    }

    public final JSONObject LJIIIZ(JsonElement jsonElement, Aweme aweme) {
        if (((AdPitayaReRankClientAbModel) LJII.getValue()).LJIJI()) {
            return C13HS.LIZLLL(aweme);
        }
        try {
            JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(LJIJJLI(jsonElement, LJIIJ(aweme)));
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "jsonElementToJSONObject(...)");
            return jSONObjectLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "cawjob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return C13HS.LIZLLL(aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0021 A[SYNTHETIC] */
    @kotlin.Deprecated(message = "已弃用")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.gson.JsonElement LJIJJLI(com.google.gson.JsonElement r10, com.google.gson.JsonElement r11) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService.LJIJJLI(com.google.gson.JsonElement, com.google.gson.JsonElement):com.google.gson.JsonElement");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    public final JSONArray LJIJ(int i, Integer num) {
        ?? arrayList;
        boolean z;
        int size;
        int i2;
        String slotId;
        String aid;
        String aid2;
        List<Aweme> list;
        Object objCreateFailure;
        int size2;
        int i3;
        CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
        boolean zLIZJ = CandidateAwemeManagerV2.LIZJ();
        RecentFeedRecorderService recentFeedRecorderService = LIZ;
        if (zLIZJ) {
            JSONArray jSONArray = new JSONArray();
            try {
                List<Aweme> listLJIIJJI = AwemeAdRankPitayaService.LIZ.LJIIJJI();
                if (listLJIIJJI.size() < recentFeedRecorderService.LJIIJJI().LIZJ()) {
                    size2 = 0;
                } else {
                    size2 = listLJIIJJI.size() - recentFeedRecorderService.LJIIJJI().LIZJ();
                }
                int size3 = listLJIIJJI.size();
                while (size2 < size3) {
                    Aweme aweme = listLJIIJJI.get(size2);
                    if (aweme != null) {
                        RecentFeedRecorderService$mRecordJsonMap$2$1 recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL = LJIILLIIL();
                        String aid3 = aweme.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        JSONObject jSONObject = (JSONObject) recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL.get((Object) aid3);
                        if (jSONObject != null) {
                            if (!jSONObject.has("aweme_data")) {
                                jSONObject.put("aweme_data", recentFeedRecorderService.LJIIIIZZ(aweme));
                            }
                            jSONArray.put(jSONObject);
                        }
                    }
                    size2++;
                }
                int i4 = 0;
                for (Object obj : AwemeAdRankPitayaService.LIZ.LJIIL()) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj;
                    if (i4 == 0 && !((AdPitayaReRankClientAbModel) LJII.getValue()).LIZLLL() && i != 5) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    jSONArray.put(LJIJJ(i3, aweme2, false));
                    i4 = i5;
                }
                Iterator it = CandidateAwemeManagerV2.LIZ.LIZIZ().iterator();
                while (it.hasNext()) {
                    jSONArray.put(LJIJJ(3, (Aweme) it.next(), true));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "grec5feliusesec4ve", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRecentFeedListUseSecondVersion: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                AdALogHelper.LIZJ("RecentFeedRecorder", StringBuilderCache.release(sb));
            }
            return jSONArray;
        }
        int size4 = LJIIL().size();
        List<Aweme> listLJIIL = AwemeAdRankPitayaService.LIZ.LJIIL();
        JSONArray jSONArray2 = new JSONArray();
        int i6 = 0;
        for (Object obj2 : listLJIIL) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme3 = (Aweme) obj2;
            if (i6 == 0 && !((AdPitayaReRankClientAbModel) LJII.getValue()).LIZLLL() && i != 5) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            CandidateAwemeManager candidateAwemeManager = CandidateAwemeManager.LIZ;
            if (aweme3 != null) {
                slotId = aweme3.getSlotId();
            } else {
                slotId = null;
            }
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            C20020813Fb c20020813FbLIZIZ = candidateAwemeManager.LIZIZ(slotId, aid);
            if (c20020813FbLIZIZ != null) {
                aid2 = c20020813FbLIZIZ.LIZ.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
            } else {
                aid2 = null;
            }
            if (c20020813FbLIZIZ != null) {
                list = c20020813FbLIZIZ.LIZJ;
            } else {
                list = null;
            }
            jSONArray2.put(recentFeedRecorderService.LJIJI(aid2, aweme3, i2, list, false, Integer.valueOf(size4), num));
            if (c20020813FbLIZIZ == null && !((Boolean) BgTaskOptAB.LIZLLL.getValue()).booleanValue()) {
                EnsureManager.ensureNotReachHere("GetUnshowList: candidateInfo == null");
            }
            i6 = i7;
        }
        if (!CandidateAwemeManager.LIZ.LIZJ()) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            Collection<C20020813Fb> collectionValues = CandidateAwemeManager.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            arrayList = new ArrayList();
            for (Object obj3 : collectionValues) {
                if (((C20020813Fb) obj3).LIZIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(obj3);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C20020813Fb c20020813Fb = (C20020813Fb) it2.next();
                c20020813Fb.getClass();
                C938320aPr.LIZIZ.LIZJ(45, c20020813Fb.LIZ);
            }
        }
        for (C20020813Fb c20020813Fb2 : arrayList) {
            String aid4 = c20020813Fb2.LIZ.getAid();
            if (aid4 == null) {
                aid4 = "";
            }
            jSONArray2.put(recentFeedRecorderService.LJIJI(aid4, null, 3, c20020813Fb2.LIZJ, true, Integer.valueOf(size4), num));
        }
        JSONArray jSONArray3 = new JSONArray();
        List<Aweme> listLJIIJJI2 = AwemeAdRankPitayaService.LIZ.LJIIJJI();
        if (listLJIIJJI2.size() < LJIIJJI().LIZJ()) {
            size = 0;
        } else {
            size = listLJIIJJI2.size() - LJIIJJI().LIZJ();
        }
        int size5 = listLJIIJJI2.size();
        while (size < size5) {
            Aweme aweme4 = listLJIIJJI2.get(size);
            if (aweme4 != null) {
                RecentFeedRecorderService$mRecordJsonMap$2$1 recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL2 = LJIILLIIL();
                String aid5 = aweme4.getAid();
                if (aid5 == null) {
                    aid5 = "";
                }
                JSONObject jSONObject2 = (JSONObject) recentFeedRecorderService$mRecordJsonMap$2$1LJIILLIIL2.get((Object) aid5);
                if (jSONObject2 != null) {
                    if (!jSONObject2.has("aweme_data")) {
                        jSONObject2.put("aweme_data", recentFeedRecorderService.LJIIIIZZ(aweme4));
                    }
                    if (size == listLJIIJJI2.size() - 1) {
                        Lazy<AdPitayaReRankClientAbModel> lazy = ContextTargetAwemeManager.LIZ;
                        String aid6 = aweme4.getAid();
                        if (aid6 == null) {
                            aid6 = "";
                        }
                        C20021113Fe c20021113FeLIZIZ = C20020913Fc.LIZIZ(aid6);
                        if (c20021113FeLIZIZ != null) {
                            jSONObject2.put("bind_slot_id", c20021113FeLIZIZ.LIZJ.getAid());
                        }
                    }
                    jSONArray3.put(jSONObject2);
                }
            }
            size++;
        }
        if (i == 5 && jSONArray3.length() != 0) {
            try {
                String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(jSONArray3, jSONArray3.length() - 1), "aweme_data"), "aweme_id");
                Lazy<AdPitayaReRankClientAbModel> lazy2 = ContextTargetAwemeManager.LIZ;
                Intrinsics.checkNotNull(string);
                JSONObject jSONObjectLIZ = C20020913Fc.LIZ(string);
                if (jSONObjectLIZ != null) {
                    jSONArray2.put(jSONObjectLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.se.rec9", "grec5felijar", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        int length = jSONArray2.length();
        for (int i8 = 0; i8 < length; i8++) {
            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i8);
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "this.getJSONObject(i)");
            jSONArray3.put(jSONObject3);
        }
        return jSONArray3;
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS128S0201000_40(aweme, i, c13f5, 1));
    }

    public static BaseRankModel LJIILIIL(Integer num, Aweme aweme, Integer num2) {
        BaseRankModel baseRankModel;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy = LJIILJJIL;
        RecentFeedRecorderService$mFeedBaseRankModelMap$2$1 recentFeedRecorderService$mFeedBaseRankModelMap$2$1 = (RecentFeedRecorderService$mFeedBaseRankModelMap$2$1) lazy.getValue();
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        if (recentFeedRecorderService$mFeedBaseRankModelMap$2$1.containsKey((Object) aid)) {
            RecentFeedRecorderService$mFeedBaseRankModelMap$2$1 recentFeedRecorderService$mFeedBaseRankModelMap$2$12 = (RecentFeedRecorderService$mFeedBaseRankModelMap$2$1) lazy.getValue();
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            baseRankModel = (BaseRankModel) recentFeedRecorderService$mFeedBaseRankModelMap$2$12.get((Object) str);
            if (baseRankModel != null) {
            }
            return baseRankModel;
        }
        String aid3 = aweme.getAid();
        if (aid3 == null) {
            aid3 = "";
        }
        FeedStatus feedStatus = FeedStatus.NOT_SHOW;
        C13FM c13fm = new C13FM(aweme);
        c13fm.LIZIZ = feedStatus.getStatus();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("show_time", -1);
        jSONObject2.put("feed_fetch_count", aweme.getFeedFetchCount());
        jSONObject2.put("aweme_position", aweme.awemePosition);
        jSONObject2.put("origin_aweme_position", aweme.originAwemePosition);
        c13fm.LIZJ = jSONObject2;
        baseRankModel = new BaseRankModel(aid3, feedStatus, new JSONObject(), "hidden", c13fm);
        WriteThreadSafeLinkedHashMap writeThreadSafeLinkedHashMap = (WriteThreadSafeLinkedHashMap) lazy.getValue();
        String aid4 = aweme.getAid();
        if (aid4 != null) {
            str = aid4;
        }
        writeThreadSafeLinkedHashMap.put(str, baseRankModel);
        C13FM c13fm2 = (C13FM) baseRankModel.getOriginItem();
        if (c13fm2 != null && (jSONObject = c13fm2.LIZJ) != null) {
            jSONObject.has("show_time");
        }
        ((C13FM) baseRankModel.getOriginItem()).LIZJ.put("cur_index", num);
        ((C13FM) baseRankModel.getOriginItem()).LIZJ.put("item_count", num2);
        return baseRankModel;
    }

    public static JSONObject LJIJJ(int i, Aweme aweme, boolean z) {
        Object objCreateFailure;
        String candidateSrc;
        boolean z2;
        int feedFetchCount;
        int i2;
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aweme_status", i);
            if (aweme != null) {
                if (!z) {
                    str = "aweme_data";
                } else {
                    str = "aweme_candidate_data";
                }
                jSONObject.put(str, LIZ.LJIIIIZZ(aweme));
            }
            if (!z) {
                JSONObject jSONObject2 = new JSONObject();
                int i3 = -1;
                jSONObject2.put("show_time", -1);
                int i4 = 1;
                if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isLiveEnd()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    i4 = 0;
                }
                jSONObject2.put("is_live_end", i4);
                if (aweme != null) {
                    feedFetchCount = aweme.getFeedFetchCount();
                } else {
                    feedFetchCount = -1;
                }
                jSONObject2.put("feed_fetch_count", feedFetchCount);
                if (aweme != null) {
                    i2 = aweme.awemePosition;
                } else {
                    i2 = -1;
                }
                jSONObject2.put("aweme_position", i2);
                if (aweme != null) {
                    i3 = aweme.originAwemePosition;
                }
                jSONObject2.put("origin_aweme_position", i3);
                objCreateFailure = jSONObject.put("aweme_action_data", jSONObject2);
            } else {
                if (aweme == null || (candidateSrc = aweme.getCandidateSrc()) == null) {
                    candidateSrc = "";
                }
                objCreateFailure = jSONObject.put("candi_src", candidateSrc);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "grec5itusesec4ve", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            AdALogHelper.LIZJ("RecentFeedRecorder", O.C("getRecentItemUseSecondVersion: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(int i, int i2, int i3, boolean z) {
        Lazy lazy = PitayaPipelineThread.LIZ;
        PitayaPipelineThread.LIZ(new ALambdaS16S0002000_40(i2, i, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIJI(java.lang.String r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, int r10, java.util.List r11, boolean r12, java.lang.Integer r13, java.lang.Integer r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService.LJIJI(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, int, java.util.List, boolean, java.lang.Integer, java.lang.Integer):org.json.JSONObject");
    }
}
