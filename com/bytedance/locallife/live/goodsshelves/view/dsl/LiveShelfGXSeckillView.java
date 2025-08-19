package com.bytedance.locallife.live.goodsshelves.view.dsl;

import X.C0XNL;
import X.C2321321Fmx;
import X.C2340411Gce;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.view.FlashSaleView;
import com.bytedance.locallife.live.model.GroupPurchaseFlashSale;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveShelfGXSeckillView extends FrameLayout implements GXICustomViewBindData {
    public FlashSaleView flashSaleView;

    public boolean com_bytedance_locallife_live_goodsshelves_view_dsl_LiveShelfGXSeckillView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_locallife_live_goodsshelves_view_dsl_LiveShelfGXSeckillView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveShelfGXSeckillView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object objOpt = null;
        if (jSONObject != null) {
            try {
                objOpt = jSONObject.opt("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.v.dsl.liv442", "obid", "java/lang/Exception", ProfileManager.VERSION);
                C2340411Gce.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-83"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                return;
            }
        }
        if (!(objOpt instanceof JSONObject) || (jSONObject2 = (JSONObject) objOpt) == null || !Intrinsics.areEqual(jSONObject2.optString("seckill_display", "none"), "flex")) {
            return;
        }
        this.flashSaleView.LIZ((GroupPurchaseFlashSale) GsonHelper.get().fromJson(jSONObject2.optString("seckill_info"), GroupPurchaseFlashSale.class));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveShelfGXSeckillView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_locallife_live_goodsshelves_view_dsl_LiveShelfGXSeckillView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveShelfGXSeckillView liveShelfGXSeckillView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveShelfGXSeckillView.com_bytedance_locallife_live_goodsshelves_view_dsl_LiveShelfGXSeckillView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveShelfGXSeckillView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.v.dsl.liv442", "com_bytedance_locallife_live_goodsshelves_view_dsl_LiveShelfGXSeckillView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShelfGXSeckillView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FlashSaleView flashSaleView = new FlashSaleView(context, null);
        this.flashSaleView = flashSaleView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(flashSaleView, new FrameLayout.LayoutParams(C2321321Fmx.LIZJ(150), C2321321Fmx.LIZJ(16)));
        addView(this.flashSaleView);
    }
}
