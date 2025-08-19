package com.bytedance.ies.xelement.viewpager;

import X.C0W7V;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.v2;
import java.lang.reflect.Field;
import t.TimonTransmit;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: classes14.dex */
public class CustomAppBarLayout extends C0W7V {
    @Override // X.C0W7V, X.C0W7W
    public CoordinatorLayout.Behavior getBehavior() {
        return new Behavior();
    }

    /* loaded from: classes43.dex */
    public static class Behavior extends AppBarLayout.Behavior {
        public boolean a;
        public boolean b;

        public Behavior() {
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback() { // from class: X.1CV0
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout appBarLayout) {
                    if ((appBarLayout instanceof C0W7V) && !((C0W7V) appBarLayout).a && this.LIZ.getTopAndBottomOffset() / appBarLayout.getTotalScrollRange() <= -1) {
                        return false;
                    }
                    return true;
                }
            });
        }

        public final Field getFlingRunnableField() {
            Class<? super Object> superclass;
            Class<? super Object> superclass2 = getClass().getSuperclass();
            if (superclass2 != null) {
                try {
                    superclass = superclass2.getSuperclass();
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayout$Behavior", "gflirun2fie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    Class<? super Object> superclass3 = superclass2.getSuperclass().getSuperclass();
                    if (superclass3 != null) {
                        return superclass3.getDeclaredField("flingRunnable");
                    }
                }
            } else {
                superclass = null;
            }
            if (superclass != null) {
                return superclass.getDeclaredField("mFlingRunnable");
            }
            return null;
        }

        public final void stopAppbarLayoutFling(AppBarLayout appBarLayout) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            try {
                Field flingRunnableField = getFlingRunnableField();
                if (flingRunnableField != null) {
                    flingRunnableField.setAccessible(true);
                    Runnable runnable = (Runnable) flingRunnableField.get(this);
                    if (runnable != null) {
                        TimonTransmit.android_view_View_removeCallbacks(appBarLayout, runnable);
                        flingRunnableField.set(this, null);
                    }
                }
                Class<? super Object> superclass = getClass().getSuperclass();
                if (superclass != null) {
                    superclass.getSuperclass();
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayout$Behavior", "stoapp11layfli", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.vie4.CustomAppBarLayout$Behavior", "stoapp11layfli", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback() { // from class: X.1CV0
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout appBarLayout) {
                    if ((appBarLayout instanceof C0W7V) && !((C0W7V) appBarLayout).a && this.LIZ.getTopAndBottomOffset() / appBarLayout.getTotalScrollRange() <= -1) {
                        return false;
                    }
                    return true;
                }
            });
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            this.b = this.a;
            if (motionEvent.getActionMasked() == 0) {
                stopAppbarLayoutFling(appBarLayout);
            }
            if (appBarLayout != null && (appBarLayout instanceof C0W7V) && !((C0W7V) appBarLayout).b) {
                return true;
            }
            return super.onInterceptTouchEvent(coordinatorLayout, appBarLayout, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i);
            this.a = false;
            this.b = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            stopAppbarLayoutFling(appBarLayout);
            return super.onStartNestedScroll(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 1) {
                this.a = true;
            }
            if (!this.b) {
                if (appBarLayout == null || !(appBarLayout instanceof C0W7V) || ((C0W7V) appBarLayout).b) {
                    super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
                }
            }
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            onNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, i3, i4, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public final void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            if (!this.b) {
                if (appBarLayout != null) {
                    try {
                        if ((appBarLayout instanceof C0W7V) && !((C0W7V) appBarLayout).b) {
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.CustomAppBarLayout$Behavior", "onNestedScroll", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                }
                super.onNestedScroll(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5);
            }
        }
    }

    @Override // X.C0W7V, com.google.android.material.appbar.AppBarLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayout", "com_bytedance_ies_xelement_viewpager_CustomAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
