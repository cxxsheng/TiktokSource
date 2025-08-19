package com.minigame.merge.miniapp.game.health.ui;

import X.InterfaceC1797360wlP;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes30.dex */
public abstract class AbsDialog extends BdpDialogFragment implements View.OnClickListener {
    public byte mCloseSetting;
    public InterfaceC1797360wlP mDismissCallback;
    public Animation mFadeInAnim;
    public Animation mFadeOutAnim;
    public int mStyleResId = R.style.mgl_i_dialog;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    public void callbackDismiss() {
        InterfaceC1797360wlP interfaceC1797360wlP = this.mDismissCallback;
        if (interfaceC1797360wlP == null) {
            return;
        }
        this.mDismissCallback = null;
        interfaceC1797360wlP.onDismiss();
    }

    public void hideDialogView() {
        View view = getView();
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public void showDialogView() {
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            try {
                super.dismissAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.AbsDialog", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("AbsDialog", "dismissAllowingStateLoss exp", e);
            }
        } finally {
            callbackDismiss();
        }
    }

    public void fadeIn() {
        View view = getView();
        if (view != null) {
            if (this.mFadeInAnim == null) {
                this.mFadeInAnim = createFadeAnim(false);
            }
            view.startAnimation(this.mFadeInAnim);
        }
    }

    public void fadeOut() {
        View view = getView();
        if (view != null) {
            if (this.mFadeOutAnim == null) {
                this.mFadeOutAnim = createFadeAnim(true);
            }
            view.startAnimation(this.mFadeOutAnim);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
    }

    public AbsDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        this.mDismissCallback = interfaceC1797360wlP;
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, this.mStyleResId);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mCloseSetting = arguments.getByte("key_close_setting", (byte) 0).byteValue();
    }

    public boolean invalidState(boolean z) {
        FragmentManager fragmentManager;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (fragmentManager = getFragmentManager()) == null || fragmentManager.isDestroyed()) {
            return true;
        }
        if (z && fragmentManager.isStateSaved()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        DialogInterface.OnKeyListener onKeyListener;
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme());
        boolean z2 = false;
        if ((this.mCloseSetting & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        noLeakDialog.setCancelable(z);
        if (z) {
            onKeyListener = null;
        } else {
            onKeyListener = new DialogInterface.OnKeyListener() { // from class: X.0wlO
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return 4 == i;
                }
            };
        }
        noLeakDialog.setOnKeyListener(onKeyListener);
        if ((this.mCloseSetting & 1) != 0) {
            z2 = true;
        }
        noLeakDialog.setCanceledOnTouchOutside(z2);
        return noLeakDialog;
    }

    public AbsDialog show(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            try {
                show(supportFragmentManager, "");
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.hea.ui.AbsDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("AbsDialog", "show dialog exp", th);
                callbackDismiss();
                return this;
            }
        }
        callDismissInternal();
        callbackDismiss();
        return this;
    }

    private Animation createFadeAnim(boolean z) {
        float f;
        float f2;
        AnimationSet animationSet = new AnimationSet(false);
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (z) {
            f2 = 0.9f;
            f = 1.0f;
            f4 = 0.0f;
            f3 = 1.0f;
        } else {
            f = 0.9f;
            f2 = 1.0f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(new DecelerateInterpolator(2.5f));
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(new DecelerateInterpolator(1.5f));
        alphaAnimation.setDuration(150L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setFillAfter(true);
        return animationSet;
    }
}
