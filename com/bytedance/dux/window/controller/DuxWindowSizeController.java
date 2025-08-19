package com.bytedance.dux.window.controller;

import X.C1218020hgz;
import X.C1227850hwq;
import X.C1EI9;
import X.C1I10;
import X.C1I11;
import X.C1I12;
import X.C648270POc;
import X.InterfaceC1297170jke;
import android.app.Activity;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.controller.DuxWindowSizeController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class DuxWindowSizeController implements Observer<C1I11> {
    public static WeakReference<Activity> b;
    public static final DuxWindowSizeController a = new DuxWindowSizeController();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(57));

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        WeakReference<View> weakReference;
        View view;
        InterfaceC1297170jke interfaceC1297170jke;
        C1I11 c1i11 = (C1I11) obj;
        if (c1i11 != null && (weakReference = c1i11.LJIIJJI) != null && (view = weakReference.get()) != null) {
            int i = c1i11.LIZ;
            CopyOnWriteArraySet copyOnWriteArraySetLJIIJ = C1I10.LJIIJ(view);
            if (copyOnWriteArraySetLJIIJ != null) {
                Iterator it = copyOnWriteArraySetLJIIJ.iterator();
                while (it.hasNext()) {
                    C1218020hgz c1218020hgz = (C1218020hgz) it.next();
                    if ((c1218020hgz.a.LIZIZ & i) != 0 && (interfaceC1297170jke = c1218020hgz.b) != null) {
                        interfaceC1297170jke.onChange(c1i11);
                    }
                }
                return;
            }
            return;
        }
        C1EI9.LIZIZ("DuxWindowSizeController", "onChanged：view is null!", null);
    }

    public final AvailableWindowSize LIZIZ(View view) {
        Activity activity;
        Window window;
        Activity activity2;
        Window window2;
        if (view != null && view.getWidth() > 0 && view != null && view.getHeight() > 0 && view != null && view.isAttachedToWindow()) {
            float width = view.getWidth();
            Lazy lazy = c;
            return new AvailableWindowSize(width / ((DisplayMetrics) lazy.getValue()).density, view.getHeight() / ((DisplayMetrics) lazy.getValue()).density);
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (C1I12.LIZJ) {
            WeakReference<Activity> weakReference = b;
            if (weakReference != null && (activity2 = weakReference.get()) != null && (window2 = activity2.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            }
            return C1I10.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).LIZIZ;
        }
        WeakReference<Activity> weakReference2 = b;
        if (weakReference2 != null && (activity = weakReference2.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return C1I10.LIZJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).getPageSize();
    }

    public final void LIZJ(Observer<C1I11> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!(observer instanceof C1218020hgz)) {
            return;
        }
        C1218020hgz c1218020hgz = (C1218020hgz) observer;
        View view = c1218020hgz.a.LIZ;
        CopyOnWriteArraySet<C1218020hgz> stores = C1I10.LJIIJ(view);
        if (stores != null && stores.remove(observer)) {
            Intrinsics.checkNotNullParameter(stores, "stores");
            if (view == null) {
                C1I10.LIZJ = stores;
            } else {
                C1I10.LJIIIIZZ(view).put(Integer.valueOf(R.id.go_), stores);
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySetLJIIJ = C1I10.LJIIJ(view);
        if ((copyOnWriteArraySetLJIIJ == null || copyOnWriteArraySetLJIIJ.isEmpty()) && view != null) {
            View.OnLayoutChangeListener onLayoutChangeListenerLJII = C1I10.LJII(view);
            if (onLayoutChangeListenerLJII != null) {
                view.removeOnLayoutChangeListener(onLayoutChangeListenerLJII);
                C1I10.LJIILL(view, null);
            }
            NextLiveData nextLiveDataLJIIIZ = C1I10.LJIIIZ(view);
            if (nextLiveDataLJIIIZ != null) {
                ToolsExtKt.runInUIThread(new ALambdaS577S0200000_52(nextLiveDataLJIIIZ, (NextLiveData<C1I11>) view, (View) 1));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeWindowSizeChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(c1218020hgz.b);
        C1EI9.LIZ("DuxWindowSizeController", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1HnH, android.view.View$OnLayoutChangeListener] */
    public final Observer<C1I11> LIZ(C1227850hwq windowSizeConfig, boolean z, InterfaceC1297170jke listener) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(windowSizeConfig, "windowSizeConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Activity activity2 = null;
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            C1EI9.LIZIZ("DuxWindowSizeController", "addWindowSizeChangeListener：only support pad or fold!", null);
            if (DuxConfig.LIZ() && (weakReference = b) != null && weakReference.get() != null) {
                WeakReference<Activity> weakReference2 = b;
                if (weakReference2 != null) {
                    activity2 = weakReference2.get();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity2, "Dux屏幕尺寸监听使用不规范：only support pad or fold!", 0));
            }
            return new Observer() { // from class: X.03Bl
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            };
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (windowSizeConfig.LIZ == null) {
            WeakReference<Activity> weakReference3 = b;
            if (weakReference3 != null && (activity = weakReference3.get()) != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            windowSizeConfig.LIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        final View view = windowSizeConfig.LIZ;
        if (view == 0) {
            C1EI9.LIZIZ("DuxWindowSizeController", "addWindowSizeChangeListener：view is null", null);
            return new Observer() { // from class: X.03Bm
                @Override // androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                }
            };
        }
        CopyOnWriteArraySet copyOnWriteArraySetLJIIJ = C1I10.LJIIJ(view);
        if (copyOnWriteArraySetLJIIJ == null) {
            copyOnWriteArraySetLJIIJ = new CopyOnWriteArraySet();
        }
        C1218020hgz c1218020hgz = new C1218020hgz(windowSizeConfig, listener);
        copyOnWriteArraySetLJIIJ.add(c1218020hgz);
        C1I10.LJIIIIZZ(view).put(Integer.valueOf(R.id.go_), copyOnWriteArraySetLJIIJ);
        if (C1I10.LJII(view) == null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = view.getWidth();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = view.getHeight();
            ?? r0 = new View.OnLayoutChangeListener() { // from class: X.1HnH
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9;
                    int i10 = i3 - i;
                    if (i10 > 0 && (i9 = i4 - i2) > 0) {
                        Ref.IntRef intRef3 = intRef;
                        if (intRef3.element == i10 && intRef2.element == i9) {
                            return;
                        }
                        intRef3.element = i10;
                        intRef2.element = i9;
                        DuxWindowSizeController duxWindowSizeController = DuxWindowSizeController.a;
                        Intrinsics.checkNotNull(view2);
                        duxWindowSizeController.LIZLLL(new Rect(i, i2, i3, i4), new Rect(i5, i6, i7, i8), view2);
                    }
                }
            };
            view.addOnLayoutChangeListener(r0);
            C1I10.LJIILL(view, r0);
        }
        if (C1I10.LJIIIZ(view) == null) {
            ToolsExtKt.runInUIThread(new ALambdaS883S0100000_52(view, 25));
        }
        if (z) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1HnA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    DuxWindowSizeController.a.LIZLLL(rect, rect, view);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addWindowSizeChangeListener: cost time ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        sb.append(",listener=");
        sb.append(listener);
        C1EI9.LIZ("DuxWindowSizeController", StringBuilderCache.release(sb));
        return c1218020hgz;
    }

    public final void LIZLLL(Rect rect, Rect rect2, View view) {
        WeakReference<Activity> weakReference;
        int i = 0;
        Activity activity = null;
        if (!DuxConfig.LIZ && !DuxConfig.LIZIZ) {
            C1EI9.LIZIZ("DuxWindowSizeController", "updateViewSize：only support pad or fold!", null);
            if (DuxConfig.LIZ() && (weakReference = b) != null && weakReference.get() != null) {
                WeakReference<Activity> weakReference2 = b;
                if (weakReference2 != null) {
                    activity = weakReference2.get();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, "Dux屏幕尺寸监听使用不规范：only support pad or fold!", 0));
                return;
            }
            return;
        }
        float f = ((DisplayMetrics) c.getValue()).density;
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (f > 0.0f && iWidth > 0 && iHeight > 0) {
            if (iWidth != rect2.width()) {
                i = 1;
            }
            if (iHeight != rect2.height()) {
                i |= 2;
            }
            C1I11 c1i11LIZLLL = C1I10.LIZLLL(view);
            C1I11 c1i11 = new C1I11(i, new AvailableWindowSize(iWidth / f, iHeight / f), c1i11LIZLLL.LIZJ, c1i11LIZLLL.LIZLLL, c1i11LIZLLL.LJ, c1i11LIZLLL.LJFF, c1i11LIZLLL.LJI, c1i11LIZLLL.LJII, c1i11LIZLLL.LJIIIIZZ, c1i11LIZLLL.LJIIIZ, c1i11LIZLLL.LJIIJ, new WeakReference(view));
            BreakPointClass breakPointClass = DuxBreakPointController.l;
            if (C648270POc.LIZ(view) != null) {
                C1I10.LJIIL(view, c1i11);
            }
            NextLiveData nextLiveDataLJIIIZ = C1I10.LJIIIZ(view);
            if (nextLiveDataLJIIIZ != null) {
                nextLiveDataLJIIIZ.postValue(c1i11);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateWindowSize: size error! density=");
        sb.append(f);
        sb.append(",width=");
        sb.append(iWidth);
        sb.append(",height=");
        sb.append(iHeight);
        C1EI9.LIZIZ("DuxWindowSizeController", StringBuilderCache.release(sb), null);
    }
}
