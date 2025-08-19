package com.minigame.merge.miniapp.dialog;

import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public abstract class BdpDialogFragment extends DialogFragment {
    public DialogInterface.OnDismissListener mCustomDismissListener;

    public DialogInterface.OnDismissListener getCustomDismissListener() {
        return this.mCustomDismissListener;
    }

    public void callDismissInternal() {
        DialogInterface.OnDismissListener onDismissListener = this.mCustomDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.di.bdp27", "disall1sta1los", "java/lang/Throwable", ProfileManager.VERSION);
            callDismissInternal();
            throw th;
        }
    }

    public void setCustomDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mCustomDismissListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mCustomDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.di.bdp27", "s", "java/lang/Throwable", ProfileManager.VERSION);
            callDismissInternal();
            throw th;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        try {
            super.showNow(fragmentManager, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.di.bdp27", "snow", "java/lang/Throwable", ProfileManager.VERSION);
            callDismissInternal();
            throw th;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        try {
            return super.show(fragmentTransaction, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.di.bdp27", "s", "java/lang/Throwable", ProfileManager.VERSION);
            callDismissInternal();
            throw th;
        }
    }
}
