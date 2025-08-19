package com.ss.android.ugc.aweme.live.goodsshelves.view.dsl;

import X.C01KH;
import X.C0XNL;
import X.C16IY;
import X.C16IZ;
import X.C1FZO;
import X.C2312861FYj;
import X.C2312901FYn;
import X.C2340401Gcd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class DSLLiveLifeAtmosphereAnimView extends FrameLayout implements GXICustomViewBindData {
    public LiveLifeSellAtmosphereView atmosphereView;
    public View saasAtmosphereView;

    public boolean com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.view.View] */
    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        String strOptString;
        C2312861FYj c2312861FYj;
        C2312901FYn c2312901FYnLIZ;
        LiveLifeSellAtmosphereView liveLifeSellAtmosphereView = null;
        if (jSONObject == null) {
            strOptString = null;
        } else {
            try {
                strOptString = jSONObject.optString("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.dsl.dsl10", "obid", "java/lang/Exception", ProfileManager.VERSION);
                C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-89"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                return;
            }
        }
        if (C01KH.LIZ()) {
            C16IZ.LIZ().LJIILIIL();
            C16IY c16iy = C16IY.LIZ;
            ?? r0 = this.saasAtmosphereView;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("saasAtmosphereView");
            } else {
                liveLifeSellAtmosphereView = r0;
            }
            c16iy.LJJJIL(liveLifeSellAtmosphereView, strOptString);
            return;
        }
        Gson gson = GsonProvider.CC.get().getGson();
        if (gson != null && (c2312861FYj = (C2312861FYj) gson.fromJson(strOptString, C2312861FYj.class)) != null && (c2312901FYnLIZ = c2312861FYj.LIZ()) != null) {
            LiveLifeSellAtmosphereView liveLifeSellAtmosphereView2 = this.atmosphereView;
            if (liveLifeSellAtmosphereView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("atmosphereView");
            } else {
                liveLifeSellAtmosphereView = liveLifeSellAtmosphereView2;
            }
            liveLifeSellAtmosphereView.setAtmosphereUiData(c2312901FYnLIZ);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DSLLiveLifeAtmosphereAnimView dSLLiveLifeAtmosphereAnimView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dSLLiveLifeAtmosphereAnimView.com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dSLLiveLifeAtmosphereAnimView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.dsl.dsl10", "com_ss_android_ugc_aweme_live_goodsshelves_view_dsl_DSLLiveLifeAtmosphereAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSLLiveLifeAtmosphereAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C01KH.LIZ()) {
            C16IZ.LIZ().LJIILIIL();
            C16IY c16iy = C16IY.LIZ;
            View viewLJIIZILJ = c16iy.LJIIZILJ(context, i, attributeSet);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, LayoutParamExtensionsKt.LIZIZ(viewLJIIZILJ.getLayoutParams(), -1, Integer.valueOf(C1FZO.LIZJ(20)), Integer.valueOf(C1FZO.LIZJ(20)), null, null, null, null));
            C16IZ.LIZ().LJIILIIL();
            c16iy.LJJJJ(viewLJIIZILJ);
            addView(viewLJIIZILJ);
            this.saasAtmosphereView = viewLJIIZILJ;
            return;
        }
        LiveLifeSellAtmosphereView liveLifeSellAtmosphereView = new LiveLifeSellAtmosphereView(context, attributeSet, i, 8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveLifeSellAtmosphereView, LayoutParamExtensionsKt.LIZIZ(liveLifeSellAtmosphereView.getLayoutParams(), -1, Integer.valueOf(C1FZO.LIZJ(20)), Integer.valueOf(C1FZO.LIZJ(20)), null, null, null, null));
        liveLifeSellAtmosphereView.setPosition("shelf");
        addView(liveLifeSellAtmosphereView);
        this.atmosphereView = liveLifeSellAtmosphereView;
    }
}
