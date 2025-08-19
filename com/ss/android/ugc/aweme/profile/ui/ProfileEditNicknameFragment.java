package com.ss.android.ugc.aweme.profile.ui;

import X.C0L1I;
import X.C1022690cbw;
import X.C107Z;
import X.C1386305Ny;
import X.C192374107t;
import X.InterfaceC1508305oc;
import Y.ACListenerS211S0000000_51;
import Y.ACListenerS40S1100000_51;
import Y.ACListenerS569S0100000_51;
import Y.ACListenerS87S0100000_51;
import Y.AObjectS338S0100000_51;
import Y.AObjectS528S0100000_51;
import Y.AObserverS277S0100000_51;
import Y.AObserverS404S0200000_51;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.profile.api.AuditExtraInfoResponse;
import com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi;
import com.ss.android.ugc.aweme.profile.model.ProfileLimitInfo;
import com.ss.android.ugc.aweme.profile.settings.ProfileEditLimitHintTextSetting;
import com.ss.android.ugc.aweme.profile.settings.ProfileLimitHintTextStruct;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ProfileEditNicknameFragment extends ProfileEditInputFragment {
    public boolean finishByActivity;
    public NicknameSupplementaryView ivSupplementary;
    public View lineView;
    public ImageView mClearAllBtn;
    public C0L1I mListener;
    public EditText mNicknameInput;
    public TextView mNicknameLengthHint;
    public String mOldNickname;
    public TextView mSignatureLimitHint;
    public C107Z mUpdateNicknameUIListener;
    public View nickNameProtectSection;
    public RecyclerView nicknameListInput;
    public TextView nicknameTitle;
    public ImageView profileNotice;
    public DmtTextView profileNoticeText;
    public View topToastBackground;
    public TextView tvEenterpriseTip;
    public TextView tvEnterprisePicNumTip;
    public EnterpriseSupplementaryViewModel viewModel;
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public MutableLiveData<String> nicknameLiveData = new MutableLiveData<>();
    public boolean isNicknameList = false;
    public boolean isTouched = true;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditNicknameFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditNicknameFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onStart$0() {
        dismiss();
        return null;
    }

    public void onClearInput() {
        this.mNicknameInput.setText("");
    }

    private void initBeforeRequest() {
        setNickNameInputEditable(false);
        this.mClearAllBtn.setVisibility(8);
        this.mNicknameLengthHint.setVisibility(8);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.mCompositeDisposable.clear();
        super.dismissAllowingStateLoss();
        if (this.finishByActivity && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EnterpriseServiceImpl.LJJJJLL().LJIILLIIL(getContext(), AccountProxyService.userService().getCurUser(), 0, new AObjectS528S0100000_51(this, 0));
    }

    private void setEnterpriseNicknameRuleText() {
        EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel = (EnterpriseSupplementaryViewModel) ViewModelProviders.of(this).get(EnterpriseSupplementaryViewModel.class);
        this.viewModel = enterpriseSupplementaryViewModel;
        enterpriseSupplementaryViewModel.Yk1(SCENE.NICKNAME.getValue()).observe(this, new AObserverS277S0100000_51(this, 18));
    }

    private void showInterceptSaveDialog() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getContext());
        duxAlertDialogBuilder.title(R.string.__res_0x7f116f4d);
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.LJIIJJI(R.string.__res_0x7f116fe4, new ACListenerS211S0000000_51(2));
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() {
        if (this.mListener != null) {
            if (this.ivSupplementary.getVisibility() == 0 && this.ivSupplementary.getImageCount() > 0) {
                this.ivSupplementary.LIZJ(new InterfaceC1508305oc() { // from class: X.1HFj
                    @Override // X.InterfaceC1508305oc
                    public final void LIZ(List list) {
                        this.LIZ.lambda$returnProfileInfo$3(list);
                    }
                }, Boolean.TRUE);
            } else {
                updateNickname(null);
                notifyReturn();
            }
        }
        if (!this.finishByActivity) {
            dismiss();
        }
    }

    private void initEnterpriseView() {
        if (C192374107t.LIZIZ(AccountProxyService.userService().getCurUser()) && !this.isNicknameList) {
            this.tvEenterpriseTip.setVisibility(0);
            this.tvEnterprisePicNumTip.setVisibility(0);
            this.ivSupplementary.setVisibility(0);
            setEnterpriseNicknameRuleText();
            this.tvEnterprisePicNumTip.setText(getString(R.string.__res_0x7f11225e));
            return;
        }
        this.tvEenterpriseTip.setVisibility(8);
        this.tvEnterprisePicNumTip.setVisibility(8);
        this.ivSupplementary.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean onBackPressed() {
        if (this.isTouched && !TextUtils.equals(this.nicknameLiveData.getValue(), this.mOldNickname) && isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS569S0100000_51(this, 13));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS569S0100000_51(this, 15));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return true;
        }
        dismiss();
        return true;
    }

    private void initLargeFontMode() {
        setTitleBarLargeFont();
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(16, this.profileNotice);
        this.profileNoticeText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        this.nicknameTitle.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        this.mNicknameInput.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        profileLargeFontModeUtil.LIZLLL(24, this.mClearAllBtn);
        this.mSignatureLimitHint.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        this.mNicknameLengthHint.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.r_1_res_0x7f0a7875);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.f9e);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.u4r);
        appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        appCompatTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        appCompatTextView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        this.tvEenterpriseTip.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        this.tvEnterprisePicNumTip.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
    }

    private void initNameListView() {
        ProfileLimitInfo profileLimitInfo;
        List<String> alternativeNicknameList;
        EnterpriseUserInfo enterpriseUserInfo = AccountProxyService.userService().getCurUser().getEnterpriseUserInfo();
        if (enterpriseUserInfo != null && (profileLimitInfo = enterpriseUserInfo.getProfileLimitInfo()) != null && (alternativeNicknameList = profileLimitInfo.getAlternativeNicknameList()) != null && !alternativeNicknameList.isEmpty()) {
            this.isNicknameList = true;
            this.isTouched = false;
            this.mNicknameInput.setVisibility(8);
            this.mClearAllBtn.setVisibility(8);
            this.mNicknameLengthHint.setVisibility(8);
            this.topToastBackground.setVisibility(0);
            this.profileNotice.setVisibility(0);
            this.profileNoticeText.setVisibility(0);
            this.lineView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06002e));
            this.nicknameListInput.setVisibility(0);
            C1386305Ny c1386305Ny = new C1386305Ny(alternativeNicknameList, this.nicknameLiveData, this);
            this.nicknameListInput.setLayoutManager(new LinearLayoutManager(getContext()));
            this.nicknameListInput.setAdapter(c1386305Ny);
            enableSaveButton();
            this.nicknameLiveData.observe(this, new AObserverS404S0200000_51(this, alternativeNicknameList, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(View view) {
        onBackPressed();
    }

    public void setOnNicknameUpdateListener(C0L1I c0l1i) {
        this.mListener = c0l1i;
    }

    public void setUpdateNicknameUIListener(C107Z c107z) {
        this.mUpdateNicknameUIListener = c107z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$returnProfileInfo$3(List list) {
        updateNickname(list);
        notifyReturn();
    }

    private void initProtectClickListener(DuxTextView duxTextView) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS87S0100000_51(this, 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initProtectedNicknameView$7(View view) {
        DuxToast.showText(getContext(), "审核中，不支持修改");
    }

    public void initProtectedNicknameView(ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse) {
        doOnHasProtectedNameAuthority(profileEditPromptResponse, new AObjectS338S0100000_51(this, 8));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().setSoftInputMode(2);
        return dialogOnCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$5(View view) {
        if (this.nicknameLiveData.getValue() != null && TextUtils.equals(this.nicknameLiveData.getValue(), this.mOldNickname)) {
            showInterceptSaveDialog();
        } else {
            returnProfileInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnterpriseNicknameRuleText$12(AuditExtraInfoResponse auditExtraInfoResponse) {
        this.tvEenterpriseTip.setText(C1022690cbw.LIZ(getContext(), auditExtraInfoResponse.LJJLIIIJLLLLLLLZ()));
        this.tvEenterpriseTip.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void setNickNameInputEditable(boolean z) {
        this.mNicknameInput.setFocusable(z);
        this.mNicknameInput.setCursorVisible(z);
        this.mNicknameInput.setFocusableInTouchMode(z);
        if (!z) {
            this.mNicknameInput.clearFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initProtectClickListener$10(View view) {
        SmartRouter.buildRoute(getContext(), "//user/profile/edit/nickname/protect").open(33133, new OnActivityResultCallback() { // from class: X.1HFi
            @Override // com.bytedance.router.OnActivityResultCallback
            public final void onActivityResult(int i, int i2, Intent intent) {
                this.LIZ.lambda$initProtectClickListener$9(i, i2, intent);
            }
        });
        TrackerAttributionWrapper.LIZLLL("protected_name_entry_click", "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "mobEntryClick", "()V", "0");
    }

    private void updateNickname(List<String> list) {
        EditText editText = this.mNicknameInput;
        if (editText != null && editText.getVisibility() == 0) {
            C0L1I c0l1i = this.mListener;
            if (c0l1i != null) {
                c0l1i.LIZ(this.mNicknameInput.getText().toString().trim(), list);
                return;
            }
            return;
        }
        C0L1I c0l1i2 = this.mListener;
        if (c0l1i2 == null) {
            return;
        }
        c0l1i2.LIZ(this.nicknameLiveData.getValue().trim(), list);
    }

    public void doAllowEdit(String str) {
        if (getActivity() == null) {
            return;
        }
        if (!this.isNicknameList) {
            this.mClearAllBtn.setVisibility(0);
            this.mNicknameLengthHint.setVisibility(0);
        }
        this.mSignatureLimitHint.setText(str);
        setNickNameInputEditable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNicknameInput, null);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mOldNickname = getArguments().getString("old_nickname");
            this.finishByActivity = getArguments().getBoolean("finish_by_activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initProtectedNicknameView$8(ProfileEditPromptApi.ProtectedNickname protectedNickname) {
        this.nickNameProtectSection.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.r_1_res_0x7f0a7875);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.f9e);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.nickNameProtectSection, R.id.u4r);
        if (textView != null) {
            textView.setText(protectedNickname.getContent());
        }
        if (protectedNickname.getReviewStatus() != null && protectedNickname.getReviewStatus().intValue() == 1) {
            if (duxTextView != null) {
                duxTextView.setText("审核中");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS87S0100000_51(this, 17));
            }
        } else {
            initProtectClickListener(duxTextView);
        }
        return Unit.INSTANCE;
    }

    private void initView(View view) {
        int length;
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.mTitleBar = buttonTitleBar;
        buttonTitleBar.getEndBtn().setContentDescription("保存 按钮");
        this.mTitleBar.setTitle(R.string.__res_0x7f1129f0);
        String str = this.mOldNickname;
        if (str != null) {
            this.mNicknameInput.setText(str);
        }
        this.mNicknameInput.setHint(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.NICKNAME_EDIT_HINT));
        EditText editText = this.mNicknameInput;
        editText.setSelection(editText.getText().length());
        this.mNicknameInput.addTextChangedListener(new TextWatcher() { // from class: X.1HFg
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                EditText editText2 = this.a.mNicknameInput;
                if (editText2 != null && editText2.getText() != null) {
                    String string = this.a.mNicknameInput.getText().toString();
                    if (!TextUtils.isEmpty(string)) {
                        if (!TextUtils.equals(string, this.a.mOldNickname)) {
                            this.a.enableSaveButton();
                        } else {
                            this.a.disableSaveButton();
                        }
                        this.a.mClearAllBtn.setVisibility(0);
                        return;
                    }
                    this.a.disableSaveButton();
                    this.a.mClearAllBtn.setVisibility(8);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ProfileEditNicknameFragment profileEditNicknameFragment = this.a;
                profileEditNicknameFragment.checkLength(profileEditNicknameFragment.mNicknameInput, 20);
                ProfileEditNicknameFragment profileEditNicknameFragment2 = this.a;
                profileEditNicknameFragment2.mNicknameLengthHint.setText(profileEditNicknameFragment2.getString(R.string.__res_0x7f1111f4, Integer.valueOf(profileEditNicknameFragment2.mNicknameInput.length()), 20));
            }
        });
        TextView textView = this.mNicknameLengthHint;
        Object[] objArr = new Object[2];
        if (TextUtils.isEmpty(this.mOldNickname)) {
            length = 0;
        } else {
            length = this.mOldNickname.length();
        }
        objArr[0] = Integer.valueOf(length);
        objArr[1] = 20;
        textView.setText(getString(R.string.__res_0x7f1111f4, objArr));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getStartBtn(), new ACListenerS87S0100000_51(this, 15));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getEndBtn(), new ACListenerS87S0100000_51(this, 16));
        disableSaveButton();
        this.mNicknameInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1En2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                    return true;
                }
                return false;
            }
        });
        initBeforeRequest();
        ProfileEditPromptApi.LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ProfileEditPromptApi.ProfileEditPromptResponse>() { // from class: X.1HFf
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.a.mCompositeDisposable.add(disposable);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.doAllowEdit(((ProfileLimitHintTextStruct) ProfileEditLimitHintTextSetting.LIZIZ.getValue()).getNicknamePrompt());
            }

            @Override // io.reactivex.Observer
            public final void onNext(ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse) {
                ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse2 = profileEditPromptResponse;
                if (profileEditPromptResponse2.getUpdateUserNickName() != null && profileEditPromptResponse2.getUserNew()) {
                    ProfileEditPromptApi.FreqCheckResult updateUserNickName = profileEditPromptResponse2.getUpdateUserNickName();
                    if (updateUserNickName.getCode() == 1) {
                        this.a.doPreventEdit(updateUserNickName.getPrompt(), updateUserNickName.getPrompt());
                    } else {
                        this.a.doAllowEdit(updateUserNickName.getPrompt());
                    }
                } else {
                    this.a.doAllowEdit("");
                }
                this.a.initProtectedNicknameView(profileEditPromptResponse2);
            }
        });
        initNameListView();
        initEnterpriseView();
        initLargeFontMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$2(DialogInterface dialogInterface, int i) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$1(DialogInterface dialogInterface, int i) {
        if (localCheckInput()) {
            returnProfileInfo();
        } else {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doPreventEdit$6(String str, View view) {
        if (!TextUtils.isEmpty(str)) {
            DmtToast.makeNeutralToast(getContext(), str).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initNameListView$11(List list, String str) {
        if (!TextUtils.equals(str, (CharSequence) list.get(0))) {
            this.isTouched = true;
        }
    }

    public static ProfileEditNicknameFragment newInstance(String str, boolean z) {
        ProfileEditNicknameFragment profileEditNicknameFragment = new ProfileEditNicknameFragment();
        Bundle bundle = new Bundle();
        bundle.putString("old_nickname", str);
        bundle.putBoolean("finish_by_activity", z);
        profileEditNicknameFragment.setArguments(bundle);
        return profileEditNicknameFragment;
    }

    private void doOnHasProtectedNameAuthority(ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse, Function1<ProfileEditPromptApi.ProtectedNickname, Unit> function1) {
        if (profileEditPromptResponse != null && profileEditPromptResponse.getProtectedNickname() != null && profileEditPromptResponse.getProtectedNickname().getHasRight() != null && profileEditPromptResponse.getProtectedNickname().getHasRight().booleanValue()) {
            function1.invoke(profileEditPromptResponse.getProtectedNickname());
        }
    }

    public void doPreventEdit(String str, String str2) {
        if (getActivity() == null) {
            return;
        }
        this.mClearAllBtn.setVisibility(8);
        setNickNameInputEditable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNicknameInput, new ACListenerS40S1100000_51(this, str, 0));
        disableSaveButton();
        this.nicknameLiveData.setValue("disable_choose");
        this.mNicknameInput.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060198));
        this.mNicknameLengthHint.setVisibility(8);
        this.mSignatureLimitHint.setText(str2);
    }

    public void com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10014 && this.ivSupplementary.getVisibility() == 0) {
            this.ivSupplementary.LIZIZ(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initProtectClickListener$9(int i, int i2, Intent intent) {
        C107Z c107z;
        if (i2 == -1 && intent != null) {
            if (intent.getBooleanExtra("is_protected_name_modify_success", false)) {
                returnProfileInfo();
            }
            String stringExtra = intent.getStringExtra("updated_nick_name");
            if (!TextUtils.isEmpty(stringExtra) && (c107z = this.mUpdateNicknameUIListener) != null) {
                c107z.LIZ(stringExtra);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2abe, viewGroup, false);
        new ProfileEditNicknameFragment_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ImageView imageView = this.mClearAllBtn;
        if (imageView != null) {
            imageView.setContentDescription(imageView.getContext().getString(R.string.__res_0x7f1162e8));
        }
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
