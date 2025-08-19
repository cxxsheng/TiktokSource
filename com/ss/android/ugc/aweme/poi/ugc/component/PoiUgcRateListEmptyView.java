package com.ss.android.ugc.aweme.poi.ugc.component;

import X.C099C;
import X.C0XNL;
import X.C1002310c54;
import X.C167H;
import X.C1911460zjR;
import X.C2174808Xf;
import X.C895903Vi;
import X.C944103fo;
import X.RunnableC2174908Xg;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class PoiUgcRateListEmptyView extends BaseDitoView<C944103fo> {
    public final DuxTextView A;
    public PoiBundle B;
    public final String C;
    public final int D;
    public boolean E;
    public final Function0<Unit> F;
    public final View v;
    public final SmartImageView w;
    public final DuxTextView x;
    public final DuxTextView y;
    public final DuxTextView z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        LJJJJZI("show_to_comment_entrance");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        TimonTransmit.android_view_View_removeCallbacks(this, new RunnableC2174908Xg(this.F));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.B = poiBundle;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(this.v, new FrameLayout.LayoutParams(-1, this.D));
        RecyclerView recyclerViewLIZ = C1911460zjR.LIZ(getDitoViewModel().a);
        if (recyclerViewLIZ != null) {
            TimonTransmit.android_view_View_post(recyclerViewLIZ, new Runnable() { // from class: X.08Xe
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2174708Xe.run():void");
                }
            });
        }
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcRateListEmptyView.LJJJJI():void");
    }

    public final void LJJJLIIL(int i) {
        if (this.v.getLayoutParams().height == this.D) {
            return;
        }
        int i2 = this.v.getLayoutParams().height - i;
        View view = this.v;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = Math.max(this.D, i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        this.v.requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.poi56", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcRateListEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            PoiBundle poiBundle = this.B;
            if (poiBundle != null) {
                str = poiBundle.poiId;
            }
            if (Intrinsics.areEqual(strOptString2, str)) {
                TimonTransmit.android_view_View_postDelayed(this, new RunnableC2174908Xg(this.F), 500L);
            }
        }
    }

    public final void LJJJJZI(String str) {
        JSONObject jSONObject;
        Iterator<String> itKeys;
        C2174808Xf c2174808XfLIZJ;
        String strLJFF;
        Object objCreateFailure;
        C944103fo model = getModel();
        HashMap<String, String> map = null;
        if (model != null && (c2174808XfLIZJ = model.LIZJ()) != null && (strLJFF = c2174808XfLIZJ.LJFF()) != null) {
            try {
                objCreateFailure = new JSONObject(strLJFF);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.poi56", "m", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            jSONObject = (JSONObject) objCreateFailure;
        } else {
            jSONObject = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.B;
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("entrance_name", "first_list_page_button");
        eventMapBuilderNewBuilder.appendParam("source_type", 12);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.C);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
                    Result.m1866constructorimpl(eventMapBuilderNewBuilder);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.u.com3.poi56", "m", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcRateListEmptyView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d29bd, this, false);
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.w = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_z_res_0x7f0a8532);
        this.x = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_v_res_0x7f0a852e);
        this.y = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_w_res_0x7f0a852f);
        this.z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_x_res_0x7f0a8530);
        this.A = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_u_res_0x7f0a852d);
        this.C = C167H.LIZJ();
        this.D = (int) C099C.LIZ(context, 180.0f);
        this.F = new ALambdaS835S0100000_4(this, 630);
    }
}
