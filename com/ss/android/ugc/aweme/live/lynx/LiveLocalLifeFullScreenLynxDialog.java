package com.ss.android.ugc.aweme.live.lynx;

import X.C1511580pKT;
import X.C2321491FnE;
import X.InterfaceC2321521FnH;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveLocalLifeFullScreenLynxDialog extends DialogFragment {
    public Map<String, Object> dialogData;
    public final C1511580pKT liveLocalLifeLynxViewListener;
    public C2321491FnE lynxView;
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
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1a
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
                        java.lang.String r3 = "c.s.a.u.aw.l.ly.LiveLocalLifeFullScreenLynxDialog$setStatusBarTransparent$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_live_lynx_LiveLocalLifeFullScreenLynxDialog$setStatusBarTransparent$1__onPreDraw$___twin___"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                        r6 = 0
                        java.lang.Class<X.0e1a> r0 = X.ViewTreeObserverOnPreDrawListenerC1077030e1a.class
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
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC1077030e1a.onPreDraw():boolean");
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

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0pKT] */
    public LiveLocalLifeFullScreenLynxDialog(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.uniqueKey = uniqueKey;
        this.liveLocalLifeLynxViewListener = new InterfaceC2321521FnH() { // from class: X.0pKT
            @Override // X.InterfaceC2321521FnH
            public final void onSuccess() {
            }

            @Override // X.InterfaceC2321521FnH
            public final void onFail(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.dismiss();
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Window window;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        try {
            if (ABManager.getInstance().getIntValue(true, "live_life_full_screen_dialog_release", 31744, 0) == 0) {
                C2321491FnE c2321491FnE = this.lynxView;
                if (c2321491FnE != null) {
                    c2321491FnE.onEvent("liveLifePopupClosed", null);
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0pKV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2321491FnE c2321491FnE2 = this.a.lynxView;
                        if (c2321491FnE2 != null) {
                            c2321491FnE2.LIZLLL();
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv390", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
            }
        }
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ly.liv617", "s", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("fullDialog", "", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3048));
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C2321491FnE c2321491FnE = new C2321491FnE(6, context2, this.uniqueKey);
            C2321491FnE.LIZ(c2321491FnE, this.uri, this.dialogData, 0, 4);
            c2321491FnE.setListener(this.liveLocalLifeLynxViewListener);
            this.lynxView = c2321491FnE;
            frameLayout.addView(c2321491FnE, -1, -1);
            return frameLayout;
        }
        return null;
    }
}
