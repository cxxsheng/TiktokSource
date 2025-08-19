package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C122J;
import X.C126C;
import X.C197347123a;
import X.C826900WPd;
import X.InterfaceC197421125w;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameToastDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CloudGameToastController extends AbstractC197420125v {
    public static final /* synthetic */ int e = 0;
    public WeakReference<CloudGameToastDialog> c;
    public C126C d;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        LJIIJ();
        this.d = null;
    }

    public final void LJIIJ() {
        CloudGameToastDialog cloudGameToastDialog;
        WeakReference<CloudGameToastDialog> weakReference = this.c;
        if (weakReference != null && (cloudGameToastDialog = weakReference.get()) != null) {
            LJIIZILJ(cloudGameToastDialog);
        }
        this.c = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameToastController(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
    }

    public final void LJIIZILJ(CloudGameToastDialog cloudGameToastDialog) {
        C126C c126c;
        try {
            if (cloudGameToastDialog.isShowing() && cloudGameToastDialog.isAttachedToWindow()) {
                cloudGameToastDialog.dismiss();
                if (cloudGameToastDialog.isLynx() && (c126c = this.d) != null) {
                    c126c.LIZJ(null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo80", "safdisdi", "java/lang/Throwable", ProfileManager.VERSION);
            C197347123a.LIZ("CloudGameToastController", "fail to dismiss toast, cause: " + th);
        }
    }

    public static void LJIILIIL(CloudGameToastController cloudGameToastController, int i) {
        cloudGameToastController.getClass();
        String strLJIIJ = C826900WPd.LJIIJ(i);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        cloudGameToastController.LJIIL(PageSessionHandleDelay.DEFAULT, strLJIIJ);
    }

    public final void LJIIL(final long j, final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt__StringsKt.isBlank(text)) {
            return;
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && interfaceC197421125w.isShowing()) {
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController$makeText$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Context context;
                    Object objCreateFailure;
                    InterfaceC197421125w interfaceC197421125w2 = this.this$0.a.LIZ;
                    if (interfaceC197421125w2 != null && (context = interfaceC197421125w2.context()) != null) {
                        String str = text;
                        CloudGameToastController cloudGameToastController = this.this$0;
                        long j2 = j;
                        try {
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1380, (ViewGroup) null);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                            if (textView != null) {
                                textView.setText(str);
                            }
                            Intrinsics.checkNotNull(viewInflate);
                            cloudGameToastController.LJIILL(viewInflate, j2, false, false, null);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGameToastController$makeText$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            C197347123a.LIZ("CloudGameToastController", "fail to open toast, activity is not in foreground");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final int r11, final int r12, final long r13, final boolean r15) {
        /*
            r10 = this;
            r4 = r10
            X.1258 r0 = r4.a
            X.125w r0 = r0.LIZ
            if (r0 == 0) goto L18
            boolean r1 = r0.isShowing()
            r0 = 1
            if (r1 != r0) goto L18
        Le:
            java.lang.String r2 = "CloudGameToastController"
            if (r0 != 0) goto L1a
            java.lang.String r0 = "fail to open toast, cloud activity is not in foreground"
            X.C197347123a.LIZLLL(r2, r0)
            return
        L18:
            r0 = 0
            goto Le
        L1a:
            X.126C r0 = r4.d
            if (r0 == 0) goto L36
            com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus r1 = r0.getLoadStatus()
            com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus r0 = com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus.SUCCESS
            if (r1 != r0) goto L36
            r1 = 0
            r0 = 0
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController$makeLynxToast$1 r3 = new com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController$makeLynxToast$1
            r5 = r13
            r9 = r12
            r8 = r11
            r7 = r15
            r3.<init>()
            com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt.LJI(r1, r0, r0, r3)
            return
        L36:
            java.lang.String r0 = "fail to open toast, lynx toast is not ready"
            X.C197347123a.LIZLLL(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController.LJIIJJI(int, int, long, boolean):void");
    }

    public final void LJIILL(final View view, final long j, final boolean z, final boolean z2, final ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && interfaceC197421125w.isShowing()) {
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameToastController$makeToast$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Context context;
                    WindowManager.LayoutParams attributes;
                    Activity activity;
                    int iLIZJ;
                    Window window;
                    try {
                        InterfaceC197421125w interfaceC197421125w2 = this.this$0.a.LIZ;
                        if (interfaceC197421125w2 != null && (context = interfaceC197421125w2.context()) != null) {
                            final CloudGameToastController cloudGameToastController = this.this$0;
                            boolean z3 = z2;
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            View view2 = view;
                            boolean z4 = z;
                            long j2 = j;
                            cloudGameToastController.LJIIJ();
                            final CloudGameToastDialog cloudGameToastDialog = new CloudGameToastDialog(context, z3);
                            if (layoutParams2 == null) {
                                cloudGameToastDialog.setContentView(view2);
                            } else {
                                cloudGameToastDialog.setContentView(view2, layoutParams2);
                            }
                            Window window2 = cloudGameToastDialog.getWindow();
                            if (window2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 8);
                            }
                            Window window3 = cloudGameToastDialog.getWindow();
                            if (window3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 32);
                            }
                            if (!z4 && (window = cloudGameToastDialog.getWindow()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
                            }
                            Window window4 = cloudGameToastDialog.getWindow();
                            if (window4 != null) {
                                window4.setLayout(-2, -2);
                            }
                            Window window5 = cloudGameToastDialog.getWindow();
                            if (window5 != null && (attributes = window5.getAttributes()) != null) {
                                attributes.gravity = 49;
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else {
                                    activity = null;
                                }
                                if (C122J.LIZ(activity)) {
                                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(12);
                                } else {
                                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(48);
                                }
                                attributes.y = iLIZJ;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(cloudGameToastDialog);
                            cloudGameToastController.c = new WeakReference<>(cloudGameToastDialog);
                            UtilityKotlinExtentionsKt.LIZ.postDelayed(new Runnable() { // from class: X.128z
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    cloudGameToastController.LJIIZILJ(cloudGameToastDialog);
                                }
                            }, j2);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGameToastController$makeToast$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fail to open toast, view: ");
                        sb.append(view.hashCode());
                        sb.append(", cause: ");
                        sb.append(th);
                        C197347123a.LIZ("CloudGameToastController", StringBuilderCache.release(sb));
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            C197347123a.LIZ("CloudGameToastController", "fail to open toast, activity is not in foreground");
        }
    }
}
