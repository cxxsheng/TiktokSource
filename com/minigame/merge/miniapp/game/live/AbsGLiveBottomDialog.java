package com.minigame.merge.miniapp.game.live;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AbsGLiveBottomDialog extends BdpDialogFragment {
    public final Context appContext;
    public Animation mAnimSlideIn;
    public Animation mAnimSlideOut;
    public final Runnable mCallSuperDismissRun;
    public long mDismissDelay;

    public int getThemeResId() {
        return R.style.mgl_i_full_screen_dialog;
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    public int[] getDialogSize() {
        return new int[]{-1, -2};
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        View view = getView();
        if (view == null) {
            super.dismissAllowingStateLoss();
            return;
        }
        view.clearAnimation();
        Animation animation = this.mAnimSlideOut;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimSlideOut");
            animation = null;
        }
        view.startAnimation(animation);
        BdpPool.cancelRunnable(this.mCallSuperDismissRun);
        BdpPool.postMain(this.mDismissDelay, this.mCallSuperDismissRun);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        AlertDialogHelper.unfocused(window);
        super.onStart();
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window2 = dialog2.getWindow()) == null) {
            return;
        }
        AlertDialogHelper.focusable(window2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 1024, 1024);
        window2.setBackgroundDrawable(new ColorDrawable(0));
        window2.setWindowAnimations(0);
        WindowManager.LayoutParams attributes = window2.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "win.attributes");
        int[] dialogSize = getDialogSize();
        attributes.width = dialogSize[0];
        attributes.height = dialogSize[1];
        attributes.gravity = 80;
        window2.setAttributes(attributes);
    }

    public AbsGLiveBottomDialog(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mCallSuperDismissRun = new Runnable() { // from class: X.0JJT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.minigame.merge.miniapp.dialog.BdpDialogFragment*/.dismissAllowingStateLoss();
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AbsGLiveBottomDialog$onCreateDialog$dialog$1 absGLiveBottomDialog$onCreateDialog$dialog$1 = new AbsGLiveBottomDialog$onCreateDialog$dialog$1(this, getActivity(), getTheme());
        absGLiveBottomDialog$onCreateDialog$dialog$1.setCancelable(false);
        absGLiveBottomDialog$onCreateDialog$dialog$1.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0JJV
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return 4 == i;
            }
        });
        absGLiveBottomDialog$onCreateDialog$dialog$1.setCanceledOnTouchOutside(false);
        return absGLiveBottomDialog$onCreateDialog$dialog$1;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setStyle(2, getThemeResId());
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.appContext, R.anim.mgl_i_bottom_slide_in);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(appContext…im.mgl_i_bottom_slide_in)");
        this.mAnimSlideIn = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.appContext, R.anim.mgl_i_bottom_slide_out);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation2, "loadAnimation(appContext…m.mgl_i_bottom_slide_out)");
        this.mAnimSlideOut = animationLoadAnimation2;
        long duration = animationLoadAnimation2.getDuration() - 50;
        if (duration < 0) {
            duration = 0;
        }
        this.mDismissDelay = duration;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Animation animation = this.mAnimSlideIn;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimSlideIn");
            animation = null;
        }
        view.startAnimation(animation);
    }
}
