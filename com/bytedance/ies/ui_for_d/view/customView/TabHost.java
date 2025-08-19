package com.bytedance.ies.ui_for_d.view.customView;

import X.C05HH;
import X.C0RKK;
import X.C0RKL;
import X.C0XNL;
import X.C706780RhB;
import Y.AUListenerS201S0100000_16;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.view.customView.TabHost;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class TabHost extends FrameLayout implements View.OnTouchListener {
    public int a;
    public boolean b;
    public List<Integer> c;
    public Scroller d;
    public LinearLayout e;
    public GestureDetector f;
    public C0RKL g;
    public C0RKK h;
    public int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f7818m;
    public View n;
    public final int o;
    public final int p;
    public int q;
    public int r;

    public int getCurrentIndex() {
        return this.a;
    }

    public int getTabCount() {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            return 0;
        }
        return linearLayout.getChildCount();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
    }

    public void setOnIndexChangedListener(C0RKL c0rkl) {
        this.g = c0rkl;
    }

    public void setScrollEnabled(boolean z) {
        this.b = z;
    }

    public void setTouchEventWrapper(C0RKK c0rkk) {
        this.h = c0rkk;
    }

    public void setStartMargin(int i) {
        this.r = i;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && (linearLayout instanceof ScrollableLinearLayout)) {
            ((ScrollableLinearLayout) linearLayout).a = i;
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.tab24", "com_bytedance_ies_ui_for_d_view_customView_TabHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = true;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061612);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061613);
        this.q = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.c = new ArrayList();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.d = new Scroller(getContext());
        this.f = new GestureDetector(getContext(), new GestureDetector.OnGestureListener() { // from class: X.0RKI
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                TabHost tabHost = this.a;
                if (!tabHost.equals(tabHost.n)) {
                    TabHost tabHost2 = this.a;
                    if (!tabHost2.e.equals(tabHost2.n)) {
                        TabHost tabHost3 = this.a;
                        tabHost3.LIZ(tabHost3.i, true);
                        return false;
                    }
                    return false;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (!tabHost.b) {
                    return false;
                }
                if (f2 < 20.0f) {
                    f2 = 20.0f;
                }
                tabHost.e.scrollBy((int) ((f * 20.0f) / f2), 0);
                this.a.invalidate();
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                TabHost tabHost = this.a;
                if (tabHost.b && f2 < 20.0f) {
                    Scroller scroller = tabHost.d;
                    scroller.fling(scroller.getFinalX(), this.a.d.getFinalY(), (int) f2, 0, LivePhotoEditExperiments.DEFAULT, (int) f, 0, this.a.getHeight());
                }
                return false;
            }
        });
    }

    public final void LIZ(int i, boolean z) {
        C0RKL c0rkl;
        LIZIZ(this.a, this.p);
        LIZIZ(i, this.o);
        if (this.a != i && (c0rkl = this.g) != null && z) {
            c0rkl.LIZ(i, true);
        }
        this.a = i;
        if (!((ArrayList) this.c).isEmpty() && i >= 0 && i < ((ArrayList) this.c).size()) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.e.getScrollX(), ((Integer) ((ArrayList) this.c).get(i)).intValue() - ((Integer) ((ArrayList) this.c).get(0)).intValue());
            valueAnimatorOfInt.setDuration(150L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS201S0100000_16(this, 7));
            valueAnimatorOfInt.start();
        }
    }

    public final void LIZIZ(int i, int i2) {
        View childAt;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || (childAt = linearLayout.getChildAt(i)) == null) {
            return;
        }
        int i3 = 0;
        if (childAt instanceof C05HH) {
            C05HH c05hh = (C05HH) childAt;
            c05hh.setTextColor(i2);
            int iAlpha = Color.alpha(i2);
            TextView textView = c05hh.getTextView();
            if (textView == null) {
                return;
            }
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            int length = compoundDrawables.length;
            while (i3 < length) {
                Drawable drawable = compoundDrawables[i3];
                if (drawable == null) {
                    return;
                }
                drawable.setAlpha(iAlpha);
                i3++;
            }
            return;
        }
        if (childAt instanceof TextView) {
            TextView textView2 = (TextView) childAt;
            textView2.setTextColor(i2);
            int iAlpha2 = Color.alpha(i2);
            Drawable[] compoundDrawables2 = textView2.getCompoundDrawables();
            int length2 = compoundDrawables2.length;
            while (i3 < length2) {
                Drawable drawable2 = compoundDrawables2[i3];
                if (drawable2 == null) {
                    return;
                }
                drawable2.setAlpha(iAlpha2);
                i3++;
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i;
        boolean z2;
        int i2 = 0;
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.j = motionEvent.getX();
            this.l = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            LinearLayout linearLayout = this.e;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.e.getChildAt(i3);
                        if (childAt != null) {
                            if (x < (childAt.getRight() + this.r) - this.e.getScrollX() && x > (childAt.getLeft() + this.r) - this.e.getScrollX() && y < childAt.getBottom() && y > childAt.getTop()) {
                                this.i = i3;
                                this.n = childAt;
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    } else {
                        this.n = this.e;
                        break;
                    }
                }
            }
        }
        C0RKK c0rkk = this.h;
        if (c0rkk != null) {
            c0rkk.onWrapTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float x2 = motionEvent.getX() - this.j;
                float y2 = motionEvent.getY() - this.l;
                if (Math.abs(x2) > this.q && Math.abs(x2) > Math.abs(y2)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.k = motionEvent.getX();
            this.f7818m = motionEvent.getY();
            if (Math.abs(this.k - this.j) >= this.q * 2 && Math.abs(this.f7818m - this.l) <= C706780RhB.LIZ(getContext()) / 4) {
                Context context = getContext();
                if (context != null && context.getResources().getConfiguration().getLayoutDirection() == 1) {
                    if (this.j < this.k) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    float scrollX = this.e.getScrollX() + ((Integer) ((ArrayList) this.c).get(0)).intValue();
                    int size = ((ArrayList) this.c).size();
                    if (z2) {
                        i = 0;
                        while (i2 < size) {
                            if (((Integer) ((ArrayList) this.c).get(i2)).intValue() < scrollX) {
                                break;
                            }
                            i = i2;
                            i2++;
                        }
                        i2 = i;
                        LIZ(i2, true);
                    } else {
                        i = 0;
                        i2 = size - 1;
                        while (i2 >= 0) {
                            if (((Integer) ((ArrayList) this.c).get(i2)).intValue() >= scrollX) {
                                break;
                            }
                            i = i2;
                            i2--;
                        }
                        i2 = i;
                        LIZ(i2, true);
                    }
                } else {
                    if (this.j < this.k) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float scrollX2 = this.e.getScrollX();
                    if (!((ArrayList) this.c).isEmpty()) {
                        float fIntValue = scrollX2 + ((Integer) ((ArrayList) this.c).get(0)).intValue();
                        int size2 = ((ArrayList) this.c).size();
                        if (z) {
                            i = 0;
                            i2 = size2 - 1;
                            while (i2 >= 0) {
                                if (((Integer) ((ArrayList) this.c).get(i2)).intValue() < fIntValue) {
                                    break;
                                }
                                i = i2;
                                i2--;
                            }
                            i2 = i;
                        } else {
                            i = 0;
                            while (i2 < size2) {
                                if (((Integer) ((ArrayList) this.c).get(i2)).intValue() >= fIntValue) {
                                    break;
                                }
                                i = i2;
                                i2++;
                            }
                            i2 = i;
                        }
                    }
                    LIZ(i2, true);
                }
            } else {
                LIZ(this.a, true);
            }
        }
        return this.f.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.customView.TabHost.onLayout(boolean, int, int, int, int):void");
    }
}
