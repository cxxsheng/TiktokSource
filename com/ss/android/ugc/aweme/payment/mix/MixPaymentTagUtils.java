package com.ss.android.ugc.aweme.payment.mix;

import X.C0VL0;
import X.C1102804Cx;
import X.C1691440u0Z;
import X.C1692470u2E;
import X.C1692740u2f;
import X.C1692760u2h;
import X.C1694440u5P;
import X.C1694610u5g;
import X.C1694970u6G;
import X.C1699130uCy;
import X.C779670UbS;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.payment.MixNewPaymentStatusType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntVIPConfig;
import com.ss.ugc.aweme.EntVIPDataStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUIConfig;
import com.ss.ugc.aweme.SeriesUniversalCoverLabel;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MixPaymentTagUtils implements IMixPaymentTagService {
    public static volatile MixPaymentTagUtils LIZ;

    public static MixPaymentTagUtils LJIIL() {
        if (LIZ == null) {
            synchronized (MixPaymentTagUtils.class) {
                if (LIZ == null) {
                    LIZ = new MixPaymentTagUtils();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LIZ(DuxTextView duxTextView) {
        C1692740u2f.LJFF(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LJIIIZ(C1694970u6G c1694970u6G) throws JSONException {
        MixChargeStruct mixChargeStruct;
        List<EntVIPConfig> list;
        EntVIPDataStruct entVIPDataStruct = c1694970u6G.LJIILLIIL;
        if (entVIPDataStruct != null && (list = entVIPDataStruct.entVipConfigs) != null && (!list.isEmpty())) {
            LJIILIIL(c1694970u6G);
            return;
        }
        MixChargeStruct mixChargeStruct2 = c1694970u6G.LIZIZ;
        if ((mixChargeStruct2 != null && !C1699130uCy.LJJIIZ(mixChargeStruct2)) || (mixChargeStruct = c1694970u6G.LIZIZ) == null || mixChargeStruct.hasPaid || mixChargeStruct.hasPaid || mixChargeStruct.unpaidCount <= 0) {
            return;
        }
        LJIILJJIL(c1694970u6G);
    }

    public static void LJIILIIL(final C1694970u6G c1694970u6G) throws JSONException {
        boolean z;
        List<EntVIPConfig> list;
        EntVIPConfig entVIPConfig;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        List<EntVIPConfig> list2;
        EntVIPConfig entVIPConfig2;
        List<EntVIPConfig> list3;
        if (c1694970u6G != null) {
            Activity currentActivity = ApplicationHolder.getCurrentActivity();
            EntVIPDataStruct entVIPDataStruct = c1694970u6G.LJIILLIIL;
            if (entVIPDataStruct == null || (list3 = entVIPDataStruct.entVipConfigs) == null || ((list3 instanceof Collection) && list3.isEmpty())) {
                z = false;
            } else {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    if (((EntVIPConfig) it.next()).hasPaid) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (!AccountProxyService.get().userService().isLogin()) {
                final ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                iLoginServiceLoginService.LJJJJJ(new C0VL0() { // from class: X.0u6H
                    @Override // X.C0VL0
                    public final void onStart() {
                    }

                    @Override // X.C0VL0
                    public final void onComplete() {
                        Function0<Unit> function0 = c1694970u6G.LJIIJ;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        iLoginServiceLoginService.LJJIJIL(this);
                    }
                });
                AccountProxyService.showLogin(currentActivity, "compilation_detail", "click");
                return;
            }
            if (AccountProxyService.get().userService().isMe(c1694970u6G.LJFF)) {
                DuxToast.showText(currentActivity, R.string.__res_0x7f116650);
                return;
            }
            Function0<Boolean> function0 = c1694970u6G.LJIIJJI;
            if (function0 != null && function0.invoke().booleanValue()) {
                return;
            }
            Object obj4 = null;
            if (z) {
                EntVIPDataStruct entVIPDataStruct2 = c1694970u6G.LJIILLIIL;
                if (entVIPDataStruct2 != null && (list2 = entVIPDataStruct2.entVipConfigs) != null && (entVIPConfig2 = (EntVIPConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    str = entVIPConfig2.librarySchema;
                } else {
                    return;
                }
            } else {
                EntVIPDataStruct entVIPDataStruct3 = c1694970u6G.LJIILLIIL;
                if (entVIPDataStruct3 == null || (list = entVIPDataStruct3.entVipConfigs) == null || (entVIPConfig = (EntVIPConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
                    return;
                } else {
                    str = entVIPConfig.buySchema;
                }
            }
            if (str != null) {
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("content_id", c1694970u6G.LJ);
                pairArr[1] = TuplesKt.to("order_type", String.valueOf(OrderType.ALL_CONTENT.getType()));
                String str2 = c1694970u6G.LJI;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                pairArr[2] = TuplesKt.to("enter_from", str2);
                String str4 = c1694970u6G.LJII;
                if (str4 == null) {
                    str4 = "";
                }
                pairArr[3] = TuplesKt.to("previous_page", str4);
                String str5 = c1694970u6G.LJIIIIZZ;
                if (str5 == null) {
                    str5 = "";
                }
                pairArr[4] = TuplesKt.to("ticket_entrance", str5);
                String str6 = c1694970u6G.LJIILIIL;
                if (str6 == null) {
                    str6 = "";
                }
                pairArr[5] = TuplesKt.to("from_group_id", str6);
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(Boolean.FALSE, null, null, null, "click", null, null, false, null, null);
                C1691440u0Z.LIZ(jSONObjectLIZJ);
                pairArr[6] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                HashMap<String, Object> map = c1694970u6G.LJIIIZ;
                if (map != null) {
                    obj = map.get("log_extra");
                } else {
                    obj = null;
                }
                mapHashMapOf.putAll(c1694610u5g.LIZLLL(String.valueOf(obj)));
                HashMap<String, Object> map2 = c1694970u6G.LJIIIZ;
                if (map2 != null) {
                    obj2 = map2.get("anchor_log_extra");
                } else {
                    obj2 = null;
                }
                String strValueOf = String.valueOf(obj2);
                String str7 = c1694970u6G.LJ;
                HashMap<String, Object> map3 = c1694970u6G.LJIIIZ;
                if (map3 != null) {
                    obj3 = map3.get("origin_series_id");
                } else {
                    obj3 = null;
                }
                mapHashMapOf.putAll(c1694610u5g.LJJ(strValueOf, str7, String.valueOf(obj3)));
                HashMap<String, Object> map4 = c1694970u6G.LJIIIZ;
                if (map4 != null) {
                    obj4 = map4.get("track_params");
                }
                mapHashMapOf.putAll(c1694610u5g.LJII(String.valueOf(obj4)));
                Boolean bool = c1694970u6G.LJIILJJIL;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("compilation_id", c1694970u6G.LJ);
                    jSONObject.put("is_playlet_compilation", zBooleanValue ? 1 : 0);
                    mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                PlayletCenterSourceHolder.INSTANCE.getClass();
                HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
                if (mapLIZIZ != null) {
                    String str8 = (String) mapLIZIZ.get("first_page");
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (str8.length() > 0) {
                        mapHashMapOf.put("enter_method", str8);
                    }
                }
                mapHashMapOf.put("ce_paid_entrance", "choose_panel");
                Pair[] pairArr2 = new Pair[1];
                String str9 = c1694970u6G.LJI;
                if (str9 != null) {
                    str3 = str9;
                }
                pairArr2[0] = TuplesKt.to("enter_from", str3);
                C1694440u5P.LIZJ(currentActivity, str, mapHashMapOf, MapsKt__MapsKt.hashMapOf(pairArr2), c1694970u6G.LJIJJ, null, null);
            }
        }
    }

    public static void LJIILJJIL(final C1694970u6G c1694970u6G) throws JSONException {
        int type;
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        if (c1694970u6G != null) {
            Activity currentActivity = ApplicationHolder.getCurrentActivity();
            if (!AccountProxyService.get().userService().isLogin()) {
                final ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                iLoginServiceLoginService.LJJJJJ(new C0VL0() { // from class: X.0u6I
                    @Override // X.C0VL0
                    public final void onStart() {
                    }

                    @Override // X.C0VL0
                    public final void onComplete() {
                        Function0<Unit> function0 = c1694970u6G.LJIIJ;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        iLoginServiceLoginService.LJJIJIL(this);
                    }
                });
                AccountProxyService.showLogin(currentActivity, "compilation_detail", "click");
                return;
            }
            if (AccountProxyService.get().userService().isMe(c1694970u6G.LJFF)) {
                DuxToast.showText(currentActivity, R.string.__res_0x7f116650);
                return;
            }
            Function0<Boolean> function0 = c1694970u6G.LJIIJJI;
            if (function0 != null && function0.invoke().booleanValue()) {
                return;
            }
            int i = C779670UbS.LIZ[c1694970u6G.LIZLLL.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    type = -1;
                } else {
                    type = VideoType.SERIES.getType();
                }
            } else {
                type = VideoType.MIX.getType();
            }
            MixChargeStruct mixChargeStruct = c1694970u6G.LIZIZ;
            Object obj4 = null;
            if (mixChargeStruct != null) {
                str = mixChargeStruct.buySchema;
            } else {
                str = null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("fontScale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
            builderBuildUpon.appendQueryParameter("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
            builderBuildUpon.appendQueryParameter("enable_font_scale", ProfileManager.VERSION);
            MixChargeStruct mixChargeStruct2 = c1694970u6G.LIZIZ;
            if (mixChargeStruct2 != null && (str2 = mixChargeStruct2.buySchema) != null) {
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("content_id", c1694970u6G.LJ);
                pairArr[1] = TuplesKt.to("order_type", String.valueOf(OrderType.ALL_CONTENT.getType()));
                pairArr[2] = TuplesKt.to("video_type", String.valueOf(type));
                String str3 = c1694970u6G.LJI;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                pairArr[3] = TuplesKt.to("enter_from", str3);
                String str5 = c1694970u6G.LJII;
                if (str5 == null) {
                    str5 = "";
                }
                pairArr[4] = TuplesKt.to("previous_page", str5);
                String str6 = c1694970u6G.LJIIIIZZ;
                if (str6 == null) {
                    str6 = "";
                }
                pairArr[5] = TuplesKt.to("ticket_entrance", str6);
                String str7 = c1694970u6G.LJIILIIL;
                if (str7 == null) {
                    str7 = "";
                }
                pairArr[6] = TuplesKt.to("from_group_id", str7);
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(Boolean.FALSE, null, null, null, "click", null, null, false, null, null);
                C1691440u0Z.LIZ(jSONObjectLIZJ);
                pairArr[7] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                if (!TextUtils.isEmpty(c1694970u6G.LJIJJLI)) {
                    String str8 = c1694970u6G.LJIJJLI;
                    Intrinsics.checkNotNull(str8);
                    mapHashMapOf.put("a_id", str8);
                }
                HashMap<String, Object> map = c1694970u6G.LJIIIZ;
                if (map != null) {
                    LJIIJ(mapHashMapOf, map);
                }
                HashMap<String, Object> map2 = c1694970u6G.LJIIIZ;
                if (map2 != null) {
                    obj = map2.get("log_extra");
                } else {
                    obj = null;
                }
                mapHashMapOf.putAll(c1694610u5g.LIZLLL(String.valueOf(obj)));
                HashMap<String, Object> map3 = c1694970u6G.LJIIIZ;
                if (map3 != null) {
                    obj2 = map3.get("anchor_log_extra");
                } else {
                    obj2 = null;
                }
                String strValueOf = String.valueOf(obj2);
                String str9 = c1694970u6G.LJ;
                HashMap<String, Object> map4 = c1694970u6G.LJIIIZ;
                if (map4 != null) {
                    obj3 = map4.get("origin_series_id");
                } else {
                    obj3 = null;
                }
                mapHashMapOf.putAll(c1694610u5g.LJJ(strValueOf, str9, String.valueOf(obj3)));
                HashMap<String, Object> map5 = c1694970u6G.LJIIIZ;
                if (map5 != null) {
                    obj4 = map5.get("track_params");
                }
                mapHashMapOf.putAll(c1694610u5g.LJII(String.valueOf(obj4)));
                Boolean bool = c1694970u6G.LJIILJJIL;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("compilation_id", c1694970u6G.LJ);
                    jSONObject.put("is_playlet_compilation", zBooleanValue ? 1 : 0);
                    mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                PlayletCenterSourceHolder.INSTANCE.getClass();
                HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
                if (mapLIZIZ != null) {
                    String str10 = (String) mapLIZIZ.get("first_page");
                    if (str10 == null) {
                        str10 = "";
                    }
                    if (str10.length() > 0) {
                        mapHashMapOf.put("enter_method", str10);
                    }
                }
                Pair[] pairArr2 = new Pair[1];
                String str11 = c1694970u6G.LJI;
                if (str11 != null) {
                    str4 = str11;
                }
                pairArr2[0] = TuplesKt.to("enter_from", str4);
                C1694440u5P.LIZJ(currentActivity, str2, mapHashMapOf, MapsKt__MapsKt.hashMapOf(pairArr2), c1694970u6G.LJIJJ, null, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LIZLLL(DuxTextView duxTextView, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1692740u2f.LIZLLL(duxTextView, aweme, false, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LIZIZ(DuxTextView duxTextView, MixChargeStruct mixChargeStruct) {
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
            if (mixChargeStruct != null) {
                if (mixChargeStruct.chargeCount > 0) {
                    LJII(duxTextView, mixChargeStruct, false);
                } else {
                    if (mixChargeStruct.chargeType == MixNewPaymentStatusType.NONE.getValue()) {
                        return;
                    }
                    C1692740u2f.LJFF(duxTextView);
                }
            }
        }
    }

    public static void LJIIJ(HashMap map, HashMap map2) {
        HashMap map3;
        Object obj = null;
        if (map2 != null) {
            obj = map2.get("current_params");
        }
        if ((obj instanceof HashMap) && (map3 = (HashMap) obj) != null) {
            for (Map.Entry entry : map3.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && (!StringsKt__StringsKt.isBlank(value.toString())) && map != null) {
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                    map.put(key, value.toString());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(X.C1694970u6G r4, int r5) {
        /*
            android.widget.TextView r3 = r4.LIZ
            if (r3 == 0) goto L4b
            android.content.Context r1 = r3.getContext()
            boolean r0 = r4.LJIIL
            if (r0 == 0) goto L60
            r0 = 2131249320(0x7f0848a8, float:1.8115226E38)
        Lf:
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r3.setBackground(r0)
            com.ss.ugc.aweme.EntButtonInfo r0 = r4.LJIIZILJ
            r2 = 0
            if (r0 == 0) goto L52
            java.lang.String r1 = r0.text
            if (r1 == 0) goto L52
            int r0 = r1.length()
            if (r0 <= 0) goto L50
            r0 = 1
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L52
        L30:
            r3.setText(r1)
            android.content.Context r1 = r3.getContext()
            boolean r0 = r4.LJIIL
            if (r0 == 0) goto L4c
            r0 = 2131100232(0x7f060248, float:1.781284E38)
        L3e:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r3.setTextColor(r0)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r3)
            r3.setEnabled(r2)
        L4b:
            return
        L4c:
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            goto L3e
        L50:
            r0 = 0
            goto L26
        L52:
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = r0.getString(r5)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L30
        L60:
            r0 = 2131249319(0x7f0848a7, float:1.8115224E38)
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.mix.MixPaymentTagUtils.LJIIJJI(X.0u6G, int):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LIZJ(DuxTextView duxTextView, Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        String str;
        AdChargeConfig adChargeConfig;
        String str2;
        C1692740u2f.LIZJ(duxTextView);
        if (C1692470u2E.LJ(aweme)) {
            if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null && (str2 = adChargeConfig.hasRightText) != null && str2.length() > 0) {
                if (duxTextView != null) {
                    duxTextView.setText(str2);
                    return;
                }
                return;
            } else {
                if (duxTextView == null) {
                    return;
                }
                duxTextView.setText(R.string.__res_0x7f111b7e);
                return;
            }
        }
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null && (str = contentChargeStruct.hasRightText) != null && str.length() != 0) {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setText(str);
        } else {
            if (duxTextView == null) {
                return;
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LJFF(DuxTextView duxTextView, SeriesStructV2 seriesStructV2) {
        SeriesUniversalCoverLabel seriesUniversalCoverLabel;
        SeriesUIConfig seriesUIConfig;
        if (seriesStructV2 != null && (seriesUIConfig = seriesStructV2.seriesUiConfig) != null) {
            seriesUniversalCoverLabel = seriesUIConfig.universalCoverLabel;
        } else {
            seriesUniversalCoverLabel = null;
        }
        if (duxTextView != null) {
            if (seriesUniversalCoverLabel != null) {
                if (TextUtils.isEmpty(seriesUniversalCoverLabel.text)) {
                    ViewExtensionsKt.makeGone(duxTextView);
                    return;
                }
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(seriesUniversalCoverLabel.backgroundColor));
                    gradientDrawable.setCornerRadius(C1102804Cx.LIZIZ(duxTextView.getContext(), 2));
                    duxTextView.setBackground(gradientDrawable);
                    duxTextView.setText(seriesUniversalCoverLabel.text);
                    synchronized (C1692760u2h.LIZ()) {
                    }
                    duxTextView.setTypeface(null);
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(seriesUniversalCoverLabel.textColor));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.uti.PaymentTagUtils", "bindGenerateTag", "java/lang/Exception", ProfileManager.VERSION);
                }
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                return;
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final String LJIIIIZZ(MixStruct mixInfo, Context context) {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        MixStatisStruct mixStatisStruct = mixInfo.statis;
        if (mixStatisStruct != null) {
            j = mixStatisStruct.updatedToEpisode;
            j2 = mixStatisStruct.totalEpisode;
        } else {
            j = 0;
            j2 = 0;
        }
        if (j2 > 0) {
            if (j > 0 && j < j2) {
                String string = context.getString(R.string.__res_0x7f116652, Long.valueOf(j), Long.valueOf(j2));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(R.string.__res_0x7f116653, Long.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (j > 0) {
            String string3 = context.getString(R.string.__res_0x7f116651, Long.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0339  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final X.C1694970u6G r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.mix.MixPaymentTagUtils.LJI(X.0u6G, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LJII(DuxTextView duxTextView, MixChargeStruct mixChargeStruct, boolean z) {
        int i;
        if (mixChargeStruct != null && (i = mixChargeStruct.chargeCount) > 0) {
            LIZ(duxTextView);
            if (duxTextView != null) {
                duxTextView.setText(duxTextView.getContext().getString(R.string.__res_0x7f11664f, Integer.valueOf(i)));
                if (z) {
                    duxTextView.setBackgroundResource(R.drawable.__res_0x7f0848b7);
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0613ea));
                    return;
                }
                return;
            }
            return;
        }
        if (duxTextView == null) {
            return;
        }
        ViewExtensionsKt.makeGone(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService
    public final void LJ(DuxTextView duxTextView, MixChargeStruct mixChargeStruct, String str, boolean z) {
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
            if (mixChargeStruct != null && mixChargeStruct.chargeType != MixNewPaymentStatusType.NONE.getValue()) {
                if (mixChargeStruct.hasPaid && !AccountProxyService.get().userService().isMe(str)) {
                    C1692740u2f.LIZJ(duxTextView);
                } else {
                    if (!z) {
                        return;
                    }
                    C1692740u2f.LJFF(duxTextView);
                }
            }
        }
    }
}
