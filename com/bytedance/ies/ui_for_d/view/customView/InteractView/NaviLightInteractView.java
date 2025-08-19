package com.bytedance.ies.ui_for_d.view.customView.InteractView;

import X.C0B6K;
import X.C0BIU;
import X.C0R3Y;
import X.C0XNL;
import X.C1375405Jt;
import X.C19LX;
import X.C19LY;
import X.C19LZ;
import X.C21412018k7;
import X.InterfaceC21565819Lh;
import X.RunnableC21565119La;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS62S0400000_44;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.view.customView.InteractView.NaviLightInteractView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.clonex.LightInteractModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class NaviLightInteractView extends FrameLayout implements View.OnTouchListener, C0BIU {
    public static final int F;
    public static final int G;
    public static final int H;
    public final int[] A;
    public long B;
    public boolean C;
    public boolean D;
    public final RunnableC21565119La E;
    public int a;
    public boolean b;
    public final int c;
    public final LinearLayout d;
    public final NaviInteractHorizontalScrollView e;
    public final TextView f;
    public final TextView g;
    public final ViewGroup h;
    public final C1375405Jt i;
    public final View j;
    public int k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final Point f7814m;
    public boolean n;
    public C0B6K o;
    public InterfaceC21565819Lh p;
    public final C19LZ q;
    public int r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7815t;
    public boolean u;
    public final C19LY v;
    public float w;
    public float x;
    public View y;
    public LightInteractModel z;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean getMIsMyself() {
        return this.b;
    }

    public final C0B6K getOnBtnClickListener() {
        return this.o;
    }

    public final InterfaceC21565819Lh getOnInteractListener() {
        return this.p;
    }

    static {
        int iLIZ = (int) C0R3Y.LIZ(58.0f);
        F = iLIZ;
        G = (int) C0R3Y.LIZ(8.0f);
        H = iLIZ;
    }

    public final void LIZJ() {
        if (this.a != 0) {
            this.k = this.d.getChildCount() / 2;
            LJ();
            LJI(this);
            setState(0);
        }
    }

    public final void LJ() {
        Iterator<Integer> it = RangesKt___RangesKt.until(0, this.d.getChildCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (this.k != iNextInt) {
                this.d.getChildAt(iNextInt).setVisibility(4);
            } else {
                this.d.getChildAt(iNextInt).setVisibility(0);
            }
        }
    }

    public final void LJII() {
        LightInteractModel lightInteractModel;
        boolean z;
        boolean z2;
        View view = this.y;
        if (view == null || (lightInteractModel = this.z) == null) {
            return;
        }
        int[] iArr = this.A;
        if (iArr[0] == 0) {
            iArr[0] = view.getLeft() - this.e.getScrollX();
            this.A[1] = view.getTop() + this.l.getTop();
        }
        final SmartImageView smartImageView = new SmartImageView(getContext());
        if (lightInteractModel.getUrl() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(lightInteractModel.getUrl()));
            lightenImageRequestBuilderLIZJ.with(getContext());
            lightenImageRequestBuilderLIZJ.into(smartImageView);
            lightenImageRequestBuilderLIZJ.display();
        } else if (lightInteractModel.getIcon() != null) {
            Resources resources = getResources();
            Integer icon = lightInteractModel.getIcon();
            Intrinsics.checkNotNull(icon);
            smartImageView.setBackground(resources.getDrawable(icon.intValue()));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        layoutParams.gravity = 51;
        int[] iArr2 = this.A;
        layoutParams.leftMargin = iArr2[0];
        layoutParams.topMargin = iArr2[1];
        addView(smartImageView, layoutParams);
        smartImageView.setPivotX(view.getWidth() / 2);
        smartImageView.setPivotY(view.getHeight() / 2);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.62068963f, 1.137931f, 1.3793104f, 2.3448277f, 1.3793104f, 1.137931f, 0.62068963f);
        valueAnimatorOfFloat.setDuration(655L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) smartImageView, 82));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        Point point = new Point(this.A[0] + (view.getWidth() / 2), this.A[1] + (view.getHeight() / 2));
        Point point2 = this.f7814m;
        Point point3 = new Point(point2.x, point2.y);
        valueAnimatorOfFloat2.setDuration(655L);
        int i = point.x;
        int i2 = i + ((point3.x - i) / 4);
        int i3 = point.y;
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS62S0400000_44(new C21412018k7(new Point(i2, i3 + (((point3.y - i3) / 4) * 3))), point, point3, smartImageView, 0));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener(smartImageView) { // from class: X.03ld
            public DelegateAnimatorListener _d_p;
            public final SimpleDraweeView a;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            {
                Intrinsics.checkNotNullParameter(smartImageView, "view");
                this.a = smartImageView;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewParent parent = this.a.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.start();
        int i4 = this.r + 1;
        this.r = i4;
        if (this.D || this.f7815t || i4 > 1) {
            final C1375405Jt c1375405Jt = this.i;
            if (this.a == 0) {
                z = true;
            } else {
                z = false;
            }
            if (c1375405Jt.getAlpha() < 1.0f) {
                c1375405Jt.animate().cancel();
                c1375405Jt.animate().alpha(1.0f).setDuration(80L).start();
            }
            int childCount = c1375405Jt.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                c1375405Jt.getChildAt(i5).setVisibility(8);
            }
            c1375405Jt.LIZ();
            if (i4 >= 999999) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                c1375405Jt.LIZ();
                if (c1375405Jt.getChildCount() >= 2) {
                    int childCount2 = c1375405Jt.getChildCount();
                    for (int i6 = 1; i6 < childCount2; i6++) {
                        c1375405Jt.getChildAt(i6).setVisibility(0);
                        if (i6 == 1) {
                            View childAt = c1375405Jt.getChildAt(1);
                            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.ImageView");
                            ImageView imageView = (ImageView) childAt;
                            imageView.setVisibility(0);
                            imageView.setImageResource(R.drawable.__res_0x7f081d60);
                        }
                    }
                } else if (c1375405Jt.getChildCount() == 1) {
                    ImageView imageView2 = new ImageView(c1375405Jt.getContext());
                    imageView2.setImageResource(R.drawable.__res_0x7f081d60);
                    c1375405Jt.addView(imageView2, 1);
                }
            } else {
                c1375405Jt.getChildCount();
                int childCount3 = c1375405Jt.getChildCount() - 1;
                do {
                    int i7 = i4 % 10;
                    if (childCount3 <= 0) {
                        ImageView imageView3 = new ImageView(c1375405Jt.getContext());
                        imageView3.setImageResource(c1375405Jt.a[i7].intValue());
                        c1375405Jt.addView(imageView3, 1);
                    } else {
                        View childAt2 = c1375405Jt.getChildAt(childCount3);
                        Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.ImageView");
                        ImageView imageView4 = (ImageView) childAt2;
                        imageView4.setImageResource(c1375405Jt.a[i7].intValue());
                        imageView4.setVisibility(0);
                    }
                    childCount3--;
                    i4 /= 10;
                } while (i4 > 0);
            }
            TimonTransmit.android_view_View_post(c1375405Jt, new Runnable() { // from class: X.05WX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ValueAnimator valueAnimator;
                    c1375405Jt.setPivotX(r1.getWidth() / 2);
                    c1375405Jt.setPivotY(r1.getHeight() / 2);
                    ValueAnimator valueAnimator2 = c1375405Jt.c;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = c1375405Jt.c) != null) {
                        valueAnimator.cancel();
                    }
                    c1375405Jt.c = ValueAnimator.ofFloat(1.0f, 0.8f, 1.0f);
                    ValueAnimator valueAnimator3 = c1375405Jt.c;
                    if (valueAnimator3 != null) {
                        valueAnimator3.setDuration(120L);
                    }
                    C1375405Jt c1375405Jt2 = c1375405Jt;
                    ValueAnimator valueAnimator4 = c1375405Jt2.c;
                    if (valueAnimator4 != null) {
                        valueAnimator4.addUpdateListener(new AUListenerS190S0100000_2(c1375405Jt2, 53));
                    }
                    ValueAnimator valueAnimator5 = c1375405Jt.c;
                    if (valueAnimator5 != null) {
                        valueAnimator5.start();
                    }
                }
            });
            if (z) {
                TimonTransmit.android_view_View_postDelayed(c1375405Jt, c1375405Jt.b, 1000L);
            }
        }
        InterfaceC21565819Lh interfaceC21565819Lh = this.p;
        if (interfaceC21565819Lh != null) {
            interfaceC21565819Lh.LIZ(lightInteractModel);
        }
    }

    public final void setMIsMyself(boolean z) {
        this.b = z;
    }

    public final void setOnBtnClickListener(C0B6K c0b6k) {
        this.o = c0b6k;
    }

    public final void setOnInteractListener(InterfaceC21565819Lh interfaceC21565819Lh) {
        this.p = interfaceC21565819Lh;
    }

    @Override // X.C0BIU
    public final void LIZ(boolean z) {
        this.n = z;
        if (!z) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.q);
            TimonTransmit.android_view_View_postDelayed(this, this.q, 1000L);
        }
    }

    public static final void LJI(NaviLightInteractView naviLightInteractView) {
        int iLIZJ = C0R3Y.LIZJ(naviLightInteractView.getContext());
        View childAt = naviLightInteractView.d.getChildAt(naviLightInteractView.k);
        naviLightInteractView.e.scrollTo(childAt.getLeft() - ((iLIZJ / 2) - (childAt.getWidth() / 2)), 0);
    }

    public final void LIZLLL(boolean z) {
        View view;
        if (z && (view = this.y) != null) {
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }
        ArraysKt___ArraysJvmKt.fill$default(this.A, 0, 0, 0, 6, (Object) null);
        this.y = null;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.cus13.int111.NaviLightInteractView", "com_bytedance_ies_ui_for_d_view_customView_InteractView_NaviLightInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFeatureContainerEnable(boolean z) {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.h.getChildAt(i).setEnabled(z);
            if (z) {
                this.h.getChildAt(i).setVisibility(0);
            } else {
                this.h.getChildAt(i).setVisibility(8);
            }
        }
    }

    public final void setInteractPoint(Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.f7814m.set(point.x, point.y);
        C1375405Jt c1375405Jt = this.i;
        float f = point.x;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1375405Jt.setTranslationX(f + C0R3Y.LIZIZ(context, 30.0f));
        C1375405Jt c1375405Jt2 = this.i;
        float f2 = point.y;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c1375405Jt2.setTranslationY(f2 - C0R3Y.LIZIZ(context2, 20.0f));
    }

    private final void setState(int i) {
        this.a = i;
        if (i == 0) {
            this.h.animate().alpha(1.0f).setDuration(100L).withStartAction(new Runnable() { // from class: X.19Lb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            }).withEndAction(new Runnable() { // from class: X.19Lc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setFeatureContainerEnable(true);
                }
            }).start();
            this.e.setEnableScroll(false);
            C1375405Jt c1375405Jt = this.i;
            c1375405Jt.setAlpha(0.0f);
            int childCount = c1375405Jt.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                c1375405Jt.getChildAt(i2).setVisibility(8);
            }
            return;
        }
        this.h.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.03o3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NaviLightInteractView naviLightInteractView = this.a;
                Iterator<Integer> it = RangesKt___RangesKt.until(0, naviLightInteractView.d.getChildCount()).iterator();
                while (it.hasNext()) {
                    naviLightInteractView.d.getChildAt(((IntIterator) it).nextInt()).setVisibility(0);
                }
            }
        }).withStartAction(new Runnable() { // from class: X.19Ld
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setFeatureContainerEnable(false);
            }
        }).start();
        TimonTransmit.android_view_View_removeCallbacks(this, this.q);
    }

    public final void setInteractList(List<LightInteractModel> list) {
        if (this.b) {
            this.f.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.__res_0x7f08512a, 0, 0);
            this.f.setText("换装");
            this.g.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.__res_0x7f08512b, 0, 0);
            this.g.setText("心情");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        } else {
            this.f.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.__res_0x7f08512c, 0, 0);
            this.f.setText("发消息");
            this.g.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.__res_0x7f08512d, 0, 0);
            this.g.setText("合拍");
        }
        if (list != null && !list.isEmpty()) {
            LJIIIZ(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        LightInteractModel lightInteractModel = new LightInteractModel(null, null, null);
        lightInteractModel.setIcon(Integer.valueOf(R.drawable.__res_0x7f081d4a));
        lightInteractModel.setName("爱心");
        arrayList.add(lightInteractModel);
        LJIIIZ(arrayList);
    }

    public final void LJIIIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LightInteractModel lightInteractModel = (LightInteractModel) it.next();
            SmartImageView smartImageView = new SmartImageView(getContext());
            if (lightInteractModel.getUrl() != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(lightInteractModel.getUrl()));
                lightenImageRequestBuilderLIZJ.with(getContext());
                lightenImageRequestBuilderLIZJ.into(smartImageView);
                lightenImageRequestBuilderLIZJ.display();
            } else if (lightInteractModel.getIcon() != null) {
                Resources resources = getResources();
                Integer icon = lightInteractModel.getIcon();
                Intrinsics.checkNotNull(icon);
                smartImageView.setImageDrawable(resources.getDrawable(icon.intValue()));
            }
            smartImageView.setVisibility(8);
            int i = F;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
            int i2 = G;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = (int) C0R3Y.LIZIZ(context, 6.0f);
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
            smartImageView.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
            this.d.addView(smartImageView, layoutParams);
            smartImageView.setTag(R.id.h7t, lightInteractModel);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartImageView, this);
        }
        int childCount = this.d.getChildCount();
        if (childCount != 0) {
            int iLIZJ = C0R3Y.LIZJ(getContext());
            int i3 = G;
            int i4 = i3 * 2;
            int iMax = Math.max(((iLIZJ - (childCount * (H + i4))) - i4) / 2, 0) + i3;
            LIZIZ(0, iMax);
            LIZIZ(this.d.getChildCount(), iMax);
        }
        this.k = this.d.getChildCount() / 2;
        LJ();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.19Le
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NaviLightInteractView.LJI(this.a);
            }
        });
    }

    public final void LIZIZ(int i, int i2) {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, 1);
        if (i >= this.d.getChildCount()) {
            this.d.addView(view, layoutParams);
        } else {
            this.d.addView(view, i, layoutParams);
        }
    }

    public final void LJFF(MotionEvent motionEvent, boolean z) {
        float rawY;
        if (motionEvent != null) {
            motionEvent.getX();
            motionEvent.getY();
            motionEvent.getRawX();
            motionEvent.getRawY();
        }
        if (z) {
            float rawX = 0.0f;
            if (motionEvent != null) {
                rawY = motionEvent.getRawY();
            } else {
                rawY = 0.0f;
            }
            this.x = rawY;
            if (motionEvent != null) {
                rawX = motionEvent.getRawX();
            }
            this.w = rawX;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.19LY] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.19La] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19LZ] */
    public NaviLightInteractView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        C1375405Jt c1375405Jt = new C1375405Jt(context);
        this.i = c1375405Jt;
        this.f7814m = new Point();
        this.q = new Runnable() { // from class: X.19LZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NaviLightInteractView naviLightInteractView = this.a;
                if (!naviLightInteractView.n) {
                    naviLightInteractView.LIZJ();
                }
            }
        };
        this.s = -1L;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2b79, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ore);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        NaviInteractHorizontalScrollView naviInteractHorizontalScrollView = (NaviInteractHorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = naviInteractHorizontalScrollView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.om1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dl3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ib8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        naviInteractHorizontalScrollView.setEnableScroll(false);
        naviInteractHorizontalScrollView.setOnScrollListener(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 51;
        addView(c1375405Jt, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 345));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 346));
        this.v = new Runnable() { // from class: X.19LY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
                TimonTransmit.android_view_View_postDelayed(this.a, this, 120L);
            }
        };
        this.A = new int[2];
        this.E = new Runnable() { // from class: X.19La
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NaviLightInteractView naviLightInteractView = this.a;
                naviLightInteractView.C = true;
                naviLightInteractView.LJIIIIZZ(true, false);
            }
        };
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        View view;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (z) {
            if (!this.D || z2) {
                this.D = true;
                LJII();
                View view2 = this.y;
                if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                    viewPropertyAnimatorAnimate2.scaleX(0.6f).scaleY(0.6f).setDuration(100L).start();
                }
                TimonTransmit.android_view_View_removeCallbacks(this, this.v);
                TimonTransmit.android_view_View_postDelayed(this, this.v, 120L);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C19LX.LIZIZ(context, true);
                return;
            }
            return;
        }
        LJII();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C19LX.LIZIZ(context2, false);
        if (this.u || (view = this.y) == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.scaleX(0.6f).scaleY(0.6f).setDuration(50L).withStartAction(new Runnable() { // from class: X.19Lf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.u = true;
            }
        }).withEndAction(new Runnable() { // from class: X.19LW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                viewPropertyAnimatorAnimate.cancel();
                ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).setDuration(50L);
                final NaviLightInteractView naviLightInteractView = this;
                duration.withEndAction(new Runnable() { // from class: X.19Lg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        naviLightInteractView.u = false;
                    }
                }).start();
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.view.customView.InteractView.NaviLightInteractView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
