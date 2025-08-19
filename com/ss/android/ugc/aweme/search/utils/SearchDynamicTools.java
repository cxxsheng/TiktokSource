package com.ss.android.ugc.aweme.search.utils;

import X.C0Z8X;
import X.C1181120gjT;
import X.C1182980gmT;
import X.C1211300hW9;
import X.C1532150pre;
import X.C893090Yu0;
import X.C893100Yu1;
import X.C895310Yxa;
import X.C896300YzB;
import X.C898510Z6o;
import X.C899050Z8q;
import Y.ACallableS109S0200000_12;
import Y.ACallableS408S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.PreLoadResult;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadResourceInfo;
import com.bytedance.ies.bullet.service.base.PreloadSourceType;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.lynx.mob.SearchLynxLoadInfoEvent;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchDynamicTools {
    public static final SearchDynamicTools LIZ = new SearchDynamicTools();
    public static final Map<String, Integer> LIZIZ;

    static {
        Map<String, Integer> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZIZ = mapSynchronizedMap;
    }

    public static void LIZIZ(Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Task.call(callable, Task.BACKGROUND_EXECUTOR);
    }

    public static void LJIILLIIL(List configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        LIZIZ(new ACallableS408S0100000_21(configList, 15));
    }

    public static void LJIIJ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            TraceEvent.instant(1L, eventName);
        }
    }

    public static void LJIIJJI(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            TraceEvent.beginSection(sectionName);
        }
    }

    public static void LJIIL(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            TraceEvent.endSection(sectionName);
        }
    }

    public static void LJIILL(PreloadConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZIZ(new ACallableS109S0200000_12(null, config, 21));
    }

    public static void LJIIZILJ(Uri uri) {
        if (uri == null) {
            return;
        }
        try {
            String queryParameter = uri.getQueryParameter("search_dynamic");
            if (!Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
                return;
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter2);
            String queryParameter3 = uri.getQueryParameter("local_version");
            String queryParameter4 = uri.getQueryParameter("target_version");
            String str = queryParameter3 + '_' + latestChannelVersion + '_' + queryParameter4;
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String queryParameter5 = uri.getQueryParameter("bundle");
            String queryParameter6 = uri.getQueryParameter("dynamic");
            try {
                SearchLynxLoadInfoEvent searchLynxLoadInfoEvent = new SearchLynxLoadInfoEvent(string);
                searchLynxLoadInfoEvent.LIZLLL("channel", queryParameter2);
                searchLynxLoadInfoEvent.LIZLLL("bundle", queryParameter5);
                searchLynxLoadInfoEvent.LIZLLL("dynamic", queryParameter6);
                searchLynxLoadInfoEvent.LIZLLL("search_dynamic", queryParameter);
                searchLynxLoadInfoEvent.LIZLLL("local_version", queryParameter3);
                searchLynxLoadInfoEvent.LIZLLL("use_version", latestChannelVersion.toString());
                searchLynxLoadInfoEvent.LIZLLL("target_version", queryParameter4);
                searchLynxLoadInfoEvent.LIZLLL("version_info", str);
                searchLynxLoadInfoEvent.post();
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea54", "rloi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static boolean LJIIIZ(Integer num, SearchCardUiInfo searchCardUiInfo) {
        boolean z;
        boolean z2;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (searchCardUiInfo != null && searchCardUiInfo.isWaterfallLayout() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    public static String LJIIIIZZ(C898510Z6o searchFeedModel, DynamicCardData dynamicData) throws JSONException {
        String keyword;
        Map<String, String> nextPage;
        Intrinsics.checkNotNullParameter(searchFeedModel, "searchFeedModel");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        BusinessConfig businessConfig = searchFeedModel.c;
        String str = null;
        if (businessConfig != null) {
            keyword = businessConfig.getKeyword();
        } else {
            keyword = null;
        }
        BusinessConfig businessConfig2 = searchFeedModel.c;
        if (businessConfig2 != null && (nextPage = businessConfig2.getNextPage()) != null) {
            str = nextPage.get("search_id");
        }
        String cardId = dynamicData.getCardId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_keyword", keyword);
        jSONObject.put("search_id", str);
        jSONObject.put("card_id", cardId);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Deprecated(message = "use setCommonParamsToTemplateData")
    public static JSONObject LJ(DynamicPatch dynamicPatch, FragmentActivity fragmentActivity) {
        String subCardName;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "SearchDynamicTools.genCommonParams");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (dynamicPatch != null) {
                jSONObject.put("total", dynamicPatch.getTotal());
                if (!Intrinsics.areEqual(dynamicPatch.getNotInjectAwemeList(), Boolean.TRUE) && dynamicPatch.getAwemeListRaw() != null) {
                    jSONObject.put("aweme_list", dynamicPatch.getAwemeListRaw());
                }
                if (StringUtilsKt.isNonNullOrEmpty(dynamicPatch.getCardTypeName())) {
                    subCardName = dynamicPatch.getCardTypeName();
                } else if (StringUtilsKt.isNonNullOrEmpty(dynamicPatch.getSubCardName())) {
                    subCardName = dynamicPatch.getSubCardName();
                } else {
                    subCardName = null;
                }
                if (dynamicPatch.getLoadMoreInfo() != null) {
                    jSONObject.put("load_more_info", dynamicPatch.getLoadMoreInfo());
                }
                if (subCardName != null) {
                    jSONObject.put("card_type_name", subCardName);
                }
            }
            if (fragmentActivity != null) {
                jSONObject.put("screenWidth", UIUtils.getScreenWidth(fragmentActivity));
            }
            jSONObject.put("currentUid", AccountProxyService.userService().getCurUserId());
            return jSONObject;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "SearchDynamicTools.genCommonParams");
            }
        }
    }

    public static Map LJII(Context context, SearchCardUiInfo searchCardUiInfo) {
        String str;
        int iLJJJI;
        FragmentActivity fragmentActivity;
        int i;
        Context applicationContext;
        int lightThemeStyle;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "SearchDynamicTools.getCustomGlobalProps");
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (searchCardUiInfo != null) {
                Lazy lazy = SearchTools.LIZ;
                if (C0Z8X.LIZ(SearchTools.LJIILL())) {
                    lightThemeStyle = searchCardUiInfo.getDarkThemeStyle();
                } else {
                    lightThemeStyle = searchCardUiInfo.getLightThemeStyle();
                }
                if (lightThemeStyle != 1) {
                    if (lightThemeStyle == 2) {
                        linkedHashMap.put("appTheme", "light");
                    }
                } else {
                    linkedHashMap.put("appTheme", "dark");
                }
            }
            if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("live_board", str);
            linkedHashMap.put("isTeenMode", Boolean.valueOf(ComplianceServiceProvider.teenModeService().isTeenModeON()));
            if (C899050Z8q.LIZ) {
                if (context != null) {
                    applicationContext = context;
                } else {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (C1211300hW9.LJ(applicationContext)) {
                    linkedHashMap.put("screenWidth", Integer.valueOf(UnitUtils.px2dp(C896300YzB.LIZ)));
                }
            }
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                iLJJJI = ecommerceServiceLIZIZ.LJJJI();
            } else {
                iLJJJI = -1;
            }
            if (iLJJJI != -1) {
                linkedHashMap.put("ec_search_page_type", Integer.valueOf(iLJJJI));
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                if (SearchAmbientRefactorAB.LIZ()) {
                    i = C893090Yu0.LIZ(fragmentActivity).w;
                } else {
                    int i2 = ScrollHeadBgHelper.N;
                    i = C893100Yu1.LIZ(fragmentActivity).z;
                }
                linkedHashMap.put("immersiveHeaderHeight", Integer.valueOf(UnitUtils.px2dp(i)));
            }
            return linkedHashMap;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "SearchDynamicTools.getCustomGlobalProps");
            }
        }
    }

    public static Uri LJIILIIL(Uri uri, String str) throws NumberFormatException {
        long j;
        long jLongValue;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("search_dynamic"))) {
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("target_version");
                if (TextUtils.isEmpty(queryParameter2) || queryParameter2 == null) {
                    j = 0;
                } else {
                    j = Long.parseLong(queryParameter2);
                }
                C1532150pre c1532150pre = C1532150pre.LJ;
                c1532150pre.getClass();
                Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter);
                if (latestChannelVersion != null) {
                    jLongValue = latestChannelVersion.longValue();
                } else {
                    jLongValue = 0;
                }
                String queryParameter3 = uri.getQueryParameter("dynamic");
                if (j <= 0) {
                    if (TextUtils.isEmpty(str)) {
                        str = queryParameter3;
                    }
                } else if (jLongValue >= j) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "2";
                }
                Uri uriBuild = SchemaUtilsKt.removeQueryParameterSafely(SchemaUtilsKt.removeQueryParameterSafely(uri, "dynamic"), "surl").buildUpon().appendQueryParameter("dynamic", str).appendQueryParameter("local_version", String.valueOf(jLongValue)).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea54", "mod3uribseady", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return uri;
    }

    public static void LJIJ(TemplateData source, SearchDynamicPatch searchDynamicPatch, Activity activity) {
        String subCardName;
        Intrinsics.checkNotNullParameter(source, "source");
        if (searchDynamicPatch != null) {
            source.put("total", Integer.valueOf(searchDynamicPatch.getTotal()));
            if (!Intrinsics.areEqual(searchDynamicPatch.getNotInjectAwemeList(), Boolean.TRUE) && searchDynamicPatch.getAwemeListRaw() != null) {
                source.put("aweme_list", searchDynamicPatch.getAwemeListRaw());
            }
            if (StringUtilsKt.isNonNullOrEmpty(searchDynamicPatch.getCardTypeName())) {
                subCardName = searchDynamicPatch.getCardTypeName();
            } else if (StringUtilsKt.isNonNullOrEmpty(searchDynamicPatch.getSubCardName())) {
                subCardName = searchDynamicPatch.getSubCardName();
            } else {
                subCardName = null;
            }
            if (searchDynamicPatch.getLoadMoreInfo() != null) {
                source.put("load_more_info", searchDynamicPatch.getLoadMoreInfo());
            }
            if (subCardName != null) {
                source.put("card_type_name", subCardName);
            }
        }
        if (activity != null) {
            source.put("screenWidth", Integer.valueOf(UIUtils.getScreenWidth(activity)));
        }
        source.put("currentUid", AccountProxyService.userService().getCurUserId());
    }

    @Deprecated(message = "use result callback")
    public static void LIZLLL(Object obj, SearchResultParam searchResultParam, String scene, Function2 resolvedAction) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
        LIZJ(obj, searchResultParam, scene, resolvedAction, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.net.Uri LJFF(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r7, java.lang.String r8, boolean r9, java.lang.Integer r10, com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r11) {
        /*
            r6 = this;
            java.lang.String r0 = "dynamicPatch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r1 = LJIIIZ(r10, r11)
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch
            r3 = r9
            if (r0 == 0) goto L2b
            if (r3 == 0) goto L2b
            r0 = r7
            com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch r0 = (com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch) r0
            java.lang.String r1 = r0.getWaterfallLayoutSchema()
        L17:
            if (r1 != 0) goto L21
            java.lang.String r1 = r7.getSchema()
            if (r1 != 0) goto L21
            java.lang.String r1 = ""
        L21:
            r4 = 0
            r5 = 8
            r2 = r8
            r0 = r6
            android.net.Uri r0 = LIZ(r0, r1, r2, r3, r4, r5)
            return r0
        L2b:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.search.model.SearchDynamicPatch
            if (r0 == 0) goto L43
            if (r3 == 0) goto L39
            r0 = r7
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r0 = (com.ss.android.ugc.aweme.search.model.SearchDynamicPatch) r0
            java.lang.String r1 = r0.getWaterfallLayoutSchema()
            goto L17
        L39:
            if (r1 == 0) goto L43
            r0 = r7
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r0 = (com.ss.android.ugc.aweme.search.model.SearchDynamicPatch) r0
            java.lang.String r1 = r0.getWaterfallLayoutSingleSchema()
            goto L17
        L43:
            java.lang.String r1 = r7.getSchema()
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LJFF(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, java.lang.String, boolean, java.lang.Integer, com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo):android.net.Uri");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.Object r20, final com.ss.android.ugc.aweme.search.model.SearchResultParam r21, java.lang.String r22, kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function3 r24) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LIZJ(java.lang.Object, com.ss.android.ugc.aweme.search.model.SearchResultParam, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014d A[LOOP:1: B:64:0x0147->B:66:0x014d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LIZ(com.ss.android.ugc.aweme.search.utils.SearchDynamicTools r6, java.lang.String r7, java.lang.String r8, boolean r9, X.C319010CVs r10, int r11) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.utils.SearchDynamicTools.LIZ(com.ss.android.ugc.aweme.search.utils.SearchDynamicTools, java.lang.String, java.lang.String, boolean, X.0CVs, int):android.net.Uri");
    }

    public static void LJIILJJIL(boolean z, PreloadSourceType preloadSourceType, long j, List list, SearchResultParam searchResultParam, CountDownLatch countDownLatch, PreLoadResult preLoadResult) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResourceLoadResult(");
        sb.append(z);
        sb.append(", ");
        sb.append(preloadSourceType);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(countDownLatch);
        sb.append(", ");
        sb.append(preLoadResult);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchDynamicTools", StringBuilderCache.release(sb));
        if (preloadSourceType == PreloadSourceType.CDN) {
            boolean z3 = false;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PreloadResourceInfo preloadResourceInfo = (PreloadResourceInfo) it.next();
                    if (preloadResourceInfo == null || !preloadResourceInfo.isCache()) {
                        z2 = false;
                        break;
                    }
                }
                z2 = true;
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                boolean z4 = C1182980gmT.LJIIIIZZ(searchResultParam).LJLJLLL;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(searchResultParam);
                if (z4 && z2) {
                    z3 = true;
                }
                searchResultShowEventLJIIIIZZ.LJLJLLL = z3;
            }
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportResourceLoadResult(");
        sb2.append(jCurrentTimeMillis);
        sb2.append(')');
        C1181120gjT.LIZLLL("SearchDynamicTools", StringBuilderCache.release(sb2));
        C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(searchResultParam).LJLJLJ += jCurrentTimeMillis;
    }
}
