package com.ss.android.ugc.aweme.search;

import X.C09E0;
import X.C0Z1B;
import X.C1118510f6U;
import X.C1118550f6Y;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1168260gOj;
import X.C1170490gSK;
import X.C1179030gg6;
import X.C1179040gg7;
import X.C1181120gjT;
import X.C1190960gzL;
import X.C1211500hWT;
import X.C228000nb;
import X.C2401111IsM;
import X.C536350Kty;
import X.C895310Yxa;
import X.C898070Z4w;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.absettings.SearchExperienceMiddlePageAB;
import com.ss.android.ugc.aweme.discover.commodity.mob.SearchOpenSchemaEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPassParamsFixExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictPrefetchExperiment;
import com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SerializableJson;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import com.ss.android.ugc.aweme.search.util.CommentSuggestWordMap;
import com.ss.android.ugc.aweme.settings.ChangeEnterFromSecondToBcmExperiment;
import com.ss.android.ugc.aweme.settings.ChangeNonNullFromSecondToBcmExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchCommand {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(Uri uri, C1179030gg6 c1179030gg6) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Integer intOrNull;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        String queryParameter16;
        String queryParameter17;
        String queryParameter18;
        String queryParameter19;
        String queryParameter20;
        String queryParameter21;
        String queryParameter22;
        String queryParameter23;
        String queryParameter24;
        String queryParameter25;
        String queryParameter26;
        String queryParameter27;
        String queryParameter28;
        String queryParameter29;
        String queryParameter30;
        String queryParameter31;
        String queryParameter32;
        String queryParameter33;
        String queryParameter34;
        String queryParameter35;
        String queryParameter36;
        String queryParameter37;
        String queryParameter38;
        String queryParameter39;
        String queryParameter40;
        String queryParameter41;
        String queryParameter42;
        String queryParameter43;
        String queryParameter44;
        String queryParameter45;
        String queryParameter46;
        String queryParameter47;
        String queryParameter48;
        String queryParameter49;
        String queryParameter50;
        String queryParameter51;
        String queryParameter52;
        String queryParameter53;
        String queryParameter54;
        String queryParameter55;
        String queryParameter56;
        String queryParameter57;
        String queryParameter58;
        Object objCreateFailure;
        String queryParameter59;
        String queryParameter60;
        String queryParameter61;
        String queryParameter62;
        String queryParameter63;
        String queryParameter64;
        String queryParameter65;
        String queryParameter66;
        String queryParameter67;
        JSONObject jSONObject;
        String strOptString;
        String queryParameter68;
        String queryParameter69;
        String queryParameter70;
        String queryParameter71;
        String queryParameter72;
        String queryParameter73;
        String queryParameter74;
        String queryParameter75;
        String queryParameter76;
        String queryParameter77;
        String queryParameter78;
        String queryParameter79;
        String queryParameter80;
        String queryParameter81;
        String queryParameter82;
        String queryParameter83;
        String queryParameter84;
        String queryParameter85;
        String queryParameter86;
        String queryParameter87;
        String queryParameter88;
        String queryParameter89;
        String queryParameter90;
        String queryParameter91;
        String queryParameter92;
        String queryParameter93;
        String queryParameter94;
        String queryParameter95;
        String queryParameter96;
        String queryParameter97;
        String queryParameter98;
        String queryParameter99;
        String queryParameter100;
        String queryParameter101;
        String queryParameter102;
        String queryParameter103;
        String queryParameter104;
        String queryParameter105;
        String queryParameter106;
        String queryParameter107;
        String queryParameter108;
        String queryParameter109;
        String queryParameter110;
        String queryParameter111;
        String queryParameter112;
        String queryParameter113;
        String queryParameter114;
        String queryParameter115;
        String queryParameter116;
        String queryParameter117;
        String queryParameter118;
        String queryParameter119;
        String queryParameter120;
        String queryParameter121;
        String queryParameter122;
        String queryParameter123;
        String queryParameter124;
        String queryParameter125;
        String queryParameter126;
        String queryParameter127;
        String queryParameter128;
        String queryParameter129;
        String queryParameter130;
        String queryParameter131;
        String queryParameter132;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String adId = ecommerceServiceLIZIZ != null ? ecommerceServiceLIZIZ.getAdId() : null;
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            ecommerceServiceLIZIZ2.setAdId(null);
        }
        c1179030gg6.LJLLLLLL(System.currentTimeMillis());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
            return;
        }
        for (String str : queryParameterNames) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -2135058808:
                        if (!str.equals("search_passthrough_params") || (queryParameter132 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJIIJI(queryParameter132);
                            break;
                        }
                    case -2130243013:
                        if (!str.equals("entrance_log") || (queryParameter131 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                Map map = (Map) GsonUtil.getGson().fromJson(queryParameter131, new TypeToken<Map<String, String>>() { // from class: X.08Bh
                                }.getType());
                                Intrinsics.checkNotNull(map);
                                Iterator it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    if (!C1190960gzL.LJI.contains(((Map.Entry) it.next()).getKey())) {
                                        it.remove();
                                    }
                                }
                                c1179030gg6.LJJLIIIJ(map);
                                break;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                e.toString();
                                break;
                            }
                        }
                    case -2130235764:
                        if (!str.equals("entrance_tab") || (queryParameter130 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIIIJILLIZJL(queryParameter130);
                            break;
                        }
                        break;
                    case -2065195616:
                        if (!str.equals("hubble_new_framework_session_history_param") || (queryParameter129 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLJLI(queryParameter129);
                            break;
                        }
                        break;
                    case -2051025175:
                        if (!str.equals("show_keyboard") || (queryParameter128 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILLIZIL(Integer.parseInt(queryParameter128));
                            break;
                        }
                        break;
                    case -2020171768:
                        if (!str.equals("client_server_extra") || (queryParameter127 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJZI(queryParameter127);
                            break;
                        }
                    case -2013051485:
                        if (!str.equals("last_scene") || (queryParameter126 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLIIIL(queryParameter126);
                            break;
                        }
                    case -1975803657:
                        if (!str.equals("search_pass_params_struct") || (queryParameter125 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLL(queryParameter125);
                            if (((Boolean) SearchPassParamsFixExp.LIZ.getValue()).booleanValue()) {
                                Lazy<PassThroughParamsHolder> lazy = PassThroughParamsHolder.LJII;
                                C1168260gOj.LIZ().LIZIZ(queryParameter125);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[handleIntent] params: ");
                                sb.append(queryParameter125);
                                C1181120gjT.LIZ("PassThrough", StringBuilderCache.release(sb));
                                break;
                            } else {
                                break;
                            }
                        }
                        break;
                    case -1936786367:
                        if (!str.equals("sug_hint") || (queryParameter124 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIFFJFJJ(queryParameter124);
                            break;
                        }
                        break;
                    case -1901827785:
                        if (!str.equals("show_content") || (queryParameter123 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILIL(queryParameter123);
                            break;
                        }
                        break;
                    case -1880268694:
                        if (str.equals("hide_scan_view")) {
                            c1179030gg6.LLIL(!uri.getBooleanQueryParameter(str, false));
                            break;
                        } else {
                            break;
                        }
                    case -1773577784:
                        if (str.equals("hide_sug")) {
                            c1179030gg6.LLILII(!uri.getBooleanQueryParameter(str, false));
                            break;
                        } else {
                            break;
                        }
                    case -1696874790:
                        if (!str.equals("trending_words_from") || (queryParameter122 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILZLL(queryParameter122);
                            break;
                        }
                        break;
                    case -1682082548:
                        if (!str.equals("should_set_background_when_part_show") || (queryParameter121 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LLF(Integer.parseInt(queryParameter121));
                                break;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                break;
                            }
                        }
                    case -1619874672:
                        if (!str.equals("requirements") || (queryParameter120 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            Map<String, String> taskParams = MapsKt__MapsKt.mutableMapOf(new Pair("requirements", queryParameter120));
                            Intrinsics.checkNotNullParameter(taskParams, "taskParams");
                            Map<String, String> map2 = c1179030gg6.LJLJJI;
                            if (map2 == null) {
                                c1179030gg6.LJLJJI = taskParams;
                                break;
                            } else {
                                map2.putAll(taskParams);
                                break;
                            }
                        }
                        break;
                    case -1597478205:
                        if (!str.equals("comment_panel_is_opened") || (queryParameter119 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIIIZZ(queryParameter119);
                            break;
                        }
                    case -1570056317:
                        if (!str.equals("video_info_extra") || (queryParameter118 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIII(queryParameter118);
                            break;
                        }
                        break;
                    case -1559852005:
                        if (str.equals("is_challenge_hashtag")) {
                            c1179030gg6.LJJIIZI(uri.getBooleanQueryParameter(str, false));
                            break;
                        } else {
                            break;
                        }
                    case -1553450292:
                        if (!str.equals("show_loading_when_load_plugin") || (queryParameter117 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILLJJLI(Integer.parseInt(queryParameter117));
                            break;
                        }
                        break;
                    case -1512022125:
                        if (!str.equals("aweme_id") || (queryParameter116 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LIZLLL(queryParameter116);
                            break;
                        }
                        break;
                    case -1505014194:
                        if (!str.equals("is_more_compilation") || (queryParameter115 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJL(queryParameter115);
                            break;
                        }
                        break;
                    case -1390435021:
                        if (!str.equals("icon_text") || (queryParameter114 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJ(queryParameter114);
                            break;
                        }
                    case -1330710590:
                        if (!str.equals("enter_from_second") || (queryParameter113 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIILJJIL(queryParameter113);
                            break;
                        }
                    case -1272274258:
                        if (!str.equals("picture_url") || (queryParameter112 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLLJ(queryParameter112);
                            break;
                        }
                        break;
                    case -1261886061:
                        if (!str.equals("search_event_params_extra") || (queryParameter111 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                SearchEventParamsExtra searchEventParamsExtra = (SearchEventParamsExtra) GsonUtil.fromJson(queryParameter111, SearchEventParamsExtra.class);
                                Intrinsics.checkNotNull(searchEventParamsExtra);
                                c1179030gg6.LJJIL(searchEventParamsExtra);
                                break;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e3);
                                break;
                            }
                        }
                        break;
                    case -1244335699:
                        if (!str.equals("from_gid") || (queryParameter110 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIIIJLJLI(queryParameter110);
                            break;
                        }
                        break;
                    case -1208831176:
                        if (!str.equals("aweme_life_channel") || (queryParameter109 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJLI(queryParameter109);
                            break;
                        }
                        break;
                    case -1160605116:
                        if (!str.equals("hide_keyboard") || (queryParameter108 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILLIZIL(Integer.parseInt(queryParameter108) ^ 1);
                            break;
                        }
                    case -1155250427:
                        if (!str.equals("cold_back_to_feed") || (queryParameter107 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJLZIJ(Boolean.parseBoolean(queryParameter107));
                            break;
                        }
                    case -1147692044:
                        if (!str.equals("address") || (queryParameter106 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIIIIJ(queryParameter106);
                            break;
                        }
                        break;
                    case -1076964254:
                        if (!str.equals("enter_group_id") || (queryParameter105 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIILL(queryParameter105);
                            break;
                        }
                        break;
                    case -1054345558:
                        if (!str.equals("open_vos_panel") || (queryParameter104 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIZ(Boolean.parseBoolean(queryParameter104));
                            break;
                        }
                    case -992137736:
                        if (!str.equals("should_shield_commodity_toolbar_function") || (queryParameter103 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLFF(Integer.valueOf(Integer.parseInt(queryParameter103)));
                            break;
                        }
                        break;
                    case -982768848:
                        if (!str.equals("poi_id") || (queryParameter102 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJIIJIL(queryParameter102);
                            break;
                        }
                        break;
                    case -949260438:
                        if (!str.equals("is_anchor") || (queryParameter101 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIIZ(queryParameter101);
                            break;
                        }
                        break;
                    case -934964668:
                        if (!str.equals(MiPushCommandMessage.KEY_REASON) || (queryParameter100 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLLLL(queryParameter100);
                            break;
                        }
                    case -923027371:
                        if (!str.equals("widget_type") || (queryParameter99 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIJLIL(queryParameter99);
                            break;
                        }
                    case -895600382:
                        if (!str.equals("spu_id") || (queryParameter98 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLFZ(queryParameter98);
                            break;
                        }
                    case -834236264:
                        if (!str.equals("is_entity") || (queryParameter97 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJ(Integer.parseInt(queryParameter97));
                            break;
                        }
                    case -818786127:
                        if (!str.equals("enter_from") || (queryParameter96 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            if (TextUtils.equals(queryParameter96, "homepage_fresh")) {
                                queryParameter96 = C2401111IsM.LIZIZ.LJJIIJZLJL();
                            }
                            c1179030gg6.LJIILLIIL(queryParameter96);
                            break;
                        }
                        break;
                    case -814408215:
                        if (!str.equals("keyword") || (queryParameter95 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLI(queryParameter95);
                            break;
                        }
                        break;
                    case -778035555:
                        if (!str.equals("is_life_activity") || (queryParameter94 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJZZIII(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter94));
                            break;
                        }
                        break;
                    case -776897756:
                        if (!str.equals("click_time") || (queryParameter93 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJLL(Long.parseLong(queryParameter93));
                            break;
                        }
                    case -763807553:
                        if (!str.equals("tag_type") || (queryParameter92 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIL(queryParameter92);
                            break;
                        }
                    case -657183940:
                        if (!str.equals("should_keep_one_commodity_tab") || (queryParameter91 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLD(Integer.valueOf(Integer.parseInt(queryParameter91)));
                            break;
                        }
                    case -622819667:
                        if (!str.equals("feed_play_duration_for_total") || (queryParameter90 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIJ(Long.parseLong(queryParameter90));
                            break;
                        }
                        break;
                    case -589425223:
                        if (!str.equals("hotlist_param") || (queryParameter89 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIII(queryParameter89);
                            break;
                        }
                        break;
                    case -553992276:
                        if (!str.equals("danmu_is_show") || (queryParameter88 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILLJJLI = Integer.valueOf(Boolean.parseBoolean(queryParameter88) ? 1 : 0);
                            break;
                        }
                    case -539522785:
                        if (!str.equals("search_json") || (queryParameter87 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LL(queryParameter87);
                            break;
                        }
                        break;
                    case -434246868:
                        if (!str.equals("widget_search_penetrate") || (queryParameter86 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIIZ(queryParameter86);
                            break;
                        }
                        break;
                    case -425541386:
                        if (!str.equals("widget_id") || (queryParameter85 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIIJ(queryParameter85);
                            break;
                        }
                    case -329995663:
                        if (!str.equals("words_source") || (queryParameter84 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIL(queryParameter84);
                            break;
                        }
                        break;
                    case -306323510:
                        if (!str.equals("challenge_hashtag_id") || (queryParameter83 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJFF(queryParameter83);
                            break;
                        }
                    case -297525420:
                        if (!str.equals("is_search_button") || (queryParameter82 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJI(Integer.parseInt(queryParameter82));
                            break;
                        }
                    case -296772097:
                        if (!str.equals("words_position") || (queryParameter81 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLJ(Integer.parseInt(queryParameter81));
                            break;
                        }
                        break;
                    case -266558761:
                        if (!str.equals("previous_page") || (queryParameter80 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJL(queryParameter80);
                            break;
                        }
                        break;
                    case -258536766:
                        if (!str.equals("enter_comment_id") || (queryParameter79 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIIZ(queryParameter79);
                            break;
                        }
                        break;
                    case -246991259:
                        if (!str.equals("coin_touch_prefetch") || (queryParameter78 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJLL(Boolean.parseBoolean(queryParameter78));
                            break;
                        }
                        break;
                    case -207096150:
                        if (!str.equals("gs_touch_prefetch") || (queryParameter77 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIL(Boolean.parseBoolean(queryParameter77));
                            break;
                        }
                    case -162239162:
                        if (!str.equals("widget_tool_type") || (queryParameter76 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIJI(queryParameter76);
                            break;
                        }
                    case -93915986:
                        if (!str.equals("mission_id") || (queryParameter75 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            Map<String, String> taskParams2 = MapsKt__MapsKt.mutableMapOf(new Pair("mission_id", queryParameter75));
                            Intrinsics.checkNotNullParameter(taskParams2, "taskParams");
                            Map<String, String> map3 = c1179030gg6.LJLJJI;
                            if (map3 == null) {
                                c1179030gg6.LJLJJI = taskParams2;
                                break;
                            } else {
                                map3.putAll(taskParams2);
                                break;
                            }
                        }
                    case -78349784:
                        if (!str.equals("api_param") || (queryParameter74 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJL(queryParameter74);
                            break;
                        }
                        break;
                    case -41830683:
                        if (!str.equals("anchor_id") || (queryParameter73 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LIZ(queryParameter73);
                            break;
                        }
                        break;
                    case -15352477:
                        if (!str.equals("dy_tab_adjust") || (queryParameter72 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLI(queryParameter72);
                            break;
                        }
                        break;
                    case 3575610:
                        if (!str.equals("type") || (queryParameter71 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILZIL(queryParameter71);
                            break;
                        }
                        break;
                    case 30413819:
                        if (!str.equals("show_life_floating_bar") || (queryParameter70 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LLFFF(Integer.parseInt(queryParameter70));
                                break;
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                break;
                            }
                        }
                    case 64698861:
                        if (!str.equals("middleInfoExtra") || (queryParameter69 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIIJZLJL(queryParameter69);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("midInfoExtra = ");
                            sb2.append(queryParameter69);
                            StringBuilderCache.release(sb2);
                            break;
                        }
                        break;
                    case 86846870:
                        if (!str.equals("sug_extra") || (queryParameter68 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LLI((SugExtra) GsonUtil.fromJson(queryParameter68, SugExtra.class));
                                break;
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log("SearchCommand", e5.toString());
                                break;
                            }
                        }
                        break;
                    case 96965648:
                        if (!str.equals(MiPushMessage.KEY_EXTRA) || (queryParameter67 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            if (adId != null) {
                                try {
                                    if (adId.length() != 0 && queryParameter67.length() > 0 && (strOptString = (jSONObject = new JSONObject(queryParameter67)).optString("log_info")) != null && strOptString.length() != 0) {
                                        JSONObject jSONObject2 = new JSONObject(strOptString);
                                        jSONObject2.putOpt("ecom_search_ad_id", adId);
                                        jSONObject.putOpt("log_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                        queryParameter67 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            c1179030gg6.LJJLIIIJJI(queryParameter67);
                            break;
                        }
                        break;
                    case 139937063:
                        if (!str.equals("tag_icon_trans") || (queryParameter66 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJ(queryParameter66);
                            break;
                        }
                    case 166131389:
                        if (!str.equals("group_result_id") || (queryParameter65 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIIJ(queryParameter65);
                            break;
                        }
                        break;
                    case 191213151:
                        if (!str.equals("search_entrance_style") || (queryParameter64 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIFFI(queryParameter64);
                            break;
                        }
                        break;
                    case 208202339:
                        if (!str.equals("is_half_screen") || (queryParameter63 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJZ(Boolean.parseBoolean(queryParameter63));
                            break;
                        }
                        break;
                    case 248581099:
                        if (!str.equals("search_hint_word") || (queryParameter62 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIZ(queryParameter62);
                            break;
                        }
                        break;
                    case 262556636:
                        if (!str.equals("tab_status") || (queryParameter61 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILZ(Integer.parseInt(queryParameter61));
                            break;
                        }
                    case 269099258:
                        if (!str.equals("search_hybrid_info") || (queryParameter60 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJZL(queryParameter60);
                            break;
                        }
                    case 301453893:
                        if (!str.equals("close_last_act_fade_anim") || (queryParameter59 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJI(Boolean.parseBoolean(queryParameter59));
                            break;
                        }
                        break;
                    case 329833260:
                        if (!str.equals("life_logic_extra") || (queryParameter58 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJLJI((HashMap) GsonUtil.fromJson(queryParameter58, (Class) new HashMap().getClass()));
                                Result.m1866constructorimpl(c1179030gg6);
                                objCreateFailure = c1179030gg6;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                            break;
                        }
                        break;
                    case 352340020:
                        if (!str.equals("history_key") || (queryParameter57 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLIIL(queryParameter57);
                            break;
                        }
                    case 366781879:
                        if (!str.equals("add_widget_type") || (queryParameter56 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJJ(queryParameter56);
                            break;
                        }
                        break;
                    case 385931614:
                        if (!str.equals("feed_play_duration") || (queryParameter55 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIZILJ(Long.parseLong(queryParameter55));
                            break;
                        }
                    case 405198775:
                        if (!str.equals("initial_tab_status") || (queryParameter54 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIIJ(Integer.parseInt(queryParameter54));
                            break;
                        }
                    case 456129020:
                        if (!str.equals("close_transition") || (queryParameter53 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJII(Integer.parseInt(queryParameter53));
                            break;
                        }
                        break;
                    case 463013978:
                        if (!str.equals("search_style") || (queryParameter52 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            if (C1168140gOX.LJIIIIZZ(queryParameter52) && SearchExperienceMiddlePageAB.LIZ()) {
                                c1179030gg6.LJJJJ(queryParameter52);
                                c1179030gg6.LLIL(false);
                            }
                            if (C1168140gOX.LJIIIIZZ(queryParameter52)) {
                                break;
                            } else {
                                c1179030gg6.LJJJJ(queryParameter52);
                                break;
                            }
                        }
                    case 477134869:
                        if (!str.equals("hotlist_keyword") || (queryParameter51 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJII(queryParameter51);
                            break;
                        }
                        break;
                    case 491993711:
                        if (!str.equals("send_pull_search_success") || (queryParameter50 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJI(Boolean.parseBoolean(queryParameter50));
                            break;
                        }
                    case 495151089:
                        if (!str.equals("source_btm_token") || (queryParameter49 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLFII(queryParameter49);
                            break;
                        }
                    case 506361563:
                        if (!str.equals("group_id") || (queryParameter48 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIJJ(queryParameter48);
                            break;
                        }
                        break;
                    case 522683026:
                        if (!str.equals("search_voice_info") || (queryParameter47 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJJL(queryParameter47);
                            break;
                        }
                    case 532906889:
                        if (!str.equals("pendant_params") || (queryParameter46 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJLLI((Map) GsonUtil.getGson().fromJson(queryParameter46, (Type) Map.class));
                                break;
                            } catch (Exception e6) {
                                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                e6.toString();
                                break;
                            }
                        }
                    case 638299403:
                        if (!str.equals("sale_channel") || (queryParameter45 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLZ(queryParameter45);
                            break;
                        }
                        break;
                    case 700726340:
                        if (!str.equals("pre_enter_method") || (queryParameter44 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJIL(queryParameter44);
                            break;
                        }
                        break;
                    case 712986815:
                        if (!str.equals("author_name") || (queryParameter43 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LIZJ(queryParameter43);
                            break;
                        }
                        break;
                    case 726831056:
                        if (!str.equals("from_group_id") || (queryParameter42 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIJI(queryParameter42);
                            break;
                        }
                    case 730461027:
                        if (str.equals("custom_style")) {
                            String queryParameter133 = uri.getQueryParameter(str);
                            if (Intrinsics.areEqual(queryParameter133, "boost_experience_card")) {
                                break;
                            } else {
                                c1179030gg6.LJJJZ(queryParameter133);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 795620109:
                        if (!str.equals("comment_text") || (queryParameter41 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIJ(queryParameter41);
                            break;
                        }
                    case 857707536:
                        if (!str.equals("default_life_tab") || (queryParameter40 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJL(!Intrinsics.areEqual("0", queryParameter40));
                            break;
                        }
                        break;
                    case 883692091:
                        if (!str.equals("page_name") || (queryParameter39 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLJJLL(queryParameter39);
                            break;
                        }
                        break;
                    case 883893994:
                        if (!str.equals("page_type") || (queryParameter38 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJLJL(Integer.parseInt(queryParameter38));
                                break;
                            } catch (NumberFormatException e7) {
                                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                break;
                            }
                        }
                        break;
                    case 894001516:
                        if (!str.equals("search_channel") || (queryParameter37 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJZ(queryParameter37);
                            break;
                        }
                        break;
                    case 897486141:
                        if (!str.equals("penetrate_params") || (queryParameter36 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJLLILLLL(new SerializableJson(queryParameter36));
                                break;
                            } catch (Exception e8) {
                                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                e8.toString();
                                break;
                            }
                        }
                        break;
                    case 902603049:
                        if (!str.equals("hot_touch_prefetch") || (queryParameter35 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLJ(Boolean.parseBoolean(queryParameter35));
                            break;
                        }
                    case 955996655:
                        if (!str.equals("search_hint_word_id") || (queryParameter34 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJI(queryParameter34);
                            break;
                        }
                        break;
                    case 956515805:
                        if (!str.equals("enter_bar_from") || (queryParameter33 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIILIIL(queryParameter33);
                            break;
                        }
                    case 1005514169:
                        if (!str.equals("search_config") || (queryParameter32 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJZI((SearchConfig) GsonUtil.fromJson(queryParameter32, SearchConfig.class));
                                break;
                            } catch (Exception e9) {
                                CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                break;
                            }
                        }
                    case 1014577290:
                        if (!str.equals("product_type") || (queryParameter31 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLLL(Integer.parseInt(queryParameter31));
                            break;
                        }
                        break;
                    case 1018731210:
                        if (!str.equals("search_hint_word_log_id") || (queryParameter30 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJIL(queryParameter30);
                            break;
                        }
                        break;
                    case 1152876623:
                        if (!str.equals("life_page_config_key") || (queryParameter29 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLJJI(queryParameter29);
                            break;
                        }
                    case 1175800185:
                        if (!str.equals("widget_install_type") || (queryParameter28 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIIL(queryParameter28);
                            break;
                        }
                    case 1216475079:
                        if (!str.equals("client_engine_extra") || (queryParameter27 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJZ(queryParameter27);
                            break;
                        }
                    case 1255826001:
                        if (!str.equals("live_status_prefetch") || (queryParameter26 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLJJL(Boolean.parseBoolean(queryParameter26));
                            break;
                        }
                    case 1333476579:
                        if (!str.equals("words_content") || (queryParameter25 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIILII(queryParameter25);
                            break;
                        }
                        break;
                    case 1348181624:
                        if (!str.equals("is_life_7page") || (queryParameter24 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJJZZI(Integer.parseInt(queryParameter24));
                                break;
                            } catch (Exception e10) {
                                CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                break;
                            }
                        }
                        break;
                    case 1403132352:
                        if (!str.equals("life_log_config") || (queryParameter23 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLILLLLZI(queryParameter23);
                            break;
                        }
                    case 1416723757:
                        if (!str.equals("video_ph_word") || (queryParameter22 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIZ(queryParameter22);
                            break;
                        }
                        break;
                    case 1475600463:
                        if (!str.equals("author_id") || (queryParameter21 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LIZIZ(queryParameter21);
                            break;
                        }
                    case 1519292789:
                        if (!str.equals("from_token_type") || (queryParameter20 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIIIILZ(queryParameter20);
                            break;
                        }
                    case 1542542512:
                        if (!str.equals("skip_history_word_store_enter_method") || (queryParameter19 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILLL(queryParameter19);
                            break;
                        }
                        break;
                    case 1548659006:
                        if (!str.equals("rule_id") || (queryParameter18 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJIJLIJ(queryParameter18);
                            break;
                        }
                        break;
                    case 1554376409:
                        if (!str.equals("life_homepage_fresh_type") || (queryParameter17 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLIL(queryParameter17);
                            break;
                        }
                    case 1576294813:
                        if (!str.equals("page_ui_config") || (queryParameter16 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLJLJ(queryParameter16);
                            break;
                        }
                        break;
                    case 1610110710:
                        if (!str.equals("mob_params_extra") || (queryParameter15 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            if (adId != null) {
                                try {
                                    if (adId.length() != 0 && queryParameter15.length() > 0) {
                                        JSONObject jSONObject3 = new JSONObject(queryParameter15);
                                        jSONObject3.putOpt("ecom_search_ad_id", adId);
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                                        queryParameter15 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                    }
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            c1179030gg6.LJLJJL = queryParameter15;
                            break;
                        }
                        break;
                    case 1614915556:
                        if (!str.equals("display_hint") || (queryParameter14 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIJJI(queryParameter14);
                            break;
                        }
                        break;
                    case 1631163343:
                        if (!str.equals("pass_through_marketing_info") || (queryParameter13 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJLJLLL(queryParameter13);
                            break;
                        }
                        break;
                    case 1698364029:
                        if (!str.equals("intermediate_prefetch") || (queryParameter12 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLL(Boolean.parseBoolean(queryParameter12));
                            break;
                        }
                    case 1729919704:
                        if (!str.equals("add_widget_from_token_type") || (queryParameter11 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJJIZL(queryParameter11);
                            break;
                        }
                        break;
                    case 1736160442:
                        if (!str.equals("show_content_gid") || (queryParameter10 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLILL(queryParameter10);
                            break;
                        }
                        break;
                    case 1781166887:
                        if (!str.equals("recommend_reason") || (queryParameter9 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIJJLI(queryParameter9);
                            break;
                        }
                    case 1781191808:
                        if (!str.equals("video_ph_word_info") || (queryParameter8 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIZLLLIL(queryParameter8);
                            break;
                        }
                        break;
                    case 1786457275:
                        if (!str.equals("needBack2Origin") || (queryParameter7 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLIILZL(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter7));
                            break;
                        }
                    case 1819724607:
                        if (!str.equals("transition_animation_type") || (queryParameter6 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LLII(Integer.parseInt(queryParameter6));
                            break;
                        }
                    case 1995742183:
                        if (!str.equals("fixed_tab_map") || (queryParameter5 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJLIIIJJIZ(queryParameter5);
                            break;
                        }
                        break;
                    case 2020047791:
                        if (!str.equals("float_screen") || (queryParameter4 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            try {
                                c1179030gg6.LJJLIIIJL(Float.parseFloat(queryParameter4));
                                break;
                            } catch (Exception e11) {
                                CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.sea.sea3", "buseaenp", "java/lang/Exception", ProfileManager.VERSION);
                                break;
                            }
                        }
                        break;
                    case 2046520122:
                        if (str.equals("general_search_span_count") && (queryParameter3 = uri.getQueryParameter(str)) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                            c1179030gg6.LJJLIIIJLLLLLLLZ(intOrNull.intValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 2092788878:
                        if (!str.equals("client_server_params") || (queryParameter2 = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJJJLIIL(queryParameter2);
                            break;
                        }
                    case 2097110929:
                        if (!str.equals("ecom_scene_id") || (queryParameter = uri.getQueryParameter(str)) == null) {
                            break;
                        } else {
                            c1179030gg6.LJIIL(queryParameter);
                            break;
                        }
                }
            }
        }
    }

    public static void LJ(SearchEnterParam searchEnterParam) {
        String strLIZ;
        String strLIZ2;
        if (C1168060gOP.LIZIZ(searchEnterParam).LJII()) {
            String enterFromSecond = searchEnterParam.getEnterFromSecond();
            if (enterFromSecond != null && enterFromSecond.length() != 0) {
                if (ChangeNonNullFromSecondToBcmExperiment.isOpen() && C1211500hWT.LIZLLL(searchEnterParam.getEnterSearchFrom(), searchEnterParam.getEnterFromSecond()) && (strLIZ2 = C1211500hWT.LIZ()) != null) {
                    searchEnterParam.setEnterFromSecond(strLIZ2);
                    return;
                }
                return;
            }
            if (!ChangeEnterFromSecondToBcmExperiment.isOpen() || (strLIZ = C1211500hWT.LIZ()) == null) {
                return;
            }
            searchEnterParam.setEnterFromSecond(strLIZ);
        }
    }

    public static void LIZLLL(Uri routeUri) {
        SearchEnterParam searchEnterParam;
        String str;
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
        LIZ(routeUri, c1179030gg6NewBuilder);
        SearchEnterParam searchEnterParam2 = c1179030gg6NewBuilder.LJ();
        SearchResultParam searchResultParam = new SearchResultParam();
        LIZIZ(routeUri, searchResultParam);
        searchResultParam.setSearchEnterParam(searchEnterParam2);
        if (NewGeneralSmartFeatureOpt.LIZ()) {
            ISearchSmartPagingService.Companion.instance().updateGeneralFeature("general");
        } else {
            SearchGeneralPitayaFeatureService.LJ();
        }
        Intrinsics.checkNotNullParameter(searchEnterParam2, "searchEnterParam");
        if (SearchPredictPrefetchExperiment.LIZ() && !C1170490gSK.LIZIZ(searchEnterParam2, Boolean.FALSE, 0L, 4)) {
            C1181120gjT.LIZLLL("SearchPageLauncher", "can not launch, predictPrefetch return");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPageLauncher: predictPrefetch, searchFrom: ");
        sb.append(searchResultParam.getSearchFrom());
        sb.append(", keyword: ");
        sb.append(searchResultParam.getKeyword());
        C1181120gjT.LIZLLL("SearchPageLauncher", StringBuilderCache.release(sb));
        AhaUtil.Companion.getClass();
        if (C536350Kty.LIZ(searchResultParam.getSearchFrom(), "comment_search") && (str = CommentSuggestWordMap.LIZIZ) != null) {
            searchResultParam.setExtraCommentSearch(str);
        }
        if (C536350Kty.LIZ(searchResultParam.getSearchFrom(), "comment_named_entity_search")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("src_query", searchEnterParam2.getCommentText());
            linkedHashMap.put("src_group_id", searchEnterParam2.getGroupId());
            linkedHashMap.put("is_entity", Integer.valueOf(searchEnterParam2.isEntity()));
            searchResultParam.setExtraCommentSearch(GsonProtectorUtils.toJson(C09E0.LIZ(), linkedHashMap));
        }
        searchResultParam.setSearchEnterParam(searchEnterParam2);
        if (searchResultParam.getKeyword() == null) {
            return;
        }
        if (C228000nb.LIZ && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && searchEnterParam.isChallengeHashtag()) {
            String keyword = searchResultParam.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            if (keyword.length() > 0 && searchResultParam.getKeyword().charAt(0) != '#') {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(searchResultParam.getKeyword());
                searchResultParam.setKeyword(StringBuilderCache.release(sb2));
            }
        }
        SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParam, null);
    }

    public static void LIZJ(Uri uri, SearchEnterParam searchEnterParam) {
        String str;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        SearchOpenSchemaEvent searchOpenSchemaEvent = new SearchOpenSchemaEvent();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            for (String str2 : queryParameterNames) {
                searchOpenSchemaEvent.LIZLLL(str2, uri.getQueryParameter(str2));
            }
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            searchOpenSchemaEvent.LJJI("schema_uri", string);
            searchOpenSchemaEvent.LJJI("protocol", uri.getScheme());
            searchOpenSchemaEvent.LJJI("host", uri.getAuthority());
            searchOpenSchemaEvent.LJJI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
        }
        if (C1168060gOP.LIZIZ(searchEnterParam).LJII()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchOpenSchemaEvent.LJJI("is_commodity", str);
        if (C1168060gOP.LIZIZ(searchEnterParam).LJII()) {
            searchOpenSchemaEvent.LJJI("scene_des", "mall_search");
            C1179040gg7.LIZIZ(uri, "mall_search");
        } else {
            searchOpenSchemaEvent.LJJI("scene_des", "complex_search");
        }
        searchOpenSchemaEvent.post();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [T, java.lang.StringBuilder] */
    public static void LIZIZ(Uri uri, SearchResultParam searchResultParam) {
        String queryParameter;
        int iIntValue;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        String queryParameter16;
        String queryParameter17;
        String queryParameter18;
        String queryParameter19;
        String queryParameter20;
        String queryParameter21;
        String queryParameter22;
        String queryParameter23;
        Object objCreateFailure;
        String queryParameter24;
        String queryParameter25;
        String queryParameter26;
        String queryParameter27;
        String queryParameter28;
        String queryParameter29;
        String queryParameter30;
        String queryParameter31;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            for (String str : queryParameterNames) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2047119769:
                            if (!str.equals("search_widget_extras") || (queryParameter31 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                try {
                                    HashMap map = (HashMap) GsonUtil.fromJson(queryParameter31, (Class) new HashMap().getClass());
                                    SimpleDateFormat simpleDateFormat = C1118510f6U.LIZ;
                                    String strLIZ = C1118510f6U.LIZ((String) map.get("words_position"), (String) map.get("widget_hot_pos"), (String) map.get("widget_red_point_pos"));
                                    if (strLIZ != null) {
                                        searchResultParam.setIconType(strLIZ);
                                    }
                                    C1118550f6Y.LIZ = queryParameter31;
                                    String str2 = (String) map.get("widget_words_reason");
                                    if (str2 != null) {
                                        searchResultParam.setWidgetWordsReason(str2);
                                        break;
                                    } else {
                                        break;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea3", "busearesp", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(queryParameter31);
                                    break;
                                }
                            }
                        case -2039164329:
                            if (!str.equals("toast_info_extra") || (queryParameter30 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setToastExtra(queryParameter30);
                                break;
                            }
                            break;
                        case -2020171768:
                            if (!str.equals("client_server_extra") || (queryParameter29 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setClientServerExtra(queryParameter29);
                                break;
                            }
                            break;
                        case -1984321625:
                            if (!str.equals("comment_word_query_id") || (queryParameter28 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setQrecQueryId(queryParameter28);
                                break;
                            }
                        case -1975101767:
                            if (!str.equals("resp_from") || (queryParameter27 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setRespFrom(queryParameter27);
                                break;
                            }
                        case -1903709086:
                            if (!str.equals("show_gold") || (queryParameter26 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setShowGold(Integer.parseInt(queryParameter26));
                                break;
                            }
                        case -1784203733:
                            if (str.equals("hotspot_weak_hide_style")) {
                                searchResultParam.setHotspotWeakHideStyle(Boolean.valueOf(uri.getBooleanQueryParameter(str, false)));
                                break;
                            } else {
                                break;
                            }
                        case -1390435021:
                            if (!str.equals("icon_text") || (queryParameter25 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                try {
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    objectRef.element = new StringBuilder();
                                    JSONArray jSONArrayOptJSONArray = new JSONObject(queryParameter25).optJSONArray("segments");
                                    if (jSONArrayOptJSONArray != null) {
                                        C0Z1B.LIZ(jSONArrayOptJSONArray, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.search.SearchCommand$buildSearchResultParams$18$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                                                JSONObject it = jSONObject;
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                objectRef.element.append(it.optString("words", ""));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                    searchResultParam.setSaleTextContent(((StringBuilder) objectRef.element).toString());
                                    break;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.sea3", "busearesp", "java/lang/Exception", ProfileManager.VERSION);
                                    break;
                                }
                            }
                            break;
                        case -1373163326:
                            if (!str.equals("pre_search_result_id") || (queryParameter24 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setPreSearchResultId(queryParameter24);
                                break;
                            }
                            break;
                        case -1298782681:
                            if (!str.equals("keywordList") || (queryParameter23 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setRawKeywordList(queryParameter23);
                                try {
                                    Type type = new TypeToken<List<? extends String>>() { // from class: X.088p
                                    }.getType();
                                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                    searchResultParam.setKeywordList((List) C898070Z4w.LIZ.fromJson(queryParameter23, type));
                                    objCreateFailure = searchResultParam;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.sea3", "busearesp", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                                break;
                            }
                            break;
                        case -1259306017:
                            if (!str.equals("deep_think") || (queryParameter22 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setDeepThinkPre(Integer.parseInt(queryParameter22));
                                break;
                            }
                        case -814408215:
                            if (!str.equals("keyword") || (queryParameter21 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                if (!queryParameterNames.contains("display_keyword")) {
                                    searchResultParam.setKeyword(queryParameter21);
                                } else {
                                    String queryParameter32 = uri.getQueryParameter("display_keyword");
                                    if (!TextUtils.isEmpty(queryParameter32)) {
                                        queryParameter21 = queryParameter32;
                                    }
                                    searchResultParam.setKeyword(queryParameter21);
                                }
                                if (StringExtKt.isNotNullOrEmpty(searchResultParam.getKeyword())) {
                                    searchResultParam.setFirstPassiveSearch(Boolean.TRUE);
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case -763807553:
                            if (!str.equals("tag_type") || (queryParameter20 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setSaleStyle(queryParameter20);
                                break;
                            }
                            break;
                        case -754142496:
                            if (!str.equals("predict_type") || (queryParameter19 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setPrefetchType(queryParameter19);
                                break;
                            }
                        case -685906904:
                            if (!str.equals("enter_method") || (queryParameter18 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setEnterMethod(queryParameter18);
                                break;
                            }
                        case -635157347:
                            if (!str.equals("client_server_pass_for_once") || (queryParameter17 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setClientServerPassForOnce(queryParameter17);
                                break;
                            }
                            break;
                        case -539642911:
                            if (!str.equals("search_from") || (queryParameter16 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setSearchFrom(queryParameter16);
                                break;
                            }
                            break;
                        case -190092677:
                            if (!str.equals("base_keyword") || (queryParameter15 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setBaseKeyword(queryParameter15);
                                break;
                            }
                            break;
                        case 3151786:
                            if (!str.equals("from") || (queryParameter14 = uri.getQueryParameter(str)) == null || !Intrinsics.areEqual(queryParameter14, "push")) {
                                break;
                            } else {
                                searchResultParam.setSearchFrom("push");
                                break;
                            }
                            break;
                        case 6074481:
                            if (!str.equals("comment_search_penetrate") || (queryParameter13 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                CommentSuggestWordMap.LIZIZ = queryParameter13;
                                break;
                            }
                        case 455328622:
                            if (!str.equals("pre_search_keyword") || (queryParameter12 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setPreSearchKeyword(queryParameter12);
                                break;
                            }
                        case 700130234:
                            if (!str.equals("extraLogParams") || (queryParameter11 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                try {
                                    String strOptString = new JSONObject(queryParameter11).optString("word_reason");
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    searchResultParam.setWordReason(strOptString);
                                    break;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.sea3", "busearesp", "java/lang/Exception", ProfileManager.VERSION);
                                    break;
                                }
                            }
                        case 858923796:
                            if (!str.equals("trans_event_extra") || (queryParameter10 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setTransEventExtra(queryParameter10);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("transEventExtra = ");
                                sb.append(queryParameter10);
                                StringBuilderCache.release(sb);
                                break;
                            }
                            break;
                        case 1106057007:
                            if (!str.equals("is_direct_jump") || (queryParameter9 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setIsDirectJump(Boolean.parseBoolean(queryParameter9));
                                break;
                            }
                            break;
                        case 1161224769:
                            if (!str.equals("predict_id") || (queryParameter8 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setUniquePredictId(queryParameter8);
                                break;
                            }
                            break;
                        case 1216475079:
                            if (!str.equals("client_engine_extra") || (queryParameter7 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setClientEngineExtra(queryParameter7);
                                break;
                            }
                        case 1661819211:
                            if (!str.equals("search_qrec_impr_id") || (queryParameter6 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setQrecImprId(queryParameter6);
                                break;
                            }
                        case 1759736704:
                            if (!str.equals("need_prefetch") || (queryParameter5 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setNeedPrefetch(Boolean.parseBoolean(queryParameter5));
                                break;
                            }
                            break;
                        case 1781166887:
                            if (!str.equals("recommend_reason") || (queryParameter4 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setSaleType(queryParameter4);
                                break;
                            }
                        case 1792425824:
                            if (!str.equals("box_impr_id") || (queryParameter3 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setBoxImprId(queryParameter3);
                                break;
                            }
                        case 1889752767:
                            if (!str.equals("suggest_words_extra") || (queryParameter2 = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                searchResultParam.setSuggestWordsExtra(queryParameter2);
                                break;
                            }
                            break;
                        case 1938720680:
                            if (!str.equals("tab_index") || (queryParameter = uri.getQueryParameter(str)) == null) {
                                break;
                            } else {
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = -1;
                                }
                                String queryParameter33 = uri.getQueryParameter("type");
                                if (iIntValue < 0 || !StringUtilsKt.isNonNullOrEmpty(queryParameter33)) {
                                    break;
                                } else {
                                    searchResultParam.dynamicTabSort = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(iIntValue), queryParameter33));
                                    break;
                                }
                            }
                            break;
                    }
                }
            }
        }
        searchResultParam.tryUpdateClientEngineExtra();
    }
}
