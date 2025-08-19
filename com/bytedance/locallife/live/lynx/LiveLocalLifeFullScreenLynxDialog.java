package com.bytedance.locallife.live.lynx;

import X.C1511570pKS;
import X.C2321541FnJ;
import X.InterfaceC2321571FnM;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveLocalLifeFullScreenLynxDialog extends DialogFragment {
    public Map<String, Object> dialogData;
    public final C1511570pKS liveLocalLifeLynxViewListener;
    public C2321541FnJ lynxView;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;
    public final String uniqueKey;
    public String uri;

    public final Map<String, Object> getDialogData() {
        return this.dialogData;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public final String getUri() {
        return this.uri;
    }

    public LiveLocalLifeFullScreenLynxDialog() {
        this("");
    }

    private final void setStatusBarTransparent() {
        final Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1Y
                public View a;

                /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x0014, B:8:0x0018, B:10:0x001e, B:12:0x0023, B:13:0x0027, B:15:0x002b, B:17:0x002f, B:18:0x0033, B:20:0x0040, B:22:0x0044), top: B:35:0x0001 }] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onPreDraw() {
                    /*
                        r7 = this;
                        r4 = 0
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 != 0) goto L14
                        android.view.Window r0 = r1     // Catch: java.lang.Exception -> L50
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Exception -> L50
                        r0 = 16908335(0x102002f, float:2.387736E-38)
                        android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Exception -> L50
                        r7.a = r0     // Catch: java.lang.Exception -> L50
                    L14:
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L4c
                        android.graphics.drawable.Drawable r0 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L40
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        r1 = 0
                        if (r0 == 0) goto L3e
                        android.graphics.drawable.Drawable r0 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                    L27:
                        boolean r0 = r0 instanceof android.graphics.drawable.ColorDrawable     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L40
                        android.view.View r0 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r0 == 0) goto L33
                        android.graphics.drawable.Drawable r1 = r0.getBackground()     // Catch: java.lang.Exception -> L50
                    L33:
                        java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L50
                        android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1     // Catch: java.lang.Exception -> L50
                        r1.setColor(r4)     // Catch: java.lang.Exception -> L50
                        goto L4c
                    L3e:
                        r0 = r1
                        goto L27
                    L40:
                        android.view.View r1 = r7.a     // Catch: java.lang.Exception -> L50
                        if (r1 == 0) goto L4c
                        android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable     // Catch: java.lang.Exception -> L50
                        r0.<init>(r4)     // Catch: java.lang.Exception -> L50
                        r1.setBackground(r0)     // Catch: java.lang.Exception -> L50
                    L4c:
                        r6 = 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r4
                        return r6
                    L50:
                        r5 = move-exception
                        java.lang.String r3 = "c.b.lo.l.ly.LiveLocalLifeFullScreenLynxDialog$setStatusBarTransparent$1"
                        java.lang.String r2 = "com_bytedance_locallife_live_lynx_LiveLocalLifeFullScreenLynxDialog$setStatusBarTransparent$1__onPreDraw$___twin___"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                        r6 = 0
                        java.lang.Class<X.0e1Y> r0 = X.ViewTreeObserverOnPreDrawListenerC1077010e1Y.class
                        java.lang.String r0 = r0.getName()
                        java.lang.String r3 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.checkClassName(r0)
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r5 = "predraw false "
                        r0.append(r5)
                        r0.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        android.os.Trace.beginSection(r0)
                        int r0 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount
                        int r0 = r0 + 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r0
                        X.0XNK r2 = X.C0XNK.LJII
                        java.lang.String r0 = "false"
                        java.lang.String[] r1 = new java.lang.String[]{r0}
                        java.lang.String r0 = "onPreDraw"
                        r2.LJIILIIL(r0, r4, r1)
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0.append(r5)
                        r0.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                        java.lang.String r2 = "OnPreDrawLancet"
                        com.ss.android.agilelogger.ALog.e(r2, r0)
                        boolean r0 = X.C1077710e2g.LIZ()
                        if (r0 == 0) goto Ld5
                        int r1 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount
                        int r0 = X.C1077710e2g.LIZ
                        if (r1 < r0) goto Ld5
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.cancelCount = r4
                        int r1 = com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.reportCount
                        int r0 = r1 + 1
                        com.ss.android.ugc.aweme.lancet.OnPreDrawLancet.reportCount = r0
                        int r0 = r1 % 240
                        if (r0 != 0) goto Ld5
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "OnPreDrawLancet "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.crash.Ensure.ensureNotReachHere(r0)
                        com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger r1 = com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.LIZ
                        java.lang.Throwable r0 = new java.lang.Throwable
                        r0.<init>()
                        r1.e(r2, r3, r0)
                    Ld5:
                        android.os.Trace.endSection()
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1077010e1Y.onPreDraw():boolean");
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
                attributes.flags |= 2;
            }
            window.setAttributes(attributes);
            int i = Build.VERSION.SDK_INT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            if (i > 29) {
                WindowInsetsController insetsController = window.getInsetsController();
                if (insetsController != null) {
                    insetsController.setSystemBarsAppearance(16, 16);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 16);
            }
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void setDialogData(Map<String, Object> map) {
        this.dialogData = map;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setStatusBarTransparent();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a0c);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0pKS] */
    public LiveLocalLifeFullScreenLynxDialog(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.uniqueKey = uniqueKey;
        this.liveLocalLifeLynxViewListener = new InterfaceC2321571FnM() { // from class: X.0pKS
            @Override // X.InterfaceC2321571FnM
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321571FnM
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.dismiss();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDismiss(android.content.DialogInterface r6) {
        /*
            r5 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.onDismiss(r6)
            r3 = 1
            java.lang.String r2 = "live_life_full_screen_dialog_release"
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LJII(r1, r0, r2)     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L2c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L2c
            goto L2d
        L20:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.l.ex.liv390"
            java.lang.String r0 = "gva"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L2c:
            r3 = 0
        L2d:
            r2 = 0
            if (r3 == 0) goto L41
            X.1FnJ r1 = r5.lynxView
            if (r1 == 0) goto L39
            java.lang.String r0 = "liveLifePopupClosed"
            r1.onEvent(r0, r2)
        L39:
            X.0pKU r0 = new X.0pKU
            r0.<init>()
            X.C952350amU.LIZLLL(r0)
        L41:
            android.app.Dialog r0 = r5.getDialog()
            if (r0 == 0) goto L61
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L61
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            boolean r0 = r1.isAlive()
            if (r0 == 0) goto L60
            android.view.ViewTreeObserver$OnPreDrawListener r0 = r5.onPreDrawListener
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(r1, r0)
        L60:
            return
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.lynx.LiveLocalLifeFullScreenLynxDialog.onDismiss(android.content.DialogInterface):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.isDestroyed()) {
            return;
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.liv617", "s", "java/lang/Exception", ProfileManager.VERSION);
            LiveLifeSaaSUtil.LJ().e("fullDialog", "", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1153));
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "it.context");
            C2321541FnJ c2321541FnJ = new C2321541FnJ(6, context2, this.uniqueKey);
            C2321541FnJ.LIZ(c2321541FnJ, this.uri, this.dialogData, 0, 4);
            c2321541FnJ.setListener(this.liveLocalLifeLynxViewListener);
            this.lynxView = c2321541FnJ;
            frameLayout.addView(c2321541FnJ, -1, -1);
            return frameLayout;
        }
        return null;
    }
}
