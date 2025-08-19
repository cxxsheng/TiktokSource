package com.bytedance.dux.toast;

import O.O;
import X.InterfaceC824770WGy;
import X.RunnableC844800WyJ;
import android.content.Context;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class PopupToast implements InterfaceC824770WGy, IDuxToastOperation {
    public final int LIZ = 3000;
    public final int LIZIZ = -1;
    public final int LIZJ = 3500;
    public final ToastDialog LIZLLL;
    public final ImageView LJ;
    public final TextView LJFF;
    public final View LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final TransmitHandler LJIIJJI;
    public final RunnableC844800WyJ LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public Function1<? super Boolean, Unit> LJIILLIIL;

    public final void onResume() {
        this.LJIIJ = false;
    }

    public final int getLENGTH_SHORT() {
        return this.LIZ;
    }

    public final Handler getMHandler() {
        return this.LJIIJJI;
    }

    public final void showToast() {
        showToast(0, 0, 17, this.LIZIZ);
    }

    public final void LIZ() {
        Window window = this.LIZLLL.getWindow();
        Intrinsics.checkNotNull(window);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 32);
        this.LIZLLL.setCancelable(false);
        this.LIZLLL.setCanceledOnTouchOutside(false);
    }

    @Override // com.bytedance.dux.toast.IDuxToastOperation
    public void dismiss() {
        try {
            hidePopupToast();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.pop5", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public final void onDestroy() {
        if (!this.LJIIIZ && !this.LJIIJ) {
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIIL);
            hidePopupToast();
            this.LJIIIZ = true;
        }
    }

    public final void onPause() {
        if (!this.LJIIIZ && !this.LJIIJ) {
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIIL);
            hidePopupToast();
            this.LJIIJ = true;
        }
    }

    public final void allowClickable() {
        Window window = this.LIZLLL.getWindow();
        Intrinsics.checkNotNull(window);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
        Window window2 = this.LIZLLL.getWindow();
        Intrinsics.checkNotNull(window2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8);
        Window window3 = this.LIZLLL.getWindow();
        Intrinsics.checkNotNull(window3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 16);
    }

    public final void hidePopupToast() {
        if (this.LJIIIZ) {
            return;
        }
        try {
            if (this.LIZLLL.isShowing() && this.LIZLLL.getAttachedToWindow()) {
                this.LIZLLL.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.pop5", "hipoptoa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setShowOffset(int i, int i2) {
        this.LJIILIIL = i;
        this.LJIILJJIL = i2;
    }

    @Override // com.bytedance.dux.toast.IDuxToastOperation
    public void makeShow(int i, int i2) {
        try {
            showToast(0, 0, i2, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.pop5", "maks", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            ToolsExtKt.LIZ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WyJ] */
    public PopupToast(Context context, View view) {
        ImageView imageView;
        TextView textView;
        this.LJII = view;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PopupToast_<init>_mHandler");
        this.LJIIJJI = transmitHandler;
        this.LJIIL = new Runnable() { // from class: X.0WyJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.hidePopupToast();
            }
        };
        this.LJIILL = -1;
        this.LJIILLIIL = AFLambdaS378S0000000_20.get$arr$(28);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNull(context);
        ToastDialog toastDialog = new ToastDialog(context, R.style.__res_0x7f120752);
        this.LIZLLL = toastDialog;
        try {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d0c25, (ViewGroup) null);
            this.LJI = viewInflate;
            if (viewInflate == null) {
                imageView = null;
            } else {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            }
            this.LJ = imageView;
            if (viewInflate == null) {
                textView = null;
            } else {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            }
            this.LJFF = textView;
            this.LJIIIIZZ = viewInflate != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r7_res_0x7f0aae49) : null;
            if (view != null) {
                toastDialog.setContentView(view);
            } else if (viewInflate != null) {
                Intrinsics.checkNotNull(viewInflate);
                toastDialog.setContentView(viewInflate);
            }
            Window window = toastDialog.getWindow();
            Intrinsics.checkNotNull(window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            Window window2 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 32);
            Window window3 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 16);
            Window window4 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window4);
            window4.setLayout(-2, -2);
            Window window5 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window5);
            float f = 10;
            Integer num = 10;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            Window window6 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window6).setTag("ignore_eye_protection");
            Window window7 = toastDialog.getWindow();
            Intrinsics.checkNotNull(window7);
            window7.setGravity(17);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.du.toa.pop5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void showToast(int i, int i2, int i3, int i4) {
        LIZIZ(this, i, null, i2, i4, i3);
    }

    public static void LIZJ(PopupToast popupToast, CharSequence charSequence, int i, int i2, int i3) {
        int i4 = i2;
        int i5 = i;
        if ((i3 & 4) != 0) {
            i5 = popupToast.LIZ;
        }
        if ((i3 & 8) != 0) {
            i4 = 17;
        }
        popupToast.getClass();
        LIZIZ(popupToast, 0, charSequence, 0, i5, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd A[Catch: Exception -> 0x00c6, TryCatch #0 {Exception -> 0x00c6, blocks: (B:46:0x006e, B:48:0x00bd), top: B:53:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final com.bytedance.dux.toast.PopupToast r4, int r5, java.lang.CharSequence r6, int r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.toast.PopupToast.LIZIZ(com.bytedance.dux.toast.PopupToast, int, java.lang.CharSequence, int, int, int):void");
    }
}
