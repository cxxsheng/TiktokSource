package com.ss.android.ugc.aweme.profile.ui;

import X.C0L5Q;
import X.C10RI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C541710L6g;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class EditSelfBriefActivity extends AmeSSActivity {
    public static final /* synthetic */ int c = 0;
    public ProfileEditSignatureFragment a;
    public boolean b;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.EditSelfBriefActivity", "com_ss_android_ugc_aweme_profile_ui_EditSelfBriefActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.EditSelfBriefActivity", "com_ss_android_ugc_aweme_profile_ui_EditSelfBriefActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        User curUser = AccountProxyService.userService().getCurUser();
        boolean zLJJIIJZLJL = C10RI.LJJIIJZLJL(curUser);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter EditSelfBriefActivity,isNewStyle:");
        sb.append(zLJJIIJZLJL);
        RelationLog.i("edit_signature", StringBuilderCache.release(sb));
        if (!zLJJIIJZLJL) {
            ProfileEditSignatureFragment profileEditSignatureFragmentNewInstance = ProfileEditSignatureFragment.newInstance(curUser.getSignature());
            this.a = profileEditSignatureFragmentNewInstance;
            profileEditSignatureFragmentNewInstance.setUserVisibleHint(true);
            this.a.show(getSupportFragmentManager(), "EditSignatureDialog");
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (curUser.getSignatureExtraList() != null) {
            arrayList.addAll(curUser.getSignatureExtraList());
        }
        C0L5Q c0l5q = ProfileEditSignatureFragmentNew.Companion;
        String signature = curUser.getSignature();
        c0l5q.getClass();
        ProfileEditSignatureFragmentNew profileEditSignatureFragmentNewLIZ = C0L5Q.LIZ(signature, arrayList);
        this.a = profileEditSignatureFragmentNewLIZ;
        profileEditSignatureFragmentNewLIZ.setUserVisibleHint(true);
        this.a.show(getSupportFragmentManager(), "EditSignatureDialog");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew;
        if (!isFinishing() && !this.b) {
            this.b = true;
            ProfileEditSignatureFragment profileEditSignatureFragment = this.a;
            if (profileEditSignatureFragment != null && (profileEditSignatureFragment instanceof ProfileEditSignatureFragmentNew)) {
                profileEditSignatureFragmentNew = (ProfileEditSignatureFragmentNew) profileEditSignatureFragment;
            } else {
                profileEditSignatureFragmentNew = null;
            }
            if (getIntent() != null && getIntent().getBooleanExtra("back_to_edit_profile", false) && profileEditSignatureFragmentNew != null && !profileEditSignatureFragmentNew.getHasTriggerChangeSignature()) {
                RelationLog.i("edit_signature", "back to edit_profile page");
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://profile_edit");
                smartRouteBuildRoute.withParam("enter_from", "personal_homepage");
                smartRouteBuildRoute.withParam("enter_method", C541710L6g.LIZ(this));
                smartRouteBuildRoute.open();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("enter_method", C541710L6g.LIZ(this));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.EditSelfBriefActivity", "com.ss.android.ugc.aweme.profile.ui.EditSelfBriefActivity", "tryOpenEditProfile", "()V", "0");
            }
        }
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a04);
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        ProfileEditSignatureFragment profileEditSignatureFragment = this.a;
        if (profileEditSignatureFragment != null) {
            profileEditSignatureFragment.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
