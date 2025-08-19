package com.ss.android.ugc.aweme.common.widget;

import X.C0XNL;
import X.C1678680tfz;
import X.C1678700tg1;
import X.C1678710tg2;
import X.C1678720tg3;
import X.InterfaceC1671040tTf;
import X.InterfaceC20178413qd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.SurfaceViewAnchorContainer;
import com.ss.android.ugc.aweme.experiment.ViewPagerCompanionScrollerAB;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes28.dex */
public class SurfaceViewAnchorContainer extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public final ArrayList<C1678700tg1> a;
    public final HashMap<View, C1678700tg1> b;
    public String c;
    public VerticalViewPager d;
    public final C1678720tg3 e;
    public final C1678680tfz f;

    public InterfaceC20178413qd getSurfaceViewCreator() {
        if (EnableOneSurfaceViewPhase1PagesExp.LIZ(this.c)) {
            return this.f;
        }
        return null;
    }

    public final C1678700tg1 LIZ() {
        if (this.a.isEmpty()) {
            C1678700tg1 c1678700tg1 = new C1678700tg1(getContext());
            addView(c1678700tg1.LIZJ, -1, -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(" create new surfaceview ");
            sb.append(c1678700tg1.LIZLLL.hashCode());
            PlayerLog.LIZIZ("OSV Container", StringBuilderCache.release(sb));
            return c1678700tg1;
        }
        return this.a.remove(0);
    }

    @Override // android.view.View
    public final void computeScroll() {
        VerticalViewPager verticalViewPager;
        super.computeScroll();
        if (((Boolean) ViewPagerCompanionScrollerAB.LIZ.getValue()).booleanValue() && (verticalViewPager = this.d) != null && verticalViewPager.getCompanionScroller() != null) {
            C1678710tg2 companionScroller = this.d.getCompanionScroller();
            if (!companionScroller.isFinished() && !companionScroller.isFinished()) {
                companionScroller.computeScrollOffset();
                companionScroller.LIZ = true;
                if (true ^ companionScroller.isFinished()) {
                    int scrollX = getScrollX();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                    int currX = companionScroller.getCurrX();
                    int currY = companionScroller.getCurrY();
                    if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                        scrollTo(currX, currY);
                    }
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.SurfaceViewAnchorContainer", "com_ss_android_ugc_aweme_common_widget_SurfaceViewAnchorContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tg3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tfz] */
    public SurfaceViewAnchorContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList<>();
        this.b = new HashMap<>();
        this.e = new InterfaceC1671040tTf() { // from class: X.0tg3
            @Override // X.InterfaceC1671040tTf
            public final void LIZ(int i, int i2, int i3) {
                this.LIZ.scrollTo(i, i2);
            }
        };
        this.f = new InterfaceC20178413qd() { // from class: X.0tfz
            @Override // X.InterfaceC20178413qd
            public final FrameLayout LIZIZ(View view) {
                for (C1678700tg1 c1678700tg1 : this.LIZ.b.values()) {
                    if (c1678700tg1.LIZLLL == view) {
                        return c1678700tg1.LJI;
                    }
                }
                return null;
            }

            @Override // X.InterfaceC20178413qd
            public final ImageView LIZLLL(View view) {
                for (C1678700tg1 c1678700tg1 : this.LIZ.b.values()) {
                    if (c1678700tg1.LIZLLL == view) {
                        return c1678700tg1.LJII;
                    }
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
            @Override // X.InterfaceC20178413qd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C0ZR5 LIZ(final android.view.View r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.common.widget.SurfaceViewAnchorContainer r4 = r5.LIZ
                    java.util.HashMap<android.view.View, X.0tg1> r0 = r4.b
                    java.lang.Object r2 = r0.get(r6)
                    X.0tg1 r2 = (X.C1678700tg1) r2
                    if (r2 != 0) goto L15
                    X.0tg1 r2 = r4.LIZ()
                    java.util.HashMap<android.view.View, X.0tg1> r0 = r4.b
                    r0.put(r6, r2)
                L15:
                    boolean r0 = r6.isAttachedToWindow()
                    if (r0 == 0) goto L66
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r4.d
                    if (r0 == 0) goto L34
                    android.view.ViewParent r1 = r6.getParent()
                    r3 = r6
                L24:
                    boolean r0 = r1 instanceof android.view.View
                    if (r0 == 0) goto L34
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r4.d
                    if (r1 == r0) goto L35
                    r3 = r1
                    android.view.View r3 = (android.view.View) r3
                    android.view.ViewParent r1 = r1.getParent()
                    goto L24
                L34:
                    r3 = r6
                L35:
                    r2.LJFF = r3
                    X.0tfy r0 = r2.LIZ
                    r3.addOnLayoutChangeListener(r0)
                    boolean r0 = com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ
                    if (r0 == 0) goto L72
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "SOne bind feedRoot&SurfaceView: "
                    r1.append(r0)
                    int r0 = r6.hashCode()
                    r1.append(r0)
                    java.lang.String r0 = " "
                    r1.append(r0)
                    X.0ZR5 r0 = r2.LIZLLL
                    int r0 = r0.hashCode()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.player.sdk.PlayerLog.LIZ(r0)
                    goto L72
                L66:
                    X.0tg0 r0 = new X.0tg0
                    r0.<init>()
                    r2.LJ = r6
                    r2.LIZIZ = r0
                    r6.addOnAttachStateChangeListener(r0)
                L72:
                    X.0ZR5 r0 = r2.LIZLLL
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1678680tfz.LIZ(android.view.View):X.0ZR5");
            }

            @Override // X.InterfaceC20178413qd
            public final void LIZJ(View view) {
                View.OnAttachStateChangeListener onAttachStateChangeListener;
                SurfaceViewAnchorContainer surfaceViewAnchorContainer = this.LIZ;
                C1678700tg1 c1678700tg1Remove = surfaceViewAnchorContainer.b.remove(view);
                if (c1678700tg1Remove != null) {
                    View view2 = c1678700tg1Remove.LJFF;
                    if (view2 != null) {
                        view2.removeOnLayoutChangeListener(c1678700tg1Remove.LIZ);
                    }
                    View view3 = c1678700tg1Remove.LJ;
                    if (view3 != null && (onAttachStateChangeListener = c1678700tg1Remove.LIZIZ) != null) {
                        view3.removeOnAttachStateChangeListener(onAttachStateChangeListener);
                    }
                    if (c1678700tg1Remove.LIZLLL.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1678700tg1Remove.LIZLLL.getLayoutParams();
                        if (layoutParams.gravity != 17 || layoutParams.leftMargin != 0 || layoutParams.rightMargin != 0 || layoutParams.topMargin != 0 || layoutParams.bottomMargin != 0) {
                            layoutParams.bottomMargin = 0;
                            layoutParams.topMargin = 0;
                            layoutParams.leftMargin = 0;
                            layoutParams.rightMargin = 0;
                            layoutParams.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1678700tg1Remove.LIZLLL, layoutParams);
                        }
                    }
                    c1678700tg1Remove.LIZJ.setTranslationY(-(Math.abs(c1678700tg1Remove.LIZJ.getTranslationY()) + (c1678700tg1Remove.LIZJ.getHeight() * 3)));
                    c1678700tg1Remove.LJFF = null;
                    c1678700tg1Remove.LJ = null;
                    c1678700tg1Remove.LIZIZ = null;
                    c1678700tg1Remove.LJI.setVisibility(8);
                    c1678700tg1Remove.LJII.setVisibility(8);
                    if (PlayerLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SOne unbind feedRoot&SurfaceView: ");
                        sb.append(view.hashCode());
                        sb.append(" ");
                        sb.append(c1678700tg1Remove.LIZLLL.hashCode());
                        sb.append(" freeCount:");
                        sb.append(surfaceViewAnchorContainer.a.size());
                        PlayerLog.LIZ(StringBuilderCache.release(sb));
                    }
                    if (surfaceViewAnchorContainer.b.size() + surfaceViewAnchorContainer.a.size() >= 3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(surfaceViewAnchorContainer, c1678700tg1Remove.LIZJ);
                        if (PlayerLog.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SOne too much remove SurfaceView: ");
                            sb2.append(c1678700tg1Remove.LIZLLL.hashCode());
                            sb2.append(" freeCount:");
                            sb2.append(surfaceViewAnchorContainer.a.size());
                            PlayerLog.LIZ(StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    surfaceViewAnchorContainer.a.add(c1678700tg1Remove);
                }
            }
        };
    }
}
