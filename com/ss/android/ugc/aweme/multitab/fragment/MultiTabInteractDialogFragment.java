package com.ss.android.ugc.aweme.multitab.fragment;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC824700WGr;
import X.RunnableC1334280kiV;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.multitab.fragment.MultiTabInteractDialogFragment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class MultiTabInteractDialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, SceneInterface {
    public TransmitHandler c;
    public int e;
    public int f;
    public DialogWithWindowVisibility k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11367m;
    public boolean n;
    public int p;
    public final RunnableC1334280kiV d = new Runnable() { // from class: X.0kiV
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            MultiTabInteractDialogFragment multiTabInteractDialogFragment = this.a;
            MultiTabInteractDialogFragment.DialogWithWindowVisibility dialogWithWindowVisibility = multiTabInteractDialogFragment.k;
            if (dialogWithWindowVisibility != null) {
                Intrinsics.checkNotNull(dialogWithWindowVisibility);
                multiTabInteractDialogFragment.onDismiss(dialogWithWindowVisibility);
            }
        }
    };
    public boolean g = true;
    public boolean h = true;
    public int j = -1;
    public int o = -1;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/multitab/fragment/MultiTabInteractDialogFragment";
    }

    public String getSceneSimpleName() {
        return "MultiTabInteractDialogFragment";
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    /* loaded from: classes14.dex */
    public static final class DialogWithWindowVisibility extends Dialog {
        public boolean isFocus;
        public InterfaceC824700WGr listener;

        public void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__onStop$___twin___() {
            super.onStop();
        }

        public final InterfaceC824700WGr getListener() {
            return null;
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public final void setListener(InterfaceC824700WGr interfaceC824700WGr) {
        }

        public final boolean isFocus() {
            return this.isFocus;
        }

        public final void setFocus(boolean z) {
            this.isFocus = z;
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            this.isFocus = z;
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DialogWithWindowVisibility dialogWithWindowVisibility) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, false);
            }
            dialogWithWindowVisibility.com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DialogWithWindowVisibility dialogWithWindowVisibility) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, true);
            }
            dialogWithWindowVisibility.com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DialogWithWindowVisibility dialogWithWindowVisibility) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, false);
            }
            dialogWithWindowVisibility.com_ss_android_ugc_aweme_multitab_fragment_MultiTabInteractDialogFragment$DialogWithWindowVisibility__onStop$___twin___();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogWithWindowVisibility(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.isFocus = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        if (!this.n && !this.f11367m) {
            this.f11367m = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.k;
        if (dialogWithWindowVisibility != null) {
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            dialogWithWindowVisibility.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.k;
        if (dialogWithWindowVisibility != null) {
            this.l = true;
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility, null);
            DialogWithWindowVisibility dialogWithWindowVisibility2 = this.k;
            Intrinsics.checkNotNull(dialogWithWindowVisibility2);
            dialogWithWindowVisibility2.dismiss();
            if (!this.f11367m) {
                DialogWithWindowVisibility dialogWithWindowVisibility3 = this.k;
                Intrinsics.checkNotNull(dialogWithWindowVisibility3);
                onDismiss(dialogWithWindowVisibility3);
            }
            this.k = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        View view;
        View view2;
        View view3;
        FrameLayout.LayoutParams layoutParams;
        super.onStart();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.k;
        if (dialogWithWindowVisibility != null) {
            Window window = dialogWithWindowVisibility.getWindow();
            Object parent = null;
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.dimAmount = 0.0f;
                }
                if (window != null) {
                    window.setAttributes(attributes);
                }
            }
            if (this.o > 0 && (view2 = getView()) != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if (layoutParams2 != null) {
                    int i = layoutParams2.height;
                    int i2 = this.o;
                    if (i != i2) {
                        layoutParams2.height = i2;
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.gravity = 80;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                    }
                }
                Object parent2 = view2.getParent();
                if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3214));
                }
            }
            if (this.p != 0) {
                View view4 = getView();
                if (view4 != null) {
                    parent = view4.getParent();
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    view.setBackgroundColor(this.p);
                }
            }
            this.l = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialogWithWindowVisibility);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!this.n) {
            this.f11367m = false;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.l) {
            dismissInternal(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MultiTabInteractDialogFragment_onCreate_mHandler");
        this.c = transmitHandler;
        this.h = true;
        if (bundle != null) {
            this.e = bundle.getInt("android:style", 0);
            this.f = bundle.getInt("android:theme", 0);
            this.g = bundle.getBoolean("android:cancelable", true);
            this.h = bundle.getBoolean("android:showsDialog", this.h);
            this.j = bundle.getInt("android:backStackId", -1);
            this.o = bundle.getInt("app:viewHeight", -1);
            this.p = bundle.getInt("app:contentBackgroundColor", 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        if (!this.h) {
            LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
            return layoutInflaterOnGetLayoutInflater;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogWithWindowVisibility dialogWithWindowVisibility = new DialogWithWindowVisibility(contextRequireContext, this.f);
        this.k = dialogWithWindowVisibility;
        dialogWithWindowVisibility.setListener(null);
        DialogWithWindowVisibility dialog = this.k;
        Intrinsics.checkNotNull(dialog);
        int i = this.e;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i != 1 && i != 2) {
            if (i == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 24);
                }
                dialog.requestWindowFeature(1);
            }
        } else {
            dialog.requestWindowFeature(1);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility2 = this.k;
        Intrinsics.checkNotNull(dialogWithWindowVisibility2);
        Object systemService = dialogWithWindowVisibility2.getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return (LayoutInflater) systemService;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Bundle bundleOnSaveInstanceState;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        DialogWithWindowVisibility dialogWithWindowVisibility = this.k;
        if (dialogWithWindowVisibility != null && (bundleOnSaveInstanceState = dialogWithWindowVisibility.onSaveInstanceState()) != null) {
            outState.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.e;
        if (i != 0) {
            outState.putInt("android:style", i);
        }
        int i2 = this.f;
        if (i2 != 0) {
            outState.putInt("android:theme", i2);
        }
        boolean z = this.g;
        if (!z) {
            outState.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.h;
        if (!z2) {
            outState.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.j;
        if (i3 != -1) {
            outState.putInt("android:backStackId", i3);
        }
        int i4 = this.o;
        if (i4 != -1) {
            outState.putInt("app:viewHeight", i4);
        }
        int i5 = this.p;
        if (i5 != 0) {
            outState.putInt("app:contentBackgroundColor", i5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Bundle bundle2;
        DialogWithWindowVisibility dialogWithWindowVisibility;
        super.onActivityCreated(bundle);
        if (!this.h) {
            return;
        }
        View view = getView();
        if (view != null) {
            if (view.getParent() == null) {
                DialogWithWindowVisibility dialogWithWindowVisibility2 = this.k;
                Intrinsics.checkNotNull(dialogWithWindowVisibility2);
                dialogWithWindowVisibility2.setContentView(view);
            } else {
                "DialogFragment can not be attached to a container view".toString();
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (dialogWithWindowVisibility = this.k) != null) {
            dialogWithWindowVisibility.setOwnerActivity(activity);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility3 = this.k;
        if (dialogWithWindowVisibility3 != null) {
            dialogWithWindowVisibility3.setCancelable(this.g);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility4 = this.k;
        if (dialogWithWindowVisibility4 != null) {
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dialogWithWindowVisibility4, this);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility5 = this.k;
        if (dialogWithWindowVisibility5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility5, this);
        }
        if (bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            DialogWithWindowVisibility dialogWithWindowVisibility6 = this.k;
            Intrinsics.checkNotNull(dialogWithWindowVisibility6);
            dialogWithWindowVisibility6.onRestoreInstanceState(bundle2);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility7 = this.k;
        if (dialogWithWindowVisibility7 != null && (window = dialogWithWindowVisibility7.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
        }
    }

    public final void dismissInternal(boolean z, boolean z2) {
        if (this.f11367m) {
            return;
        }
        this.f11367m = true;
        this.n = false;
        DialogWithWindowVisibility dialogWithWindowVisibility = this.k;
        if (dialogWithWindowVisibility != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility, null);
            DialogWithWindowVisibility dialogWithWindowVisibility2 = this.k;
            if (dialogWithWindowVisibility2 != null) {
                dialogWithWindowVisibility2.dismiss();
            }
            if (!z2) {
                Looper looperMyLooper = Looper.myLooper();
                TransmitHandler transmitHandler = this.c;
                Intrinsics.checkNotNull(transmitHandler);
                if (Intrinsics.areEqual(looperMyLooper, transmitHandler.getLooper())) {
                    DialogWithWindowVisibility dialogWithWindowVisibility3 = this.k;
                    Intrinsics.checkNotNull(dialogWithWindowVisibility3);
                    onDismiss(dialogWithWindowVisibility3);
                } else {
                    TransmitHandler transmitHandler2 = this.c;
                    Intrinsics.checkNotNull(transmitHandler2);
                    transmitHandler2.post(this.d);
                }
            }
        }
        this.l = true;
        if (this.j >= 0) {
            requireFragmentManager().popBackStack(this.j, 1);
            this.j = -1;
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction = requireFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
