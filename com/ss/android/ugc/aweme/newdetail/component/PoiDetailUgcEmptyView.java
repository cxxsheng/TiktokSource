package com.ss.android.ugc.aweme.newdetail.component;

import X.C095L;
import X.C0XNL;
import X.C1002310c54;
import X.C1518505qG;
import X.C1518605qH;
import X.C167H;
import X.C1909140zfh;
import X.C1909420zg9;
import X.C895903Vi;
import X.InterfaceC2175308Xk;
import X.RunnableC2175208Xj;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.QAInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PoiDetailUgcEmptyView extends BaseDitoView<C1909140zfh> {
    public C1909420zg9 A;
    public final Function0<Unit> B;
    public boolean v;
    public final String w;
    public RoundedRelativeLayout x;
    public QAInfo y;
    public PoiBundle z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC2175208Xj(this.B));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        C1909420zg9 c1909420zg9 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.z = poiBundle;
        Object obj2 = getDitoViewModel().z.get("card_style");
        if (obj2 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj2;
        }
        this.A = c1909420zg9;
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        QAInfo qAInfo = this.y;
        if (qAInfo != null && qAInfo.getShowEmptyRateCard() == 1 && !this.v) {
            this.v = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("entrance_name", "first_poi_page_button");
            eventMapBuilderNewBuilder.appendParam("source_type", 12);
            eventMapBuilderNewBuilder.appendParam("creation_id", this.w);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("show_to_comment_entrance", mapBuilder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        QAInfo qAInfo;
        Integer numValueOf;
        C1518605qH c1518605qH;
        InterfaceC2175308Xk interfaceC2175308Xk;
        super.LJJJJI();
        BaseDitoModel model = getModel();
        if (model != null && (qAInfo = (QAInfo) model.LIZJ()) != null) {
            this.y = qAInfo;
            if (this.x == null && (numValueOf = Integer.valueOf(qAInfo.getShowEmptyRateCard())) != null) {
                if (numValueOf.intValue() == 0) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1518505qG c1518505qG = new C1518505qG(context);
                    c1518505qG.setPoiBundle(this.z);
                    c1518605qH = c1518505qG;
                } else if (numValueOf.intValue() == 1) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    c1518605qH = new C1518605qH(context2, this.z);
                } else {
                    return;
                }
                this.x = c1518605qH;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                int[] iArrLIZ = C095L.LIZ(this.A);
                layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                addView(this.x, layoutParams);
                int[] iArrLIZIZ = C095L.LIZIZ(this.A);
                RoundedRelativeLayout roundedRelativeLayout = this.x;
                if (roundedRelativeLayout != null) {
                    roundedRelativeLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                RoundedRelativeLayout roundedRelativeLayout2 = this.x;
                if (roundedRelativeLayout2 != null) {
                    roundedRelativeLayout2.setBorderRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C095L.LIZJ(this.A), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ViewParent viewParent = this.x;
                if ((viewParent instanceof InterfaceC2175308Xk) && (interfaceC2175308Xk = (InterfaceC2175308Xk) viewParent) != null) {
                    interfaceC2175308Xk.LIZ(this.w, this.y);
                }
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailUgcEmptyView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailUgcEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        String str = null;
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
            PoiBundle poiBundle = this.z;
            if (poiBundle != null) {
                str = poiBundle.poiId;
            }
            if (Intrinsics.areEqual(strOptString2, str)) {
                TimonTransmit.android_view_View_postDelayed(this, new RunnableC2175208Xj(this.B), 500L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailUgcEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = C167H.LIZJ();
        this.B = new ALambdaS835S0100000_4(this, 590);
    }
}
