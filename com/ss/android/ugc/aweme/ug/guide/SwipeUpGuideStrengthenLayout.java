package com.ss.android.ugc.aweme.ug.guide;

import X.C08KA;
import X.C0XNL;
import X.InterfaceC1965107g6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SwipeUpGuideStrengthenLayout extends RelativeLayout {
    public float a;
    public float b;
    public float c;
    public float d;
    public InterfaceC1965107g6 e;
    public final float f;
    public float g;
    public float h;
    public final int i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeUpGuideStrengthenLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C08KA getClickListener() {
        return null;
    }

    public final void setClickListener(C08KA c08ka) {
    }

    public final float getAbsDisAmount() {
        return this.h;
    }

    public final float getDensity() {
        return this.f;
    }

    public final float getDisAmount() {
        return this.g;
    }

    public final float getPreviousX() {
        return this.d;
    }

    public final float getPreviousY() {
        return this.c;
    }

    public final int getTouchSlop() {
        return this.i;
    }

    public final InterfaceC1965107g6 getViewPager() {
        return this.e;
    }

    public final float getXDown() {
        return this.b;
    }

    public final float getYDown() {
        return this.a;
    }

    public final void setAbsDisAmount(float f) {
        this.h = f;
    }

    public final void setDisAmount(float f) {
        this.g = f;
    }

    public final void setPreviousX(float f) {
        this.d = f;
    }

    public final void setPreviousY(float f) {
        this.c = f;
    }

    public final void setViewPager(InterfaceC1965107g6 interfaceC1965107g6) {
        this.e = interfaceC1965107g6;
    }

    public final void setXDown(float f) {
        this.b = f;
    }

    public final void setYDown(float f) {
        this.a = f;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1965107g6 interfaceC1965107g6;
        InterfaceC1965107g6 interfaceC1965107g62;
        InterfaceC1965107g6 interfaceC1965107g63;
        InterfaceC1965107g6 interfaceC1965107g64;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (interfaceC1965107g63 = this.e) != null && interfaceC1965107g63.LIZJ() && (interfaceC1965107g64 = this.e) != null) {
                            interfaceC1965107g64.LJ();
                        }
                    } else {
                        float y = motionEvent.getY() - this.c;
                        float x = motionEvent.getX() - this.d;
                        this.c = motionEvent.getY();
                        this.d = motionEvent.getX();
                        if (y < 0.0f || this.g < 0.0f) {
                            InterfaceC1965107g6 interfaceC1965107g65 = this.e;
                            if (interfaceC1965107g65 != null && !interfaceC1965107g65.LIZJ() && (interfaceC1965107g62 = this.e) != null) {
                                interfaceC1965107g62.LIZLLL();
                            }
                            InterfaceC1965107g6 interfaceC1965107g66 = this.e;
                            if (interfaceC1965107g66 != null) {
                                interfaceC1965107g66.LIZIZ(y);
                            }
                            this.g += y;
                        }
                        this.h += (float) Math.sqrt((y * y) + (x * x));
                    }
                } else {
                    InterfaceC1965107g6 interfaceC1965107g67 = this.e;
                    if (interfaceC1965107g67 != null && interfaceC1965107g67.LIZJ() && (interfaceC1965107g6 = this.e) != null) {
                        interfaceC1965107g6.LJ();
                    }
                    this.a = 0.0f;
                    this.b = 0.0f;
                    this.g = 0.0f;
                    this.h = 0.0f;
                }
            } else {
                this.a = motionEvent.getY();
                float x2 = motionEvent.getX();
                this.b = x2;
                this.c = this.a;
                this.d = x2;
                InterfaceC1965107g6 interfaceC1965107g68 = this.e;
                if (interfaceC1965107g68 != null) {
                    interfaceC1965107g68.LIZLLL();
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.gu.SwipeUpGuideStrengthenLayout", "com_ss_android_ugc_aweme_ug_guide_SwipeUpGuideStrengthenLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwipeUpGuideStrengthenLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.f = context.getResources().getDisplayMetrics().density;
        this.i = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }
}
