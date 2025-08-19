package com.ss.android.ugc.aweme.poi.ugc.component;

import X.C041T;
import X.C0XNL;
import X.C1002310c54;
import X.C2175108Xi;
import X.C947403gL;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiUgcJumpPoiRate extends BaseDitoView<C947403gL> {
    public Map<Integer, View> v;
    public PoiBundle w;
    public boolean x;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        HashMap<String, String> map;
        super.LJJIL();
        if (!this.x) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            PoiBundle poiBundle = this.w;
            if (poiBundle != null) {
                map = poiBundle.ugcMobParams;
            } else {
                map = null;
            }
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("show_related_poi_comment_bottom_btn", mapBuilder);
            this.x = true;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String strLIZ;
        C947403gL model;
        C2175108Xi c2175108XiLIZJ;
        String strLIZ2;
        C2175108Xi c2175108XiLIZJ2;
        super.LJJJJI();
        C947403gL model2 = getModel();
        if (model2 != null && (c2175108XiLIZJ2 = model2.LIZJ()) != null) {
            strLIZ = c2175108XiLIZJ2.LIZ();
        } else {
            strLIZ = null;
        }
        if (C041T.LIZ(strLIZ) && (model = getModel()) != null && (c2175108XiLIZJ = model.LIZJ()) != null && (strLIZ2 = c2175108XiLIZJ.LIZ()) != null) {
            ((TextView) LJJJJZI(R.id.nvz)).setText(strLIZ2);
        }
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
        this.w = poiBundle;
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d29ba, this, false));
        LJJJJZI(R.id.nvz).setBackground(DrawableDslKt.shapeDrawable(new ALambdaS891S0100000_7(this, 537)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.nvz), new ACListenerS42S0100000_4(this, 468));
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.v).get(Integer.valueOf(R.id.nvz));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nvz);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(R.id.nvz), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.PoiUgcJumpPoiRate", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcJumpPoiRate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcJumpPoiRate(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
