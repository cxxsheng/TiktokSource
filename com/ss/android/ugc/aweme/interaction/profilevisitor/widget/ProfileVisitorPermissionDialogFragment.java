package com.ss.android.ugc.aweme.interaction.profilevisitor.widget;

import X.AnonymousClass1164;
import X.C1464305hW;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class ProfileVisitorPermissionDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1464305hW Companion = new C1464305hW();
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public boolean mCallCancel;
    public Function1<? super Boolean, Unit> mOnDismissListener;
    public int mPeekHeight = UnitUtils.dp2px(375.0d);
    public DmtSettingSwitch mSwitchButton;
    public View mSwitchOffIcon;

    @JvmStatic
    public static final ProfileVisitorPermissionDialogFragment show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1464305hW.LIZ(fragmentManager);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/profilevisitor/widget/ProfileVisitorPermissionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileVisitorPermissionDialogFragment";
    }

    private final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05hZ
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.pro26.w.pro211", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        if (!this.mCallCancel && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
        super.onStop();
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    private final void setPeekHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(this.mPeekHeight);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.mPeekHeight;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        setBottomSheetCallback();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        View view3 = getView();
        if (view3 != null) {
            TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.05hX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
    }

    public final void onDialogShow() {
        Object parent;
        int measuredHeight;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2999));
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.lal)) != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight = this.mPeekHeight;
        }
        this.mPeekHeight = measuredHeight;
        setPeekHeight();
    }

    public final void setOnDismissCallback(Function1<? super Boolean, Unit> function1) {
        this.mOnDismissListener = function1;
    }

    @JvmStatic
    public static final ProfileVisitorPermissionDialogFragment newInstance(Bundle bundle) {
        Companion.getClass();
        return new ProfileVisitorPermissionDialogFragment();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a62);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public final void changeSwitchOffIcon(boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        View view = this.mSwitchOffIcon;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        View view2 = this.mSwitchOffIcon;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
            float f2 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
            if (viewPropertyAnimatorScaleX != null) {
                if (!z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(f2);
                if (viewPropertyAnimatorScaleY != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null) {
                    duration.start();
                }
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05ha
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05hY
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super Boolean, Unit> function1 = this.mOnDismissListener;
        if (function1 != null) {
            DmtSettingSwitch dmtSettingSwitch = this.mSwitchButton;
            boolean z = false;
            if (dmtSettingSwitch != null && dmtSettingSwitch.isChecked()) {
                z = true;
            }
            function1.invoke(Boolean.valueOf(z));
        }
    }

    private final void initView(View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        boolean z;
        float f;
        ViewPropertyAnimator duration;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zol);
        String str = "";
        if (textView != null) {
            ProfileVisitorTextSetting.LIZ.getClass();
            String profileVisitorDialogHintTitle = ProfileVisitorTextSetting.LIZ().getProfileVisitorDialogHintTitle();
            if (profileVisitorDialogHintTitle == null && (profileVisitorDialogHintTitle = ProfileVisitorTextSetting.LIZIZ.getProfileVisitorDialogHintTitle()) == null) {
                profileVisitorDialogHintTitle = "";
            }
            textView.setText(profileVisitorDialogHintTitle);
        }
        if (textView2 != null) {
            ProfileVisitorTextSetting.LIZ.getClass();
            String profileVisitorDialogHintContent = ProfileVisitorTextSetting.LIZ().getProfileVisitorDialogHintContent();
            if (profileVisitorDialogHintContent == null && (profileVisitorDialogHintContent = ProfileVisitorTextSetting.LIZIZ.getProfileVisitorDialogHintContent()) == null) {
                profileVisitorDialogHintContent = "";
            }
            textView2.setText(profileVisitorDialogHintContent);
        }
        if (textView3 != null) {
            ProfileVisitorTextSetting.LIZ.getClass();
            String profileVisitorDialogHintSwitch = ProfileVisitorTextSetting.LIZ().getProfileVisitorDialogHintSwitch();
            if (profileVisitorDialogHintSwitch != null || (profileVisitorDialogHintSwitch = ProfileVisitorTextSetting.LIZIZ.getProfileVisitorDialogHintSwitch()) != null) {
                str = profileVisitorDialogHintSwitch;
            }
            textView3.setText(str);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zn__res_0x7f0aa757);
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zny);
        this.mSwitchButton = dmtSettingSwitch;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setEnableTouch(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2997));
        boolean zLIZLLL = AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL();
        DmtSettingSwitch dmtSettingSwitch2 = this.mSwitchButton;
        if (dmtSettingSwitch2 != null) {
            dmtSettingSwitch2.setChecked(zLIZLLL);
        }
        ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AccessibilityDelegateCompat() { // from class: X.05hV
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str2;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                DmtSettingSwitch dmtSettingSwitch3 = this.a.mSwitchButton;
                if (dmtSettingSwitch3 != null && dmtSettingSwitch3.isChecked()) {
                    str2 = "已选中";
                } else {
                    str2 = "未选中";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("，复选框，");
                ProfileVisitorTextSetting.LIZ.getClass();
                String profileVisitorDialogHintSwitch2 = ProfileVisitorTextSetting.LIZ().getProfileVisitorDialogHintSwitch();
                if (profileVisitorDialogHintSwitch2 == null && (profileVisitorDialogHintSwitch2 = ProfileVisitorTextSetting.LIZIZ.getProfileVisitorDialogHintSwitch()) == null) {
                    profileVisitorDialogHintSwitch2 = "";
                }
                sb.append(profileVisitorDialogHintSwitch2);
                info.setContentDescription(StringBuilderCache.release(sb));
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqd);
        this.mSwitchOffIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View view2 = this.mSwitchOffIcon;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
            DmtSettingSwitch dmtSettingSwitch3 = this.mSwitchButton;
            if (dmtSettingSwitch3 != null && dmtSettingSwitch3.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            float f2 = 0.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
            if (viewPropertyAnimatorScaleX != null) {
                DmtSettingSwitch dmtSettingSwitch4 = this.mSwitchButton;
                if (dmtSettingSwitch4 == null || !dmtSettingSwitch4.isChecked()) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(f2);
                if (viewPropertyAnimatorScaleY != null && (duration = viewPropertyAnimatorScaleY.setDuration(2L)) != null) {
                    duration.start();
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 2998));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a69, viewGroup, false);
    }
}
