package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C3222016r;
import X.C787680UoN;
import X.C895903Vi;
import X.RunnableC1905970zaa;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

@AssignComponentByGecko(bundle = "evaluationPortal/template", channel = "poi_detail_dito_dsl")
/* loaded from: classes32.dex */
public final class PoiDetailUgcEmptyTempoView extends PoiTempoView {
    public final Function0<Unit> Q;

    @Override // com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC1905970zaa(this.Q));
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        if (!LJJJLL() && C3222016r.LIZ == 1) {
            SmartImageView smartImageView = new SmartImageView(getContext());
            LightenImageRequestBuilder lightenImageRequestBuilderLIZ = new C787680UoN("empty_comment_skeleton.png", true).LIZ().LIZ();
            lightenImageRequestBuilderLIZ.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLIZ.intoImageView(smartImageView);
            lightenImageRequestBuilderLIZ.display();
            addView(smartImageView, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 186, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            setPadding(getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailUgcEmptyTempoView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailUgcEmptyTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        PoiBundle poiBundle;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        Object obj = getDitoViewModel().z.get("poi_bundle");
        String str = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        if (c895903Vi != null && (jSONObject = c895903Vi.LIZIZ) != null) {
            strOptString = jSONObject.optString("eventName");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "poi_comment_page_back")) {
            JSONObject jSONObject2 = c895903Vi.LIZIZ;
            if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("poiID");
            } else {
                strOptString2 = null;
            }
            if (poiBundle != null) {
                str = poiBundle.poiId;
            }
            if (Intrinsics.areEqual(strOptString2, str)) {
                TimonTransmit.android_view_View_postDelayed(this, new RunnableC1905970zaa(this.Q), 500L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailUgcEmptyTempoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.Q = new ALambdaS868S0100000_37(this, 355);
    }
}
