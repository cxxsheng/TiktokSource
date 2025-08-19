package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C1778106r2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EdgeOverScrollEventDispatchView extends DrawChildOptFrameLayout {
    public final int a;
    public boolean b;
    public ViewGroup c;
    public Function1<? super MotionEvent, Unit> d;
    public boolean e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public List<C1778106r2> l;

    public final void setEdgeSwipeCallback(Function1<? super MotionEvent, Unit> function1) {
        this.d = function1;
    }

    public final void setEnabledDispatch(boolean z) {
        this.b = z;
    }

    public final void setGestureMappingEnabled(boolean z) {
        this.e = z;
    }

    public final void setTargetView(ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.EdgeOverScrollEventDispatchView", "com_ss_android_ugc_aweme_discover_widget_EdgeOverScrollEventDispatchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean z;
        if (this.b && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            if (numValueOf.intValue() == 0) {
                this.f = motionEvent.getRawX();
                this.g = motionEvent.getRawY();
                this.h = -1.0f;
                this.i = -1.0f;
                this.j = false;
                this.k = false;
                ((ArrayList) this.l).clear();
                ViewGroup viewGroup = this.c;
                if (viewGroup == null) {
                    viewGroup = this;
                }
                this.l = LIZ(motionEvent.getRawX(), motionEvent.getRawY(), viewGroup);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    float rawX = motionEvent.getRawX() - this.f;
                    float rawY = motionEvent.getRawY() - this.g;
                    if (!this.j) {
                        if (rawX > 0.0f && Math.abs(rawX) > this.a && Math.abs(rawX) > Math.abs(rawY)) {
                            if (!((ArrayList) this.l).isEmpty()) {
                                List<C1778106r2> list = this.l;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<C1778106r2> it = list.iterator();
                                    while (it.hasNext()) {
                                        if (!(!it.next().LIZIZ)) {
                                            z = false;
                                            break;
                                        }
                                    }
                                }
                            }
                            z = true;
                            this.j = z;
                        } else {
                            z = false;
                            this.j = z;
                        }
                    }
                    if (this.j) {
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        if (this.h == -1.0f && this.i == -1.0f) {
                            this.h = motionEvent.getRawX();
                            this.i = motionEvent.getRawY();
                        }
                        if (this.e && this.h != -1.0f) {
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getMetaState());
                            motionEventObtain.offsetLocation(-this.h, 0.0f);
                            if (this.h == motionEvent.getRawX() && !this.k) {
                                this.k = true;
                                motionEventObtain.setAction(0);
                            }
                            Function1<? super MotionEvent, Unit> function1 = this.d;
                            if (function1 != null) {
                                Intrinsics.checkNotNull(motionEventObtain);
                                function1.invoke(motionEventObtain);
                            }
                        } else {
                            Function1<? super MotionEvent, Unit> function12 = this.d;
                            if (function12 != null) {
                                function12.invoke(motionEvent);
                                return true;
                            }
                        }
                        return true;
                    }
                } else if ((numValueOf.intValue() == 1 || numValueOf.intValue() == 3) && this.j) {
                    if (this.e && this.h != -1.0f) {
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                        motionEventObtain2.offsetLocation(-this.h, 0.0f);
                        Function1<? super MotionEvent, Unit> function13 = this.d;
                        if (function13 != null) {
                            Intrinsics.checkNotNull(motionEventObtain2);
                            function13.invoke(motionEventObtain2);
                        }
                    } else {
                        Function1<? super MotionEvent, Unit> function14 = this.d;
                        if (function14 != null) {
                            function14.invoke(motionEvent);
                            return true;
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeOverScrollEventDispatchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.e = true;
        this.h = -1.0f;
        this.i = -1.0f;
        this.l = new ArrayList();
    }

    public static List LIZ(float f, float f2, ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                float f3 = iArr[0];
                float f4 = iArr[1];
                if (f >= f3 && f <= f3 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() && f2 >= f4 && f2 <= f4 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight()) {
                    if (ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, -1) || ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1)) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        arrayList.add(new C1778106r2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, -1), ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1)));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                        arrayList.addAll(LIZ(f, f2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt));
                    }
                }
            }
        }
        return arrayList;
    }
}
