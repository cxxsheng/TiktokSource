package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C018N;
import X.C018O;
import X.C018P;
import X.C0HHR;
import X.C0ZA5;
import X.C1167210gN2;
import X.C1168140gOX;
import X.C1168600gPH;
import X.C1181120gjT;
import X.C21689519nm;
import X.C776990UTe;
import X.C777040UTj;
import X.C890070Yp8;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchGuessDataRequestPresenter;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchIntermediateHelper {
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static int LIZJ = 1;

    public static FeedModel LIZIZ() {
        try {
            StringBuilder sb = new StringBuilder();
            AssetManager assets = AppContextManager.INSTANCE.getApplicationContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(assets.open("intermediate/search_commodity_fallback.json"))), new ALambdaS910S0100000_26(sb, 32));
            return (FeedModel) GsonUtil.getGson().fromJson(sb.toString(), FeedModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.ecs25", "gdefcon", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchLog", "read intermediate page config failed.", e);
            return null;
        }
    }

    public static String LIZJ(SearchEnterParam searchEnterParam) {
        String keyword;
        if (searchEnterParam != null && (keyword = searchEnterParam.getKeyword()) != null && StringUtilsKt.isNonNullOrEmpty(keyword)) {
            return String.valueOf(LIZ);
        }
        return String.valueOf(LIZIZ);
    }

    /* JADX WARN: Type inference failed for: r0v118, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, org.json.JSONObject] */
    public static JSONObject LIZ(FragmentActivity fragmentActivity, FeedModel feedModel, SearchEnterParam searchEnterParam, IntermediateSettingsHistory intermediateSettingsHistory, Integer num, IEcMiddlePageBffManager iEcMiddlePageBffManager) throws JSONException {
        Integer numValueOf;
        int i;
        JSONObject jSONObject;
        String str;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C1168600gPH c1168600gPH;
        List<String> listLIZIZ;
        List<String> listLIZ;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        Object obj;
        int iIntValue;
        int iIntValue2;
        Configuration configuration;
        JSONObject jSONObject2 = new JSONObject();
        if (searchEnterParam != null) {
            Object enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            if (enterSearchFrom == null) {
                enterSearchFrom = "";
            }
            jSONObject2.put("enter_from", enterSearchFrom);
            Object enterFromSecond = searchEnterParam.getEnterFromSecond();
            if (enterFromSecond == null) {
                enterFromSecond = "";
            }
            jSONObject2.put("enter_from_second", enterFromSecond);
            Object previousPage = searchEnterParam.getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            jSONObject2.put("previous_page", previousPage);
            Object searchStyle = searchEnterParam.getSearchStyle();
            if (searchStyle == null) {
                searchStyle = "";
            }
            jSONObject2.put("search_style", searchStyle);
            if (fragmentActivity != null) {
                SearchIntermediateViewModel.Companion.getClass();
                jSONObject2.put("isKeyBoardShow", SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).jl1());
                jSONObject2.put("keyBoardHeight", UIUtils.px2dip(fragmentActivity, KeyboardUtils.getKeyBoardHeightInPx()));
            }
            jSONObject2.put("search_entrance_style", searchEnterParam.getHomepageMallSearchStyle());
            jSONObject2.put("is_search_button", searchEnterParam.getHomepageMallSearchButton());
            Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                numValueOf = Integer.valueOf(configuration.orientation);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("isLandscape", i);
            if (AwemeSearchDegradeAB.LIZ("guess_you_search")) {
                jSONObject2.put("BizDowngradeSearchMiddleGuessYouSearch", 1);
            }
            JSONObject jSONObject3 = new JSONObject();
            Object authorId = searchEnterParam.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            jSONObject3.put("authorId", authorId);
            Object hotListKeyword = searchEnterParam.getHotListKeyword();
            if (hotListKeyword == null) {
                hotListKeyword = "";
            }
            jSONObject3.put("hotlist_keyword", hotListKeyword);
            Object hotListParam = searchEnterParam.getHotListParam();
            if (hotListParam == null) {
                hotListParam = "";
            }
            jSONObject3.put("hotlist_param", hotListParam);
            jSONObject3.put("middleInfoExtra", searchEnterParam.getIntermediatePageParams());
            jSONObject3.put("ecomSceneID", searchEnterParam.getEcomSceneId());
            Object objConsumeGid = searchEnterParam.consumeGid();
            if (objConsumeGid == null) {
                objConsumeGid = "";
            }
            jSONObject3.put("gid", objConsumeGid);
            jSONObject3.put("isFirstEnterSearch", LIZJ);
            LIZJ = 0;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", UGCMonitor.TYPE_VIDEO);
            String videoPhWord = searchEnterParam.getVideoPhWord();
            if (videoPhWord == null) {
                videoPhWord = "";
            }
            jSONObject4.put("word", videoPhWord);
            String videoPhWordInfo = searchEnterParam.getVideoPhWordInfo();
            if (videoPhWordInfo != null) {
                try {
                    jSONObject = new JSONObject(videoPhWordInfo);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.ecs25", "gelyglpro7", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                String strOptString = jSONObject.optString("word");
                if (strOptString == null) {
                    strOptString = "";
                }
                jSONObject4.put("word", strOptString);
                String strOptString2 = jSONObject.optString("word_id");
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                jSONObject4.put("wordId", strOptString2);
                String strOptString3 = jSONObject.optString("word_log_id");
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                jSONObject4.put("wordLogId", strOptString3);
            }
            jSONObject3.put("wordInfo", jSONObject4);
            if (intermediateSettingsHistory != null) {
                ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(searchEnterParam);
                Integer numLIZJ = intermediateSettingsHistory.LIZJ();
                if (numLIZJ != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = 1;
                }
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 10;
                }
                List<String> listLIZ2 = intermediateSettingsHistory.LIZ();
                if (listLIZ2 == null) {
                    listLIZ2 = new ArrayList<>();
                }
                Intrinsics.checkNotNull(iSearchHistoryManagerLJ);
                jSONObject3.put("historyData", C1167210gN2.LIZJ(iSearchHistoryManagerLJ, "", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), null, listLIZ2, null, false, false));
            }
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObjectLIZIZ = VideoInfoExtraHelper.LIZIZ(searchEnterParam.getVideoInfoExtra(), null);
            if (jSONObjectLIZIZ != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            }
            jSONObject5.putOpt("log_info_for_server", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject5.putOpt("log_info_for_tracker", VideoInfoExtraHelper.LIZ(searchEnterParam));
            jSONObject3.put("log_info", jSONObject5);
            jSONObject3.put("clickIntoSearchTime", LIZJ(searchEnterParam));
            jSONObject3.put("enterSearchInitTime", LIZ);
            boolean z = C018O.LIZ;
            jSONObject3.put("ecPrefetchGuessWordsAB", z ? 1 : 0);
            String str2 = "success";
            if (z) {
                C776990UTe value = ECSearchGuessDataRequestPresenter.LIZ.getValue();
                if (value != null) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("requestTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZIZ));
                    jSONObject6.put("responseTime", String.valueOf(ECSearchGuessDataRequestPresenter.LIZJ));
                    jSONObject6.put("postDataTime", String.valueOf(System.currentTimeMillis()));
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? jSONObject7 = new JSONObject();
                    jSONObject7.put("hasLaunchRequested", ECSearchGuessDataRequestPresenter.LIZLLL);
                    objectRef.element = jSONObject7;
                    JSONObject jSONObject8 = new JSONObject();
                    String str3 = value.LIZIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject8.put("response", str3);
                    jSONObject8.put("code", value.LIZ);
                    if (value.LIZ == 1) {
                        obj = "success";
                    } else {
                        obj = "fail";
                    }
                    jSONObject8.put("msg", obj);
                    jSONObject8.put("performance", jSONObject6);
                    jSONObject8.put("transfer", objectRef.element);
                    jSONObject3.put("ecGuessData", jSONObject8);
                }
                jSONObject3.put("enablePrefetchGuessWords", ECSearchGuessDataRequestPresenter.LIZLLL ? 1 : 0);
            }
            boolean z2 = C018N.LIZ;
            if (z2 || C018P.LIZ) {
                C777040UTj value2 = ECSearchIntermediateBottomRequestPresenter.LIZ.getValue();
                if (value2 != null) {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("requestTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZIZ));
                    jSONObject9.put("responseTime", String.valueOf(ECSearchIntermediateBottomRequestPresenter.LIZJ));
                    jSONObject9.put("postDataTime", String.valueOf(System.currentTimeMillis()));
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    ?? jSONObject10 = new JSONObject();
                    jSONObject10.put("hasLaunchRequested", ECSearchGuessDataRequestPresenter.LIZLLL);
                    objectRef2.element = jSONObject10;
                    JSONObject jSONObject11 = new JSONObject();
                    String str4 = value2.LIZIZ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject11.put("response", str4);
                    jSONObject11.put("code", value2.LIZ);
                    if (value2.LIZ != 1) {
                        str2 = "fail";
                    }
                    jSONObject11.put("msg", str2);
                    jSONObject11.put("performance", jSONObject9);
                    jSONObject11.put("transfer", objectRef2.element);
                    if (value2.LIZJ == ECSearchIntermediateBottomRequestPresenter.ResultType.CATEGORY_WORDS) {
                        str = "ecCategoryData";
                    } else {
                        str = "ecHotlistData";
                    }
                    jSONObject3.put(str, jSONObject11);
                }
                if (z2) {
                    jSONObject3.put("enablePrefetchCategory", ECSearchIntermediateBottomRequestPresenter.LIZLLL ? 1 : 0);
                }
                if (C018P.LIZ) {
                    jSONObject3.put("enablePrefetchHotlist", ECSearchIntermediateBottomRequestPresenter.LJ ? 1 : 0);
                }
            }
            jSONObject2.put("biz", jSONObject3);
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("clickMagnifyingGlassTime", LIZJ(searchEnterParam));
            jSONObject12.put("commentPanelIsOpened", searchEnterParam.getCommentPanelIsOpened());
            jSONObject12.put("isFirstLaunchSearch", C890070Yp8.LIZ);
            jSONObject2.put("log", jSONObject12);
            jSONObject2.put("isTeenagerMode", ComplianceServiceProvider.teenModeService().isTeenModeON() ? 1 : 0);
            jSONObject2.put("isAccessibility", C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()) ? 1 : 0);
            JSONObject jSONObject13 = new JSONObject();
            if (feedModel != null && (renderInfo = feedModel.getRenderInfo()) != null && (renderInfoItem = renderInfo.get(0)) != null) {
                jsonObjectLIZ = renderInfoItem.LIZ();
            } else {
                jsonObjectLIZ = null;
            }
            if (jsonObjectLIZ != null) {
                jsonElement = jsonObjectLIZ.get("meta_data");
            } else {
                jsonElement = null;
            }
            try {
                c1168600gPH = (C1168600gPH) GsonUtil.getGson().fromJson(jsonElement, C1168600gPH.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.h.ecs25", "gelyglpro7", "java/lang/Exception", ProfileManager.VERSION);
                c1168600gPH = null;
            }
            if (c1168600gPH != null && (listLIZ = c1168600gPH.LIZ()) != null) {
                for (String str5 : listLIZ) {
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey(str5);
                    if (valueByKey == null) {
                        valueByKey = "";
                    }
                    jSONObject13.put(str5, valueByKey);
                }
            }
            if (c1168600gPH != null && (listLIZIZ = c1168600gPH.LIZIZ()) != null) {
                for (String str6 : listLIZIZ) {
                    Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(str6);
                    if (valueByKey2 == null) {
                        valueByKey2 = "";
                    }
                    jSONObject13.put(str6, valueByKey2);
                }
            }
            if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                C0ZA5.LIZ.getClass();
                jSONObject13.put("user_personal_search_tab_config", new JSONArray(GsonUtil.toJson(C0ZA5.LIZ(true))));
            }
            jSONObject2.put("settings", jSONObject13);
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "others_homepage")) {
                jSONObject2.put("isFromMyHomepage", Intrinsics.areEqual(searchEnterParam.getPreviousPage(), "personal_homepage") ? 1 : 0);
                jSONObject2.put("authorName", searchEnterParam.getAuthorName());
            }
            jSONObject2.put("personal_recommend_status", ComplianceServiceProvider.businessService().isPersonalRecommendOn());
            jSONObject2.put("is_private_search", PrivacySearchManager.LIZ());
            jSONObject2.put("is_passive_search", StringUtilsKt.isNonNullOrEmpty(searchEnterParam.getKeyword()) ? 1 : 0);
            jSONObject2.put("app_session_id", C21689519nm.LIZ.LIZ());
            if (iEcMiddlePageBffManager != null) {
                iEcMiddlePageBffManager.tryPutBffDataToGlobalProps(jSONObject2);
            }
        }
        return jSONObject2;
    }
}
