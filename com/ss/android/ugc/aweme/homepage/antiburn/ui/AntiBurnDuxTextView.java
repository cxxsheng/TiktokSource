package com.ss.android.ugc.aweme.homepage.antiburn.ui;

import X.C0XNL;
import X.C837710Wms;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.antiburn.IAntiBurn;
import com.bytedance.dux.antiburn.MiuiAntiBurnDelegate;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnRemoveManufacturerExp;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AntiBurnDuxTextView extends DuxTextView implements IAntiBurn {
    public final MiuiAntiBurnDelegate i;

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public boolean getScreenAntiBurnEnabled() {
        return this.i.getScreenAntiBurnEnabled();
    }

    @Override // android.view.View, com.bytedance.dux.antiburn.IAntiBurn
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.c = true;
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public void setScreenAntiBurnEnabled(boolean z) {
        this.i.b = z;
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.antiburn.ui.AntiBurnDuxTextView", "com_ss_android_ugc_aweme_homepage_antiburn_ui_AntiBurnDuxTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C837710Wms c837710WmsLIZ = AntiBurnRemoveManufacturerExp.LIZ();
        if (c837710WmsLIZ != null && c837710WmsLIZ.LIZIZ()) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View").getDeclaredField("mScreenAntiBurnEnabled");
                declaredField.setAccessible(true);
                if (Intrinsics.areEqual(declaredField.get(this), Boolean.TRUE)) {
                    declaredField.setBoolean(this, false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.antiburn.ui.AntiBurnDuxTextView", "odra", "java/lang/Exception", ProfileManager.VERSION);
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AntiBurnDuxTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntiBurnDuxTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new MiuiAntiBurnDelegate(this);
    }
}
