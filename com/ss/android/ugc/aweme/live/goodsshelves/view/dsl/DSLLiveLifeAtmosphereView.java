package com.ss.android.ugc.aweme.live.goodsshelves.view.dsl;

import X.C0XNL;
import X.C2340401Gcd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DSLLiveLifeAtmosphereView extends LiveLifeAtmosphereAnimView implements GXICustomViewBindData {
    public boolean com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.live.view.LiveLifeAtmosphereAnimView, X.AbstractC288620BCv, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) throws JSONException {
        Object objOpt;
        JSONObject jSONObject2;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        boolean z;
        ArrayList arrayList = null;
        if (jSONObject == null) {
            objOpt = null;
        } else {
            try {
                objOpt = jSONObject.opt("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.dsl.dsl7", "obid", "java/lang/Exception", ProfileManager.VERSION);
                C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-89"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                return;
            }
        }
        if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
            int iOptInt = jSONObject2.optInt("atmosphere_type", -1);
            if (iOptInt > 0) {
                changeAnimType(iOptInt);
            }
            int iOptInt2 = jSONObject2.optInt("num", -1);
            if (iOptInt2 > 0) {
                if (!jSONObject2.optBoolean("is_update", false)) {
                    z = true;
                } else {
                    z = false;
                }
                setNum(iOptInt2, z);
            }
            String strOptString2 = jSONObject2.optString("text", "");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() > 0) {
                setText(strOptString2);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("icon");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("uri");
            } else {
                strOptString = null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("icon");
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("url_list")) != null) {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (jSONArrayOptJSONArray.get(i) instanceof String) {
                        Object obj = jSONArrayOptJSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        arrayList.add((String) obj);
                    }
                }
            }
            setIcon(strOptString, arrayList);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DSLLiveLifeAtmosphereView dSLLiveLifeAtmosphereView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dSLLiveLifeAtmosphereView.com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dSLLiveLifeAtmosphereView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.dsl.dsl7", "com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleX(0.8f);
        setScaleY(0.8f);
        setPivotX(0.0f);
        setPivotY(0.0f);
    }
}
