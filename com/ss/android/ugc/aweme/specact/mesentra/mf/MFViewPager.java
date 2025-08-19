package com.ss.android.ugc.aweme.specact.mesentra.mf;

import X.C0B97;
import X.C0XNL;
import X.C21288518Cq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MFViewPager extends ViewPager {
    public C0B97 a;
    public Float b;
    public boolean c;
    public final Lazy d;

    public final boolean getDisableDispatch() {
        return this.c;
    }

    private final int getScreenWidth() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void setDisableDispatch(boolean z) {
        this.c = z;
    }

    public final void setDispatchEnable(boolean z) {
        this.c = z;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (C21288518Cq.LIZ().LIZ()) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.mf.MFViewPager", "com_ss_android_ugc_aweme_specact_mesentra_mf_MFViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        float fFloatValue;
        int count;
        float screenWidth;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.b == null) {
                            this.b = Float.valueOf(motionEvent.getX());
                        }
                        Float f = this.b;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        float x = fFloatValue - motionEvent.getX();
                        float fAbs = Math.abs(x);
                        if (fAbs > 20.0f) {
                            int currentItem = getCurrentItem();
                            if (x <= 0.0f) {
                                currentItem--;
                            }
                            if (currentItem >= 0) {
                                int i = currentItem + 1;
                                PagerAdapter adapter = getAdapter();
                                if (adapter != null) {
                                    count = adapter.getCount();
                                } else {
                                    count = UserPublishActiveness.INVALID_VALUE;
                                }
                                if (i < count) {
                                    if (x > 0.0f) {
                                        screenWidth = fAbs / getScreenWidth();
                                    } else {
                                        screenWidth = 1 - (fAbs / getScreenWidth());
                                    }
                                    C0B97 c0b97 = this.a;
                                    if (c0b97 != null) {
                                        c0b97.e1(x, screenWidth, currentItem);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.b = null;
                    setDispatchEnable(false);
                }
            } else {
                setDispatchEnable(true);
                this.b = Float.valueOf(motionEvent.getX());
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.mf.MFViewPager", "com_ss_android_ugc_aweme_specact_mesentra_mf_MFViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(context, 331));
    }
}
