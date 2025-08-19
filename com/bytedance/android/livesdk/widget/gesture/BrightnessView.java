package com.bytedance.android.livesdk.widget.gesture;

import X.C0XNL;
import X.InterfaceC1875307Ga;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BrightnessView extends IndicatorView implements InterfaceC1875307Ga {
    public final int[] i;
    public Window j;
    public IRoom k;
    public DataCenter l;

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMaxValue() {
        return 1.0f;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMinValue() {
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public int[] getIconArray() {
        return this.i;
    }

    private final Float getGestureCacheValue() {
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            return (Float) dataCenter.get("data_gesture_brightness_value", (String) Float.valueOf(-1.0f));
        }
        return null;
    }

    private final Float getSystemCacheValue() {
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            return (Float) dataCenter.get("data_system_brightness_value", (String) Float.valueOf(-1.0f));
        }
        return null;
    }

    @Override // X.C07GZ
    public final void LIZJ() {
        try {
            Window window = this.j;
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.screenBrightness = -1.0f;
                window.setAttributes(attributes);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ges.bri2", "unbiwi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.j = null;
    }

    private final int getSystemMaxBrightnessRaw() {
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            return 255;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges.bri2", "gsysmaxbrira", "java/lang/Exception", ProfileManager.VERSION);
            return 255;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r8 = this;
            super.LJIIIZ()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r8.l
            java.lang.String r4 = "data_gesture_brightness_room_id"
            r5 = 0
            r6 = -1
            if (r1 == 0) goto L34
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Object r3 = r1.get(r4, r0)
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L35
            long r1 = r3.longValue()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L35
        L20:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.l
            if (r2 == 0) goto L33
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.k
            if (r0 == 0) goto L30
            long r0 = r0.getId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L30:
            r2.lambda$put$1(r4, r5)
        L33:
            return
        L34:
            r3 = r5
        L35:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.k
            if (r0 == 0) goto L48
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L41:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L33
            goto L20
        L48:
            r0 = r5
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.BrightnessView.LJIIIZ():void");
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getSystemValue() {
        float minValue;
        WindowManager.LayoutParams attributes;
        Window window = this.j;
        if (window != null && (attributes = window.getAttributes()) != null) {
            minValue = attributes.screenBrightness;
        } else {
            minValue = getMinValue();
        }
        boolean z = true;
        if (minValue == -1.0f) {
            try {
                int i = Settings.System.getInt(getContext().getContentResolver(), "screen_brightness");
                int systemMaxBrightnessRaw = getSystemMaxBrightnessRaw();
                if (Math.abs(i) >= systemMaxBrightnessRaw) {
                    systemMaxBrightnessRaw = 1024;
                }
                minValue = i / systemMaxBrightnessRaw;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.w.ges.bri2", "gsysva", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        StringBuilder sb = new StringBuilder("getSystemValue, window is null=");
        if (this.j != null) {
            z = false;
        }
        sb.append(z);
        sb.append(", value=");
        sb.append(minValue);
        Logger.d("BrightnessView", sb.toString());
        return minValue;
    }

    @Override // X.C07GY
    public final void LJFF(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.k = room;
    }

    @Override // X.C07GY
    public final void LJI(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.l = dataCenter;
    }

    @Override // X.C07GZ
    public final void LJII(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.j = window;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public final boolean LJIIIIZZ(float f) {
        if (super.LJIIIIZZ(f)) {
            DataCenter dataCenter = this.l;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_gesture_brightness_value", Float.valueOf(f));
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ges.bri2", "com_bytedance_android_livesdk_widget_gesture_BrightnessView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public void setValue(float f) {
        try {
            Window window = this.j;
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.screenBrightness = f;
                window.setAttributes(attributes);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ges.bri2", "seva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LJIIJ(f);
        LJIIJJI(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessView(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0, 8);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.i = new int[]{R.drawable.__res_0x7f0865d8, R.drawable.__res_0x7f0865d7, R.drawable.__res_0x7f0865d6, R.drawable.__res_0x7f0865d5, R.drawable.__res_0x7f0865d4, R.drawable.__res_0x7f0865d3, R.drawable.__res_0x7f0865d2, R.drawable.__res_0x7f0865d1};
    }
}
