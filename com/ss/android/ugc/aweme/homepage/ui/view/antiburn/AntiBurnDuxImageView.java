package com.ss.android.ugc.aweme.homepage.ui.view.antiburn;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.antiburn.IAntiBurn;
import com.bytedance.dux.antiburn.MiuiAntiBurnDelegate;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AntiBurnDuxImageView extends DuxImageView implements IAntiBurn {
    public final MiuiAntiBurnDelegate c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AntiBurnDuxImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public boolean getScreenAntiBurnEnabled() {
        return this.c.getScreenAntiBurnEnabled();
    }

    @Override // android.widget.ImageView, android.view.View, com.bytedance.dux.antiburn.IAntiBurn
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.c = true;
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public void setScreenAntiBurnEnabled(boolean z) {
        this.c.b = z;
    }

    @Override // com.bytedance.dux.image.DuxImageView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.antiburn.AntiBurnDuxImageView", "com_ss_android_ugc_aweme_homepage_ui_view_antiburn_AntiBurnDuxImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
        if (iHomepageServiceLJII != null && iHomepageServiceLJII.LJJIIJZLJL()) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View").getDeclaredField("mScreenAntiBurnEnabled");
                declaredField.setAccessible(true);
                if (Intrinsics.areEqual(declaredField.get(this), Boolean.TRUE)) {
                    declaredField.setBoolean(this, false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.antiburn.AntiBurnDuxImageView", "odra", "java/lang/Exception", ProfileManager.VERSION);
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntiBurnDuxImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new MiuiAntiBurnDelegate(this);
    }

    public /* synthetic */ AntiBurnDuxImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
