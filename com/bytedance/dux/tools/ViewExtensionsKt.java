package com.bytedance.dux.tools;

import X.C564240Lxr;
import X.C564260Lxt;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ViewExtensionsKt {
    public static final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final boolean isVisibile(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static final void makeGone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final boolean LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 8) {
            return true;
        }
        return false;
    }

    public static final Bitmap LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static final void LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
    }

    public static final void LJIIJJI(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            LJIIIIZZ(view);
        } else {
            makeGone(view);
        }
    }

    public static final void expandTouchArea(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LIZIZ(view, i, i, false);
    }

    public static final void LJIIJ(View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (view != null && view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            LJIIIZ(view);
        }
        viewGroup.addView(view);
    }

    public static final void clipCorner(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOutlineProvider(new C564260Lxt(f, view, true, true, true, true));
        view.setClipToOutline(true);
    }

    public static final void setEnable(ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        viewGroup.setEnabled(z);
        Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
        while (it.hasNext()) {
            it.next().setEnabled(z);
        }
    }

    public static final void LIZJ(final int i, final int i2, final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.045H
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                        int iWidth = (i - rect.width()) / 2;
                        int iHeight = (i2 - rect.height()) / 2;
                        int i3 = 0;
                        if (iWidth < 0) {
                            iWidth = 0;
                        }
                        if (iHeight < 0) {
                            iHeight = 0;
                        }
                        int width = rect.right + iWidth;
                        int width2 = rect.left - iWidth;
                        int i4 = rect.top - iHeight;
                        int i5 = rect.bottom + iHeight;
                        if (width > viewGroup.getWidth()) {
                            width2 -= width - viewGroup.getWidth();
                            width = viewGroup.getWidth();
                        }
                        if (i4 < 0) {
                            i5 += -i4;
                        } else {
                            i3 = i4;
                        }
                        rect.left = width2;
                        rect.top = i3;
                        rect.right = width;
                        rect.bottom = i5;
                        viewGroup.setTouchDelegate(new TouchDelegate(rect, view));
                    }
                });
            }
        }
    }

    public static final void LIZ(View view, float f, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int i2 = view.getLayoutParams().width;
        int i3 = view.getLayoutParams().height;
        if (i2 > 0) {
            view.getLayoutParams().width = (int) (i2 * f);
        }
        if (i3 > 0) {
            int iCoerceAtMost = (int) (i3 * f);
            if (i > 0) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, i);
            }
            view.getLayoutParams().height = iCoerceAtMost;
        }
        if (view instanceof TextView) {
            try {
                ((TextView) view).setTextSize(0, ((TextView) view).getTextSize() * f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.t.vie30", "adaptFontScale", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup.getChildAt(i4);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                LIZ(childAt, f, i);
            }
        }
    }

    public static final void LIZIZ(final View view, final int i, final int i2, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.045J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                        int iWidth = (i - rect.width()) / 2;
                        int iHeight = (i2 - rect.height()) / 2;
                        if (iWidth < 0 && !z) {
                            iWidth = 0;
                        }
                        if (iHeight < 0 && !z) {
                            iHeight = 0;
                        }
                        rect.left -= iWidth;
                        rect.top -= iHeight;
                        rect.right += iWidth;
                        rect.bottom += iHeight;
                        viewGroup.setTouchDelegate(new TouchDelegate(rect, view));
                    }
                });
            }
        }
    }

    public static final void increaseHitAreaForViews(final View view, final int i, final int i2, final View... views) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(views, "views");
        final C564240Lxr c564240Lxr = new C564240Lxr(view, new Rect());
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Lxs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View[] viewArr = views;
                int i3 = i;
                int i4 = i2;
                C564240Lxr c564240Lxr2 = c564240Lxr;
                for (View view2 : viewArr) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view2, rect);
                    int iWidth = (i3 - rect.width()) / 2;
                    int iHeight = (i4 - rect.height()) / 2;
                    if (iWidth < 0) {
                        iWidth = 0;
                    }
                    if (iHeight < 0) {
                        iHeight = 0;
                    }
                    rect.left -= iWidth;
                    rect.top -= iHeight;
                    rect.right += iWidth;
                    rect.bottom += iHeight;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, view2);
                    c564240Lxr2.getClass();
                    ((ArrayList) c564240Lxr2.LIZ).add(touchDelegate);
                }
                view.setTouchDelegate(c564240Lxr);
            }
        });
    }

    public static final void LIZLLL(final View view, final int i, final int i2, final int i3, final int i4) {
        View view2;
        Object parent = null;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Lwk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.setEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    rect.top -= i2;
                    rect.bottom += i4;
                    rect.left -= i;
                    rect.right += i3;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                    if (View.class.isInstance(view.getParent())) {
                        Object parent2 = view.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        ((View) parent2).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
    }
}
