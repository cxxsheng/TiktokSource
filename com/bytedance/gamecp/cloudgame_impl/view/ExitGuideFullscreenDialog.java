package com.bytedance.gamecp.cloudgame_impl.view;

import X.AnonymousClass1258;
import X.C123O;
import X.C197347123a;
import X.C846970X4i;
import X.InterfaceC197421125w;
import X.RunnableC648250POa;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ExitGuideFullscreenDialog extends DialogFragment {
    public static final C123O Companion = new Object() { // from class: X.123O
    };
    public HybridCard innerHybridCard;
    public long lastBackPressClickTime = -1;
    public AnonymousClass1258 middleWire;

    public final long getLastBackPressClickTime() {
        return this.lastBackPressClickTime;
    }

    public final AnonymousClass1258 getMiddleWire() {
        return this.middleWire;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.onPause();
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

    public final void setLastBackPressClickTime(long j) {
        this.lastBackPressClickTime = j;
    }

    public final void setMiddleWire(AnonymousClass1258 anonymousClass1258) {
        this.middleWire = anonymousClass1258;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.123N
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                InterfaceC197421125w interfaceC197421125w;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    if (System.currentTimeMillis() - this.a.getLastBackPressClickTime() < 1500) {
                        AnonymousClass1258 middleWire = this.a.getMiddleWire();
                        if (middleWire != null && (interfaceC197421125w = middleWire.LIZ) != null) {
                            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc("guide_quit", CloudGameCloseStatus.USER_STOP));
                        }
                        return true;
                    }
                    this.a.dismissAllowingStateLoss();
                    return true;
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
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
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        HybridCard hybridCard;
        ViewGroup viewGroup2;
        CloudGameDialogHelper cloudGameDialogHelper;
        InterfaceC197421125w interfaceC197421125w;
        CloudGameDialogHelper cloudGameDialogHelper2;
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1371, viewGroup, false);
        AnonymousClass1258 anonymousClass1258 = this.middleWire;
        ViewGroup viewGroup3 = null;
        context = null;
        Context context = null;
        if (anonymousClass1258 != null && (cloudGameDialogHelper2 = anonymousClass1258.LJ) != null) {
            hybridCard = cloudGameDialogHelper2.d;
        } else {
            hybridCard = null;
        }
        try {
            if (hybridCard != null) {
                ViewParent parent = hybridCard.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, hybridCard);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                    viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
                if (viewGroup3 != null) {
                    viewGroup3.addView(hybridCard, new FrameLayout.LayoutParams(-1, -1));
                }
                this.innerHybridCard = hybridCard;
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            if (anonymousClass1258 != null && (cloudGameDialogHelper = anonymousClass1258.LJ) != null) {
                ThreadUtils.LIZJ(new RunnableC648250POa(cloudGameDialogHelper));
                AnonymousClass1258 anonymousClass12582 = this.middleWire;
                if (anonymousClass12582 != null && (interfaceC197421125w = anonymousClass12582.LIZ) != null) {
                    context = interfaceC197421125w.context();
                }
                cloudGameDialogHelper.LJIILJJIL(context, "guide_quit");
            }
            C197347123a.LIZLLL("ExitGuideFullscreenDialog", "exit guide lynxCache get null");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.v.exi3", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZIZ("ExitGuideFullscreenDialog", "exit guide add lynx fail", e);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }
}
