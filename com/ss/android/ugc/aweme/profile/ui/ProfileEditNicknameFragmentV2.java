package com.ss.android.ugc.aweme.profile.ui;

import X.C1022690cbw;
import X.C1386305Ny;
import X.C192374107t;
import X.InterfaceC2358921HFn;
import Y.ACListenerS211S0000000_51;
import Y.ACListenerS40S1100000_51;
import Y.ACListenerS569S0100000_51;
import Y.ACListenerS87S0100000_51;
import Y.AObjectS528S0100000_51;
import Y.AObserverS277S0100000_51;
import Y.AObserverS404S0200000_51;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.profile.api.AuditExtraInfoResponse;
import com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi;
import com.ss.android.ugc.aweme.profile.model.ProfileLimitInfo;
import com.ss.android.ugc.aweme.profile.settings.ProfileEditLimitHintTextSetting;
import com.ss.android.ugc.aweme.profile.settings.ProfileLimitHintTextStruct;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class ProfileEditNicknameFragmentV2 extends ProfileEditInputFragment {
    public DuxLineInputView duxLineInputView;
    public boolean finishByActivity;
    public NicknameSupplementaryView ivSupplementary;
    public InterfaceC2358921HFn mListener;
    public String mOldNickname;
    public RecyclerView nicknameListInput;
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
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditNicknameFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditNicknameFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameFragmentV2_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public void setOnNicknameUpdateListener(InterfaceC2358921HFn interfaceC2358921HFn) {
    }

    private void initBeforeRequest() {
        setNickNameInputEditable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onStart$0() {
        dismiss();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() {
        if (!this.finishByActivity) {
            dismiss();
        }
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
        EnterpriseServiceImpl.LJJJJLL().LJIILLIIL(getContext(), AccountProxyService.userService().getCurUser(), 0, new AObjectS528S0100000_51(this, 1));
    }

    private void setEnterpriseNicknameRuleText() {
        EnterpriseSupplementaryViewModel enterpriseSupplementaryViewModel = (EnterpriseSupplementaryViewModel) ViewModelProviders.of(this).get(EnterpriseSupplementaryViewModel.class);
        this.viewModel = enterpriseSupplementaryViewModel;
        enterpriseSupplementaryViewModel.Yk1(SCENE.NICKNAME.getValue()).observe(this, new AObserverS277S0100000_51(this, 20));
    }

    private void showInterceptSaveDialog() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getContext());
        duxAlertDialogBuilder.title(R.string.__res_0x7f116f4d);
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.LJIIJJI(R.string.__res_0x7f116fe4, new ACListenerS211S0000000_51(3));
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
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

    private void initNameListView() {
        ProfileLimitInfo profileLimitInfo;
        List<String> alternativeNicknameList;
        EnterpriseUserInfo enterpriseUserInfo = AccountProxyService.userService().getCurUser().getEnterpriseUserInfo();
        if (enterpriseUserInfo != null && (profileLimitInfo = enterpriseUserInfo.getProfileLimitInfo()) != null && (alternativeNicknameList = profileLimitInfo.getAlternativeNicknameList()) != null && !alternativeNicknameList.isEmpty()) {
            this.isNicknameList = true;
            this.isTouched = false;
            this.duxLineInputView.setVisibility(8);
            this.topToastBackground.setVisibility(0);
            this.profileNotice.setVisibility(0);
            this.profileNoticeText.setVisibility(0);
            C1386305Ny c1386305Ny = new C1386305Ny(alternativeNicknameList, this.nicknameLiveData, this);
            this.nicknameListInput.setLayoutManager(new LinearLayoutManager(getContext()));
            this.nicknameListInput.setAdapter(c1386305Ny);
            enableSaveButton();
            this.nicknameLiveData.observe(this, new AObserverS404S0200000_51(this, alternativeNicknameList, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean onBackPressed() {
        if (this.isTouched && !TextUtils.equals(this.nicknameLiveData.getValue(), this.mOldNickname) && isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS569S0100000_51(this, 8));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS569S0100000_51(this, 9));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return true;
        }
        dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(View view) {
        onBackPressed();
    }

    private /* synthetic */ void lambda$returnProfileInfo$3(List list) {
        updateNickname(list);
        notifyReturn();
    }

    private void updateNickname(List<String> list) {
        DuxLineInputView duxLineInputView = this.duxLineInputView;
        if (duxLineInputView != null) {
            duxLineInputView.getVisibility();
        }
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
    public /* synthetic */ void lambda$setEnterpriseNicknameRuleText$8(AuditExtraInfoResponse auditExtraInfoResponse) {
        this.tvEenterpriseTip.setText(C1022690cbw.LIZ(getContext(), auditExtraInfoResponse.LJJLIIIJLLLLLLLZ()));
        this.tvEenterpriseTip.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void setNickNameInputEditable(boolean z) {
        if (!z) {
            this.duxLineInputView.setMode(3, null);
            this.duxLineInputView.clearFocus();
        } else {
            this.duxLineInputView.setMode(2, null);
        }
    }

    public void doAllowEdit(String str) {
        if (getActivity() == null) {
            return;
        }
        if (this.isNicknameList) {
            this.duxLineInputView.hideClear();
            DuxLineInputView duxLineInputView = this.duxLineInputView;
            DuxLineInputView.Config config = duxLineInputView.getConfig();
            config.LIZIZ = false;
            duxLineInputView.P1(config);
        }
        this.duxLineInputView.L1(str);
        setNickNameInputEditable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.duxLineInputView.getEditText(), null);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mOldNickname = getArguments().getString("old_nickname");
            this.finishByActivity = getArguments().getBoolean("finish_by_activity");
        }
    }

    private void initView(View view) {
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.mTitleBar = buttonTitleBar;
        buttonTitleBar.setTitle(R.string.__res_0x7f1129f0);
        DuxLineInputView.Config config = this.duxLineInputView.getConfig();
        config.LJIJJ = true;
        config.LIZ = "";
        config.LJIIIZ = new TextWatcher() { // from class: X.1HFh
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                DuxLineInputView duxLineInputView = this.a.duxLineInputView;
                if (duxLineInputView != null && duxLineInputView.getText() != null) {
                    if (!TextUtils.equals(editable, this.a.mOldNickname) && !TextUtils.isEmpty(editable)) {
                        this.a.enableSaveButton();
                        return;
                    } else {
                        this.a.disableSaveButton();
                        return;
                    }
                }
                this.a.disableSaveButton();
            }
        };
        String text = getContext().getString(R.string.__res_0x7f1162eb);
        Intrinsics.checkNotNullParameter(text, "text");
        config.LIZLLL = text;
        this.duxLineInputView.P1(config);
        this.duxLineInputView.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter() { // from class: X.05WN
            {
                super(20);
            }

            @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (i2 > 0 && spanned.length() == 20) {
                    DmtToast.makeNegativeToast(this.a.getActivity(), this.a.getString(R.string.__res_0x7f1156d5, String.valueOf(20))).show();
                }
                return super.filter(charSequence, i, i2, spanned, i3, i4);
            }
        }});
        String str = this.mOldNickname;
        if (str != null) {
            this.duxLineInputView.setText(str);
        }
        this.duxLineInputView.getEditText().setSelection(this.duxLineInputView.getText().length());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getStartBtn(), new ACListenerS87S0100000_51(this, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getEndBtn(), new ACListenerS87S0100000_51(this, 19));
        disableSaveButton();
        initBeforeRequest();
        ProfileEditPromptApi.LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ProfileEditPromptApi.ProfileEditPromptResponse>() { // from class: X.1HFe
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
                        return;
                    } else {
                        this.a.doAllowEdit(updateUserNickName.getPrompt());
                        return;
                    }
                }
                this.a.doAllowEdit("");
            }
        });
        initNameListView();
        initEnterpriseView();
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
    public /* synthetic */ void lambda$initNameListView$7(List list, String str) {
        if (!TextUtils.equals(str, (CharSequence) list.get(0))) {
            this.isTouched = true;
        }
    }

    public static ProfileEditNicknameFragmentV2 newInstance(String str, boolean z) {
        ProfileEditNicknameFragmentV2 profileEditNicknameFragmentV2 = new ProfileEditNicknameFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putString("old_nickname", str);
        bundle.putBoolean("finish_by_activity", z);
        profileEditNicknameFragmentV2.setArguments(bundle);
        return profileEditNicknameFragmentV2;
    }

    public void doPreventEdit(String str, String str2) {
        if (getActivity() == null) {
            return;
        }
        this.duxLineInputView.hideClear();
        this.duxLineInputView.L1(str2);
        DuxLineInputView duxLineInputView = this.duxLineInputView;
        DuxLineInputView.Config config = duxLineInputView.getConfig();
        config.LIZIZ = false;
        duxLineInputView.P1(config);
        setNickNameInputEditable(false);
        this.duxLineInputView.getEditText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060198));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.duxLineInputView.getEditText(), new ACListenerS40S1100000_51(this, str, 1));
        disableSaveButton();
        this.nicknameLiveData.setValue("disable_choose");
    }

    public void com_ss_android_ugc_aweme_profile_ui_ProfileEditNicknameFragmentV2_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10014 && this.ivSupplementary.getVisibility() == 0) {
            this.ivSupplementary.LIZIZ(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2abf, viewGroup, false);
        new ProfileEditNicknameFragmentV2_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.duxLineInputView.getIvClear().setContentDescription(getContext().getString(R.string.__res_0x7f1162e8));
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
