package com.ss.android.ugc.aweme.discover.commodity.middle;

import X.C018N;
import X.C018P;
import X.C1168580gPF;
import X.C1168600gPH;
import X.C1181120gjT;
import X.C777040UTj;
import X.C8163030s;
import X.C877770YOu;
import Y.ACallableS11S1000000_26;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchIntermediateHelper;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.api.CommodityCategoryQueryApi;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchIntermediateBottomRequestPresenter {
    public static final NextLiveData<C777040UTj> LIZ = new NextLiveData<>();
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static boolean LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType CATEGORY_WORDS;
        public static final ResultType HOT_RANK;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType("CATEGORY_WORDS", 0);
            CATEGORY_WORDS = resultType;
            ResultType resultType2 = new ResultType("HOT_RANK", 1);
            HOT_RANK = resultType2;
            ResultType[] resultTypeArr = {resultType, resultType2};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i) {
        }
    }

    public static void LIZIZ() {
        LIZ.setValue(null);
        LIZLLL = false;
        LJ = false;
        LIZIZ = -1L;
        LIZJ = -1L;
    }

    @JvmStatic
    public static final void LIZ(SearchEnterParam searchEnterParam) throws JSONException {
        JSONObject jSONObject;
        FeedModel feedModelLIZIZ;
        JSONObject jSONObject2;
        boolean z;
        List<String> listLIZJ;
        boolean z2;
        boolean z3;
        List<String> listLIZIZ;
        final String strConsumeGid;
        final String strOptString;
        final int i;
        List<String> listLIZ;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        final String strOptString2 = "";
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (!C018N.LIZ && !C018P.LIZ) {
            C1181120gjT.LIZLLL("SearchLog", "requestIntermediateBottomAdvanced, bottom prefetch is not enable");
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            C1181120gjT.LIZLLL("SearchLog", "requestIntermediateBottomAdvanced, is guest mode");
            return;
        }
        if (Intrinsics.areEqual(PrivacySearchManager.LIZ(), "on")) {
            C1181120gjT.LIZLLL("SearchLog", "requestIntermediateBottomAdvanced, privacy state is on");
            return;
        }
        LIZIZ = System.currentTimeMillis();
        LIZJ = -1L;
        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        try {
            jSONObject = new JSONObject(searchEnterParam.getIntermediatePageParams());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mid.ecs12", "readv", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ == null || (feedModelLIZIZ = iCommodityBusinessServiceLIZ.LJJ()) == null) {
            feedModelLIZIZ = ECSearchIntermediateHelper.LIZIZ();
        }
        boolean z4 = false;
        try {
            jSONObject2 = new JSONObject();
            JsonElement jsonElement = null;
            if (feedModelLIZIZ != null && (renderInfo = feedModelLIZIZ.getRenderInfo()) != null && (renderInfoItem = renderInfo.get(0)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
                jsonElement = jsonObjectLIZ.get("meta_data");
            }
            try {
                C1168600gPH c1168600gPH = (C1168600gPH) GsonUtil.getGson().fromJson(jsonElement, C1168600gPH.class);
                if (c1168600gPH != null && (listLIZ = c1168600gPH.LIZ()) != null) {
                    for (String str : listLIZ) {
                        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str);
                        if (valueByKey == null) {
                            valueByKey = "";
                        }
                        jSONObject2.put(str, valueByKey);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.mid.ecs12", "readv", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.com5.mid.ecs12", "readv", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject2 = new JSONObject();
        }
        boolean z5 = !jSONObject.optBoolean("hide_category_word", true);
        if (jSONObject2.optInt("search_ecom_hot_board_enable") == 1) {
            z = true;
        } else {
            z = false;
        }
        C8163030s c8163030s = C1168580gPF.LIZLLL;
        if (c8163030s == null || (listLIZJ = c8163030s.LIZJ()) == null) {
            listLIZJ = C1168580gPF.LIZJ;
        }
        if (z && CollectionsKt___CollectionsKt.contains(listLIZJ, enterSearchFrom)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (jSONObject2.optInt("category_position") != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (c8163030s == null || (listLIZIZ = c8163030s.LIZIZ()) == null) {
            listLIZIZ = C1168580gPF.LIZIZ;
        }
        if (!z2 && ((CollectionsKt___CollectionsKt.contains(listLIZIZ, enterSearchFrom) && z3) || z5)) {
            z4 = true;
        }
        if (C018N.LIZ && z4) {
            LIZLLL = true;
            if (!TextUtils.isEmpty(jSONObject.optString("enter_group_id"))) {
                strConsumeGid = jSONObject.optString("enter_group_id");
            } else {
                strConsumeGid = searchEnterParam.consumeGid();
                if (strConsumeGid == null) {
                    strConsumeGid = "";
                }
            }
            if (!TextUtils.isEmpty(jSONObject.optString("suggest_word"))) {
                strOptString = jSONObject.optString("suggest_word");
            } else if (searchEnterParam.getVideoPhWordInfo() != null) {
                try {
                    strOptString = new JSONObject(searchEnterParam.getVideoPhWordInfo()).optString("word");
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.com5.mid.ecs12", "gcom16catwor1", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (strOptString == null) {
                    strOptString = "";
                }
            } else {
                strOptString = searchEnterParam.getVideoPhWord();
                if (strOptString == null) {
                    strOptString = "";
                }
            }
            if (!TextUtils.isEmpty(jSONObject.optString("suggest_word"))) {
                strOptString2 = jSONObject.optString("suggest_word_id");
            } else {
                try {
                    strOptString2 = new JSONObject(searchEnterParam.getVideoPhWordInfo()).optString("word_id");
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.com5.mid.ecs12", "gcom16catwor1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (jSONObject2.optInt("category_line_nums") == 1) {
                i = 4;
            } else {
                i = 8;
            }
            Task.callInBackground(new Callable() { // from class: X.0gPL
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    CommodityCategoryQueryApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ecom.snssdk.com/").create(CommodityCategoryQueryApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    CommodityCategoryQueryApi commodityCategoryQueryApi = (CommodityCategoryQueryApi) objCreate;
                    String str2 = strOptString;
                    Intrinsics.checkNotNull(str2);
                    String str3 = strOptString2;
                    Intrinsics.checkNotNull(str3);
                    String str4 = strConsumeGid;
                    Intrinsics.checkNotNull(str4);
                    int i2 = i;
                    NextLiveData<C777040UTj> nextLiveData = ECSearchIntermediateBottomRequestPresenter.LIZ;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        String str5 = C1168630gPK.LIZ;
                        if (StringExtKt.isNotNullOrEmpty(str5)) {
                            jSONObject3.put("ab_params_to_service", str5);
                        }
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.com5.mid.ecs12", "gpen2p", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return commodityCategoryQueryApi.getCategoryQueryWithRawString("30092", str2, str3, str4, i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "ecom", "native_prefetch").continueWith((Continuation<String, TContinuationResult>) new Continuation() { // from class: X.0Yyl
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            String string;
                            NextLiveData<C777040UTj> nextLiveData2 = ECSearchIntermediateBottomRequestPresenter.LIZ;
                            ECSearchIntermediateBottomRequestPresenter.LIZJ = System.currentTimeMillis();
                            int i3 = 0;
                            if (task.isFaulted()) {
                                ECSearchIntermediateBottomRequestPresenter.LIZ.setValue(new C777040UTj(0, null, ECSearchIntermediateBottomRequestPresenter.ResultType.CATEGORY_WORDS));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getCommodityCategoryWords, result is error: ");
                                Exception error = task.getError();
                                if (error != null) {
                                    string = error.toString();
                                } else {
                                    string = null;
                                }
                                sb.append(string);
                                C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
                                C1170960gT5.LIZIZ("intermediate", null, task.getError());
                                return null;
                            }
                            String str6 = (String) task.getResult();
                            NextLiveData<C777040UTj> nextLiveData3 = ECSearchIntermediateBottomRequestPresenter.LIZ;
                            if (str6 != null) {
                                i3 = 1;
                            }
                            nextLiveData3.setValue(new C777040UTj(i3, str6, ECSearchIntermediateBottomRequestPresenter.ResultType.CATEGORY_WORDS));
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                }
            });
        }
        if (C018P.LIZ && z2) {
            LJ = true;
            Task.callInBackground(new ACallableS11S1000000_26(enterSearchFrom, 4));
        }
    }
}
