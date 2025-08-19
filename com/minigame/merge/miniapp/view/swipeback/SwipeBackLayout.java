package com.minigame.merge.miniapp.view.swipeback;

import X.ActivityC489520J1n;
import X.C0J9U;
import X.C0XNL;
import X.C2281191EAo;
import X.C2281201EAp;
import X.InterfaceC2266281DgN;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class SwipeBackLayout extends FrameLayout {
    public float a;
    public C2281191EAo b;
    public float c;
    public float d;
    public FragmentActivity e;
    public View f;
    public Drawable g;
    public Drawable h;
    public final Rect i;
    public int j;
    public volatile boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f8320m;
    public EdgeLevel n;
    public boolean o;
    public boolean p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2266281DgN f8321t;

    public enum EdgeLevel {
        MAX,
        MIN,
        MED
    }

    public EdgeLevel getEdgeLevel() {
        return this.n;
    }

    @Override // android.view.View
    public final void computeScroll() {
        float f = 1.0f - this.c;
        this.d = f;
        if (f >= 0.0f) {
            C2281191EAo c2281191EAo = this.b;
            if (c2281191EAo.LIZ == 2) {
                boolean zComputeScrollOffset = c2281191EAo.LJIILLIIL.computeScrollOffset();
                int currX = c2281191EAo.LJIILLIIL.getCurrX();
                int currY = c2281191EAo.LJIILLIIL.getCurrY();
                int left = currX - c2281191EAo.LJIJ.getLeft();
                int top = currY - c2281191EAo.LJIJ.getTop();
                if (left != 0) {
                    ViewCompat.offsetLeftAndRight(c2281191EAo.LJIJ, left);
                }
                if (top != 0) {
                    ViewCompat.offsetTopAndBottom(c2281191EAo.LJIJ, top);
                }
                if (left != 0 || top != 0) {
                    c2281191EAo.LJIIZILJ.LIZJ(currX);
                }
                if (zComputeScrollOffset) {
                    if (currX == c2281191EAo.LJIILLIIL.getFinalX() && currY == c2281191EAo.LJIILLIIL.getFinalY()) {
                        c2281191EAo.LJIILLIIL.abortAnimation();
                        TimonTransmit.android_view_View_post(c2281191EAo.LJIJJ, c2281191EAo.LJIL);
                    }
                } else {
                    TimonTransmit.android_view_View_post(c2281191EAo.LJIJJ, c2281191EAo.LJIL);
                }
            }
            if (c2281191EAo.LIZ == 2) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
    }

    private void setContentView(View view) {
        this.f = view;
    }

    public void setOnSwipeBackListener(InterfaceC2266281DgN interfaceC2266281DgN) {
        this.f8321t = interfaceC2266281DgN;
    }

    public void setEdgeLevel(int i) {
        LIZJ(i, null);
    }

    public void setEdgeLevel(EdgeLevel edgeLevel) {
        this.n = edgeLevel;
        LIZJ(0, edgeLevel);
    }

    public void setEdgeOrientation(int i) {
        this.j = i;
        this.b.LJIILL = i;
        if (i == 2 || i == 3) {
            LIZIZ(R.drawable.__res_0x7f084865, 2);
        }
    }

    public void setScrollThresHold(float f) {
        if (f < 1.0f && f > 0.0f) {
            this.a = f;
            return;
        }
        throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        this.e = fragmentActivity;
        this.p = fragmentActivity instanceof ActivityC489520J1n;
        TypedArray typedArrayObtainStyledAttributes = fragmentActivity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(resourceId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        viewGroup.addView(this);
    }

    public void setEnableGesture(boolean z) {
        if (this.k == z) {
            return;
        }
        AppBrandLogger.d("SwipeBackLayout", "setEnableGesture", Boolean.valueOf(z));
        this.k = z;
        if (z) {
            FragmentActivity fragmentActivity = this.e;
            if (fragmentActivity instanceof ActivityC489520J1n) {
                fragmentActivity.getClass();
                return;
            }
            return;
        }
        this.q = 0;
        if (getBackground() == null) {
            return;
        }
        C0J9U.LIZJ(new Runnable() { // from class: X.1EAN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setBackground(null);
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeBackLayout(Context context) {
        super(context, null, 0);
        boolean z = false;
        this.a = 0.25f;
        this.i = new Rect();
        this.k = true;
        this.p = false;
        this.q = 0;
        this.r = 0.0f;
        this.s = 0.0f;
        this.f8320m = context;
        this.b = new C2281191EAo(getContext(), this, new C2281201EAp(this));
        if (HostAppInfoUtil.getHostApplication() != null && ResUtils.getResources().getConfiguration().getLayoutDirection() == 1) {
            z = true;
        }
        if (!z) {
            LIZIZ(R.drawable.__res_0x7f084864, 1);
            setEdgeOrientation(1);
        } else {
            LIZIZ(R.drawable.__res_0x7f084864, 2);
            setEdgeOrientation(2);
        }
        setEdgeLevel(EdgeLevel.MIN);
        setBackground(null);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = true;
        try {
            if (this.k && (!this.p || getBackground() != null)) {
                if (motionEvent.getAction() == 1) {
                    this.s = motionEvent.getY() - this.r;
                }
                this.b.LJIIIIZZ(motionEvent);
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.swipeback.SwipeBackLayout", "com_minigame_merge_miniapp_view_swipeback_SwipeBackLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.v.swipeback.SwipeBackLayout", "com_minigame_merge_miniapp_view_swipeback_SwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.view.swipeback.SwipeBackLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZIZ(int i, int i2) {
        Drawable drawable = ResUtils.getDrawable(i);
        if ((i2 & 1) != 0) {
            this.g = drawable;
        } else if ((i2 & 2) != 0) {
            this.h = drawable;
        }
        invalidate();
    }

    public final void LIZJ(int i, EdgeLevel edgeLevel) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.f8320m.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        if (i != 0) {
            this.b.LJIILJJIL = i;
            return;
        }
        if (edgeLevel == EdgeLevel.MAX) {
            this.b.LJIILJJIL = displayMetrics.widthPixels;
        } else if (edgeLevel == EdgeLevel.MED) {
            this.b.LJIILJJIL = displayMetrics.widthPixels / 2;
        } else {
            if (edgeLevel != EdgeLevel.MIN) {
                return;
            }
            this.b.LJIILJJIL = (int) ((displayMetrics.density * 60.0f) + 0.5f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.f) {
            z = true;
        } else {
            z = false;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        if (z && this.d > 0.0f && this.b.LIZ != 0) {
            Rect rect = this.i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
            int i = this.l;
            if ((i & 1) != 0) {
                Drawable drawable = this.g;
                drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
                this.g.setAlpha((int) (this.d * 255.0f));
                this.g.draw(canvas);
            } else if ((i & 2) != 0) {
                Drawable drawable2 = this.h;
                int i2 = rect.right;
                drawable2.setBounds(i2, rect.top, drawable2.getIntrinsicWidth() + i2, rect.bottom);
                this.h.setAlpha((int) (this.d * 255.0f));
                this.h.draw(canvas);
            }
            int i3 = ((int) (this.d * 153.0f)) << 24;
            int i4 = this.l;
            if ((i4 & 1) != 0) {
                canvas.clipRect(0, 0, view.getLeft(), getHeight());
            } else if ((i4 & 2) != 0) {
                canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
            }
            canvas.drawColor(i3);
        }
        return zDrawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childCount = getChildCount();
        int i10 = i3 - i;
        int i11 = i4 - i2;
        for (int i12 = 0; i12 < childCount; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 8388659;
                }
                int i14 = i13 & 112;
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, getLayoutDirection()) & 7;
                if (absoluteGravity != 1) {
                    if (absoluteGravity != 5) {
                        i5 = layoutParams.leftMargin;
                        i6 = this.q;
                    } else {
                        i5 = (i10 - measuredWidth) - layoutParams.rightMargin;
                        i6 = this.q;
                    }
                } else {
                    i5 = (((i10 - measuredWidth) / 2) + layoutParams.leftMargin) - layoutParams.rightMargin;
                    i6 = this.q;
                }
                int i15 = i5 + i6;
                if (i14 != 16) {
                    if (i14 == 48 || i14 != 80) {
                        i9 = layoutParams.topMargin;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i15, i9, measuredWidth + i15, measuredHeight + i9);
                    } else {
                        i7 = i11 - measuredHeight;
                        i8 = layoutParams.bottomMargin;
                    }
                } else {
                    i7 = ((i11 - measuredHeight) / 2) + layoutParams.topMargin;
                    i8 = layoutParams.bottomMargin;
                }
                i9 = i7 - i8;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i15, i9, measuredWidth + i15, measuredHeight + i9);
            }
        }
    }
}
