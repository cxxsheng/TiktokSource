package com.ss.android.ugc.aweme.newdetail.widget.contentplayer;

import X.C0XNL;
import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerScrollContainer;
import com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PoiContentPlayerScrollContainer extends FrameLayout {
    public ViewPager2 a;
    public int b;
    public float c;
    public float d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.contentplayer.PoiContentPlayerScrollContainer", "com_ss_android_ugc_aweme_newdetail_widget_contentplayer_PoiContentPlayerScrollContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z;
        float f;
        boolean z2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewPager2 viewPager2 = this.a;
        boolean z3 = false;
        if (viewPager2 != null) {
            Intrinsics.checkNotNull(viewPager2);
            int orientation = viewPager2.getOrientation();
            float f2 = 1.0f;
            if (LIZ(-1.0f, orientation) || LIZ(1.0f, orientation)) {
                if (ev.getAction() == 0) {
                    this.c = ev.getX();
                    this.d = ev.getY();
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else if (ev.getAction() == 2) {
                    float x = ev.getX() - this.c;
                    float y = ev.getY() - this.d;
                    if (orientation == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    double dAbs = Math.abs(x);
                    if (z) {
                        f = 0.5f;
                    } else {
                        f = 1.0f;
                    }
                    float f3 = (float) (dAbs * f);
                    double dAbs2 = Math.abs(y);
                    if (!z) {
                        f2 = 0.5f;
                    }
                    float f4 = (float) (dAbs2 * f2);
                    float f5 = this.b;
                    if (f3 > f5 || f4 > f5) {
                        if (f4 > f3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z == z2) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        } else {
                            if (!z) {
                                x = y;
                            }
                            if (LIZ(x, orientation)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            }
                        }
                        z3 = true;
                    }
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z3);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.contentplayer.PoiContentPlayerScrollContainer", "com_ss_android_ugc_aweme_newdetail_widget_contentplayer_PoiContentPlayerScrollContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiContentPlayerScrollContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1P
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View] */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                ViewPager2 viewPager2;
                Object parent = this.a.getParent();
                ViewPager2 viewPager22 = null;
                if (parent instanceof View) {
                    viewPager2 = (View) parent;
                    while (viewPager2 != null && !(viewPager2 instanceof ViewPager2)) {
                        Object parent2 = viewPager2.getParent();
                        if (parent2 instanceof View) {
                            viewPager2 = (View) parent2;
                        } else {
                            viewPager2 = null;
                            break;
                        }
                    }
                } else {
                    viewPager2 = null;
                    break;
                }
                PoiContentPlayerScrollContainer poiContentPlayerScrollContainer = this.a;
                if (viewPager2 instanceof ViewPager2) {
                    viewPager22 = viewPager2;
                }
                poiContentPlayerScrollContainer.a = viewPager22;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(poiContentPlayerScrollContainer.getViewTreeObserver(), this);
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076920e1P.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predraw false ");
                sb.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i + 1;
                    if (i % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("OnPreDrawLancet ");
                        sb3.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }

    public final boolean LIZ(float f, int i) {
        ViewGroup viewGroup;
        int i2 = -((int) f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiSimpleLynxView) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof LynxView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                while (true) {
                    if (!(!linkedList.isEmpty())) {
                        break;
                    }
                    View view = (View) linkedList.poll();
                    if (view instanceof ViewPager) {
                        if (view != null) {
                            if (i != 0) {
                                if (i == 1) {
                                    return view.canScrollVertically(i2);
                                }
                                throw new IllegalArgumentException();
                            }
                            return view.canScrollHorizontally(i2);
                        }
                    } else if (view instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) view;
                        int childCount = viewGroup2.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            linkedList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i3));
                        }
                    }
                }
            }
        }
        return false;
    }
}
