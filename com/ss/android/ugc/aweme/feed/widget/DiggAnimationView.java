package com.ss.android.ugc.aweme.feed.widget;

import X.C0W45;
import X.C0XNL;
import X.C1006503ps;
import X.C1ERC;
import X.C795400V1z;
import X.C816030Vt0;
import X.InterfaceC815030VrO;
import X.InterfaceC880280YYl;
import X.RunnableC2280371E7k;
import Y.AObjectS106S0000000_11;
import Y.AObjectS143S0000000_53;
import Y.AObjectS191S0200000_19;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.LruCache;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.festival.common.FestivalResHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;

/* loaded from: classes13.dex */
public class DiggAnimationView extends AppCompatImageView {
    public static final /* synthetic */ int d = 0;
    public C1ERC a;
    public Drawable b;
    public final C816030Vt0 c;

    public Pair<Float, Float> getAnimateScale() {
        return (Pair) AwemePaasTargetUtilsKt.call(new AObjectS106S0000000_11(0));
    }

    public final void LJIIIIZZ() {
        animate().scaleY(0.0f).scaleX(0.0f).setDuration(120L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new RunnableC2280371E7k(this, (String) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(1)))).start();
    }

    public Drawable getLogoDrawable() {
        Drawable drawable;
        if (C0W45.LIZLLL()) {
            LruCache<String, Drawable> lruCache = FestivalResHandler.LIZ;
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084217);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084217);
        }
        return (Drawable) AwemePaasTargetUtilsKt.call(new AObjectS191S0200000_19(drawable, this, 5));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Vt0] */
    public DiggAnimationView(Context context) {
        super(context);
        this.b = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0841eb);
        this.c = new InterfaceC880280YYl() { // from class: X.0Vt0
            @Override // X.InterfaceC880280YYl
            public final void onAnimationEnd() {
                DiggAnimationView diggAnimationView = this.LIZ;
                diggAnimationView.setScaleX(1.0f);
                diggAnimationView.setScaleY(1.0f);
                diggAnimationView.setImageAlpha(254);
                diggAnimationView.setImageDrawable(this.LIZ.b);
            }
        };
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.DiggAnimationView", "com_ss_android_ugc_aweme_feed_widget_DiggAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Vt0] */
    public DiggAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0841eb);
        this.c = new InterfaceC880280YYl() { // from class: X.0Vt0
            @Override // X.InterfaceC880280YYl
            public final void onAnimationEnd() {
                DiggAnimationView diggAnimationView = this.LIZ;
                diggAnimationView.setScaleX(1.0f);
                diggAnimationView.setScaleY(1.0f);
                diggAnimationView.setImageAlpha(254);
                diggAnimationView.setImageDrawable(this.LIZ.b);
            }
        };
    }

    public Drawable LIZJ(Aweme aweme, InterfaceC815030VrO interfaceC815030VrO) {
        Drawable drawableLIZ;
        if (interfaceC815030VrO == null) {
            drawableLIZ = C795400V1z.LIZ(getContext(), aweme);
        } else {
            drawableLIZ = interfaceC815030VrO.LIZ(getContext(), aweme);
        }
        this.b = drawableLIZ;
        return drawableLIZ;
    }

    public void LJ(View view, boolean z) {
        Boolean bool = (Boolean) getTag(R.id.x_a_res_0x7f0a9eaa);
        if (bool != null && bool.booleanValue()) {
            C1006503ps.LIZ(view);
            return;
        }
        if (z) {
            C1006503ps.LIZ(view);
        } else if (!isSelected()) {
            LJIIIIZZ();
        } else {
            C1006503ps.LIZ(view);
        }
    }
}
