package com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg;

import X.C0XNL;
import X.C816020Vsz;
import X.InterfaceC815030VrO;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ConfigurableDiggAnimationView extends DiggAnimationView {
    public C816020Vsz e;
    public Drawable f;

    @Override // com.ss.android.ugc.aweme.feed.widget.DiggAnimationView
    public Pair<Float, Float> getAnimateScale() {
        Float fValueOf = Float.valueOf(1.25f);
        return new Pair<>(fValueOf, fValueOf);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.DiggAnimationView
    public Drawable getLogoDrawable() {
        Drawable drawable;
        C816020Vsz c816020Vsz = this.e;
        if (c816020Vsz == null || (drawable = c816020Vsz.LIZIZ) == null) {
            Drawable logoDrawable = super.getLogoDrawable();
            Intrinsics.checkNotNullExpressionValue(logoDrawable, "getLogoDrawable(...)");
            return logoDrawable;
        }
        return drawable;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.DiggAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.com3.dig1.icondigg.ConfigurableDiggAnimationView", "com_ss_android_ugc_aweme_feed_quick_component_digg_icondigg_ConfigurableDiggAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ConfigurableDiggAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.DiggAnimationView
    public final Drawable LIZJ(Aweme aweme, InterfaceC815030VrO interfaceC815030VrO) {
        Drawable drawableLIZJ;
        C816020Vsz c816020Vsz = this.e;
        if ((c816020Vsz == null || (drawableLIZJ = c816020Vsz.LIZ) == null) && (drawableLIZJ = this.f) == null) {
            drawableLIZJ = super.LIZJ(aweme, interfaceC815030VrO);
        }
        this.b = drawableLIZJ;
        Intrinsics.checkNotNull(drawableLIZJ);
        return drawableLIZJ;
    }
}
