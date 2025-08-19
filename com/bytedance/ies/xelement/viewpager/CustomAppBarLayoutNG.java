package com.bytedance.ies.xelement.viewpager;

import X.C0W7V;
import X.C0XNL;
import X.C1CV1;
import X.C2235541CUz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.CustomAppBarLayoutNG;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.v2;
import java.lang.reflect.Field;
import t.TimonTransmit;

@CoordinatorLayout.DefaultBehavior(C2235541CUz.class)
/* loaded from: classes14.dex */
public class CustomAppBarLayoutNG extends C0W7V {
    public C1CV1 c;
    public boolean d;
    public C2235541CUz e;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CUz] */
    @Override // X.C0W7V, X.C0W7W
    public CoordinatorLayout.Behavior getBehavior() {
        if (this.e == null) {
            this.e = new AppBarLayout.Behavior() { // from class: X.1CUz
                public boolean a;
                public boolean b;
                public Field c;

                public final Field getFlingRunnableField() throws NoSuchFieldException {
                    Class superclass;
                    Field field = this.c;
                    if (field != null) {
                        return field;
                    }
                    Class superclass2 = C2235541CUz.class.getSuperclass();
                    if (superclass2 != null) {
                        try {
                            superclass = superclass2.getSuperclass();
                        } catch (NoSuchFieldException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayoutNG$Behavior", "gflirun2fie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            Class superclass3 = superclass2.getSuperclass().getSuperclass();
                            if (superclass3 != null) {
                                Field declaredField = superclass3.getDeclaredField("flingRunnable");
                                this.c = declaredField;
                                return declaredField;
                            }
                        }
                    } else {
                        superclass = null;
                    }
                    if (superclass != null) {
                        Field declaredField2 = superclass.getDeclaredField("mFlingRunnable");
                        this.c = declaredField2;
                        return declaredField2;
                    }
                    return null;
                }

                {
                    setDragCallback(new AppBarLayout.BaseBehavior.BaseDragCallback() { // from class: X.1CV2
                        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                        public final boolean canDrag(AppBarLayout appBarLayout) {
                            return true;
                        }
                    });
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
                        Class superclass = C2235541CUz.class.getSuperclass();
                        if (superclass != null) {
                            superclass.getSuperclass();
                        }
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayoutNG$Behavior", "stoapp11layfli", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (NoSuchFieldException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.xe.vie4.CustomAppBarLayoutNG$Behavior", "stoapp11layfli", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }

                @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
                public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    AppBarLayout appBarLayout = (AppBarLayout) view;
                    this.b = this.a;
                    if (motionEvent.getAction() == 0 && (appBarLayout == null || !(appBarLayout instanceof CustomAppBarLayoutNG) || ((CustomAppBarLayoutNG) appBarLayout).d)) {
                        stopAppbarLayoutFling(appBarLayout);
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
                    C1CV1 c1cv1 = this.d.c;
                    if (c1cv1 != null) {
                        c1cv1.onScrollStop();
                    }
                }

                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
                public final /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
                    return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
                }

                @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
                public final boolean onNestedFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2, boolean z) {
                    C1CV1 c1cv1 = this.d.c;
                    if (c1cv1 != null) {
                        c1cv1.onFling();
                    }
                    return super.onNestedFling(coordinatorLayout, view, view2, f, f2, z);
                }

                @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
                public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    if (appBarLayout == null || !(appBarLayout instanceof CustomAppBarLayoutNG) || ((CustomAppBarLayoutNG) appBarLayout).d) {
                        stopAppbarLayoutFling(appBarLayout);
                    }
                    C1CV1 c1cv1 = this.d.c;
                    if (c1cv1 != null) {
                        c1cv1.onScrollStart();
                    }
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
                                CatcherTrace.reportThrowable(th, "c.b.ie.xe.vie4.CustomAppBarLayoutNG$Behavior", "onNestedScroll", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                return;
                            }
                        }
                        super.onNestedScroll(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5);
                    }
                }
            };
        }
        return this.e;
    }

    public int getTopAndBottomOffset() {
        C2235541CUz c2235541CUz = this.e;
        if (c2235541CUz != null) {
            return c2235541CUz.getTopAndBottomOffset();
        }
        return 0;
    }

    public void setEnableTouchStopFling(boolean z) {
        this.d = z;
    }

    public void setScrollListener(C1CV1 c1cv1) {
        this.c = c1cv1;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.CustomAppBarLayoutNG", "com_bytedance_ies_xelement_viewpager_CustomAppBarLayoutNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomAppBarLayoutNG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
    }
}
