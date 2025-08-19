package com.bytedance.bdp.app.onecard.card;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class BdpOneCard extends BdpCard {
    public final Map<String, Object> a;
    public final Activity b;
    public List<NativeComponent> c;
    public CallHostMethodHandler d;

    public final Activity getActivity() {
        return this.b;
    }

    public final CallHostMethodHandler getCallHostMethodHandler() {
        return this.d;
    }

    public final List<NativeComponent> getNativeComponents() {
        return this.c;
    }

    public final Map<String, Object> getObjectStore() {
        return this.a;
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpCard
    public void setCallHostMethodHandler(CallHostMethodHandler callHostMethodHandler) {
        this.d = callHostMethodHandler;
    }

    public final void setNativeComponents(List<NativeComponent> list) {
        this.c = list;
    }

    public BdpOneCard(Context context) {
        super(context);
        this.a = new LinkedHashMap();
        if (context instanceof Activity) {
            this.b = (Activity) context;
        }
        this.c = new ArrayList();
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpCard, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.car.BdpOneCard", "com_bytedance_bdp_app_onecard_card_BdpOneCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpCard
    public final void config(String str, Object obj) {
        this.a.put(str, obj);
    }

    @Override // com.bytedance.bdp.app.onecard.card.BdpCard
    public final void load(String str, BdpCardLoadCallback bdpCardLoadCallback) {
        ((BdpOneCardService) BdpManager.getInst().getService(BdpOneCardService.class)).load(this, str, bdpCardLoadCallback);
    }
}
