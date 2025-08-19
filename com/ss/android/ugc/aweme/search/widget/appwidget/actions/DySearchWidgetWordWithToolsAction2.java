package com.ss.android.ugc.aweme.search.widget.appwidget.actions;

import X.AbstractC1118160f5v;
import X.C02GN;
import X.C04GK;
import X.C1118210f60;
import X.C1118320f6B;
import X.C1118330f6C;
import X.C1118380f6H;
import X.C1118450f6O;
import X.C1118460f6P;
import X.C1118470f6Q;
import X.C1118500f6T;
import X.C1118520f6V;
import X.C1118540f6X;
import X.C1118550f6Y;
import X.C1118600f6d;
import X.C1118610f6e;
import X.C1118680f6l;
import X.C1118690f6m;
import X.C1118700f6n;
import X.C1118830f70;
import X.C1118860f73;
import X.C1119460f81;
import X.C383510Eu2;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.IaCSearchKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.experiment.SearchWidgetStyleV2DefaultData;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetRefactorToUGExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetWordsToGuessExp;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.api.appwidget.mob.SearchWidgetButtonShowEvent;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetLocalWordsExperiment;
import com.ss.android.ugc.aweme.search.widget.helper.ViewPosition;
import com.ss.android.ugc.aweme.search.widget.helper.ViewType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class DySearchWidgetWordWithToolsAction2 extends AbstractC1118160f5v {
    public static final DySearchWidgetWordWithToolsAction2 g = new DySearchWidgetWordWithToolsAction2();
    public static final Map<Integer, Pair<Integer, ViewType>> h;
    public static final Map<Integer, Pair<Integer, ViewType>> i;
    public static final Map<Integer, Pair<Integer, ViewType>> j;
    public static final DySearchWidgetWordWithToolsAction2$searchWidgetStatusListener$1 k;

    @Override // X.AbstractC1118160f5v
    public final String LJJJJ() {
        return "style_v2";
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
    }

    @Override // X.AbstractC1118160f5v
    public final InterfaceC464590I3q LJJJIL() {
        return k;
    }

    @Override // X.AbstractC1118160f5v
    public final int LJJJ() {
        return C1118690f6m.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v83, types: [com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2$searchWidgetStatusListener$1] */
    static {
        Integer numValueOf = Integer.valueOf(R.id.lg);
        ViewPosition viewPosition = ViewPosition.TOP_WORD;
        Integer numValueOf2 = Integer.valueOf(viewPosition.getPos());
        ViewType viewType = ViewType.MID_PAGE;
        Integer numValueOf3 = Integer.valueOf(R.id.le);
        Integer numValueOf4 = Integer.valueOf(viewPosition.getPos());
        ViewType viewType2 = ViewType.SEARCH;
        Integer numValueOf5 = Integer.valueOf(R.id.lf);
        Integer numValueOf6 = Integer.valueOf(viewPosition.getPos());
        ViewType viewType3 = ViewType.Text;
        Integer numValueOf7 = Integer.valueOf(R.id.f__res_0x7f0a0121);
        ViewPosition viewPosition2 = ViewPosition.LEFT_WORD;
        Integer numValueOf8 = Integer.valueOf(R.id.f__res_0x7f0a0122);
        ViewPosition viewPosition3 = ViewPosition.RIGHT_WORD;
        h = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, new Pair(numValueOf2, viewType)), TuplesKt.to(numValueOf3, new Pair(numValueOf4, viewType2)), TuplesKt.to(Integer.valueOf(R.id.lh), new Pair(Integer.valueOf(viewPosition.getPos()), viewType)), TuplesKt.to(Integer.valueOf(R.id.lk), new Pair(Integer.valueOf(viewPosition.getPos()), viewType)), TuplesKt.to(Integer.valueOf(R.id.ld), new Pair(Integer.valueOf(viewPosition.getPos()), viewType2)), TuplesKt.to(numValueOf5, new Pair(numValueOf6, viewType3)), TuplesKt.to(numValueOf7, new Pair(Integer.valueOf(viewPosition2.getPos()), viewType3)), TuplesKt.to(Integer.valueOf(R.id.k9), new Pair(Integer.valueOf(viewPosition2.getPos()), viewType2)), TuplesKt.to(Integer.valueOf(R.id.gg), new Pair(Integer.valueOf(viewPosition2.getPos()), viewType2)), TuplesKt.to(numValueOf8, new Pair(Integer.valueOf(viewPosition3.getPos()), viewType3)), TuplesKt.to(Integer.valueOf(R.id.k__res_0x7f0a0226), new Pair(Integer.valueOf(viewPosition3.getPos()), viewType2)), TuplesKt.to(Integer.valueOf(R.id.gt), new Pair(Integer.valueOf(viewPosition3.getPos()), viewType2)), TuplesKt.to(Integer.valueOf(R.id.j6), new Pair(Integer.valueOf(ViewPosition.SETTING.getPos()), ViewType.SETTING)));
        i = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.id.k__res_0x7f0a0223), new Pair(Integer.valueOf(ViewPosition.BOTTOM_TOOL_LEFT.getPos()), ViewType.SCAN)), TuplesKt.to(Integer.valueOf(R.id.k_), new Pair(Integer.valueOf(ViewPosition.BOTTOM_TOOL_MID.getPos()), ViewType.VOICE)), TuplesKt.to(Integer.valueOf(R.id.k__res_0x7f0a0225), new Pair(Integer.valueOf(ViewPosition.BOTTOM_TOOL_RIGHT.getPos()), ViewType.AI)));
        Integer numValueOf9 = Integer.valueOf(R.id.j__res_0x7f0a01f8);
        Integer numValueOf10 = Integer.valueOf(ViewPosition.BOTTOM_TOOL_SMART_LEFT.getPos());
        ViewType viewType4 = ViewType.CARD;
        j = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf9, new Pair(numValueOf10, viewType4)), TuplesKt.to(Integer.valueOf(R.id.j_), new Pair(Integer.valueOf(ViewPosition.BOTTOM_TOOL_SMART_RIGHT.getPos()), viewType4)));
        k = new C398180Fcb() { // from class: com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2$searchWidgetStatusListener$1
            {
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = DySearchWidgetWordWithToolsAction2.g;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void onReceive(Context context, Intent intent) throws JSONException {
                int[] appWidgetIds;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C383510Eu2.LIZIZ(context, intent);
                String action = intent.getAction();
                if (action != null && action.hashCode() == -96463344 && action.equals("com.ss.android.ugc.aweme.search.widget.APPWIDGET_REFRESH_NOW")) {
                    try {
                        appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) SearchWidgetWordWithToolsProvider2.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.act6.DySearchWidgetWordWithToolsAction2$searchWidgetStatusListener$1", "orec1", "java/lang/Exception", ProfileManager.VERSION);
                        appWidgetIds = new int[0];
                    }
                    if (appWidgetIds != null) {
                        for (int i2 : appWidgetIds) {
                            if (C1118500f6T.LIZJ(i2, context)) {
                                RemoteViews remoteViewsLJIJJ = DySearchWidgetWordWithToolsAction2.g.LJIJJ(context, AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2, i2, intent.getExtras());
                                if (remoteViewsLJIJJ != null) {
                                    C1118210f60.LIZ = true;
                                    C464620I3t.LJ(i2, remoteViewsLJIJJ, null);
                                }
                            } else if (SearchWidgetRefactorToUGExperiment.LIZ()) {
                                String packageName = context.getPackageName();
                                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = DySearchWidgetWordWithToolsAction2.g;
                                dySearchWidgetWordWithToolsAction2.getClass();
                                dySearchWidgetWordWithToolsAction2.LJJLI(i2, context, new RemoteViews(packageName, C1118690f6m.LIZIZ()));
                            }
                        }
                    }
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                String string;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZJ(context, widgetIds);
                int[] iArrLIZLLL = C1118380f6H.LJFF.LIZLLL(new ComponentName(context, (Class<?>) SearchWidgetWordWithToolsProvider2.class), context);
                if (iArrLIZLLL != null) {
                    for (int i2 : iArrLIZLLL) {
                        Bundle appWidgetOptions = AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getAppWidgetOptions(i2);
                        if (appWidgetOptions != null) {
                            string = appWidgetOptions.getString("addWidgetType");
                        } else {
                            string = null;
                        }
                        if (string == null || string.length() == 0) {
                            Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("is_new_widget_");
                            sb.append(i2);
                            kevaLIZ.storeBoolean(StringBuilderCache.release(sb), true);
                        }
                    }
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) {
                String info;
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i2, bundle);
                List<DesktopSignal> listLIZ = C1118830f70.LIZ.LIZ(String.valueOf(i2), "search_business");
                if (!listLIZ.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    String uid = AccountProxyService.userService().getCurUser().getUid();
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        SignalInfo signalInfo = ((DesktopSignal) it.next()).getSignalInfo();
                        if (signalInfo != null) {
                            info = signalInfo.getInfo();
                        } else {
                            info = null;
                        }
                        C1118540f6X c1118540f6XLIZJ = C1118550f6Y.LIZJ(info);
                        if (c1118540f6XLIZJ != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c1118540f6XLIZJ.LIZ());
                            sb2.append('_');
                            sb2.append(uid);
                            sb2.append('_');
                            sb2.append(c1118540f6XLIZJ.LIZIZ());
                            sb2.append(',');
                            sb.append(StringBuilderCache.release(sb2));
                        }
                    }
                    C1118860f73.LIZIZ(sb.toString(), 2, AFLambdaS383S0000000_25.get$arr$(528));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("search_business_queue_signal_strategy_");
                    sb3.append(i2);
                    C1118320f6B.LIZ.storeString(StringBuilderCache.release(sb3), "");
                }
            }
        };
    }

    public static String LJJJJJL(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2993924) {
                if (iHashCode != 3524221) {
                    if (iHashCode == 182658389) {
                        str.equals("voice_search");
                        return "search_widget";
                    }
                    return "search_widget";
                }
                if (!str.equals("scan")) {
                    return "search_widget";
                }
                return "studio/create";
            }
            if (!str.equals("aigc")) {
                return "search_widget";
            }
            return "search/aigc";
        }
        return "search_widget";
    }

    public static String LJJJJLL(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2993924) {
                if (iHashCode != 3524221) {
                    if (iHashCode == 182658389 && str.equals("voice_search")) {
                        return "voice";
                    }
                    return "card";
                }
                if (str.equals("scan")) {
                    return "scan";
                }
                return "card";
            }
            if (str.equals("aigc")) {
                return "ai";
            }
            return "card";
        }
        return "card";
    }

    public static List LJJJLL(String str) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            concurrentLinkedQueue = (ConcurrentLinkedQueue) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<ConcurrentLinkedQueue<DesktopSignal>>() { // from class: X.0f6q
            }.getType());
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.act6.dys", "gsig1lifj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
        }
        return CollectionsKt___CollectionsKt.toList(concurrentLinkedQueue);
    }

    public static String LJJJLZIJ(C1118540f6X c1118540f6X) {
        String strLIZ;
        C1118680f6l c1118680f6lLIZJ;
        C1118680f6l c1118680f6lLIZJ2;
        String strLIZ2;
        if (c1118540f6X == null || (strLIZ2 = c1118540f6X.LIZ()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            String strLIZIZ = null;
            if (c1118540f6X != null && (c1118680f6lLIZJ2 = c1118540f6X.LIZJ()) != null) {
                strLIZ = c1118680f6lLIZJ2.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            sb.append('_');
            if (c1118540f6X != null && (c1118680f6lLIZJ = c1118540f6X.LIZJ()) != null) {
                strLIZIZ = c1118680f6lLIZJ.LIZIZ();
            }
            sb.append(strLIZIZ);
            return StringBuilderCache.release(sb);
        }
        return strLIZ2;
    }

    public static String LJJJJZI(Word word) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (word != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            String word2 = word.getWord();
            if (word2 != null && word2.length() > 0) {
                arrayList.add(word2);
                String id = word.getId();
                if (id == null) {
                    id = "";
                }
                arrayList2.add(id);
            }
            if (!arrayList.isEmpty()) {
                linkedHashMap.put("query_list", arrayList);
            }
            if (!arrayList2.isEmpty()) {
                linkedHashMap.put("query_id_list", arrayList2);
            }
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // X.AbstractC1118160f5v
    public final String LJJIJL(String str, String str2) {
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add_widget_from_token_type_");
        sb.append(str);
        return kevaLIZ.getString(StringBuilderCache.release(sb), str2);
    }

    @Override // X.AbstractC1118160f5v
    public final String LJJIL(String str, String str2) {
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add_widget_type_");
        sb.append(str);
        return kevaLIZ.getString(StringBuilderCache.release(sb), str2);
    }

    public static long LJJJJZ(int i2, String str) {
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_refresh_time_");
        sb.append(str);
        sb.append('_');
        sb.append(i2);
        return kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static String LJJJJLI(int i2, ViewType viewType) {
        if (i2 == ViewPosition.TOP_WORD.getPos()) {
            if (viewType == ViewType.SEARCH) {
                return "click_search_button";
            }
            return "click_default_word";
        }
        if (i2 == ViewPosition.LEFT_WORD.getPos()) {
            return "click_recom_word1";
        }
        if (i2 == ViewPosition.RIGHT_WORD.getPos()) {
            return "click_recom_word2";
        }
        if (i2 != ViewPosition.BOTTOM_TOOL_LEFT.getPos() && i2 != ViewPosition.BOTTOM_TOOL_MID.getPos() && i2 != ViewPosition.BOTTOM_TOOL_RIGHT.getPos()) {
            ViewPosition viewPosition = ViewPosition.BOTTOM_TOOL_SMART_LEFT;
            if (i2 != viewPosition.getPos() && i2 != viewPosition.getPos()) {
                if (i2 == ViewPosition.SETTING.getPos()) {
                    return "click_setting";
                }
                return "click_default_word";
            }
            return "click_style_v2_smart";
        }
        return "click_style_v2_tool";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(android.content.Context r16, android.net.Uri r17) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2.LJJI(android.content.Context, android.net.Uri):void");
    }

    public static void LJJLIIIJILLIZJL(int i2, long j2, String str) {
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_refresh_time_");
        sb.append(str);
        sb.append('_');
        sb.append(i2);
        kevaLIZ.storeLong(StringBuilderCache.release(sb), j2);
    }

    public static void LJJJJJ(int i2, Context context, RemoteViews remoteViews) {
        SuggestWordResponse suggestWordResponse;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        String strLIZIZ = C1118600f6d.LIZIZ(i2);
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            List<Word> listLIZLLL = null;
            try {
                suggestWordResponse = (SuggestWordResponse) new Gson().fromJson(strLIZIZ, SuggestWordResponse.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.act6.dys", "fil1dusicad", "java/lang/Exception", ProfileManager.VERSION);
                suggestWordResponse = null;
            }
            if (suggestWordResponse != null && (listLIZ = suggestWordResponse.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                List<Word> listLIZLLL2 = typeWords.LIZLLL();
                if (listLIZLLL2 != null) {
                    for (Word word : listLIZLLL2) {
                        word.setImprId(suggestWordResponse.LIZJ());
                        word.setRequestId(suggestWordResponse.LIZJ());
                    }
                }
                if (typeWords.LIZLLL() != null && (!r0.isEmpty())) {
                    AppWidgetKey appWidgetKey = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
                    if (typeWords != null) {
                        listLIZLLL = typeWords.LIZLLL();
                    }
                    LJJLIIIJJI(context, remoteViews, appWidgetKey, i2, listLIZLLL);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJJLIIL(com.ss.android.ugc.aweme.search.widget.helper.ViewType r3, java.util.Map r4, int r5) {
        /*
            com.ss.android.ugc.aweme.search.widget.helper.ViewType r0 = com.ss.android.ugc.aweme.search.widget.helper.ViewType.SETTING
            if (r3 != r0) goto L30
            android.util.LruCache<java.lang.Integer, java.lang.Boolean> r0 = X.C1118470f6Q.LIZ
            boolean r2 = X.C1118470f6Q.LJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snssdk1128://webview?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fsearch_web_mono%2Fgrowth_widget_settings%2Fpages%2Fwidget%2Findex.html%3F_pia_%3D1%26prefix%3Dgecko%252Fresource%26awe_falcon%3Dsh%26loader_name%3Dforest%26hide_nav_bar%3D1%26should_full_screen%3D1%26bdx_tag%3Dgrowth_widget_settings_page%26bdx_launch_mode%3Dremove_same_page%26base_mode%3D"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "%26widget_id%3D"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "&hide_nav_bar=1&should_full_screen=1&awe_falcon=sh&loader_name=forest&search_widget_extras=%7B%22widget_id%22%3A%22"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "%22%7D"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L30:
            com.bytedance.iac.iacGen.api.IaC r0 = com.bytedance.iac.iacGen.api.IaC.INSTANCE
            com.bytedance.iac.iacGen.api.SearchApi r0 = com.bytedance.iac.iacGen.api.IaCSearchKt.getSearch(r0)
            java.lang.String r2 = r0.LIZ()
            int[] r1 = X.C1118580f6b.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L68
            r0 = 2
            if (r1 == r0) goto L65
            r0 = 3
            if (r1 == r0) goto L62
            r0 = 4
            if (r1 == r0) goto L5f
            r0 = 5
            if (r1 != r0) goto L62
            java.lang.String r0 = ""
        L53:
            android.net.Uri r0 = X.C02GN.LIZ(r2, r0, r4)
            java.lang.String r0 = r0.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L5f:
            java.lang.String r0 = "search/aigc"
            goto L53
        L62:
            java.lang.String r0 = "search_widget"
            goto L53
        L65:
            java.lang.String r0 = "notification"
            goto L53
        L68:
            java.lang.String r0 = "studio/create"
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2.LJJJLIIL(com.ss.android.ugc.aweme.search.widget.helper.ViewType, java.util.Map, int):java.lang.String");
    }

    public final void LJJLIIIJJIZ(int i2, String str, String str2) {
        String strLJJIL = LJJIL(String.valueOf(i2), "");
        if (strLJJIL == null || strLJJIL.length() == 0) {
            Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add_widget_type_");
            sb.append(i2);
            kevaLIZ.storeString(StringBuilderCache.release(sb), str);
        }
        String strLJJIJL = LJJIJL(String.valueOf(i2), "");
        if (strLJJIJL == null || strLJJIJL.length() == 0) {
            Keva kevaLIZ2 = SearchWidgetKevaHelper.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add_widget_from_token_type_");
            sb2.append(i2);
            kevaLIZ2.storeString(StringBuilderCache.release(sb2), str2);
        }
    }

    public final RemoteViews LJJLI(int i2, Context context, RemoteViews remoteViews) throws JSONException {
        remoteViews.setViewVisibility(R.id.lj, 0);
        remoteViews.setViewVisibility(R.id.lk, 8);
        if (SearchWidgetRefactorToUGExperiment.LIZ()) {
            C1118380f6H.LJFF.LJIIIIZZ(context, i2, C1118690f6m.LIZIZ(), LJJJI(i2, context), "");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!arrayList.isEmpty()) {
            linkedHashMap.put("query_list", arrayList);
        }
        if (!arrayList2.isEmpty()) {
            linkedHashMap.put("query_id_list", arrayList2);
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = g;
        linkedHashMap2.put("widget_type", dySearchWidgetWordWithToolsAction2.LJJJJI());
        linkedHashMap2.put("add_widget_type", dySearchWidgetWordWithToolsAction2.LJJIL(String.valueOf(i2), "manual"));
        linkedHashMap2.put("widget_tool_type", "style_v2");
        C1118460f6P.LIZ(context, remoteViews, "", json, linkedHashMap2, null, IaCSearchKt.getSearch(IaC.INSTANCE).LIZ(), null, null, i2);
        return remoteViews;
    }

    @Override // X.AbstractC1118160f5v, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        int i3;
        boolean z;
        String string;
        boolean zAreEqual;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        C1118380f6H c1118380f6H = C1118380f6H.LJFF;
        String str = "unknown";
        if (bundle != null && (string2 = bundle.getString(MiPushCommandMessage.KEY_REASON, "unknown")) != null) {
            str = string2;
        }
        Boolean boolValueOf = null;
        if (!c1118380f6H.LIZJ(i2, str)) {
            return null;
        }
        c1118380f6H.LJIIJJI(i2);
        if (key != AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2) {
            return null;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C1118690f6m.LIZIZ());
        Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_new_widget_");
        sb.append(i2);
        boolean z2 = false;
        boolean z3 = kevaLIZ.getBoolean(StringBuilderCache.release(sb), false);
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 1) {
            i3 = AppWidgetManager.getInstance(context).getAppWidgetOptions(i2).getInt("appWidgetMaxHeight", 0);
        } else {
            i3 = AppWidgetManager.getInstance(context).getAppWidgetOptions(i2).getInt("appWidgetMinHeight", 0);
        }
        if (1 <= i3 && i3 < 130) {
            return LJJLI(i2, context, remoteViews);
        }
        if (!z3 && i3 <= 130) {
            return LJJLI(i2, context, remoteViews);
        }
        if (bundle != null) {
            z = bundle.getBoolean("force_update_when_default_data");
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("search_business_queue_signal_strategy_");
        sb2.append(i2);
        String strRelease = StringBuilderCache.release(sb2);
        String string3 = C1118320f6B.LIZ.getString(strRelease, "");
        List<DesktopSignal> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (StringExtKt.isNotNullOrEmpty(string3)) {
            listEmptyList = LJJJLL(string3);
        }
        if (z) {
            Iterator<T> it = listEmptyList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (TextUtils.equals(((DesktopSignal) it.next()).getSignalInfo().getSignalSource(), "default")) {
                    z2 = true;
                    break;
                }
            }
        }
        if (listEmptyList.isEmpty() || z2) {
            Keva keva = C1118320f6B.LIZ;
            String string4 = keva.getString("search_business_queue_signal_strategy_new", "");
            listEmptyList = LJJJLL(string4);
            if (!listEmptyList.isEmpty()) {
                keva.storeString(strRelease, string4);
                C1118330f6C.LIZ.LIZ(i2, listEmptyList);
            }
        }
        if (listEmptyList.isEmpty()) {
            listEmptyList = C1118830f70.LIZ.LIZ(String.valueOf(i2), "search_business");
        }
        if (bundle != null) {
            string = bundle.getString("refresh_type");
            boolValueOf = Boolean.valueOf(bundle.getBoolean("is_new_widget_added"));
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "type_task_smart_card")) {
            zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        } else {
            zAreEqual = true;
        }
        LJJLIIIJ(context, i2, key, listEmptyList, remoteViews, zAreEqual);
        return remoteViews;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e4 A[PHI: r13
      0x02e4: PHI (r13v1 com.ss.android.ugc.aweme.discover.model.suggest.Word) = 
      (r13v0 com.ss.android.ugc.aweme.discover.model.suggest.Word)
      (r13v3 com.ss.android.ugc.aweme.discover.model.suggest.Word)
      (r13v3 com.ss.android.ugc.aweme.discover.model.suggest.Word)
     binds: [B:85:0x02e0, B:15:0x004d, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r24v7, types: [com.ss.android.ugc.aweme.discover.model.suggest.Word] */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r34v0, types: [android.widget.RemoteViews] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJJI(android.content.Context r33, android.widget.RemoteViews r34, com.example.ug.explore.api.widget.AppWidgetKey r35, int r36, java.util.List r37) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2.LJJLIIIJJI(android.content.Context, android.widget.RemoteViews, com.example.ug.explore.api.widget.AppWidgetKey, int, java.util.List):void");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final void LJIILIIL(int i2, Intent intent, AppWidgetKey key, String str, String launchMode, String str2) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        super.LJIILIIL(i2, intent, key, str, launchMode, str2);
    }

    public static void LJJL(int i2, SignalInfo signalInfo, Context context, final int i3, final RemoteViews remoteViews, AppWidgetKey appWidgetKey) {
        String info;
        String strLIZIZ;
        String strLIZ;
        C1118680f6l c1118680f6lLIZJ;
        C1118680f6l c1118680f6lLIZJ2;
        C1118680f6l c1118680f6lLIZJ3;
        remoteViews.setViewVisibility(R.id.kb, 0);
        remoteViews.setViewVisibility(R.id.ka, 8);
        for (Map.Entry<Integer, Pair<Integer, ViewType>> entry : i.entrySet()) {
            int iIntValue = entry.getValue().getFirst().intValue();
            int iIntValue2 = entry.getKey().intValue();
            if (i2 == iIntValue) {
                String strLIZ2 = null;
                if (signalInfo != null) {
                    info = signalInfo.getInfo();
                } else {
                    info = null;
                }
                C1118540f6X c1118540f6XLIZJ = C1118550f6Y.LIZJ(info);
                if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ3 = c1118540f6XLIZJ.LIZJ()) != null) {
                    strLIZIZ = c1118680f6lLIZJ3.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                String strLIZ3 = IaCSearchKt.getSearch(IaC.INSTANCE).LIZ();
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = g;
                if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ2 = c1118540f6XLIZJ.LIZJ()) != null) {
                    strLIZ = c1118680f6lLIZJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                dySearchWidgetWordWithToolsAction2.getClass();
                String string = C02GN.LIZ(strLIZ3, LJJJJJL(strLIZ), LJJJJL(dySearchWidgetWordWithToolsAction2, strLIZIZ, iIntValue, i3, remoteViews, c1118540f6XLIZJ, "click_style_v2_tool")).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (i2 == ViewPosition.BOTTOM_TOOL_LEFT.getPos()) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (c1118540f6XLIZJ != null) {
                        remoteViews.setTextViewText(R.id.ln, c1118540f6XLIZJ.LJIIIIZZ());
                        if (!C1118500f6T.LIZLLL(c1118540f6XLIZJ, remoteViews, i3, R.id.k6)) {
                            C04GK.LIZIZ(context, c1118540f6XLIZJ.LJII(), new DummyImageLoadListener() { // from class: X.0f6j
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    if (bitmap == null) {
                                        return;
                                    }
                                    remoteViews.setBitmap(R.id.k6, "setImageBitmap", bitmap);
                                    C464620I3t.LJ(i3, remoteViews, null);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    String message;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onFailed: ");
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb.append(message);
                                    StringBuilderCache.release(sb);
                                    EnsureManager.ensureNotReachHere(th, "search widget image load error");
                                }
                            });
                        }
                    }
                } else if (i2 == ViewPosition.BOTTOM_TOOL_MID.getPos()) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (c1118540f6XLIZJ != null) {
                        remoteViews.setTextViewText(R.id.lo, c1118540f6XLIZJ.LJIIIIZZ());
                        if (!C1118500f6T.LIZLLL(c1118540f6XLIZJ, remoteViews, i3, R.id.k7)) {
                            C04GK.LIZIZ(context, c1118540f6XLIZJ.LJII(), new DummyImageLoadListener() { // from class: X.0f6k
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    if (bitmap == null) {
                                        return;
                                    }
                                    remoteViews.setBitmap(R.id.k7, "setImageBitmap", bitmap);
                                    C464620I3t.LJ(i3, remoteViews, null);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    String message;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onFailed: ");
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb.append(message);
                                    StringBuilderCache.release(sb);
                                    EnsureManager.ensureNotReachHere(th, "search widget image load error");
                                }
                            });
                        }
                    }
                } else if (i2 == ViewPosition.BOTTOM_TOOL_RIGHT.getPos()) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (c1118540f6XLIZJ != null) {
                        remoteViews.setTextViewText(R.id.lp, c1118540f6XLIZJ.LJIIIIZZ());
                        if (!C1118500f6T.LIZLLL(c1118540f6XLIZJ, remoteViews, i3, R.id.k8)) {
                            C04GK.LIZIZ(context, c1118540f6XLIZJ.LJII(), new DummyImageLoadListener() { // from class: X.0f6g
                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onCompleted(Bitmap bitmap) {
                                    if (bitmap == null) {
                                        return;
                                    }
                                    remoteViews.setBitmap(R.id.k8, "setImageBitmap", bitmap);
                                    C464620I3t.LJ(i3, remoteViews, null);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                public final void onFailed(Throwable th) {
                                    String message;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onFailed: ");
                                    if (th != null) {
                                        message = th.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    sb.append(message);
                                    StringBuilderCache.release(sb);
                                }
                            });
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("view_index_");
                sb.append(iIntValue);
                remoteViews.setOnClickPendingIntent(iIntValue2, dySearchWidgetWordWithToolsAction2.LJIILLIIL(i3, context, appWidgetKey, string, StringBuilderCache.release(sb), "widget", null, null));
                if (System.currentTimeMillis() - LJJJJZ(iIntValue2, String.valueOf(i3)) >= 4000) {
                    LJJLIIIJILLIZJL(iIntValue2, System.currentTimeMillis(), String.valueOf(i3));
                    String strLJJIL = dySearchWidgetWordWithToolsAction2.LJJIL(String.valueOf(i3), "manual");
                    String strLJJIJL = dySearchWidgetWordWithToolsAction2.LJJIJL(String.valueOf(i3), "");
                    if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ = c1118540f6XLIZJ.LIZJ()) != null) {
                        strLIZ2 = c1118680f6lLIZJ.LIZ();
                    }
                    String strLJJJJLL = LJJJJLL(strLIZ2);
                    String strLJJJLZIJ = LJJJLZIJ(c1118540f6XLIZJ);
                    SearchWidgetButtonShowEvent searchWidgetButtonShowEvent = new SearchWidgetButtonShowEvent();
                    searchWidgetButtonShowEvent.appendCustomParams("widget_type", dySearchWidgetWordWithToolsAction2.LJJJJI());
                    searchWidgetButtonShowEvent.appendCustomParams("widget_id", String.valueOf(i3));
                    searchWidgetButtonShowEvent.appendCustomParams("add_widget_type", strLJJIL);
                    String lowerCase = strLJJJJLL.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_type", lowerCase);
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_position", String.valueOf(iIntValue));
                    searchWidgetButtonShowEvent.appendCustomParams("add_widget_from_token_type", strLJJIJL);
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_token_type", strLJJJLZIJ);
                    searchWidgetButtonShowEvent.post();
                }
            }
        }
    }

    public static void LJJLIIIIJ(int i2, SignalInfo signalInfo, Context context, final int i3, final RemoteViews remoteViews, AppWidgetKey appWidgetKey) {
        String info;
        String signalSource;
        String strLIZIZ;
        String strLIZ;
        int i4;
        String strLIZ2;
        C1118680f6l c1118680f6lLIZJ;
        int i5;
        C1118680f6l c1118680f6lLIZJ2;
        C1118680f6l c1118680f6lLIZJ3;
        remoteViews.setViewVisibility(R.id.kb, 8);
        remoteViews.setViewVisibility(R.id.ka, 0);
        for (Map.Entry<Integer, Pair<Integer, ViewType>> entry : j.entrySet()) {
            Pair<Integer, ViewType> value = entry.getValue();
            int iIntValue = value.getFirst().intValue();
            value.getSecond();
            int iIntValue2 = entry.getKey().intValue();
            if (i2 == iIntValue) {
                String strLIZ3 = null;
                if (signalInfo != null) {
                    info = signalInfo.getInfo();
                } else {
                    info = null;
                }
                C1118540f6X c1118540f6XLIZJ = C1118550f6Y.LIZJ(info);
                if (signalInfo != null) {
                    signalSource = signalInfo.getSignalSource();
                } else {
                    signalSource = null;
                }
                if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ3 = c1118540f6XLIZJ.LIZJ()) != null) {
                    strLIZIZ = c1118680f6lLIZJ3.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                String strLIZ4 = IaCSearchKt.getSearch(IaC.INSTANCE).LIZ();
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = g;
                if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ2 = c1118540f6XLIZJ.LIZJ()) != null) {
                    strLIZ = c1118680f6lLIZJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                dySearchWidgetWordWithToolsAction2.getClass();
                String string = C02GN.LIZ(strLIZ4, LJJJJJL(strLIZ), LJJJJL(dySearchWidgetWordWithToolsAction2, strLIZIZ, iIntValue, i3, remoteViews, c1118540f6XLIZJ, "click_style_v2_smart")).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (i2 == ViewPosition.BOTTOM_TOOL_SMART_LEFT.getPos()) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (c1118540f6XLIZJ != null) {
                        remoteViews.setTextViewText(R.id.kd, c1118540f6XLIZJ.LJIIIIZZ());
                        remoteViews.setTextViewText(R.id.kc, c1118540f6XLIZJ.LJI());
                        if (C1118500f6T.LJ(c1118540f6XLIZJ, signalSource, false)) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        remoteViews.setViewVisibility(R.id.la, i5);
                        C1118500f6T.LIZLLL(c1118540f6XLIZJ, remoteViews, i3, R.id.j7);
                        C04GK.LIZIZ(context, c1118540f6XLIZJ.LJII(), new DummyImageLoadListener() { // from class: X.0f6h
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                if (bitmap == null) {
                                    return;
                                }
                                remoteViews.setBitmap(R.id.j7, "setImageBitmap", C04GK.LIZ(DuxUnitExtensionKt.dp2px(6), bitmap));
                                C464620I3t.LJ(i3, remoteViews, null);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                String message;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onFailed: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                StringBuilderCache.release(sb);
                                EnsureManager.ensureNotReachHere(th, "search widget image load error");
                            }
                        });
                    }
                } else if (i2 == ViewPosition.BOTTOM_TOOL_SMART_RIGHT.getPos()) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (c1118540f6XLIZJ != null) {
                        remoteViews.setTextViewText(R.id.kf, c1118540f6XLIZJ.LJIIIIZZ());
                        remoteViews.setTextViewText(R.id.ke, c1118540f6XLIZJ.LJI());
                        if (C1118500f6T.LJ(c1118540f6XLIZJ, signalSource, true)) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        remoteViews.setViewVisibility(R.id.lb, i4);
                        C1118500f6T.LIZLLL(c1118540f6XLIZJ, remoteViews, i3, R.id.j8);
                        C04GK.LIZIZ(context, c1118540f6XLIZJ.LJII(), new DummyImageLoadListener() { // from class: X.0f6i
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                if (bitmap == null) {
                                    return;
                                }
                                remoteViews.setBitmap(R.id.j8, "setImageBitmap", C04GK.LIZ(DuxUnitExtensionKt.dp2px(6), bitmap));
                                C464620I3t.LJ(i3, remoteViews, null);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                String message;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onFailed: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                StringBuilderCache.release(sb);
                                EnsureManager.ensureNotReachHere(th, "search widget image load error");
                            }
                        });
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("view_index_");
                sb.append(iIntValue);
                remoteViews.setOnClickPendingIntent(iIntValue2, dySearchWidgetWordWithToolsAction2.LJIILLIIL(i3, context, appWidgetKey, string, StringBuilderCache.release(sb), "widget", null, null));
                if (System.currentTimeMillis() - LJJJJZ(iIntValue2, String.valueOf(i3)) >= 4000) {
                    LJJLIIIJILLIZJL(iIntValue2, System.currentTimeMillis(), String.valueOf(i3));
                    String strLJJIL = dySearchWidgetWordWithToolsAction2.LJJIL(String.valueOf(i3), "manual");
                    String strLJJIJL = dySearchWidgetWordWithToolsAction2.LJJIJL(String.valueOf(i3), "");
                    if (c1118540f6XLIZJ != null && (c1118680f6lLIZJ = c1118540f6XLIZJ.LIZJ()) != null) {
                        strLIZ2 = c1118680f6lLIZJ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    String strLJJJJLL = LJJJJLL(strLIZ2);
                    if (c1118540f6XLIZJ != null) {
                        strLIZ3 = c1118540f6XLIZJ.LIZ();
                    }
                    SearchWidgetButtonShowEvent searchWidgetButtonShowEvent = new SearchWidgetButtonShowEvent();
                    searchWidgetButtonShowEvent.appendCustomParams("widget_type", dySearchWidgetWordWithToolsAction2.LJJJJI());
                    searchWidgetButtonShowEvent.appendCustomParams("widget_id", String.valueOf(i3));
                    searchWidgetButtonShowEvent.appendCustomParams("add_widget_type", strLJJIL);
                    String lowerCase = strLJJJJLL.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_type", lowerCase);
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_position", String.valueOf(iIntValue));
                    searchWidgetButtonShowEvent.appendCustomParams("add_widget_from_token_type", strLJJIJL);
                    searchWidgetButtonShowEvent.appendCustomParams("widget_show_token_type", strLIZ3);
                    searchWidgetButtonShowEvent.post();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.example.ug.explore.api.widget.AppWidgetKey, com.ss.android.ugc.aweme.discover.model.suggest.Word] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public static void LJJLIIIJ(final Context context, final int i2, AppWidgetKey appWidgetKey, List desktopSignalList, final RemoteViews remoteViews, boolean z) {
        List<DesktopSignal> list;
        String leftSmartData;
        String rightSmartData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(desktopSignalList, "desktopSignalList");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        int i3 = 0;
        remoteViews.setViewVisibility(R.id.lk, 0);
        remoteViews.setViewVisibility(R.id.lj, 8);
        LruCache<Integer, Boolean> lruCache = C1118470f6Q.LIZ;
        List list2 = 0;
        if (C1118470f6Q.LJ()) {
            String string = context.getString(R.string.__res_0x7f110057);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.__res_0x7f110077);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getString(R.string.__res_0x7f110078);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            remoteViews.setTextViewText(R.id.lf, string);
            remoteViews.setTextViewText(R.id.f__res_0x7f0a0121, string2);
            remoteViews.setTextViewText(R.id.f__res_0x7f0a0122, string3);
            AppWidgetKey appWidgetKey2 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
            for (Map.Entry<Integer, Pair<Integer, ViewType>> entry : h.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Pair<Integer, ViewType> value = entry.getValue();
                int iIntValue2 = value.getFirst().intValue();
                ViewType second = value.getSecond();
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = g;
                dySearchWidgetWordWithToolsAction2.getClass();
                String strLJJJLIIL = LJJJLIIL(second, LJJJZ(second, i3, "", null, i2, iIntValue2, "", remoteViews, LJJJJLI(iIntValue2, second), "", null), i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("view_index_");
                sb.append(iIntValue2);
                remoteViews.setOnClickPendingIntent(iIntValue, dySearchWidgetWordWithToolsAction2.LJIILLIIL(i2, context, appWidgetKey2, strLJJJLIIL, StringBuilderCache.release(sb), "widget", null, null));
                i3 = 0;
            }
            if (desktopSignalList.size() == 2) {
                DesktopSignal[] desktopSignalArr = new DesktopSignal[2];
                SearchWidgetStyleV2DefaultData searchWidgetStyleV2DefaultData = C1118700f6n.LIZ;
                SearchWidgetStyleV2DefaultData.SmartEntrance smartEntrance = searchWidgetStyleV2DefaultData.getSmartEntrance();
                if (smartEntrance == null || (leftSmartData = smartEntrance.getLeftSmartData()) == null) {
                    leftSmartData = "{\"name\":\"weather\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/weather.png\",\"widget_shown_title\":\"天气查询\",\"widget_shown_desc\":\"搜索实况信息\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"天气\"},\"bind_alasrc\":\"moji_weather\"}";
                }
                desktopSignalArr[0] = new DesktopSignal("search_business", new SignalInfo("default", leftSmartData));
                SearchWidgetStyleV2DefaultData.SmartEntrance smartEntrance2 = searchWidgetStyleV2DefaultData.getSmartEntrance();
                if (smartEntrance2 == null || (rightSmartData = smartEntrance2.getRightSmartData()) == null) {
                    rightSmartData = "{\"name\":\"short_tv_series\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/tv_series.png\",\"widget_shown_title\":\"热播短剧\",\"widget_shown_desc\":\"搜短剧追更新\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"短剧\"},\"bind_alasrc\":\"douyin_playlet_aggr\"}";
                }
                desktopSignalArr[1] = new DesktopSignal("search_business", new SignalInfo("default", rightSmartData));
                List<DesktopSignal> list3 = new C1118610f6e(CollectionsKt__CollectionsKt.listOf((Object[]) desktopSignalArr), AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2.getValue()).LIZIZ;
                if (list3 != null) {
                    int i4 = 0;
                    for (Object obj : list3) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction22 = g;
                        SignalInfo signalInfo = ((DesktopSignal) obj).getSignalInfo();
                        dySearchWidgetWordWithToolsAction22.getClass();
                        LJJLIIIIJ(i4 + 20, signalInfo, context, i2, remoteViews, appWidgetKey2);
                        i4 = i5;
                    }
                }
            } else if (desktopSignalList.size() == 3 && (list = C1118500f6T.LIZIZ().LIZIZ) != null) {
                for (Object obj2 : list) {
                    int i6 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction23 = g;
                    SignalInfo signalInfo2 = ((DesktopSignal) obj2).getSignalInfo();
                    dySearchWidgetWordWithToolsAction23.getClass();
                    LJJL(i3 + 10, signalInfo2, context, i2, remoteViews, appWidgetKey2);
                    i3 = i6;
                }
            }
            C464620I3t.LJ(i2, remoteViews, null);
            return;
        }
        int i7 = 3;
        int i8 = 2;
        AppWidgetKey appWidgetKey3 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
        for (Map.Entry<Integer, Pair<Integer, ViewType>> entry2 : h.entrySet()) {
            int iIntValue3 = entry2.getKey().intValue();
            Pair<Integer, ViewType> value2 = entry2.getValue();
            int iIntValue4 = value2.getFirst().intValue();
            ViewType second2 = value2.getSecond();
            DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction24 = g;
            dySearchWidgetWordWithToolsAction24.getClass();
            String strLJJJLIIL2 = LJJJLIIL(second2, LJJJZ(second2, 0, "", list2, i2, iIntValue4, "", remoteViews, LJJJJLI(iIntValue4, second2), "", list2), i2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("view_index_");
            sb2.append(iIntValue4);
            remoteViews.setOnClickPendingIntent(iIntValue3, dySearchWidgetWordWithToolsAction24.LJIILLIIL(i2, context, appWidgetKey3, strLJJJLIIL2, StringBuilderCache.release(sb2), "widget", list2, list2));
            i7 = 3;
            i8 = 2;
            list2 = 0;
        }
        C464620I3t.LJ(i2, remoteViews, list2);
        if ((((Boolean) SearchWidgetLocalWordsExperiment.LIZ.getValue()).booleanValue() || NetworkUtils.isNetworkAvailable(context)) && z) {
            String strValueOf = String.valueOf(i2);
            Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("last_request_time_");
            sb3.append(strValueOf);
            if (System.currentTimeMillis() - kevaLIZ.getLong(StringBuilderCache.release(sb3), 0L) >= 2000) {
                String strValueOf2 = String.valueOf(i2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Keva kevaLIZ2 = SearchWidgetKevaHelper.LIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("last_request_time_");
                sb4.append(strValueOf2);
                kevaLIZ2.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
                C1118860f73.LIZ(new Function2<List<Word>, SuggestWordResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2$refreshGuessWords$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<Word> list4, SuggestWordResponse suggestWordResponse) {
                        TypeWords typeWords;
                        List<Word> words = list4;
                        SuggestWordResponse suggestWordResponse2 = suggestWordResponse;
                        Intrinsics.checkNotNullParameter(words, "words");
                        if (suggestWordResponse2 != null) {
                            int i9 = i2;
                            String string4 = suggestWordResponse2.toString();
                            if (string4 != null) {
                                Keva kevaLIZ3 = SearchWidgetKevaHelper.LIZ();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("widget_response_");
                                sb5.append(i9);
                                kevaLIZ3.storeString(StringBuilderCache.release(sb5), string4);
                            }
                            List<TypeWords> listLIZ = suggestWordResponse2.LIZ();
                            List<Word> listLIZLLL = null;
                            if (listLIZ != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                                List<Word> listLIZLLL2 = typeWords.LIZLLL();
                                if (listLIZLLL2 != null) {
                                    for (Word word : listLIZLLL2) {
                                        word.setImprId(suggestWordResponse2.LIZJ());
                                        word.setRequestId(suggestWordResponse2.LIZJ());
                                    }
                                }
                                List<Word> listLIZLLL3 = typeWords.LIZLLL();
                                if (listLIZLLL3 != null && listLIZLLL3.size() >= 3) {
                                    DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction25 = DySearchWidgetWordWithToolsAction2.g;
                                    Context context2 = context;
                                    RemoteViews remoteViews2 = remoteViews;
                                    dySearchWidgetWordWithToolsAction25.getClass();
                                    AppWidgetKey appWidgetKey4 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
                                    int i10 = i2;
                                    if (typeWords != null) {
                                        listLIZLLL = typeWords.LIZLLL();
                                    }
                                    DySearchWidgetWordWithToolsAction2.LJJLIIIJJI(context2, remoteViews2, appWidgetKey4, i10, listLIZLLL);
                                }
                            }
                        } else if (((Boolean) SearchWidgetLocalWordsExperiment.LIZ.getValue()).booleanValue()) {
                            DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction26 = DySearchWidgetWordWithToolsAction2.g;
                            Context context3 = context;
                            RemoteViews remoteViews3 = remoteViews;
                            dySearchWidgetWordWithToolsAction26.getClass();
                            DySearchWidgetWordWithToolsAction2.LJJLIIIJJI(context3, remoteViews3, AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2, i2, words);
                        } else {
                            DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction27 = DySearchWidgetWordWithToolsAction2.g;
                            int i11 = i2;
                            Context context4 = context;
                            RemoteViews remoteViews4 = remoteViews;
                            dySearchWidgetWordWithToolsAction27.getClass();
                            DySearchWidgetWordWithToolsAction2.LJJJJJ(i11, context4, remoteViews4);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            LJJJJJ(i2, context, remoteViews);
        }
        if (desktopSignalList.size() == i8) {
            int i9 = 0;
            for (Object obj3 : desktopSignalList) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction25 = g;
                SignalInfo signalInfo3 = ((DesktopSignal) obj3).getSignalInfo();
                dySearchWidgetWordWithToolsAction25.getClass();
                LJJLIIIIJ(i9 + 20, signalInfo3, context, i2, remoteViews, appWidgetKey);
                i9 = i10;
            }
            return;
        }
        if (desktopSignalList.size() == i7) {
            if (Build.VERSION.SDK_INT < 28) {
                List<DesktopSignal> list4 = C1118500f6T.LIZIZ().LIZIZ;
                if (list4 != null) {
                    int i11 = 0;
                    for (Object obj4 : list4) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction26 = g;
                        SignalInfo signalInfo4 = ((DesktopSignal) obj4).getSignalInfo();
                        dySearchWidgetWordWithToolsAction26.getClass();
                        LJJL(i11 + 10, signalInfo4, context, i2, remoteViews, appWidgetKey);
                        i11 = i12;
                    }
                    return;
                }
                return;
            }
            int i13 = 0;
            for (Object obj5 : desktopSignalList) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction27 = g;
                SignalInfo signalInfo5 = ((DesktopSignal) obj5).getSignalInfo();
                dySearchWidgetWordWithToolsAction27.getClass();
                LJJL(i13 + 10, signalInfo5, context, i2, remoteViews, appWidgetKey);
                i13 = i14;
            }
        }
    }

    public static Map LJJJJL(DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2, String str, int i2, int i3, RemoteViews remoteViews, C1118540f6X c1118540f6X, String str2) {
        String strLIZ;
        String strLIZ2;
        C1118680f6l c1118680f6lLIZJ;
        dySearchWidgetWordWithToolsAction2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c1118540f6X != null) {
            strLIZ = c1118540f6X.LIZ();
        } else {
            strLIZ = null;
        }
        linkedHashMap.put("from_token_type", strLIZ);
        if (c1118540f6X != null && (c1118680f6lLIZJ = c1118540f6X.LIZJ()) != null) {
            strLIZ2 = c1118680f6lLIZJ.LIZ();
        } else {
            strLIZ2 = null;
        }
        if (Intrinsics.areEqual(strLIZ2, "scan")) {
            linkedHashMap.put("enter_scan", ProfileManager.VERSION);
            linkedHashMap.put("enter_scan_from", "visual_widget_entrance");
        }
        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction22 = g;
        C1118520f6V.LIZ(linkedHashMap, str, str, "search_widget_card_entrance", LJJJJZI(null), i3, str2, String.valueOf(i2), String.valueOf(remoteViews.getLayoutId()), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("impr_id", null), TuplesKt.to("widget_words_reason", null), TuplesKt.to("widget_type", dySearchWidgetWordWithToolsAction22.LJJJJI()), TuplesKt.to("add_widget_type", dySearchWidgetWordWithToolsAction22.LJJIL(String.valueOf(i3), "manual")), TuplesKt.to("widget_tool_type", "style_v2")), null, null, dySearchWidgetWordWithToolsAction22.LJJIJL(String.valueOf(i3), ""), c1118540f6X, 1536);
        return linkedHashMap;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final PendingIntent LJIILLIIL(int i2, Context context, AppWidgetKey key, String schema, String clickTarget, String launchMode, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        return super.LJIILLIIL(i2, context, key, schema, clickTarget, "desktop_widget", C1118450f6O.LIZLLL(), str2);
    }

    public static Map LJJJZ(ViewType viewType, int i2, String str, Word word, int i3, int i4, String str2, RemoteViews remoteViews, String str3, String str4, List list) {
        String str5;
        String imprId;
        String strLJJJJZI;
        String word2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((viewType == ViewType.Text && i2 == 0) || viewType == ViewType.MID_PAGE) {
            str5 = "";
        } else {
            str5 = str;
        }
        Pair[] pairArr = new Pair[5];
        String strLIZ = null;
        if (word != null) {
            imprId = word.getImprId();
        } else {
            imprId = null;
        }
        pairArr[0] = TuplesKt.to("impr_id", imprId);
        if (word != null) {
            strLIZ = C1119460f81.LIZ(word);
        }
        pairArr[1] = TuplesKt.to("widget_words_reason", strLIZ);
        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = g;
        pairArr[2] = TuplesKt.to("widget_type", dySearchWidgetWordWithToolsAction2.LJJJJI());
        pairArr[3] = TuplesKt.to("add_widget_type", dySearchWidgetWordWithToolsAction2.LJJIL(String.valueOf(i3), "manual"));
        pairArr[4] = TuplesKt.to("widget_tool_type", "style_v2");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (SearchWidgetWordsToGuessExp.LIZ()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i5 = 0;
                for (Object obj : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Word word3 = (Word) obj;
                    if (i5 <= 2 && (word2 = word3.getWord()) != null && word2.length() > 0) {
                        arrayList.add(word2);
                        String id = word3.getId();
                        if (id == null) {
                            id = "";
                        }
                        arrayList2.add(id);
                    }
                    i5 = i6;
                }
                if (!arrayList.isEmpty()) {
                    linkedHashMap2.put("query_list", arrayList);
                }
                if (!arrayList2.isEmpty()) {
                    linkedHashMap2.put("query_id_list", arrayList2);
                }
            }
            strLJJJJZI = GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(strLJJJJZI, "toJson(...)");
        } else {
            strLJJJJZI = LJJJJZI(word);
        }
        C1118520f6V.LIZ(linkedHashMap, str5, str, "widget_search_box", strLJJJJZI, i3, str3, String.valueOf(i4), String.valueOf(remoteViews.getLayoutId()), mapMutableMapOf, str2, str4, g.LJJIJL(String.valueOf(i3), ""), null, 4096);
        return linkedHashMap;
    }
}
