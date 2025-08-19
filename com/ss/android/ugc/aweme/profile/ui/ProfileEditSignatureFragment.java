package com.ss.android.ugc.aweme.profile.ui;

import X.C0W5X;
import X.C1022690cbw;
import X.C108Q;
import X.C1329300kaT;
import X.C1396490mKq;
import X.C192374107t;
import X.C2358801HFb;
import X.C2397761Imx;
import X.C541710L6g;
import X.C715910Rvu;
import X.InterfaceC1180430giM;
import X.InterfaceC1508305oc;
import X.InterfaceC192358107d;
import X.InterfaceC675100QTh;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import Y.ACListenerS569S0100000_51;
import Y.ACListenerS79S1100000_51;
import Y.ACListenerS87S0100000_51;
import Y.AObjectS106S1100000_51;
import Y.AObjectS338S0100000_51;
import Y.AObserverS277S0100000_51;
import Y.ARunnableS387S0100000_51;
import Y.ATListenerS6S0100002_4;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.profile.api.AuditExtraInfoResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ProfileEditSignatureFragment extends ProfileEditInputFragment implements C108Q {
    public TextView btnSaveSignatureV2;
    public EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel;
    public DialogInterface.OnDismissListener mDismissListener;
    public DmtStatusView mDmtStatusView;
    public NicknameSupplementaryView mEnterpriseSupplementaryImagesView;
    public DmtSettingSwitch mEnterpriseSupplementarySwitch;
    public View mEnterpriseSupplementarySwitchContainer;
    public DmtTextView mEnterpriseSupplementaryTip;
    public TextView mEnterpriseSupplementaryTitle;
    public View mEnterpriseSupplementaryViewContainer;
    public ViewTreeObserverOnGlobalLayoutListenerC1186150gra mFakePopupWindow;
    public ConstraintLayout mLayoutContainer;
    public InterfaceC192358107d mListener;
    public String mOldSignature;
    public View mSeparator;
    public DuxCheckBox mShareCheckBox;
    public View mShareSignatureContainer;
    public ViewStub mShareSignatureViewStub;
    public DmtEditText mSignatureInput;
    public TextView mSignatureLengthHint;
    public TextView mSignatureLengthHintV2;
    public TextView mSignatureTitle;
    public UserPresenter mUserPresenter;
    public C2358801HFb mUpdateUserInfoTwiceCheck = new C2358801HFb(this);
    public boolean isSaveBtnEnable = false;
    public String eventType = "";
    public String enterFrom = "";
    public boolean isShowKeyBoard = false;

    public static /* synthetic */ void lambda$initShareSignatureContainer$5() {
    }

    public static /* synthetic */ void lambda$onCreateView$1(View view) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditSignatureFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditSignatureFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_ui_ProfileEditSignatureFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    private void saveProfile() {
        returnProfileInfo();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean isSaveButtonEnabled() {
        return this.isSaveBtnEnable;
    }

    public void onSaveClick() {
        saveProfile();
    }

    private void closeCurrentPage() {
        closeCurrentPage(true);
    }

    public void closeKeyboardIfRefactor() {
        KeyboardUtils.dismissKeyboard(this.mSignatureInput);
    }

    public void hideLoading() {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private boolean isEnterFromEditProfilePage() {
        return !(getActivity() instanceof EditSelfBriefActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initShareSignatureContainer$4() {
        this.mShareSignatureContainer.setVisibility(8);
        C1329300kaT.LIZ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0() {
        this.mSignatureInput.requestFocus();
        KeyboardUtils.LIZIZ(this.mSignatureInput);
    }

    public boolean isSinglePageMode() {
        if (getActivity() instanceof EditSelfBriefActivity) {
            return true;
        }
        return false;
    }

    private void setEnterpriseSupplementaryTip() {
        this.enterpriseSupplementaryViewModel.Yk1(SCENE.BRIEF.getValue()).observe(this, new AObserverS277S0100000_51(this, 19));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean onBackPressed() {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null && dmtStatusView.getVisibility() == 0) {
            return true;
        }
        if (getActivity() instanceof EditSelfBriefActivity) {
            backWhenIsActivity();
            return true;
        }
        backWhenIsDialog();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        DmtEditText dmtEditText;
        super.onResume();
        if (this.isShowKeyBoard && (dmtEditText = this.mSignatureInput) != null) {
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new ARunnableS387S0100000_51(this, 13), 300L);
        }
    }

    private void backWhenIsDialog() {
        if (isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS569S0100000_51(this, 16));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS569S0100000_51(this, 17));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return;
        }
        dismissAllowingStateLoss();
    }

    private boolean hasMetCertifiedEnterpriseSupplementary() {
        if (C192374107t.LIZIZ(AccountProxyService.userService().getCurUser()) && this.mEnterpriseSupplementaryViewContainer.getVisibility() == 0 && this.mEnterpriseSupplementarySwitch.isChecked() && this.mEnterpriseSupplementaryImagesView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public User getEditUser() {
        User userM949clone;
        try {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || (userM949clone = curUser.m949clone()) == null) {
                return null;
            }
            userM949clone.setSignature(this.mSignatureInput.getText().toString().trim());
            return userM949clone;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.pro64", "gedus", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public void initFakePopUpWindow() {
        if (getContext() != null && this.mLayoutContainer != null) {
            ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(getContext(), this.mLayoutContainer);
            this.mFakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1186150gra;
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.1HFV
                @Override // X.InterfaceC1180430giM
                public final void onClosed() {
                    ProfileEditSignatureFragment profileEditSignatureFragment = this.LIZ;
                    profileEditSignatureFragment.isShowKeyBoard = false;
                    View view = profileEditSignatureFragment.mShareSignatureContainer;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        marginLayoutParams.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.mShareSignatureContainer, marginLayoutParams);
                    }
                    DmtStatusView dmtStatusView = this.LIZ.mDmtStatusView;
                    if (dmtStatusView != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
                        marginLayoutParams2.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.mDmtStatusView, marginLayoutParams2);
                    }
                }

                @Override // X.InterfaceC1180430giM
                public final void onOpened(int i) {
                    ProfileEditSignatureFragment profileEditSignatureFragment = this.LIZ;
                    profileEditSignatureFragment.isShowKeyBoard = true;
                    View view = profileEditSignatureFragment.mShareSignatureContainer;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        marginLayoutParams.bottomMargin = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.mShareSignatureContainer, marginLayoutParams);
                    }
                    DmtStatusView dmtStatusView = this.LIZ.mDmtStatusView;
                    if (dmtStatusView != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
                        marginLayoutParams2.bottomMargin = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.mDmtStatusView, marginLayoutParams2);
                    }
                }
            };
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
        }
    }

    public void initSaveBtnView() {
        this.mTitleBar.getEndBtn().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.btnSaveSignatureV2, new DebounceOnClickListener() { // from class: X.1DVa
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.onSaveClick();
            }
        });
        TextView textView = this.btnSaveSignatureV2;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ATListenerS6S0100002_4(textView, 0.7f, 0));
    }

    public void toShareSignature() {
        String strTrim;
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null && dmtEditText.getText() != null) {
            strTrim = this.mSignatureInput.getText().toString().trim();
        } else {
            strTrim = "";
        }
        C1329300kaT.LIZIZ(getActivity(), strTrim, null, 1);
    }

    private void backWhenIsActivity() {
        if (this.isSaveBtnEnable) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS569S0100000_51(this, 12));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS569S0100000_51(this, 14));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return;
        }
        KeyboardUtils.dismissKeyboard(this.mSignatureInput);
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().finish();
    }

    private Drawable getCheckSelectorDrawable() {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2 = null;
        if (getContext() == null) {
            return null;
        }
        GradientDrawable gradientDrawable3 = (GradientDrawable) ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08516b);
        GradientDrawable gradientDrawable4 = (GradientDrawable) ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08516d);
        ProfileLargeFontModeUtil.LIZ.getClass();
        int iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(20);
        if (gradientDrawable3 != null) {
            gradientDrawable = (GradientDrawable) gradientDrawable3.mutate();
            gradientDrawable.setSize(iLJIIZILJ, iLJIIZILJ);
        } else {
            gradientDrawable = null;
        }
        if (gradientDrawable4 != null) {
            gradientDrawable2 = (GradientDrawable) gradientDrawable4.mutate();
            gradientDrawable2.setSize(iLJIIZILJ, iLJIIZILJ);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.__res_0x7f040d31}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    private void initEnterpriseView() {
        if (C192374107t.LIZIZ(AccountProxyService.userService().getCurUser())) {
            setEnterpriseSupplementaryTip();
            this.mSeparator.setVisibility(0);
            this.mEnterpriseSupplementaryViewContainer.setVisibility(0);
            this.mEnterpriseSupplementarySwitchContainer.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mEnterpriseSupplementarySwitchContainer, new DebounceOnClickListener() { // from class: X.1DVX
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    this.a.mEnterpriseSupplementarySwitch.setChecked(!r1.isChecked());
                }
            });
            this.mEnterpriseSupplementarySwitch.setEnableTouch(false);
            this.mEnterpriseSupplementarySwitch.setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.1HFX
                @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
                public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch, boolean z) {
                    this.LIZ.lambda$initEnterpriseView$7(dmtSettingSwitch, z);
                }
            });
            this.mEnterpriseSupplementarySwitch.setChecked(false);
            this.mEnterpriseSupplementaryImagesView.setVisibility(8);
            this.mEnterpriseSupplementaryImagesView.setMaxImageCount(5);
            return;
        }
        this.mSeparator.setVisibility(8);
        this.mEnterpriseSupplementaryViewContainer.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() {
        C1329300kaT.LIZIZ = false;
        String strTrim = this.mSignatureInput.getText().toString().trim();
        if (getActivity() instanceof EditSelfBriefActivity) {
            if (!TextUtils.equals(strTrim, AccountProxyService.userService().getCurUser().getSignature())) {
                int length = strTrim.length() - 1;
                if (length >= 0 && strTrim.charAt(length) == '\n') {
                    strTrim = strTrim.substring(0, length);
                }
                closeKeyboardIfRefactor();
                if (hasMetCertifiedEnterpriseSupplementary()) {
                    uploadAndSubmitEnterpriseSupplementary(new AObjectS106S1100000_51(this, strTrim, 0));
                    return;
                } else {
                    updateSignatureInEditSelfBriefActivity(strTrim);
                    return;
                }
            }
            return;
        }
        closeKeyboardIfRefactor();
        if (this.mListener == null) {
            return;
        }
        if (hasMetCertifiedEnterpriseSupplementary()) {
            uploadAndSubmitEnterpriseSupplementary(new AObjectS106S1100000_51(this, strTrim, 1));
        } else {
            this.mListener.LIZ(strTrim);
        }
    }

    private void initLargeFontMode() {
        setTitleBarLargeFont();
        TextView textView = this.btnSaveSignatureV2;
        if (textView != null) {
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil.getClass();
            profileLargeFontModeUtil.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(textView, ProfileLargeFontModeUtil.LJIIZILJ(56));
            LayoutParamExtensionsKt.LIZLLL(textView, ProfileLargeFontModeUtil.LJIIZILJ(28));
            this.btnSaveSignatureV2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtEditText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView textView2 = this.mEnterpriseSupplementaryTitle;
        if (textView2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mEnterpriseSupplementaryTitle.getLayoutParams();
            layoutParams.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mEnterpriseSupplementaryTitle, layoutParams);
        }
        DmtSettingSwitch dmtSettingSwitch = this.mEnterpriseSupplementarySwitch;
        if (dmtSettingSwitch != null) {
            ProfileLargeFontModeUtil profileLargeFontModeUtil2 = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil2.getClass();
            profileLargeFontModeUtil2.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(dmtSettingSwitch, ProfileLargeFontModeUtil.LJIIZILJ(43));
            LayoutParamExtensionsKt.LIZLLL(dmtSettingSwitch, ProfileLargeFontModeUtil.LJIIZILJ(25));
            if (getCheckSelectorDrawable() != null) {
                this.mEnterpriseSupplementarySwitch.setThumbDrawable(getCheckSelectorDrawable());
            }
        }
        DmtTextView dmtTextView = this.mEnterpriseSupplementaryTip;
        if (dmtTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
        TextView textView3 = this.mSignatureTitle;
        if (textView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        }
        TextView textView4 = this.mSignatureLengthHint;
        if (textView4 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    public void initShareSignatureContainer() {
        ViewStub viewStub = this.mShareSignatureViewStub;
        if (viewStub != null) {
            this.mShareSignatureContainer = viewStub.inflate();
        }
        this.mShareSignatureViewStub.setVisibility(8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mShareSignatureContainer, R.id._3ob_res_0x7f0ac09e);
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f11708d, BrandService.INSTANCE.getString(MomentStoryDisplayName.INSTANCE.getName())));
        }
        this.mShareCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mShareSignatureContainer, R.id.b8a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mShareSignatureContainer, R.id.r7z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mShareSignatureContainer, R.id.r0c);
        DuxCheckBox duxCheckBox = this.mShareCheckBox;
        if (duxCheckBox != null) {
            duxCheckBox.setChecked(false);
            C1329300kaT.LIZ = this.mShareCheckBox.isChecked();
            this.mShareCheckBox.setEnabled(false);
            this.mShareCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0kaU
                @Override // X.InterfaceC675100QTh
                public final void LIZ(DuxCheckBox duxCheckBox2, boolean z) {
                    C1329300kaT.LIZ = z;
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        }
        ACListenerS87S0100000_51 aCListenerS87S0100000_51 = new ACListenerS87S0100000_51(this, 13);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, aCListenerS87S0100000_51);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aCListenerS87S0100000_51);
        }
        AwemePaasTargetUtilsKt.call(new AObjectS338S0100000_51(this, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        onBackPressed();
    }

    public void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
    }

    public void setOnSignatureUpdatedListener(InterfaceC192358107d interfaceC192358107d) {
        this.mListener = interfaceC192358107d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$returnProfileInfo$14(String str) {
        updateSignatureInEditSelfBriefActivity(str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$returnProfileInfo$15(String str) {
        this.mListener.LIZ(str);
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initShareSignatureContainer$3(View view) {
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        C2397761Imx.LIZIZ.getPushSettingsManager().LIZLLL(new C0W5X() { // from class: X.1DVY
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception exc) {
                DmtStatusView dmtStatusView2 = this.a.mDmtStatusView;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.reset();
                }
                DmtToast.makeNeutralToast(this.a.getContext(), R.string.__res_0x7f116154).show();
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings pushSettings) {
                DmtStatusView dmtStatusView2 = this.a.mDmtStatusView;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.reset();
                }
                if (pushSettings.b() <= 0) {
                    DmtToast.makeNeutralToast(this.a.getContext(), R.string.__res_0x7f1183d3).show();
                } else {
                    this.a.toShareSignature();
                }
            }
        }, false, false, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$initShareSignatureContainer$6(CallScope callScope) {
        callScope.on(4, new ARunnableS387S0100000_51(this, 14));
        return callScope.onDefault(new Runnable() { // from class: X.1HFY
            @Override // java.lang.Runnable
            public final void run() {
                ProfileEditSignatureFragment.lambda$initShareSignatureContainer$5();
            }
        });
    }

    public static ProfileEditSignatureFragment newInstance(String str) {
        ProfileEditSignatureFragment profileEditSignatureFragment = new ProfileEditSignatureFragment();
        Bundle bundle = new Bundle();
        bundle.putString("signature", str);
        profileEditSignatureFragment.setArguments(bundle);
        return profileEditSignatureFragment;
    }

    private void uploadAndSubmitEnterpriseSupplementary(final Function0<Unit> function0) {
        if (this.mEnterpriseSupplementaryImagesView.getImageCount() > 0) {
            this.mEnterpriseSupplementaryImagesView.LIZJ(new InterfaceC1508305oc() { // from class: X.1HFa
                @Override // X.InterfaceC1508305oc
                public final void LIZ(List list) {
                    this.LIZ.lambda$uploadAndSubmitEnterpriseSupplementary$9(function0, list);
                }
            }, Boolean.TRUE);
        }
    }

    private void closeCurrentPage(boolean z) {
        if (getActivity() != null && !getActivity().isFinishing()) {
            if (z) {
                KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            }
            this.mDmtStatusView.setVisibility(8);
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnterpriseSupplementaryTip$8(AuditExtraInfoResponse auditExtraInfoResponse) {
        if (this.mEnterpriseSupplementarySwitch.isChecked()) {
            this.mEnterpriseSupplementaryTip.setText(C1022690cbw.LIZ(getContext(), auditExtraInfoResponse.LJJLIIIJLLLLLLLZ()));
            this.mEnterpriseSupplementaryTip.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        this.mEnterpriseSupplementaryTip.setText(auditExtraInfoResponse.LJJLIIIJLJLI());
    }

    private void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v1, SinglePage:");
        sb.append(isSinglePageMode());
        sb.append(", ");
        sb.append(str);
        RelationLog.i("edit_signature_log", StringBuilderCache.release(sb));
    }

    public void handleSignatureHint(int i) {
        int i2 = 242 - i;
        if (i2 <= 10) {
            TextView textView = this.mSignatureLengthHint;
            if (i2 < 0) {
                i2 = 0;
            }
            textView.setText(String.valueOf(i2));
            this.mSignatureLengthHint.setVisibility(0);
            return;
        }
        this.mSignatureLengthHint.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mOldSignature = getArguments().getString("signature");
            this.eventType = getArguments().getString("event_type");
        }
        if (isEnterFromEditProfilePage()) {
            str = "profile_edit";
        } else {
            str = "personal_homepage";
        }
        this.enterFrom = str;
        this.enterpriseSupplementaryViewModel = (EnterpriseSupplementaryViewModel) ViewModelProviders.of(this).get(EnterpriseSupplementaryViewModel.class);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateSignatureEvent(C715910Rvu c715910Rvu) {
        String strTrim;
        C1329300kaT.LIZIZ = true;
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null && dmtEditText.getText() != null) {
            strTrim = this.mSignatureInput.getText().toString().trim();
        } else {
            strTrim = "";
        }
        InterfaceC192358107d interfaceC192358107d = this.mListener;
        if (interfaceC192358107d != null) {
            interfaceC192358107d.LIZ(strTrim);
        }
    }

    public void updateSignatureInEditSelfBriefActivity(String str) {
        this.mUserPresenter.updateSignature(str);
        this.mDmtStatusView.showLoading();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (!TextUtils.isEmpty(this.eventType)) {
            eventMapBuilderNewBuilder.appendParam("event_type", this.eventType);
            eventMapBuilderNewBuilder.appendParam("params_for_special", "flower");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_introduction", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "updateSignatureInEditSelfBriefActivity", "(Ljava/lang/String;)V", "0");
    }

    public void showRiskInfoDialog(String str) {
        if (getContext() == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("remind_text", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_signature_risk_remind", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "showRiskInfoDialog", "(Ljava/lang/String;)V", "0");
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setTitle(R.string.__res_0x7f117065);
        builder.setMessage(str);
        builder.setPositiveButton(R.string.__res_0x7f116e3b, new ACListenerS79S1100000_51(this, str, 0));
        builder.setNegativeButton(R.string.__res_0x7f117064, new ACListenerS79S1100000_51(this, str, 1));
        builder.create().showDmtDialog();
    }

    public void updateSaveBtnState(String str) {
        if (str != null) {
            str = str.trim();
        }
        String str2 = this.mOldSignature;
        if (((str == null || StringsKt__StringsKt.isBlank(str)) && (str2 == null || StringsKt__StringsKt.isBlank(str2))) || Intrinsics.areEqual(str, str2)) {
            this.btnSaveSignatureV2.setAlpha(0.3f);
            this.btnSaveSignatureV2.setEnabled(false);
            this.isSaveBtnEnable = false;
            updateShareStatus(Boolean.FALSE);
            return;
        }
        this.btnSaveSignatureV2.setEnabled(true);
        this.btnSaveSignatureV2.setAlpha(1.0f);
        this.isSaveBtnEnable = true;
        updateShareStatus(Boolean.valueOf(!str.isEmpty()));
    }

    public void updateShareStatus(Boolean bool) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.mShareSignatureContainer;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0c);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mShareSignatureContainer, R.id.r7z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (bool.booleanValue()) {
            DuxCheckBox duxCheckBox = this.mShareCheckBox;
            if (duxCheckBox != null) {
                duxCheckBox.setEnabled(true);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(true);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(true);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                return;
            }
            return;
        }
        DuxCheckBox duxCheckBox2 = this.mShareCheckBox;
        if (duxCheckBox2 != null) {
            duxCheckBox2.setEnabled(false);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backWhenIsDialog$13(DialogInterface dialogInterface, int i) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backWhenIsActivity$10(DialogInterface dialogInterface, int i) {
        if (localCheckInput()) {
            returnProfileInfo();
        } else {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadAndSubmitEnterpriseSupplementary$9(Function0 function0, List list) {
        EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel = this.enterpriseSupplementaryViewModel;
        int value = SCENE.BRIEF.getValue();
        enterpriseSupplementaryViewModel.getClass();
        EnterpriseSupplementaryViewModel.Zk1(value, list, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backWhenIsActivity$11(DialogInterface dialogInterface, int i) {
        KeyboardUtils.dismissKeyboard(this.mSignatureInput);
        if (getActivity() != null && !getActivity().isFinishing()) {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backWhenIsDialog$12(DialogInterface dialogInterface, int i) {
        if (localCheckInput()) {
            returnProfileInfo();
            dismiss();
        } else {
            dialogInterface.dismiss();
        }
    }

    private void sendContinueEventToPublishPreviewPage(int i, String str) {
        if (!isSinglePageMode()) {
            return;
        }
        if (i == 2 && isSinglePageMode() && C1329300kaT.LIZIZ) {
            log("send SignatureStoryPublishEvent");
            EventBusWrapper.post(new C1396490mKq(false, str));
        } else {
            log("send SignatureStoryPublishEvent, skip");
        }
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        if (getActivity() instanceof EditSelfBriefActivity) {
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
            this.mDmtStatusView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$initEnterpriseView$7(DmtSettingSwitch dmtSettingSwitch, boolean z) {
        int i;
        NicknameSupplementaryView nicknameSupplementaryView = this.mEnterpriseSupplementaryImagesView;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        nicknameSupplementaryView.setVisibility(i);
        AuditExtraInfoResponse auditExtraInfoResponse = (AuditExtraInfoResponse) this.enterpriseSupplementaryViewModel.Yk1(SCENE.BRIEF.getValue()).getValue();
        if (auditExtraInfoResponse != null) {
            if (this.mEnterpriseSupplementarySwitch.isChecked()) {
                this.mEnterpriseSupplementaryTip.setText(C1022690cbw.LIZ(getContext(), auditExtraInfoResponse.LJJLIIIJLLLLLLLZ()));
                this.mEnterpriseSupplementaryTip.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            this.mEnterpriseSupplementaryTip.setText(auditExtraInfoResponse.LJJLIIIJLJLI());
        }
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(final Exception exc, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserUpdateFailed status:type:");
        sb.append(i);
        log(StringBuilderCache.release(sb));
        if (getActivity() instanceof EditSelfBriefActivity) {
            KeyboardUtils.dismissKeyboard(this.mSignatureInput);
            this.mDmtStatusView.setVisibility(8);
            if (!TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.1HFU
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    UserPresenter userPresenter = this.b.mUserPresenter;
                    if (userPresenter != null) {
                        userPresenter.showUpdateSignatureToast(false, exc);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String str) {
                    this.b.mUpdateUserInfoTwiceCheck.LIZ.returnProfileInfo();
                }
            })) {
                if (exc instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) exc;
                    if (apiServerException.getErrorCode() == 3002109) {
                        showRiskInfoDialog(apiServerException.getErrorMsg());
                        return;
                    }
                }
                UserPresenter userPresenter = this.mUserPresenter;
                if (userPresenter != null) {
                    userPresenter.showUpdateSignatureToast(false, exc);
                }
            }
            sendContinueEventToPublishPreviewPage(i, getString(R.string.__res_0x7f1170f7));
        }
    }

    public void com_ss_android_ugc_aweme_profile_ui_ProfileEditSignatureFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (hasMetCertifiedEnterpriseSupplementary() && i == 10014) {
            this.mEnterpriseSupplementaryImagesView.LIZIZ(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRiskInfoDialog$16(String str, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("remind_text", str);
        eventMapBuilderNewBuilder.appendParam("if_still_save", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_signature_risk_remind", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "lambda$showRiskInfoDialog$16", "(Ljava/lang/String;Landroid/content/DialogInterface;I)V", "0");
        saveProfile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRiskInfoDialog$17(String str, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("remind_text", str);
        eventMapBuilderNewBuilder.appendParam("if_still_save", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_signature_risk_remind", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment", "lambda$showRiskInfoDialog$17", "(Ljava/lang/String;Landroid/content/DialogInterface;I)V", "0");
        dialogInterface.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int length = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2ac0, viewGroup, false);
        new ProfileEditSignatureFragment_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        EventBusWrapper.register(this);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        this.mTitleBar = buttonTitleBar;
        buttonTitleBar.setTitle(getString(R.string.__res_0x7f112a56, C541710L6g.LIZIZ()));
        TextView textView = this.mSignatureTitle;
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f116131, C541710L6g.LIZIZ()));
        }
        if (RelationService.INSTANCE.isShowProfileNameGuide()) {
            this.mSignatureInput.setHint(R.string.__res_0x7f117096);
        }
        this.mSignatureInput.setText(this.mOldSignature);
        UserPresenter userPresenter = new UserPresenter();
        this.mUserPresenter = userPresenter;
        userPresenter.bindView(this);
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDmtStatusView, new View.OnClickListener() { // from class: X.1HFZ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileEditSignatureFragment.lambda$onCreateView$1(view);
                }
            });
        }
        String str = this.mOldSignature;
        if (str != null) {
            length = str.length();
        }
        this.mSignatureInput.setSelection(length);
        handleSignatureHint(this.mSignatureInput.length());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getStartBtn(), new ACListenerS87S0100000_51(this, 12));
        initSaveBtnView();
        updateSaveBtnState(this.mOldSignature);
        User curUser = AccountProxyService.userService().getCurUser();
        C541710L6g.LIZLLL(this.enterFrom, "", C192374107t.LIZJ(curUser), C192374107t.LIZIZ(curUser));
        this.mSignatureInput.addTextChangedListener(new TextWatcher() { // from class: X.1HFM
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strSubstring;
                if (this.a.mSignatureInput.getLineCount() > 11) {
                    String string = editable.toString();
                    int selectionStart = this.a.mSignatureInput.getSelectionStart();
                    if (selectionStart == this.a.mSignatureInput.getSelectionEnd() && selectionStart < string.length() && selectionStart >= 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string.substring(0, selectionStart - 1));
                        sb.append(string.substring(selectionStart));
                        strSubstring = StringBuilderCache.release(sb);
                    } else {
                        strSubstring = string.substring(0, editable.length() - 1);
                    }
                    this.a.mSignatureInput.setText(strSubstring);
                    DmtEditText dmtEditText = this.a.mSignatureInput;
                    dmtEditText.setSelection(dmtEditText.getText().length());
                    return;
                }
                if (editable == null) {
                    return;
                }
                editable.toString();
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ProfileEditSignatureFragment profileEditSignatureFragment = this.a;
                profileEditSignatureFragment.checkLength(profileEditSignatureFragment.mSignatureInput, 242);
                this.a.updateSaveBtnState(charSequence.toString());
                ProfileEditSignatureFragment profileEditSignatureFragment2 = this.a;
                profileEditSignatureFragment2.handleSignatureHint(profileEditSignatureFragment2.mSignatureInput.length());
            }
        });
        initShareSignatureContainer();
        initFakePopUpWindow();
        initEnterpriseView();
        initLargeFontMode();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserInfoReviewResult status:");
        sb.append(i);
        sb.append(",type:");
        sb.append(i2);
        sb.append(",toast:");
        sb.append(str);
        log(StringBuilderCache.release(sb));
        if (i == 2) {
            onHitIllegalMsg(str, z);
            sendContinueEventToPublishPreviewPage(i2, str);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(str, z);
        }
        if (getActivity() instanceof EditSelfBriefActivity) {
            UserPresenter userPresenter = this.mUserPresenter;
            if (userPresenter != null && i == 0) {
                userPresenter.showUpdateSignatureToast(true, null);
            }
            AccountProxyService.userService().getCurUser().setSignature(user.getSignature());
            if (i == 0 || i == 1) {
                if (C1329300kaT.LIZIZ) {
                    log("onUserInfoReviewResult fromPublishPreview, send SignatureStoryPublishEvent");
                    EventBusWrapper.post(new C1396490mKq(true, ""));
                } else {
                    DuxCheckBox duxCheckBox = this.mShareCheckBox;
                    if (duxCheckBox != null && duxCheckBox.isChecked()) {
                        log("onUserInfoReviewResult open publishPage");
                        C1329300kaT.LIZIZ(getActivity(), user.getSignature(), user.getSignatureExtraList(), 0);
                    }
                }
            }
            closeCurrentPage();
            C541710L6g.LJ(this.enterFrom, "", C541710L6g.LIZ(getActivity()));
        }
    }
}
