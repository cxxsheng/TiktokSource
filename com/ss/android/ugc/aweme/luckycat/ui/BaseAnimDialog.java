package com.ss.android.ugc.aweme.luckycat.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class BaseAnimDialog extends Dialog {
    public float bgAlpha;
    public Animator currentAnim;
    public boolean hasDismiss;
    public boolean isAttached;
    public ViewGroup parentView;
    public View rootView;

    public void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public boolean needEnterAnimation() {
        return true;
    }

    public boolean needExitAnimation() {
        return true;
    }

    public void onEnterAnimEnd() {
    }

    public void onExitAnimationEnd() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void playEnterAnim(Function0<Unit> function0);

    public abstract void playExitAnim(Function0<Unit> function0);

    public float getBgAlpha() {
        return this.bgAlpha;
    }

    public final Animator getCurrentAnim() {
        return this.currentAnim;
    }

    public final boolean getHasDismiss() {
        return this.hasDismiss;
    }

    public final ViewGroup getParentView() {
        return this.parentView;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttached = true;
    }

    public void superDismiss() {
        if (this.isAttached) {
            super.dismiss();
        }
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        playEnterAnimWithCheck(new ALambdaS879S0100000_48(this, 343));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.hasDismiss) {
            this.hasDismiss = true;
            playExitAnimWithCheck(new ALambdaS879S0100000_48(this, 342));
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttached = false;
        Animator animator = this.currentAnim;
        if (animator != null) {
            animator.cancel();
        }
        View view = this.rootView;
        if (view != null) {
            view.clearAnimation();
        }
    }

    public final void setAttached(boolean z) {
        this.isAttached = z;
    }

    public void setBgAlpha(float f) {
        this.bgAlpha = f;
    }

    public final void setCurrentAnim(Animator animator) {
        this.currentAnim = animator;
    }

    public final void setHasDismiss(boolean z) {
        this.hasDismiss = z;
    }

    public final void setParentView(ViewGroup viewGroup) {
        this.parentView = viewGroup;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseAnimDialog baseAnimDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseAnimDialog, false);
        }
        baseAnimDialog.com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseAnimDialog baseAnimDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseAnimDialog, true);
        }
        baseAnimDialog.com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseAnimDialog baseAnimDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseAnimDialog, false);
        }
        baseAnimDialog.com_ss_android_ugc_aweme_luckycat_ui_BaseAnimDialog__onStop$___twin___();
    }

    public final void playEnterAnimWithCheck(Function0<Unit> function0) {
        if (needEnterAnimation()) {
            playEnterAnim(function0);
        } else {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }

    public final void playExitAnimWithCheck(Function0<Unit> function0) {
        if (needExitAnimation()) {
            playExitAnim(function0);
        } else {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View view;
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
        this.parentView = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (needEnterAnimation() && (view = this.rootView) != null) {
            view.setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAnimDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bgAlpha = 0.5f;
    }
}
