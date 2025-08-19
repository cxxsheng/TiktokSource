package com.bytedance.bdp.serviceapi.hostimpl.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class BdpAnimationView extends AppCompatImageView implements BdpAnimatable {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public boolean com_bytedance_bdp_serviceapi_hostimpl_ui_BdpAnimationView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract BdpAnimationConfig getConfig();

    public abstract int getRepeatCount();

    public abstract int getRepeatMode();

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_bdp_serviceapi_hostimpl_ui_BdpAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void setConfig(BdpAnimationConfig bdpAnimationConfig);

    public abstract void setRepeatCount(int i);

    public abstract void setRepeatMode(int i);

    public abstract void updateBitmap(String str, Bitmap bitmap);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpAnimationView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_bdp_serviceapi_hostimpl_ui_BdpAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BdpAnimationView bdpAnimationView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bdpAnimationView.com_bytedance_bdp_serviceapi_hostimpl_ui_BdpAnimationView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bdpAnimationView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ui.BdpAnimationView", "com_bytedance_bdp_serviceapi_hostimpl_ui_BdpAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
