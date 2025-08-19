package com.ss.android.ugc.aweme.hotspot.hotsearch.widget;

import O.O;
import X.AbstractC464630I3u;
import X.C09E0;
import X.C1118030f5i;
import X.C1119620f8H;
import X.C1119640f8J;
import X.C1119650f8K;
import X.C1320120kLf;
import X.C2178908Yu;
import X.C398180Fcb;
import X.C464450I3c;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotWidgetAction;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class HotspotWidgetAction extends BaseDesktopWidgetAction {
    public static Disposable g;
    public static final HotspotWidgetAction f = new HotspotWidgetAction();
    public static final Keva h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hot_spot_keva_repo", 1);
    public static final List<Integer> i = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.jt), Integer.valueOf(R.id.ju), Integer.valueOf(R.id.jv), Integer.valueOf(R.id.jw), Integer.valueOf(R.id.jx), Integer.valueOf(R.id.jy), Integer.valueOf(R.id.jz)});
    public static final List<Integer> j = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ii), Integer.valueOf(R.id.iq), Integer.valueOf(R.id.is), Integer.valueOf(R.id.it), Integer.valueOf(R.id.iu), Integer.valueOf(R.id.jc), Integer.valueOf(R.id.jq), Integer.valueOf(R.id.jr)});
    public static final List<Integer> k = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.am), Integer.valueOf(R.id.ao), Integer.valueOf(R.id.aq), Integer.valueOf(R.id.ar), Integer.valueOf(R.id.aw), Integer.valueOf(R.id.a__res_0x7f0a004b), Integer.valueOf(R.id.bq), Integer.valueOf(R.id.bt)});
    public static final int l = 7;

    /* renamed from: m, reason: collision with root package name */
    public static final C1118030f5i f10426m = new C398180Fcb() { // from class: X.0f5i
        {
            HotspotWidgetAction hotspotWidgetAction = HotspotWidgetAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJ(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = bundle.getString("click_target");
            if (string != null && string.hashCode() == 1664459535 && string.equals("trending_words")) {
                HotspotWidgetAction.f.getClass();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.HOTSOPT_SEARCH_WIDGET);
            }
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Disposable disposable = HotspotWidgetAction.g;
            if (disposable != null) {
                disposable.dispose();
            }
            super.LIZJ(context, i2, bundle);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            if (bundle != null) {
                string = bundle.getString("origin_data");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "alarm_update")) {
                HotspotWidgetAction.f.getClass();
                HotspotWidgetAction.LJJIJLIJ(context);
            }
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
            super.LJIIIIZZ(i2, context, bundle, addWidgetType);
            HotspotWidgetAction.f.getClass();
            HotspotWidgetAction.LJJIJLIJ(context);
        }
    };

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return f10426m;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.HOTSOPT_SEARCH_WIDGET;
    }

    public static List LJJIJL() {
        List mutableList;
        Type type = new TypeToken<List<? extends C1119640f8J>>() { // from class: X.08AM
        }.getType();
        String string = h.getString("hotspot_search_widget_data", "");
        try {
            List list = (List) C09E0.LIZ().fromJson(string, type);
            if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                return new ArrayList();
            }
            return mutableList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.hot18", "getHotspotWidgetList", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HotspotWidget", O.C("getHotspotWidgetList error: ", string));
            return new ArrayList();
        }
    }

    public static void LJJIJLIJ(Context context) {
        Single<HotSearchListResponse> singleObserveOn = C1119650f8K.LIZ.LIZLLL(new C1320120kLf(null, null, null, null, null, false, null, 0, 0, 1023)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(context, 11);
        g = singleObserveOn.subscribe(new BiConsumer(aLambdaS962S0100000_25) { // from class: X.0f8I
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS962S0100000_25, "function");
                this.a = aLambdaS962S0100000_25;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        return super.LJIL(key, bundle);
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        String queryParameter;
        Integer numValueOf;
        String string;
        super.LJIJ(i2, bundle, uri);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("size", "medium");
        Bundle bundle2 = new Bundle();
        String string2 = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("mob_params_extra");
        } else {
            queryParameter = null;
        }
        if (queryParameter == null) {
            numValueOf = null;
        } else {
            try {
                numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(new JSONObject(queryParameter), "rank"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.w.hot18", "ghot2buni", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        FragmentBundleDataDelegateKt.put(bundle2, "rank", numValueOf);
        if (queryParameter == null) {
            string = null;
        } else {
            string = JSONObjectProtectorUtils.getString(new JSONObject(queryParameter), "ac_sentence_id");
        }
        FragmentBundleDataDelegateKt.put(bundle2, "ac_sentence_id", string);
        if (queryParameter != null) {
            string2 = JSONObjectProtectorUtils.getString(new JSONObject(queryParameter), "trending_topic");
        }
        FragmentBundleDataDelegateKt.put(bundle2, "trending_topic", string2);
        bundle.putAll(bundle2);
        return bundle;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0086);
        List listLJJIJL = LJJIJL();
        char c = 1;
        if ((!listLJJIJL.isEmpty()) && listLJJIJL.size() < l) {
            EnsureManager.ensureNotReachHere("hotspotWidget keva has value but it's count less than 7");
        }
        Map<Integer, Integer> map = C2178908Yu.LIZ;
        int i3 = l;
        char c2 = 0;
        if (i3 >= 0) {
            int i4 = 0;
            while (true) {
                remoteViews.setViewVisibility(j.get(i4).intValue(), 8);
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        }
        int iMin = Math.min(listLJJIJL.size(), l);
        for (int i5 = 0; i5 < iMin; i5++) {
            List<Integer> list = i;
            remoteViews.setTextViewText(list.get(i5).intValue(), ((C1119640f8J) listLJJIJL.get(i5)).LIZ);
            if (((C1119640f8J) listLJJIJL.get(i5)).LIZJ == 0) {
                remoteViews.setTextViewCompoundDrawablesRelative(list.get(i5).intValue(), 0, 0, 0, 0);
            } else {
                Integer num = map.get(Integer.valueOf(((C1119640f8J) listLJJIJL.get(i5)).LIZJ));
                if (num != null) {
                    remoteViews.setTextViewCompoundDrawablesRelative(list.get(i5).intValue(), 0, 0, num.intValue(), 0);
                }
            }
        }
        C464450I3c c464450I3c = C464450I3c.LIZ;
        String strLIZ = C1119620f8H.LIZ("trending_board_logo");
        c464450I3c.getClass();
        remoteViews.setOnClickPendingIntent(R.id.logo, C464450I3c.LIZJ(i2, context, key, "widget", strLIZ, "click_schema_lhft_47628521a", "trending_board_logo", null));
        String strLIZ2 = C1119620f8H.LIZ("search");
        c464450I3c.getClass();
        remoteViews.setOnClickPendingIntent(R.id.js, C464450I3c.LIZJ(i2, context, key, "widget", strLIZ2, "click_schema_lhft_47628521a", "search", null));
        String strLIZ3 = C1119620f8H.LIZ("click_more_trending");
        c464450I3c.getClass();
        Context context2 = context;
        AppWidgetKey appWidgetKey = key;
        PendingIntent pendingIntentLIZJ = C464450I3c.LIZJ(i2, context2, appWidgetKey, "widget", strLIZ3, "click_schema_lhft_47628521a", "click_more_trending", null);
        remoteViews.setOnClickPendingIntent(R.id.bt, pendingIntentLIZJ);
        remoteViews.setOnClickPendingIntent(R.id.l3, pendingIntentLIZJ);
        List listLJJIJL2 = LJJIJL();
        int iMin2 = Math.min(listLJJIJL2.size(), l);
        int i6 = 0;
        while (i6 < iMin2) {
            C1119640f8J hotSearchWidgetItem = (C1119640f8J) listLJJIJL2.get(i6);
            C464450I3c c464450I3c2 = C464450I3c.LIZ;
            Intrinsics.checkNotNullParameter(hotSearchWidgetItem, "hotSearchWidgetItem");
            Pair[] pairArr = new Pair[7];
            pairArr[c2] = TuplesKt.to("enter_from", "hot_trend_widget");
            pairArr[c] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
            pairArr[2] = TuplesKt.to("search_from", "hot_trend_widget");
            pairArr[3] = TuplesKt.to("from", "hot_trend_widget");
            pairArr[4] = TuplesKt.to("search_entrance_style", "hot_trend_widget");
            pairArr[5] = TuplesKt.to("keyword", hotSearchWidgetItem.LIZ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("click_target", "trending_words");
            linkedHashMap.put("hotspot_rank", Integer.valueOf(hotSearchWidgetItem.LIZIZ));
            linkedHashMap.put("rank", Integer.valueOf(hotSearchWidgetItem.LIZIZ));
            linkedHashMap.put("ac_sentence_id", hotSearchWidgetItem.LIZLLL);
            linkedHashMap.put("trending_topic", hotSearchWidgetItem.LIZ);
            linkedHashMap.put("from_widget", "hot_trend_widget");
            linkedHashMap.put("widget_type", "hot_trend_widget");
            linkedHashMap.put("size", "medium");
            pairArr[6] = TuplesKt.to("mob_params_extra", GsonUtil.toJson(linkedHashMap));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.put("needBack2Origin", ProfileManager.VERSION);
            String str = "snssdk1128://search";
            String strLIZ4 = CommonAdUtilsKt.LIZ("snssdk1128://search", mapMutableMapOf);
            if (strLIZ4 != null) {
                str = strLIZ4;
            }
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "hot_trend_widget"), TuplesKt.to("schema2SearchDetail", str));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("click_target", "trending_words");
            linkedHashMap2.put("hotspot_rank", Integer.valueOf(hotSearchWidgetItem.LIZIZ));
            linkedHashMap2.put("rank", Integer.valueOf(hotSearchWidgetItem.LIZIZ));
            linkedHashMap2.put("ac_sentence_id", hotSearchWidgetItem.LIZLLL);
            linkedHashMap2.put("trending_topic", hotSearchWidgetItem.LIZ);
            linkedHashMap2.put("from_widget", "hot_trend_widget");
            linkedHashMap2.put("widget_type", "hot_trend_widget");
            linkedHashMap2.put("size", "medium");
            String json = GsonUtil.toJson(linkedHashMap2);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            mapMutableMapOf2.put("mob_params_extra", json);
            String strLIZ5 = CommonAdUtilsKt.LIZ("snssdk1128://land_tab?tabid=homepage_pad_hot", mapMutableMapOf2);
            if (strLIZ5 != null) {
                str = strLIZ5;
            }
            c464450I3c2.getClass();
            context2 = context2;
            appWidgetKey = appWidgetKey;
            PendingIntent pendingIntentLIZJ2 = C464450I3c.LIZJ(i2, context2, appWidgetKey, "widget", str, "click_schema_lhft_47628521a", "trending_words", null);
            remoteViews.setOnClickPendingIntent(k.get(i6).intValue(), pendingIntentLIZJ2);
            if (i6 != 0) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        remoteViews.setOnClickPendingIntent(R.id.l2, pendingIntentLIZJ2);
                    }
                } else {
                    remoteViews.setOnClickPendingIntent(R.id.l1, pendingIntentLIZJ2);
                }
            } else {
                remoteViews.setOnClickPendingIntent(R.id.l0, pendingIntentLIZJ2);
            }
            i6++;
            c = 1;
            c2 = 0;
        }
        return remoteViews;
    }
}
