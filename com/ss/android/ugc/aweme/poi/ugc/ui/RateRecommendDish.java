package com.ss.android.ugc.aweme.poi.ugc.ui;

import X.C0XNL;
import X.C14QA;
import X.C15X9;
import X.C15XF;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.RecFoodsDetailGroup;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaScene;
import com.ss.android.ugc.aweme.poi.player.entity.PoiVideoStyle;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class RateRecommendDish extends DmtTextView {
    public PoiUgcFeedItem a;
    public PoiBundle b;
    public Map<String, String> c;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.rat5", "com_ss_android_ugc_aweme_poi_ugc_ui_RateRecommendDish_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final JsonObject LJIL(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Long itemId;
        String str8;
        HashMap<String, String> map;
        String str9;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        HashMap<String, String> map7;
        JsonObject jsonObject = new JsonObject();
        PoiBundle poiBundle = this.b;
        String str10 = "";
        if (poiBundle == null || (str = poiBundle.enterId) == null) {
            str = "";
        }
        jsonObject.addProperty("poi_enter_id", str);
        PoiBundle poiBundle2 = this.b;
        if (poiBundle2 == null || (map7 = poiBundle2.ugcMobParams) == null || (str2 = map7.get("enter_from")) == null) {
            str2 = "";
        }
        jsonObject.addProperty("enter_from", str2);
        PoiBundle poiBundle3 = this.b;
        if (poiBundle3 == null || (str3 = poiBundle3.poiId) == null) {
            str3 = "";
        }
        jsonObject.addProperty("poi_id", str3);
        PoiBundle poiBundle4 = this.b;
        if (poiBundle4 == null || (map6 = poiBundle4.ugcMobParams) == null || (str4 = map6.get("poi_backend_type")) == null) {
            str4 = "";
        }
        jsonObject.addProperty("poi_backend_type", str4);
        PoiBundle poiBundle5 = this.b;
        if (poiBundle5 == null || (map5 = poiBundle5.ugcMobParams) == null || (str5 = map5.get("poi_device_samecity")) == null) {
            str5 = "";
        }
        jsonObject.addProperty("poi_device_samecity", str5);
        PoiBundle poiBundle6 = this.b;
        if (poiBundle6 == null || (map4 = poiBundle6.ugcMobParams) == null || (str6 = map4.get("poi_enter_page")) == null) {
            str6 = "";
        }
        jsonObject.addProperty("poi_enter_page", str6);
        PoiBundle poiBundle7 = this.b;
        if (poiBundle7 == null || (map3 = poiBundle7.ugcMobParams) == null || (str7 = map3.get("poi_enter_method")) == null) {
            str7 = "";
        }
        jsonObject.addProperty("poi_enter_method", str7);
        jsonObject.addProperty("tab_name", "comment_dish");
        jsonObject.addProperty("content_rank_index", Integer.valueOf(i));
        PoiUgcFeedItem poiUgcFeedItem = this.a;
        if (poiUgcFeedItem != null) {
            itemId = poiUgcFeedItem.getItemId();
        } else {
            itemId = null;
        }
        jsonObject.addProperty("rate_id", String.valueOf(itemId));
        jsonObject.addProperty("enter_method", "click_normal_dish");
        PoiBundle poiBundle8 = this.b;
        if (poiBundle8 == null || (map2 = poiBundle8.ugcMobParams) == null || (str8 = map2.get("page_name")) == null) {
            str8 = "";
        }
        jsonObject.addProperty("page_name", str8);
        PoiBundle poiBundle9 = this.b;
        if (poiBundle9 != null && (map = poiBundle9.ugcMobParams) != null && (str9 = map.get("enter_from")) != null) {
            str10 = str9;
        }
        jsonObject.addProperty("previous_enter_from", str10);
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(org.json.JSONObject r16) throws org.json.JSONException {
        /*
            r15 = this;
            java.lang.String r0 = "params"
            r2 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r13 = r15.a
            if (r13 != 0) goto Lc
            return
        Lc:
            com.ss.android.ugc.aweme.poi.model.feed.RecFoodsDetailGroup r0 = r13.getRecommendDishs()
            if (r0 == 0) goto Lce
            java.lang.String r3 = r0.getRecFoodListData()
            r1 = 1
            if (r3 == 0) goto Lce
            int r0 = r3.length()
            if (r0 == 0) goto Lce
            java.lang.String r0 = "data"
            org.json.JSONObject r2 = r2.optJSONObject(r0)
            if (r2 == 0) goto L56
            java.lang.String r0 = "id"
            java.lang.String r12 = r2.optString(r0)
            java.lang.String r0 = "count"
            int r0 = r2.optInt(r0)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "status"
            int r10 = r2.optInt(r0)
            java.lang.String r0 = "rate_id"
            java.lang.String r2 = r2.optString(r0)
            if (r2 != 0) goto L47
        L45:
            java.lang.String r2 = ""
        L47:
            java.lang.Long r0 = r13.getItemId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L5a
            return
        L56:
            r12 = 0
            r11 = 0
            r10 = 0
            goto L45
        L5a:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>(r3)
            java.lang.String r8 = "items"
            org.json.JSONArray r7 = r9.optJSONArray(r8)
            if (r7 != 0) goto L6c
            org.json.JSONArray r7 = new org.json.JSONArray
            r7.<init>()
        L6c:
            int r6 = r7.length()
            r5 = 0
        L71:
            if (r5 >= r6) goto Lbd
            org.json.JSONObject r4 = r7.optJSONObject(r5)
            if (r4 == 0) goto Lbb
            java.lang.String r0 = "lynx_update_data"
            org.json.JSONObject r3 = r4.optJSONObject(r0)
        L7f:
            java.lang.String r2 = "footer_update_data"
            if (r3 == 0) goto L89
            java.lang.String r0 = r3.optString(r2)
            if (r0 != 0) goto L8b
        L89:
            java.lang.String r0 = "{}"
        L8b:
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r0)
            java.lang.String r0 = "item_id"
            java.lang.String r0 = r14.optString(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r0 == 0) goto Lb5
            java.lang.String r0 = "collect_count"
            r14.put(r0, r11)
            if (r10 != r1) goto Lb9
            r1 = 1
        La4:
            java.lang.String r0 = "is_collected"
            r14.put(r0, r1)
            if (r3 == 0) goto Lb2
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r14)
            r3.put(r2, r0)
        Lb2:
            r7.put(r5, r4)
        Lb5:
            int r5 = r5 + 1
            r1 = 1
            goto L71
        Lb9:
            r1 = 0
            goto La4
        Lbb:
            r3 = 0
            goto L7f
        Lbd:
            r9.put(r8, r7)
            com.ss.android.ugc.aweme.poi.model.feed.RecFoodsDetailGroup r1 = r13.getRecommendDishs()
            if (r1 == 0) goto Lcd
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9)
            r1.setRecFoodListData(r0)
        Lcd:
            return
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.ui.RateRecommendDish.LJJI(org.json.JSONObject):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RateRecommendDish(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(int i, String str) {
        PoiUgcFeedItem poiUgcFeedItem;
        RecFoodsDetailGroup recommendDishs;
        String recFoodListData;
        Object objCreateFailure;
        ArrayList arrayList;
        String string;
        String strLIZ;
        if (str != null && (poiUgcFeedItem = this.a) != null && (recommendDishs = poiUgcFeedItem.getRecommendDishs()) != null && (recFoodListData = recommendDishs.getRecFoodListData()) != null) {
            try {
                C15XF c15xf = (C15XF) GsonUtil.fromJson(recFoodListData, C15XF.class);
                if (c15xf != null) {
                    List<C15X9> listLIZLLL = c15xf.LIZLLL();
                    if (listLIZLLL != null) {
                        arrayList = new ArrayList();
                        for (Object obj : listLIZLLL) {
                            C14QA c14qaLIZJ = ((C15X9) obj).LIZJ();
                            if (c14qaLIZJ != null && (strLIZ = c14qaLIZJ.LIZ()) != null) {
                                string = JSONObjectProtectorUtils.getString(new JSONObject(strLIZ), "item_id");
                            } else {
                                string = null;
                            }
                            if (Intrinsics.areEqual(string, str)) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    c15xf.LJ(arrayList);
                    List<C15X9> listLIZLLL2 = c15xf.LIZLLL();
                    if (listLIZLLL2 != null && !listLIZLLL2.isEmpty()) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("scene_type", Integer.valueOf(PoiMediaScene.SCENE_REC_FOOD.getScene()));
                        jsonObject.addProperty("video_style", Integer.valueOf(PoiVideoStyle.VIDEO_STYLE_LYNX.getStyle()));
                        jsonObject.add("track_data", LJIL(i));
                        jsonObject.add("page_data", GsonUtil.toJsonElement(c15xf));
                        Boolean bool = Boolean.FALSE;
                        jsonObject.addProperty("should_show_page_indicator", bool);
                        jsonObject.addProperty("should_show_scroll_guide", bool);
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//poi/open/media");
                        smartRouteBuildRoute.withParam("extra_poi_detail_player_data", jsonObject.toString());
                        smartRouteBuildRoute.withAnimation(R.anim.slide_in_right, 0);
                        smartRouteBuildRoute.open();
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.ui.rat5", "jutpoipla", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RateRecommendDish(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
    }
}
