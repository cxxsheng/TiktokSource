package com.ss.android.ugc.aweme.profile.guide;

import X.C0W2J;
import X.C10TK;
import X.C10TL;
import X.C19400210oP;
import X.C19401510oc;
import X.C357201Kd;
import X.C818910Vxe;
import X.C821010W2m;
import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class ProfileGuideFavoritePrivacyFragment extends ProfileGuideBottomSheetDialogFragment {
    public static final C19400210oP Companion = new C19400210oP();
    public static double HEIGHT_DIALOG = 340.0d;
    public AppCompatImageView lock;
    public AnimatorSet lockAnimation;
    public AppCompatImageView logo;
    public View mCloseBtn;
    public View mConfirmBtn;
    public DmtTextView mContentText;
    public DmtSettingSwitch mFavoriteOpenSwitchView;
    public boolean mIsBackKeyPressed;
    public DmtTextView mTitleView;
    public View switchContainer;
    public AnimatorSet unLockAnimation;
    public final int peekHeight = UnitUtils.dp2px(HEIGHT_DIALOG);
    public String eventName = "";
    public String mEnterFromForMob = "personal_homepage";
    public boolean mNeedMobForClose = true;
    public boolean firstEnter = true;

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C19400210oP.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideFavoritePrivacyFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideFavoritePrivacyFragment";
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
        EventBusWrapper.unregister(this);
    }

    @JvmStatic
    public static final ProfileGuideFavoritePrivacyFragment newInstance() {
        Companion.getClass();
        return new ProfileGuideFavoritePrivacyFragment();
    }

    public final boolean isNetworkAvailable() {
        return NetworkStateManager.getInstance().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public boolean needAnimator() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0juq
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

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void onDialogShow() {
        super.onDialogShow();
        mobDialogShow();
        String str = C10TL.LIZIZ;
        C10TK.LIZ().LIZ.storeBoolean("profile_guide_like_had_shown_for_style_a", true);
        HomepageCommonService.LJII().LJJJ(true);
    }

    private final void mobDialogShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFromForMob);
        eventMapBuilderNewBuilder.appendParam("event_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "mobDialogShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.mConfirmBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            view = null;
        }
        LayoutParamExtensionsKt.setLayoutMarginBottom(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    private final void firstEnter() {
        if (!isNetworkAvailable()) {
            DmtToast.makeNeutralToast(getContext(), getResources().getString(R.string.network_unavailable)).show();
        }
        Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
        if (cache != null) {
            cache.intValue();
        }
        DmtSettingSwitch dmtSettingSwitch = this.mFavoriteOpenSwitchView;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setChecked(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C821010W2m.LIZ(activity).Yk1(false);
        }
        this.firstEnter = false;
    }

    private final void initAnimator() {
        this.lockAnimation = new AnimatorSet();
        AppCompatImageView appCompatImageView = this.lock;
        AnimatorSet animatorSet = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
            appCompatImageView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(appCompatImageView, "scaleX", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        AppCompatImageView appCompatImageView2 = this.lock;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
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
        AppCompatImageView appCompatImageView3 = this.lock;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
            appCompatImageView3 = null;
        }
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(appCompatImageView3, "scaleX", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
        AppCompatImageView appCompatImageView4 = this.lock;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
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
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.10om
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

    private final void mobCloseDialog(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFromForMob);
        eventMapBuilderNewBuilder.appendParam("event_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "mobCloseDialog", "(Ljava/lang/String;)V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateWhoCanSeeMyLikeListModeEvent(C0W2J c0w2j) {
        boolean z;
        Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
        if (cache != null && cache.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        DmtSettingSwitch dmtSettingSwitch = this.mFavoriteOpenSwitchView;
        DmtSettingSwitch dmtSettingSwitch2 = null;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
            dmtSettingSwitch = null;
        }
        if (dmtSettingSwitch.isChecked() != z) {
            DmtSettingSwitch dmtSettingSwitch3 = this.mFavoriteOpenSwitchView;
            if (dmtSettingSwitch3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
            } else {
                dmtSettingSwitch2 = dmtSettingSwitch3;
            }
            dmtSettingSwitch2.setChecked(z);
            updateLogo(!z);
        }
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

    private final void setContent(View view) {
        String str = C357201Kd.LIZ;
        String str2 = C357201Kd.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFromForMob);
        eventMapBuilderNewBuilder.appendParam("show_method", "auto");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "setContent", "(Landroid/view/View;)V", "0");
        DmtTextView dmtTextView = this.mContentText;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentText");
            dmtTextView = null;
        }
        dmtTextView.setText(str2);
        DmtTextView dmtTextView3 = this.mTitleView;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleView");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setText("你的喜欢列表仅自己可见啦");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        HomepageCommonService.LJII().LJJJ(false);
        if (this.mNeedMobForClose) {
            int i = C19401510oc.LIZ[getCurrentQuitType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.mIsBackKeyPressed) {
                            str = "back_button";
                        } else {
                            str = "out_click";
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "pull";
                }
            } else {
                str = "cross";
            }
            mobCloseDialog(str);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileGuideFavoritePrivacyFragment_onDismiss");
        transmitHandler.postDelayed(new Runnable() { // from class: X.10op
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new Object() { // from class: X.10os
                });
            }
        }, 1000L);
    }

    public final void updateLogo(boolean z) {
        AnimatorSet animatorSet = this.lockAnimation;
        AppCompatImageView appCompatImageView = null;
        if (animatorSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockAnimation");
            animatorSet = null;
        }
        animatorSet.cancel();
        AnimatorSet animatorSet2 = this.unLockAnimation;
        if (animatorSet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unLockAnimation");
            animatorSet2 = null;
        }
        animatorSet2.cancel();
        if (z) {
            AppCompatImageView appCompatImageView2 = this.lock;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lock");
                appCompatImageView2 = null;
            }
            appCompatImageView2.setScaleX(1.0f);
            AppCompatImageView appCompatImageView3 = this.lock;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lock");
            } else {
                appCompatImageView = appCompatImageView3;
            }
            appCompatImageView.setScaleY(1.0f);
            return;
        }
        AppCompatImageView appCompatImageView4 = this.lock;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
            appCompatImageView4 = null;
        }
        appCompatImageView4.setScaleX(0.0f);
        AppCompatImageView appCompatImageView5 = this.lock;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lock");
        } else {
            appCompatImageView = appCompatImageView5;
        }
        appCompatImageView.setScaleY(0.0f);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.logo = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or__res_0x7f0a62a2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.lock = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mConfirmBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zn__res_0x7f0aa757);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.switchContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zov);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mFavoriteOpenSwitchView = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        initAnimator();
        DmtSettingSwitch dmtSettingSwitch = this.mFavoriteOpenSwitchView;
        View view2 = null;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.10ol
            @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
            public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch2, final boolean z) {
                final FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    ProfileGuideFavoritePrivacyFragment profileGuideFavoritePrivacyFragment = this.LIZ;
                    DmtSettingSwitch dmtSettingSwitch3 = profileGuideFavoritePrivacyFragment.mFavoriteOpenSwitchView;
                    if (dmtSettingSwitch3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
                        dmtSettingSwitch3 = null;
                    }
                    TimonTransmit.android_view_View_postDelayed(dmtSettingSwitch3, new Runnable() { // from class: X.0W2n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C821010W2m.LIZ(activity).Yk1(z);
                        }
                    }, 200L);
                    if (profileGuideFavoritePrivacyFragment.firstEnter) {
                        profileGuideFavoritePrivacyFragment.updateLogo(!z);
                    } else {
                        profileGuideFavoritePrivacyFragment.updateLogoWithAnimator(!z);
                    }
                }
            }
        });
        DmtSettingSwitch dmtSettingSwitch2 = this.mFavoriteOpenSwitchView;
        if (dmtSettingSwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
            dmtSettingSwitch2 = null;
        }
        dmtSettingSwitch2.setEnableTouch(false);
        View view3 = this.switchContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchContainer");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new DebounceOnClickListener() { // from class: X.10oj
            {
                super(1000L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view4) {
                String str;
                if (!this.a.isNetworkAvailable()) {
                    DmtToast.makeNeutralToast(this.a.getContext(), this.a.getResources().getString(R.string.network_unavailable)).show();
                    return;
                }
                DmtSettingSwitch dmtSettingSwitch3 = this.a.mFavoriteOpenSwitchView;
                DmtSettingSwitch dmtSettingSwitch4 = null;
                if (dmtSettingSwitch3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
                    dmtSettingSwitch3 = null;
                }
                final boolean zIsChecked = dmtSettingSwitch3.isChecked();
                DmtSettingSwitch dmtSettingSwitch5 = this.a.mFavoriteOpenSwitchView;
                if (dmtSettingSwitch5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
                    dmtSettingSwitch5 = null;
                }
                dmtSettingSwitch5.setChecked(!zIsChecked);
                final FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    DmtSettingSwitch dmtSettingSwitch6 = this.a.mFavoriteOpenSwitchView;
                    if (dmtSettingSwitch6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFavoriteOpenSwitchView");
                    } else {
                        dmtSettingSwitch4 = dmtSettingSwitch6;
                    }
                    TimonTransmit.android_view_View_postDelayed(dmtSettingSwitch4, new Runnable() { // from class: X.0W2o
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C821010W2m.LIZ(activity).Yk1(!zIsChecked);
                        }
                    }, 200L);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.a.mEnterFromForMob);
                if (zIsChecked) {
                    str = "off";
                } else {
                    str = "on";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("like_privacy_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment$initView$2", "doClick", "(Landroid/view/View;)V", "0");
            }
        });
        View view4 = this.mConfirmBtn;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 3474));
        firstEnter();
        setContent(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9).setText(getResources().getString(R.string.__res_0x7f116f5d));
        View view5 = this.mCloseBtn;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
        } else {
            view2 = view5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3475));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a5d, viewGroup, false);
    }
}
