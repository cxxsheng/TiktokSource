package com.bytedance.gamecp.cloudgame_impl.dialog;

import X.C123T;
import X.C123V;
import X.C846970X4i;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameAnnouncementDialog extends DialogFragment implements ByteXGenericLifecycleObserver {
    public static final C123V Companion = new Object() { // from class: X.123V
    };
    public C123T builder;
    public View contentView;
    public HybridCard innerHybridCard;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onInit();
        }
    }

    public CloudGameAnnouncementDialog() {
        getLifecycle().addObserver(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getLifecycle().removeObserver(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onInit() {
        Window window;
        Dialog dialog = getDialog();
        Window window2 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C846970X4i.LIZ(window);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window2 = dialog2.getWindow();
        }
        C846970X4i.LIZIZ(window2);
        setCancelable(false);
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        Window window2;
        super.onResume();
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.onResume();
        }
        Dialog dialog = getDialog();
        Window window3 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C846970X4i.LIZ(window);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window3 = dialog2.getWindow();
        }
        C846970X4i.LIZIZ(window3);
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setLayout(-1, -1);
        }
    }

    public final void setBuilder(C123T builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.123T r2 = r6.builder
            if (r2 == 0) goto L89
            X.1258 r1 = r2.LIZ
            r5 = 0
            if (r1 == 0) goto L25
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameAnnouncementHelper r0 = r1.LJIL
            if (r0 == 0) goto L18
            com.bytedance.android.annie.api.card.HybridCard r4 = r0.c
            if (r4 != 0) goto L20
            if (r1 == 0) goto L25
        L18:
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameAnnouncementHelper r0 = r1.LJIL
            if (r0 == 0) goto L25
            com.bytedance.android.annie.api.card.HybridCard r4 = r0.LJIILIIL()
        L20:
            java.lang.String r3 = "CloudGameAnnouncementDialog"
            if (r4 == 0) goto L59
            goto L27
        L25:
            r4 = r5
            goto L20
        L27:
            android.view.ViewParent r1 = r4.getParent()     // Catch: java.lang.Throwable -> L76
            boolean r0 = r1 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L36
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L36
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r4)     // Catch: java.lang.Throwable -> L76
        L36:
            android.view.View r2 = r6.contentView     // Catch: java.lang.Throwable -> L76
            if (r2 != 0) goto L40
            java.lang.String r0 = "contentView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L76
            r2 = r5
        L40:
            boolean r0 = r2 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L51
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L51
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams     // Catch: java.lang.Throwable -> L76
            r0 = -1
            r1.<init>(r0, r0)     // Catch: java.lang.Throwable -> L76
            r2.addView(r4, r1)     // Catch: java.lang.Throwable -> L76
        L51:
            java.lang.String r0 = "fetch cache success."
            X.C197347123a.LIZLLL(r3, r0)     // Catch: java.lang.Throwable -> L76
            r6.innerHybridCard = r4     // Catch: java.lang.Throwable -> L76
            return
        L59:
            r6.innerHybridCard = r5     // Catch: java.lang.Throwable -> L76
            X.1258 r0 = r2.LIZ     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L6b
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r1 = r0.LJ     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L6b
            X.123U r0 = new X.123U     // Catch: java.lang.Throwable -> L76
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L76
            com.bytedance.android.annie.util.ThreadUtils.LIZJ(r0)     // Catch: java.lang.Throwable -> L76
        L6b:
            java.lang.String r0 = "fetch cache failed, just dismiss."
            X.C197347123a.LIZLLL(r3, r0)     // Catch: java.lang.Throwable -> L76
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L76
            return
        L76:
            r4 = move-exception
            java.lang.String r3 = "c.b.g.cl.di.clo90"
            java.lang.String r2 = "ovcr"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameAnnouncementDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1377, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
