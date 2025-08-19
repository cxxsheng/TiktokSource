package com.bytedance.locallife.live.goodsshelves.view.dsl;

import X.C0XNL;
import X.C2312871FYk;
import X.C2312911FYo;
import X.C2321321Fmx;
import X.C2340411Gce;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.view.LiveLifeSellAtmosphereView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DSLLiveLifeAtmosphereAnimView extends FrameLayout implements GXICustomViewBindData {
    public final LiveLifeSellAtmosphereView atmosphereView;

    public boolean com_bytedance_locallife_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_locallife_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        C2312871FYk c2312871FYk;
        C2312911FYo c2312911FYoLIZ;
        String strOptString = null;
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.v.dsl.dsl10", "obid", "java/lang/Exception", ProfileManager.VERSION);
                C2340411Gce.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-89"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                return;
            }
        }
        Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
        if (gsonLIZJ != null && (c2312871FYk = (C2312871FYk) gsonLIZJ.fromJson(strOptString, C2312871FYk.class)) != null && (c2312911FYoLIZ = c2312871FYk.LIZ()) != null) {
            this.atmosphereView.setAtmosphereUiData(c2312911FYoLIZ);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_locallife_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DSLLiveLifeAtmosphereAnimView dSLLiveLifeAtmosphereAnimView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dSLLiveLifeAtmosphereAnimView.com_bytedance_locallife_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dSLLiveLifeAtmosphereAnimView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.v.dsl.dsl10", "com_bytedance_locallife_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LiveLifeSellAtmosphereView liveLifeSellAtmosphereView = new LiveLifeSellAtmosphereView(context, attributeSet, i, 8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveLifeSellAtmosphereView, LayoutParamExtensionsKt.LIZIZ(liveLifeSellAtmosphereView.getLayoutParams(), -1, Integer.valueOf(C2321321Fmx.LIZJ(20)), Integer.valueOf(C2321321Fmx.LIZJ(20)), null, null, null, null));
        liveLifeSellAtmosphereView.setPosition("shelf");
        addView(liveLifeSellAtmosphereView);
        this.atmosphereView = liveLifeSellAtmosphereView;
    }
}
