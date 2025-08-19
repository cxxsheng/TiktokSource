package com.ss.android.ugc.aweme.poi.mall.view;

import X.C0XNL;
import X.C1002310c54;
import X.C1489590ol0;
import X.C167H;
import X.C1909190zfm;
import X.C20793716Ii;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.number.NumberFormatUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.mall.model.CommonSpuInfo;
import com.ss.android.ugc.aweme.poi.mall.model.MallPoiCell;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiMallCellDitoView extends BaseDitoView<C1909190zfm> {
    public static int D = -1;
    public static int E = -1;
    public static int F = -1;
    public Long A;
    public final C20793716Ii B;
    public final C20793716Ii C;
    public Map<Integer, View> v;
    public long w;
    public long x;
    public PoiBundle y;
    public PoiBundle z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() {
        super.onPause();
        this.A = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B.LIZ();
        this.C.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        E = -1;
        F = -1;
        D = -1;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        this.B.LIZ.cancel();
        this.C.LIZ.cancel();
    }

    public final String getPoiDeviceSameCityM() {
        MallPoiCell mallPoiCellLIZJ;
        String distanceM;
        if (SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            C1909190zfm model = getModel();
            if (model == null || (mallPoiCellLIZJ = model.LIZJ()) == null || (distanceM = mallPoiCellLIZJ.getDistanceM()) == null) {
                return "";
            }
            return distanceM;
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C20793716Ii c20793716Ii = this.B;
        if (!c20793716Ii.LIZ.isFinished() && !c20793716Ii.LIZ.isCancelled()) {
            c20793716Ii.LIZ.pause();
        }
        C20793716Ii c20793716Ii2 = this.C;
        if (!c20793716Ii2.LIZ.isFinished() && !c20793716Ii2.LIZ.isCancelled()) {
            c20793716Ii2.LIZ.pause();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws JSONException {
        PoiBundle poiBundle;
        super.onCreate();
        this.A = Long.valueOf(SystemClock.elapsedRealtime());
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d297f, this);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.y = poiBundle;
        Object obj2 = getDitoViewModel().z.get("flag_mall_poi_cell_add_property_to_Fps");
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(obj2, bool)) {
            getDitoViewModel().z.put("flag_mall_poi_cell_add_property_to_Fps", bool);
            MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "hasMallPoiCell");
            jSONObject.put("value", true);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0586  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mall.view.PoiMallCellDitoView.LJJJJI():void");
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final String LJJJLL(long j) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 165);
        long j2 = 100;
        if (j % j2 == 0) {
            strLIZ = String.valueOf(j / j2);
        } else if (j % 10 == 0) {
            strLIZ = NumberFormatUtilKt.LIZ(j / 100, 1);
        } else {
            strLIZ = NumberFormatUtilKt.LIZ(j / 100, 2);
        }
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.poi221", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallCellDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LJJJLIIL(JSONObject jSONObject) {
        String strOptString;
        String str = null;
        if (jSONObject != null && (strOptString = jSONObject.optString("life_mall_filter_session_id")) != null && strOptString.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strOptString);
            sb.append(getPosition() + 1);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        PoiBundle poiBundle = this.y;
        if (poiBundle != null) {
            str = poiBundle.enterId;
        }
        sb2.append(str);
        sb2.append(getPosition() + 1);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) {
        MallPoiCell mallPoiCellLIZJ;
        PoiBundle poiBundle;
        String str;
        String str2;
        String reqId;
        String sortId;
        String str3;
        String str4;
        String strOptString;
        String str5;
        String str6;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String strOptString5;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        MallPoiCell mallPoiCellLIZJ2;
        MallPoiCell mallPoiCellLIZJ3;
        String sortSessionId;
        MallPoiCell mallPoiCellLIZJ4;
        MallPoiCell mallPoiCellLIZJ5;
        MallPoiCell mallPoiCellLIZJ6;
        List<CommonSpuInfo> spuInfo;
        super.LJJJJL(i);
        C1909190zfm model = getModel();
        if (model != null && (mallPoiCellLIZJ = model.LIZJ()) != null && !mallPoiCellLIZJ.getHasMobShow() && getGlobalVisibleRect(new Rect()) && (poiBundle = this.y) != null && (str = poiBundle.sessionId) != null) {
            JSONObject jSONObjectLJ = C167H.LJ(str);
            String strLJJJLIIL = LJJJLIIL(jSONObjectLJ);
            PoiBundle poiBundle2 = this.y;
            PoiBundle poiBundle3 = this.z;
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("rank", String.valueOf(getPosition() + 1));
            C1909190zfm model2 = getModel();
            if (model2 != null && (mallPoiCellLIZJ6 = model2.LIZJ()) != null && (spuInfo = mallPoiCellLIZJ6.getSpuInfo()) != null && spuInfo.isEmpty()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("has_service", str2);
            C1909190zfm model3 = getModel();
            String str19 = "";
            if (model3 == null || (mallPoiCellLIZJ5 = model3.LIZJ()) == null || (reqId = mallPoiCellLIZJ5.getReqId()) == null) {
                reqId = "";
            }
            pairArr[2] = TuplesKt.to("req_id", reqId);
            C1909190zfm model4 = getModel();
            if (model4 == null || (mallPoiCellLIZJ4 = model4.LIZJ()) == null || (sortId = mallPoiCellLIZJ4.getSortId()) == null) {
                sortId = "";
            }
            pairArr[3] = TuplesKt.to("sort_id", sortId);
            C1909190zfm model5 = getModel();
            if (model5 != null && (mallPoiCellLIZJ3 = model5.LIZJ()) != null && (sortSessionId = mallPoiCellLIZJ3.getSortSessionId()) != null) {
                str19 = sortSessionId;
            }
            pairArr[4] = TuplesKt.to("sort_session_id", str19);
            pairArr[5] = TuplesKt.to("poi_device_distance_m", getPoiDeviceSameCityM());
            pairArr[6] = TuplesKt.to("life_mall_poi_show_id", strLJJJLIIL);
            Map extraParams = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "life_mall_channel");
            if (poiBundle2 != null) {
                str3 = poiBundle2.cityCode;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("channel_city", str3);
            if (poiBundle2 != null) {
                str4 = poiBundle2.enterId;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("life_mall_session_id", str4);
            if (jSONObjectLJ != null) {
                strOptString = jSONObjectLJ.optString("life_mall_filter_session_id");
            } else {
                strOptString = null;
            }
            eventMapBuilderNewBuilder.appendParam("life_mall_filter_session_id", strOptString);
            if (poiBundle3 != null) {
                str5 = poiBundle3.poiId;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str5);
            if (poiBundle3 != null) {
                str6 = poiBundle3.backendType;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", str6);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", C1489590ol0.LIZ(poiBundle2));
            eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", (String) extraParams.get("poi_device_distance_m"));
            eventMapBuilderNewBuilder.appendParam("has_service", (String) extraParams.get("has_service"));
            eventMapBuilderNewBuilder.appendParam("rank", (String) extraParams.get("rank"));
            if (jSONObjectLJ != null) {
                strOptString2 = jSONObjectLJ.optString("rank_type");
            } else {
                strOptString2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("rank_type", strOptString2);
            if (jSONObjectLJ != null) {
                strOptString3 = jSONObjectLJ.optString("hot_type");
            } else {
                strOptString3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("hot_type", strOptString3);
            if (jSONObjectLJ != null) {
                strOptString4 = jSONObjectLJ.optString("region_type");
            } else {
                strOptString4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("region_type", strOptString4);
            eventMapBuilderNewBuilder.appendParam("life_mall_poi_show_id", (String) extraParams.get("life_mall_poi_show_id"));
            eventMapBuilderNewBuilder.appendParam("sort_id", (String) extraParams.get("sort_id"));
            eventMapBuilderNewBuilder.appendParam("req_id", (String) extraParams.get("req_id"));
            eventMapBuilderNewBuilder.appendParam("sort_session_id", (String) extraParams.get("sort_session_id"));
            eventMapBuilderNewBuilder.appendParam("previous_enter_from", "shangchang_poi_page");
            eventMapBuilderNewBuilder.appendParam("previous_enter_method", "bottom_list");
            eventMapBuilderNewBuilder.appendParam("frontend_typecode_l1", "000000");
            eventMapBuilderNewBuilder.appendParam("to_filter_text", "全部");
            if (poiBundle2 != null) {
                str7 = poiBundle2.enterId;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_enter_id", str7);
            if (poiBundle2 != null) {
                str8 = poiBundle2.poiId;
            } else {
                str8 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_id", str8);
            if (poiBundle2 != null) {
                str9 = poiBundle2.backendType;
            } else {
                str9 = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_backend_type", str9);
            eventMapBuilderNewBuilder.appendParam("previous_page_poi_device_samecity", C1489590ol0.LIZ(poiBundle2));
            if (poiBundle2 != null) {
                str10 = poiBundle2.awemeid;
            } else {
                str10 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str10);
            if (poiBundle2 != null) {
                str11 = poiBundle2.authorId;
            } else {
                str11 = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str11);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_mall_channel_poi_show", mapBuilder);
            C1909190zfm model6 = getModel();
            if (model6 != null && (mallPoiCellLIZJ2 = model6.LIZJ()) != null) {
                mallPoiCellLIZJ2.setHasMobShow(true);
            }
            if (getPosition() == 0) {
                Object obj = getDitoViewModel().z.get("enter_life_mall_channel");
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj, bool)) {
                    PoiBundle poiBundle4 = this.y;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    if (poiBundle4 != null) {
                        str12 = poiBundle4.cityCode;
                    } else {
                        str12 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("channel_city", str12);
                    if (poiBundle4 != null) {
                        str13 = poiBundle4.enterId;
                    } else {
                        str13 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("life_mall_session_id", str13);
                    if (jSONObjectLJ != null) {
                        strOptString5 = jSONObjectLJ.optString("life_mall_filter_session_id");
                    } else {
                        strOptString5 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("life_mall_filter_session_id", strOptString5);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "shangchang_poi_page");
                    eventMapBuilderNewBuilder2.appendParam("enter_method", "bottom_list");
                    eventMapBuilderNewBuilder2.appendParam("frontend_typecode_l1", "000000");
                    eventMapBuilderNewBuilder2.appendParam("to_filter_text", "全部");
                    if (poiBundle4 != null) {
                        str14 = poiBundle4.enterId;
                    } else {
                        str14 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("previous_page_poi_enter_id", str14);
                    if (poiBundle4 != null) {
                        str15 = poiBundle4.poiId;
                    } else {
                        str15 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("previous_page_poi_id", str15);
                    if (poiBundle4 != null) {
                        str16 = poiBundle4.backendType;
                    } else {
                        str16 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("previous_page_poi_backend_type", str16);
                    eventMapBuilderNewBuilder2.appendParam("previous_page_poi_device_samecity", C1489590ol0.LIZ(poiBundle4));
                    if (poiBundle4 != null) {
                        str17 = poiBundle4.awemeid;
                    } else {
                        str17 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("group_id", str17);
                    if (poiBundle4 != null) {
                        str18 = poiBundle4.authorId;
                    } else {
                        str18 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("author_id", str18);
                    Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                    C1002310c54.LIZJ("enter_life_mall_channel", mapBuilder2);
                    getDitoViewModel().z.put("enter_life_mall_channel", bool);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMallCellDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.B = new C20793716Ii(new ALambdaS873S0100000_42(this, 472));
        this.C = new C20793716Ii(new ALambdaS873S0100000_42(this, 473));
    }
}
