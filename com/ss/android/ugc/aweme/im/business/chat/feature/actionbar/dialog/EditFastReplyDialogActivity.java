package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dialog;

import X.AbstractActivityC1297010jkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1417705a0;
import X.C1832830xgc;
import X.C1866710yZG;
import Y.ACListenerS531S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditFastReplyViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EditFastReplyDialogActivity extends AbstractActivityC1297010jkO {
    public EditFastReplyViewModel a;
    public RecyclerView c;
    public DmtTextView d;
    public ImageView e;
    public FrameLayout g;
    public final C1417705a0 b = new C1417705a0();
    public final C1832830xgc f = new C1832830xgc();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Y3(new ALambdaS833S0100000_2(this, 274));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() throws Throwable {
        super.finish();
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            frameLayout = null;
        }
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 272);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0101a3);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        frameLayout.setLayoutAnimation(new LayoutAnimationController(animationLoadAnimation));
        aLambdaS833S0100000_2.invoke();
        overridePendingTransition(R.anim.__res_0x7f0103ea, R.anim.__res_0x7f0103eb);
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.act2.di.edi16", "com_ss_android_ugc_aweme_im_business_chat_feature_actionbar_dialog_EditFastReplyDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.fea.act2.di.edi16", "com_ss_android_ugc_aweme_im_business_chat_feature_actionbar_dialog_EditFastReplyDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(Function0<Unit> function0) {
        MutableLiveData<Boolean> mutableLiveData;
        EditFastReplyViewModel editFastReplyViewModel = this.a;
        if (editFastReplyViewModel != null && (mutableLiveData = editFastReplyViewModel.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setMessage(R.string.__res_0x7f113f8e);
            builder.setPositiveButton(R.string.__res_0x7f113d5f, new ACListenerS531S0100000_2(function0, 21));
            builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
            builder.create().showDmtDialog();
            return;
        }
        function0.invoke();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = EditFastReplyDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f0103ea, R.anim.__res_0x7f0103eb);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163e);
        View viewFindViewById = findViewById(R.id.hot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.g = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            frameLayout = null;
        }
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 275);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.__res_0x7f0101a2);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        frameLayout.setLayoutAnimation(new LayoutAnimationController(animationLoadAnimation));
        aLambdaS833S0100000_2.invoke();
        C1866710yZG.onEventV3("show_quick_text_setting");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EditFastReplyDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
