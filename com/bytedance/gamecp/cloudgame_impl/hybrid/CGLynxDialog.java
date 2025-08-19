package com.bytedance.gamecp.cloudgame_impl.hybrid;

import X.AnonymousClass1290;
import X.C0PLD;
import X.C122J;
import X.C1261570ipE;
import X.C126C;
import X.C126F;
import X.C12A7;
import X.C818860VxZ;
import X.C846970X4i;
import X.InterfaceC197516129n;
import Y.ADListenerS720S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxDismissReason;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CGLynxDialog extends Dialog {
    public static final C12A7 Companion = new Object() { // from class: X.12A7
    };
    public final C126F attachLynxViewListener;
    public final C126C cgLynxCard;
    public AnonymousClass1290 dialogListener;
    public CGLynxDismissReason dismissReason;
    public boolean isDialogClosed;
    public ViewGroup rootView;

    public void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final AnonymousClass1290 getDialogListener() {
        return this.dialogListener;
    }

    public final CGLynxDismissReason getDismissReason() {
        return this.dismissReason;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isDialogClosed = true;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            this.cgLynxCard.LIZJ(viewGroup);
        }
        AnonymousClass1290 anonymousClass1290 = this.dialogListener;
        if (anonymousClass1290 != null) {
            anonymousClass1290.onDetach();
        }
    }

    private final void fitScreen() {
        WindowManager.LayoutParams attributes;
        if (Build.VERSION.SDK_INT >= 28) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public final void setDialogListener(AnonymousClass1290 anonymousClass1290) {
        this.dialogListener = anonymousClass1290;
    }

    public final void setDismissReason(CGLynxDismissReason cGLynxDismissReason) {
        Intrinsics.checkNotNullParameter(cGLynxDismissReason, "<set-?>");
        this.dismissReason = cGLynxDismissReason;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CGLynxDialog cGLynxDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGLynxDialog, false);
        }
        cGLynxDialog.com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CGLynxDialog cGLynxDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGLynxDialog, true);
        }
        cGLynxDialog.com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CGLynxDialog cGLynxDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cGLynxDialog, false);
        }
        cGLynxDialog.com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxDialog__onStop$___twin___();
    }

    public final void dismissCGLynxDialog(CGLynxDismissReason dismissReason) {
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        this.dismissReason = dismissReason;
        C122J.LIZIZ(this);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1376);
        this.isDialogClosed = false;
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (this.cgLynxCard.getCgLynxConfig().LJ == CGLynxContainerLevel.INIT_CONTAINER_TOP_LAYER) {
            C846970X4i.LIZ(getWindow());
        } else {
            C846970X4i.LIZ(getWindow());
            C846970X4i.LIZIZ(getWindow());
            fitScreen();
            if (C122J.LIZ(C0PLD.LIZ(getContext())) && (window = getWindow()) != null) {
                window.setType(1000);
            }
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1284
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AnonymousClass1290 dialogListener = this.a.getDialogListener();
                if (dialogListener != null) {
                    dialogListener.onShow();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS720S0100000_39(this, 2));
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.126f
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                AnonymousClass1290 dialogListener = this.a.getDialogListener();
                if (dialogListener != null) {
                    dialogListener.LIZIZ(this.a);
                }
                this.a.cgLynxCard.LJII(CGLynxContainerLifeCycle.CONTAINER_BACKPRESSED.getValue(), "cg.onLynxContainerLifeCycle", null);
                return this.a.cgLynxCard.getCgLynxConfig().LJIIJJI;
            }
        });
        this.rootView = (ViewGroup) findViewById(R.id.gm_);
        this.cgLynxCard.LIZ(this.attachLynxViewListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.126F] */
    public CGLynxDialog(Context context, int i, C126C cgLynxCard) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cgLynxCard, "cgLynxCard");
        this.cgLynxCard = cgLynxCard;
        this.dismissReason = CGLynxDismissReason.DEFAULT;
        this.attachLynxViewListener = new InterfaceC197516129n() { // from class: X.126F
            @Override // X.InterfaceC197516129n
            public final String getTag() {
                return "ATTACH_LYNX_VIEW_LISTENER_TAG";
            }

            @Override // X.InterfaceC197516129n
            public final void onLoadSuccess() {
                CGLynxDialog cGLynxDialog = this.LIZ;
                if (cGLynxDialog.isDialogClosed) {
                    C197347123a.LIZLLL("CGLynxDialog", "fail to attach lynx view because dialog is dismissed");
                    return;
                }
                ViewGroup viewGroup = cGLynxDialog.rootView;
                if (viewGroup != null) {
                    cGLynxDialog.cgLynxCard.LIZIZ(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                }
            }

            @Override // X.InterfaceC197516129n
            public final void LIZIZ(Integer num, String str) throws Throwable {
                CGLynxDialog cGLynxDialog = this.LIZ;
                if (cGLynxDialog.isDialogClosed) {
                    C197347123a.LIZLLL("CGLynxDialog", "fail to do fallback behavior because dialog is dismissed");
                    return;
                }
                int i2 = C197350123d.LIZ[cGLynxDialog.cgLynxCard.getCgLynxConfig().LJIIIIZZ.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        CGLynxDialog cGLynxDialog2 = this.LIZ;
                        ViewGroup viewGroup = cGLynxDialog2.rootView;
                        if (viewGroup != null) {
                            cGLynxDialog2.cgLynxCard.LIZIZ(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                        }
                        final CGLynxDialog cGLynxDialog3 = this.LIZ;
                        cGLynxDialog3.cgLynxCard.LJIIIIZZ(this, new InterfaceC1272504rg() { // from class: X.127a
                            @Override // X.InterfaceC1272504rg
                            public final void onClose() {
                                cGLynxDialog3.dismissCGLynxDialog(CGLynxDismissReason.ERROR_PAGE_CLOSE);
                            }

                            @Override // X.InterfaceC1272504rg
                            public final void LIZ() {
                                CGLynxDialog cGLynxDialog4 = cGLynxDialog3;
                                ViewGroup viewGroup2 = cGLynxDialog4.rootView;
                                if (viewGroup2 != null) {
                                    cGLynxDialog4.cgLynxCard.LIZJ(viewGroup2);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                this.LIZ.dismissCGLynxDialog(CGLynxDismissReason.FALLBACK_CLOSE);
            }
        };
    }
}
