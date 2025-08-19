package com.ss.android.ugc.aweme.live.dsl.view;

import X.C0XNL;
import X.C2321491FnE;
import X.C513001sT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class DSLLynxView extends FrameLayout implements GXICustomViewBindData {
    public final C2321491FnE lynxView;

    public boolean com_ss_android_ugc_aweme_live_dsl_view_DSLLynxView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_dsl_view_DSLLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLynxView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        Object objOpt;
        JSONObject jSONObject2;
        Map<String, Object> mapLJII = null;
        if (jSONObject == null) {
            objOpt = null;
        } else {
            try {
                objOpt = jSONObject.opt("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.v.dsl11", "obid", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
            String strOptString = jSONObject2.optString("url");
            Object objOpt2 = jSONObject2.opt("params");
            if (objOpt2 != null) {
                mapLJII = C513001sT.LJII(objOpt2);
            }
            C2321491FnE.LIZ(this.lynxView, strOptString, mapLJII, 0, 4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DSLLynxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_dsl_view_DSLLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DSLLynxView dSLLynxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dSLLynxView.com_ss_android_ugc_aweme_live_dsl_view_DSLLynxView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dSLLynxView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.v.dsl11", "com_ss_android_ugc_aweme_live_dsl_view_DSLLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DSLLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C2321491FnE c2321491FnE = new C2321491FnE(6, context2, LiveLocalLifeViewModel.f11070O);
        this.lynxView = c2321491FnE;
        addView(c2321491FnE);
    }
}
