package com.ss.android.ugc.aweme.poi.player.ui;

import X.C0G00;
import X.C0XNL;
import X.C1918040zu3;
import X.C1918060zu5;
import X.C1GFB;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class PoiInnerLynxView extends FrameLayout {
    public IPoiLynxKitDelegate a;
    public JsonObject b;
    public JsonObject c;

    public final void LIZJ() {
        Context baseContext;
        Activity activity;
        ContextWrapper contextWrapper;
        View viewRealView;
        Context context = getContext();
        View viewRealView2 = null;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            Context context2 = getContext();
            if ((context2 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof Activity) || (activity = (Activity) baseContext) == null) {
                return;
            }
        }
        int i = C1918040zu3.LIZ;
        CubeConfig cubeConfigLIZ = C1918040zu3.LIZ(activity, "poi_inner_detail");
        C1918060zu5.LIZ(cubeConfigLIZ, AFLambdaS395S0000000_37.get$arr$(90));
        C1918060zu5.LIZIZ(cubeConfigLIZ, AFLambdaS410S0000000_50.get$arr$(77));
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = Cube.LIZLLL(cubeConfigLIZ, null, System.currentTimeMillis());
        this.a = iPoiLynxKitDelegateLIZLLL;
        if (iPoiLynxKitDelegateLIZLLL == null || (viewRealView = iPoiLynxKitDelegateLIZLLL.realView()) == null || viewRealView.getParent() == null) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a;
            if (iPoiLynxKitDelegate != null) {
                viewRealView2 = iPoiLynxKitDelegate.realView();
            }
            addView(viewRealView2, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public final Map<String, Object> LIZIZ(String str) {
        String string;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        JsonObject jsonObject = this.b;
        if (jsonObject == null || (string = jsonObject.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("track_data", string);
        JsonObject jsonObject2 = this.c;
        if (jsonObject2 != null && (string2 = jsonObject2.toString()) != null) {
            str2 = string2;
        }
        linkedHashMap.put("extra_params", str2);
        return linkedHashMap;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.PoiInnerLynxView", "com_ss_android_ugc_aweme_poi_player_ui_PoiInnerLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0G00 c0g00) {
        JsonObject jsonObjectLIZ;
        String asString;
        String asString2;
        CubeContext cubeContext;
        if (c0g00 == null || (jsonObjectLIZ = c0g00.LIZ()) == null) {
            return;
        }
        DelegateStatus delegateStatusLIZ = null;
        if (jsonObjectLIZ.has("lynx_url") && (asString = jsonObjectLIZ.get("lynx_url").getAsString()) != null && !StringsKt__StringsKt.isBlank(asString)) {
            C1GFB c1gfb = C1GFB.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfb.getClass();
            CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, asString);
            if (jsonObjectLIZ.has("raw_data")) {
                asString2 = jsonObjectLIZ.get("raw_data").getAsString();
            } else {
                asString2 = null;
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a;
            if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
                delegateStatusLIZ = cubeContext.LIZ();
            }
            if (delegateStatusLIZ == DelegateStatus.SUCCESS) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.a;
                if (iPoiLynxKitDelegate2 != null) {
                    IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate2, cubeInternalSchemaModelLIZLLL, LIZIZ(asString2), null, 4, null);
                    return;
                }
                return;
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.a;
            if (iPoiLynxKitDelegate3 == null) {
                return;
            }
            iPoiLynxKitDelegate3.load(cubeInternalSchemaModelLIZLLL, new ALambdaS162S1100000_37(this, asString2, 22));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiInnerLynxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
