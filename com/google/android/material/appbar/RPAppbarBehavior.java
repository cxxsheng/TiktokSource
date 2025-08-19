package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class RPAppbarBehavior extends AppBarLayout.Behavior {
    public RPAppbarBehavior() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Field getFlingRunnableField() throws NoSuchFieldException {
        Class superclass;
        Field declaredField = null;
        try {
            Class superclass2 = RPAppbarBehavior.class.getSuperclass();
            if (superclass2 != null) {
                superclass = superclass2.getSuperclass();
            } else {
                superclass = null;
            }
            if (superclass == null) {
                return null;
            }
            declaredField = superclass.getDeclaredField("mFlingRunnable");
            return declaredField;
        } catch (NoSuchFieldException unused) {
            Class superclass3 = RPAppbarBehavior.class.getSuperclass();
            Class superclass4 = declaredField;
            if (superclass3 != null) {
                Class superclass5 = superclass3.getSuperclass();
                superclass4 = declaredField;
                if (superclass5 != null) {
                    superclass4 = superclass5.getSuperclass();
                }
            }
            return (Field) IMExtKt.LJIJJLI(new ALambdaS872S0100000_41(superclass4, (Class<?>) 140), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Field getScrollerField() throws NoSuchFieldException {
        Class superclass;
        Field declaredField = null;
        try {
            Class superclass2 = RPAppbarBehavior.class.getSuperclass();
            if (superclass2 != null) {
                superclass = superclass2.getSuperclass();
            } else {
                superclass = null;
            }
            if (superclass == null) {
                return null;
            }
            declaredField = superclass.getDeclaredField("mScroller");
            return declaredField;
        } catch (NoSuchFieldException unused) {
            Class superclass3 = RPAppbarBehavior.class.getSuperclass();
            Class superclass4 = declaredField;
            if (superclass3 != null) {
                Class superclass5 = superclass3.getSuperclass();
                superclass4 = declaredField;
                if (superclass5 != null) {
                    superclass4 = superclass5.getSuperclass();
                }
            }
            return (Field) IMExtKt.LJIJJLI(new ALambdaS851S0100000_20(superclass4, (Class<?>) 235), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void stopAppbarLayoutFling(AppBarLayout appBarLayout) {
        Field scrollerField;
        if (appBarLayout == null) {
            return;
        }
        try {
            Field flingRunnableField = getFlingRunnableField();
            if (flingRunnableField == null || (scrollerField = getScrollerField()) == null) {
                return;
            }
            flingRunnableField.setAccessible(true);
            scrollerField.setAccessible(true);
            Runnable runnable = (Runnable) flingRunnableField.get(this);
            OverScroller overScroller = (OverScroller) scrollerField.get(this);
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(appBarLayout, runnable);
                flingRunnableField.set(this, null);
            }
            if (overScroller != null && !overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RPAppbarBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout parent, AppBarLayout child, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = super.onTouchEvent(parent, (CoordinatorLayout) child, ev);
        IMExtKt.LJIJJLI(new ALambdaS572S0200000_47(this, child, 27), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        return zOnTouchEvent;
    }
}
