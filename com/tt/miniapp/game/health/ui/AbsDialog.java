package com.tt.miniapp.game.health.ui;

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
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.dialog.BdpDialogFragment;
import com.tt.miniapp.dialog.NoLeakDialog;

/* loaded from: classes30.dex */
public abstract class AbsDialog extends BdpDialogFragment implements View.OnClickListener {
    public byte mCloseSetting;
    public DismissCallback mDismissCallback;
    public Animation mFadeInAnim;
    public Animation mFadeOutAnim;
    public int mStyleResId = R.style.__res_0x7f120973;

    public interface DismissCallback {
        void onDismiss();
    }

    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    public void callbackDismiss() {
        DismissCallback dismissCallback = this.mDismissCallback;
        if (dismissCallback == null) {
            return;
        }
        this.mDismissCallback = null;
        dismissCallback.onDismiss();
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

    @Override // com.tt.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            try {
                super.dismissAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.gam.hea.ui.AbsDialog", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AbsDialog", "dismissAllowingStateLoss exp", e);
            }
        } finally {
            callbackDismiss();
        }
    }

    public AbsDialog runOnDismiss(DismissCallback dismissCallback) {
        this.mDismissCallback = dismissCallback;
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
            onKeyListener = new DialogInterface.OnKeyListener() { // from class: com.tt.miniapp.game.health.ui.AbsDialog.1
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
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

    public AbsDialog show(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            try {
                show(supportFragmentManager, "");
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.gam.hea.ui.AbsDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("AbsDialog", "show dialog exp", th);
                callbackDismiss();
                return this;
            }
        }
        callDismissInternal();
        callbackDismiss();
        return this;
    }
}
