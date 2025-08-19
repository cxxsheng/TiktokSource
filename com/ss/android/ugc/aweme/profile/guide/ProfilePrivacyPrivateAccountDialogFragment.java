package com.ss.android.ugc.aweme.profile.guide;

import X.C108Q;
import X.C19401610od;
import X.C19402910oq;
import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class ProfilePrivacyPrivateAccountDialogFragment extends ProfileGuideBottomSheetDialogFragment implements C108Q {
    public static final C19402910oq Companion = new Object() { // from class: X.10oq
    };
    public static double HEIGHT_DIALOG = 390.0d;
    public AvatarImageView avatarImageView;
    public AppCompatImageView avatarLock;
    public DmtTextView checkText;
    public DmtSettingSwitch checkView;
    public AppCompatImageView lock;
    public AnimatorSet lockAnimation;
    public AppCompatImageView logo;
    public View mCloseBtn;
    public DmtTextView mConfirmBtn;
    public DmtTextView mContentText;
    public boolean mIsBackKeyPressed;
    public DmtTextView mTitleView;
    public UserPresenter mUserPresenter;
    public View switchContainer;
    public AnimatorSet unLockAnimation;
    public final int peekHeight = -2;
    public String eventName = "";
    public String mEnterFromForMob = "personal_homepage";
    public boolean mNeedMobForClose = true;

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfilePrivacyPrivateAccountDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfilePrivacyPrivateAccountDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void mobExit() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void mobImpression() {
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void setPeekHeight() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getEventName() {
        return this.eventName;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @JvmStatic
    public static final ProfilePrivacyPrivateAccountDialogFragment newInstance() {
        Companion.getClass();
        return new ProfilePrivacyPrivateAccountDialogFragment();
    }

    public final boolean isNetworkAvailable() {
        return NetworkStateManager.getInstance().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void onDialogShow() {
        super.onDialogShow();
        HomepageCommonService.LJII().LJJJ(true);
    }

    public final void changePrivacySettings() {
        UserPresenter userPresenter = this.mUserPresenter;
        DmtSettingSwitch dmtSettingSwitch = null;
        if (userPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserPresenter");
            userPresenter = null;
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.checkView;
        if (dmtSettingSwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkView");
        } else {
            dmtSettingSwitch = dmtSettingSwitch2;
        }
        userPresenter.updateUserSecret(dmtSettingSwitch.isChecked());
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public boolean needAnimator() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0jur
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f120a61);
                    }
                }
            }, 10L);
            return false;
        }
        return false;
    }

    private final void setFirstState() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            DmtSettingSwitch dmtSettingSwitch = this.checkView;
            if (dmtSettingSwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkView");
                dmtSettingSwitch = null;
            }
            dmtSettingSwitch.setChecked(curUser.isSecret());
            updateLogoWithAnimator(curUser.isSecret());
        }
    }

    private final void initAnimator() {
        this.lockAnimation = new AnimatorSet();
        AppCompatImageView appCompatImageView = this.avatarLock;
        AnimatorSet animatorSet = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLock");
            appCompatImageView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(appCompatImageView, "scaleX", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        AppCompatImageView appCompatImageView2 = this.avatarLock;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLock");
            appCompatImageView2 = null;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(appCompatImageView2, "scaleY", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet2 = this.lockAnimation;
        if (animatorSet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockAnimation");
            animatorSet2 = null;
        }
        animatorSet2.play(duration).with(duration2);
        this.unLockAnimation = new AnimatorSet();
        AppCompatImageView appCompatImageView3 = this.avatarLock;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLock");
            appCompatImageView3 = null;
        }
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(appCompatImageView3, "scaleX", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
        AppCompatImageView appCompatImageView4 = this.avatarLock;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLock");
            appCompatImageView4 = null;
        }
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(appCompatImageView4, "scaleY", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
        AnimatorSet animatorSet3 = this.unLockAnimation;
        if (animatorSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unLockAnimation");
        } else {
            animatorSet = animatorSet3;
        }
        animatorSet.play(duration3).with(duration4);
    }

    public void setEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventName = str;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.10on
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    this.a.dismiss(false);
                }
                this.a.mIsBackKeyPressed = true;
                return true;
            }
        });
        return dialogOnCreateDialog;
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfilePrivacyPrivateAccountDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof ProfilePrivacyPrivateAccountDialogFragment) || fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new ProfilePrivacyPrivateAccountDialogFragment();
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "ProfilePrivacyPrivateAccountDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        HomepageCommonService.LJII().LJJJ(false);
        if (this.mNeedMobForClose) {
            int i = C19401610od.LIZ[getCurrentQuitType().ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        EventBusWrapper.post(new Object() { // from class: X.10or
        });
    }

    public final void updateLogoWithAnimator(boolean z) {
        AnimatorSet animatorSet = this.lockAnimation;
        AnimatorSet animatorSet2 = null;
        if (animatorSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockAnimation");
            animatorSet = null;
        }
        animatorSet.cancel();
        AnimatorSet animatorSet3 = this.unLockAnimation;
        if (animatorSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unLockAnimation");
            animatorSet3 = null;
        }
        animatorSet3.cancel();
        if (z) {
            AnimatorSet animatorSet4 = this.lockAnimation;
            if (animatorSet4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockAnimation");
            } else {
                animatorSet2 = animatorSet4;
            }
            animatorSet2.start();
            return;
        }
        AnimatorSet animatorSet5 = this.unLockAnimation;
        if (animatorSet5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unLockAnimation");
        } else {
            animatorSet2 = animatorSet5;
        }
        animatorSet2.start();
    }

    private final void mobCheck(boolean z) {
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFromForMob);
            eventMapBuilderNewBuilder.appendParam("final_status", "on");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_private_account_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfilePrivacyPrivateAccountDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfilePrivacyPrivateAccountDialogFragment", "mobCheck", "(Z)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.mEnterFromForMob);
        eventMapBuilderNewBuilder2.appendParam("final_status", "off");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_private_account_button", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfilePrivacyPrivateAccountDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfilePrivacyPrivateAccountDialogFragment", "mobCheck", "(Z)V", "0");
    }

    private final void setContent(View view) {
        DmtTextView dmtTextView = this.mTitleView;
        AppCompatImageView appCompatImageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleView");
            dmtTextView = null;
        }
        dmtTextView.setText("管理账号权限");
        DmtTextView dmtTextView2 = this.mContentText;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentText");
            dmtTextView2 = null;
        }
        dmtTextView2.setText("开启后，只有获得你允许的用户可以关注你，并能看到你的内容和喜欢，现有的粉丝不会受到影响。未经您的同意，您的内容不会被同步或分享到其他软件。\n");
        DmtTextView dmtTextView3 = this.checkText;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkText");
            dmtTextView3 = null;
        }
        dmtTextView3.setText("私密账号");
        DmtTextView dmtTextView4 = this.mConfirmBtn;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            dmtTextView4 = null;
        }
        dmtTextView4.setText("确定");
        AvatarImageView avatarImageView = this.avatarImageView;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarImageView");
            avatarImageView = null;
        }
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarMedium(), avatarImageView);
        AppCompatImageView appCompatImageView2 = this.logo;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logo");
            appCompatImageView2 = null;
        }
        appCompatImageView2.setVisibility(8);
        AppCompatImageView appCompatImageView3 = this.lock;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
            appCompatImageView3 = null;
        }
        appCompatImageView3.setVisibility(8);
        AvatarImageView avatarImageView2 = this.avatarImageView;
        if (avatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarImageView");
            avatarImageView2 = null;
        }
        avatarImageView2.setVisibility(0);
        AppCompatImageView appCompatImageView4 = this.avatarLock;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarLock");
        } else {
            appCompatImageView = appCompatImageView4;
        }
        appCompatImageView.setVisibility(0);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mCloseBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mTitleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mContentText = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.checkText = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bff);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.avatarLock = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mConfirmBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zn__res_0x7f0aa757);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.switchContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.checkView = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.logo = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or__res_0x7f0a62a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.lock = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        initAnimator();
        DmtSettingSwitch dmtSettingSwitch = this.checkView;
        View view2 = null;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkView");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.10oo
            @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
            public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch2, boolean z) {
                if (this.LIZ.getActivity() != null) {
                    this.LIZ.updateLogoWithAnimator(z);
                }
            }
        });
        DmtSettingSwitch dmtSettingSwitch2 = this.checkView;
        if (dmtSettingSwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkView");
            dmtSettingSwitch2 = null;
        }
        dmtSettingSwitch2.setEnableTouch(false);
        View view3 = this.switchContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchContainer");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new DebounceOnClickListener() { // from class: X.10ok
            {
                super(1000L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view4) {
                if (!this.a.isNetworkAvailable()) {
                    DmtToast.makeNeutralToast(this.a.getContext(), this.a.getResources().getString(R.string.network_unavailable)).show();
                    return;
                }
                DmtSettingSwitch dmtSettingSwitch3 = this.a.checkView;
                DmtSettingSwitch dmtSettingSwitch4 = null;
                if (dmtSettingSwitch3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkView");
                    dmtSettingSwitch3 = null;
                }
                boolean zIsChecked = dmtSettingSwitch3.isChecked();
                DmtSettingSwitch dmtSettingSwitch5 = this.a.checkView;
                if (dmtSettingSwitch5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkView");
                } else {
                    dmtSettingSwitch4 = dmtSettingSwitch5;
                }
                dmtSettingSwitch4.setChecked(!zIsChecked);
                if (this.a.getActivity() != null) {
                    this.a.changePrivacySettings();
                }
            }
        });
        DmtTextView dmtTextView = this.mConfirmBtn;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3484));
        View view4 = this.mCloseBtn;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3485));
        setContent(view);
        UserPresenter userPresenter = new UserPresenter();
        this.mUserPresenter = userPresenter;
        userPresenter.bindView(this);
        setFirstState();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a62, viewGroup, false);
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (user != null) {
            mobCheck(user.isSecret());
        }
    }
}
