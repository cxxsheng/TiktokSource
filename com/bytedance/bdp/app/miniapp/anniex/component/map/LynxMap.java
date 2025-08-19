package com.bytedance.bdp.app.miniapp.anniex.component.map;

import X.C0XNL;
import X.C1792360wdL;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.component.nativeview.map.MapModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxMap extends Map {
    @Override // com.tt.miniapp.component.nativeview.map.Map
    public final void update(MapModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.com3.map.LynxMap", "com_bytedance_bdp_app_miniapp_anniex_component_map_LynxMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxMap(Context context, C1792360wdL mComponent) {
        super(context, null, mComponent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mComponent, "mComponent");
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public final void initView(MapModel model, Context context) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        BdpPool.postMain(new ALambdaS866S0100000_35(this, 85));
    }
}
