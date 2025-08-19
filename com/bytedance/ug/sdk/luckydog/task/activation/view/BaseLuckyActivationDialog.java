package com.bytedance.ug.sdk.luckydog.task.activation.view;

import X.C05NM;
import X.C05NN;
import X.C05NO;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterpolatorC2369251Hi4;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS0S0100001_1;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public abstract class BaseLuckyActivationDialog extends Dialog {
    public static final C05NO Companion = new Object() { // from class: X.05NO
    };
    public final C05NM callback;
    public final C05NN luckyPendantLocation;

    public void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract View getContainerView();

    public abstract int getLayoutId();

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public abstract void initView();

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final C05NM getCallback() {
        return this.callback;
    }

    public final C05NN getLuckyPendantLocation() {
        return this.luckyPendantLocation;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        onClose();
    }

    public void onClose() {
        UIExtKt.ensureMainThread(new ALambdaS833S0100000_2(this, 168));
    }

    public void onOpen() {
        UIExtKt.ensureMainThread(new ALambdaS833S0100000_2(this, 169));
    }

    public void initEvent() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.u__res_0x7f0a03b0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1182));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainerView(), R.id.vb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 1183));
        }
    }

    private final void showEnterRedPacketAnim() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContainerView(), "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContainerView(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContainerView(), "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public static void INVOKESPECIAL_com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseLuckyActivationDialog baseLuckyActivationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseLuckyActivationDialog, false);
        }
        baseLuckyActivationDialog.com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__hide$___twin___();
    }

    public static void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseLuckyActivationDialog baseLuckyActivationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseLuckyActivationDialog, true);
        }
        baseLuckyActivationDialog.com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__onStart$___twin___();
    }

    public static void com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseLuckyActivationDialog baseLuckyActivationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseLuckyActivationDialog, false);
        }
        baseLuckyActivationDialog.com_bytedance_ug_sdk_luckydog_task_activation_view_BaseLuckyActivationDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        initView();
        initEvent();
        showEnterRedPacketAnim();
    }

    public final void showDialogCloseAnimation(View view, AnimatorListenerAdapter animatorListenerAdapter) {
        C05NN c05nn = this.luckyPendantLocation;
        if (c05nn == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = {(int) c05nn.LIZ(), (int) this.luckyPendantLocation.LIZIZ()};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int width = (iArr2[0] - iArr[0]) - (view.getWidth() / 2);
        int height = (iArr2[1] - iArr[1]) - (view.getHeight() / 2);
        float x = view.getX();
        float y = view.getY();
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, width);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(x, view, 7));
        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, height);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS0S0100001_1(y, view, 8));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.11f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.11f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new InterpolatorC2369251Hi4() { // from class: X.1Hi5
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.65f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.35f;
                pointF2.y = 1.0f;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
        animatorSet.start();
    }

    public BaseLuckyActivationDialog(Context context, C05NM c05nm, C05NN c05nn) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super(context, android.R.style.Theme.Translucent.NoTitleBar);
        this.callback = c05nm;
        this.luckyPendantLocation = c05nn;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 512);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 67108864);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        }
    }
}
