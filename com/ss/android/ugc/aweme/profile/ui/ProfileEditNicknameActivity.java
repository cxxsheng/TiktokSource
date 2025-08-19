package com.ss.android.ugc.aweme.profile.ui;

import X.C0L1H;
import X.C0L1I;
import X.C108Q;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C819590Vyk;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ProfileEditNicknameActivity extends AmeSSActivity implements C108Q {
    public static final /* synthetic */ int d = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public UserPresenter b;
    public ProfileEditNicknameFragment c;

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileEditNicknameActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.ProfileEditNicknameActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.uje));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.uje);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.uje), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ProfileEditNicknameActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a17);
        UserPresenter userPresenter = new UserPresenter(1);
        this.b = userPresenter;
        userPresenter.bindView(this);
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        ProfileEditNicknameFragment profileEditNicknameFragmentNewInstance = ProfileEditNicknameFragment.newInstance(AccountProxyService.userService().getCurUser().getNickname(), true);
        Intrinsics.checkNotNullExpressionValue(profileEditNicknameFragmentNewInstance, "newInstance(...)");
        this.c = profileEditNicknameFragmentNewInstance;
        ProfileEditNicknameFragment profileEditNicknameFragment = null;
        profileEditNicknameFragmentNewInstance.setUserVisibleHint(true);
        ProfileEditNicknameFragment profileEditNicknameFragment2 = this.c;
        if (profileEditNicknameFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
            profileEditNicknameFragment2 = null;
        }
        profileEditNicknameFragment2.setOnNicknameUpdateListener(new C0L1I() { // from class: X.0L1G
            @Override // X.C0L1I
            public final void LIZ(String str, List<String> list) {
                ProfileEditNicknameActivity profileEditNicknameActivity = this.LIZ;
                profileEditNicknameActivity.getClass();
                if (!C05P3.LIZ(str)) {
                    DmtToast.makeNeutralToast(profileEditNicknameActivity, R.string.__res_0x7f1162ea).show();
                    profileEditNicknameActivity._$_findCachedViewById(R.id.uje).setVisibility(8);
                    return;
                }
                if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUser().getNickname())) {
                    return;
                }
                UserPresenter userPresenter2 = null;
                if (list != null && !list.isEmpty()) {
                    UserPresenter userPresenter3 = profileEditNicknameActivity.b;
                    if (userPresenter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUserPresenter");
                    } else {
                        userPresenter2 = userPresenter3;
                    }
                    userPresenter2.updateNickNameWithSupplementary(str, list);
                } else {
                    UserPresenter userPresenter4 = profileEditNicknameActivity.b;
                    if (userPresenter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUserPresenter");
                    } else {
                        userPresenter2 = userPresenter4;
                    }
                    userPresenter2.updateNickName(str);
                }
                ((DmtStatusView) profileEditNicknameActivity._$_findCachedViewById(R.id.uje)).showLoading();
            }
        });
        ProfileEditNicknameFragment profileEditNicknameFragment3 = this.c;
        if (profileEditNicknameFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
        } else {
            profileEditNicknameFragment = profileEditNicknameFragment3;
        }
        profileEditNicknameFragment.show(getSupportFragmentManager(), "EditNicknameDialog");
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        _$_findCachedViewById(R.id.uje).setVisibility(8);
        C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f1170f7);
        finish();
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        _$_findCachedViewById(R.id.uje).setVisibility(8);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (str == null) {
            str = "";
        }
        DmtToast.makeNegativeToast(applicationContext, str).show();
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileEditNicknameActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ProfileEditNicknameActivity");
        }
        if (i == 10014) {
            ProfileEditNicknameFragment profileEditNicknameFragment = this.c;
            if (profileEditNicknameFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragment");
                profileEditNicknameFragment = null;
            }
            profileEditNicknameFragment.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        _$_findCachedViewById(R.id.uje).setVisibility(8);
        EventBusWrapper.post(new C0L1H());
        finish();
    }
}
