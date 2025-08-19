package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import X.HandlerC1213870haI;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupWindow;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.SlidableLinearLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScreenshotPopupWindow {
    public static PopupWindow LIZ;
    public static final HandlerC1213870haI LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0c42  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0207  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v338, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v342 */
    /* JADX WARN: Type inference failed for: r0v343 */
    /* JADX WARN: Type inference failed for: r10v19, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v30, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v34, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v22, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.0haJ] */
    /* JADX WARN: Type inference failed for: r1v32, types: [X.0haK] */
    /* JADX WARN: Type inference failed for: r1v51, types: [X.0haJ] */
    /* JADX WARN: Type inference failed for: r6v39, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.view.View, android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.widget.PopupWindow LIZJ(androidx.fragment.app.FragmentActivity r30, java.lang.String r31, X.InterfaceC1659530tB6 r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3149
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupWindow.LIZJ(androidx.fragment.app.FragmentActivity, java.lang.String, X.0tB6):android.widget.PopupWindow");
    }

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0haI
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                PopupWindow popupWindow;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == -11111 && (popupWindow = ScreenshotPopupWindow.LIZ) != null) {
                        ScreenshotPopupWindow.LIZIZ(popupWindow);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ScreenshotPopupWindow_<clinit>_handler");
        LIZIZ = (HandlerC1213870haI) transmitHandler;
    }

    public static void LIZIZ(PopupWindow popupWindow) {
        SlidableLinearLayout slidableLinearLayout;
        View contentView = popupWindow.getContentView();
        if (!(contentView instanceof SlidableLinearLayout) || (slidableLinearLayout = (SlidableLinearLayout) contentView) == null || slidableLinearLayout.getDismissAnimator().isRunning()) {
            return;
        }
        if (slidableLinearLayout.getResetAnimator().isRunning()) {
            slidableLinearLayout.getResetAnimator().cancel();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
    }

    public static boolean LIZ(FragmentActivity fragmentActivity, int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow()), i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || !viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isShown()) {
            return true;
        }
        Rect rect = new Rect();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
        if (i2 > rect.bottom) {
            return true;
        }
        return false;
    }
}
