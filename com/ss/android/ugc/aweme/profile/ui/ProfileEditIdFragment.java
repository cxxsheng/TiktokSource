package com.ss.android.ugc.aweme.profile.ui;

import X.C107V;
import X.C1147660frV;
import Y.ACListenerS87S0100000_51;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi;
import com.ss.android.ugc.aweme.profile.settings.ProfileEditLimitHintTextSetting;
import com.ss.android.ugc.aweme.profile.settings.ProfileLimitHintTextStruct;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditIdFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes48.dex */
public class ProfileEditIdFragment extends ProfileEditInputFragment {
    public TextView idTitle;
    public ImageView mClearAllBtn;
    public CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    public TextView mCopyButton;
    public TextView mIdEditHintText;
    public TextView mIdEditLengthText;
    public EditText mIdInput;
    public boolean mIsEditEnabled;
    public C107V mListener;
    public String mOriginDouyinId;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditIdFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditIdFragment";
    }

    public void onClearInput() {
        this.mIdInput.setText("");
    }

    private void disableIdInput() {
        this.mIdInput.setEnabled(false);
        this.mIdInput.setFocusable(false);
        this.mIdInput.setFocusableInTouchMode(false);
        this.mIdInput.clearFocus();
    }

    private void enableIdInput() {
        this.mIdInput.setEnabled(true);
        this.mIdInput.setFocusable(true);
        this.mIdInput.setFocusableInTouchMode(true);
    }

    public void doOldEditLimit() {
        if (!this.mIsEditEnabled) {
            doPreventEdit(getString(R.string.__res_0x7f113a71));
        } else {
            doAllowEdit(getString(R.string.__res_0x7f113a79));
        }
    }

    public void initBeforeRequest() {
        disableIdInput();
        this.mIdEditLengthText.setVisibility(8);
        this.mClearAllBtn.setVisibility(8);
        disableSaveButton();
        this.mCopyButton.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean localCheckInput() {
        return C1147660frV.LIZ(getContext(), this.mIdInput.getText().toString());
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() {
        C107V c107v = this.mListener;
        if (c107v != null) {
            c107v.LIZ(this.mIdInput.getText().toString());
        }
    }

    private void initLargeFontMode() {
        setTitleBarLargeFont();
        TextView textView = this.idTitle;
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        this.mIdInput.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        profileLargeFontModeUtil.LIZLLL(24, this.mClearAllBtn);
        this.mIdEditHintText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        this.mIdEditLengthText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        this.mCopyButton.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
    }

    public void copyId() {
        try {
            ClipboardEntry.setText((ClipboardManager) getActivity().getSystemService("clipboard"), (CharSequence) this.mIdInput.getText(), (Cert) TokenCert.with("bpea-profile_edit_id_page_copy_id_clipboard"));
            DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f113a74).show();
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro246", "copid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "profile_edit_id_fragment", "copy id fail, error code:" + e.getErrorCode() + " error msg:" + e.getErrorMsg());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        onBackPressed();
    }

    public void setOnIdUpdatedListener(C107V c107v) {
        this.mListener = c107v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        if (localCheckInput()) {
            returnProfileInfo();
            dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().setSoftInputMode(2);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.mCompositeDisposable.clear();
        super.onDismiss(dialogInterface);
    }

    public void doAllowEdit(String str) {
        if (getActivity() == null) {
            return;
        }
        enableIdInput();
        this.mCopyButton.setVisibility(8);
        this.mClearAllBtn.setVisibility(0);
        this.mIdEditHintText.setText(str);
        this.mIdEditLengthText.setVisibility(0);
        disableSaveButton();
    }

    public void doPreventEdit(String str) {
        if (getActivity() == null) {
            return;
        }
        disableIdInput();
        this.mClearAllBtn.setVisibility(8);
        this.mCopyButton.setVisibility(0);
        this.mIdEditHintText.setText(str);
        this.mIdEditLengthText.setVisibility(8);
        disableSaveButton();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mOriginDouyinId = getArguments().getString("douyin_id");
            this.mIsEditEnabled = getArguments().getBoolean("is_id_edited");
        }
    }

    public static ProfileEditIdFragment newInstance(boolean z, String str) {
        ProfileEditIdFragment profileEditIdFragment = new ProfileEditIdFragment();
        Bundle bundle = new Bundle();
        bundle.putString("douyin_id", str);
        bundle.putBoolean("is_id_edited", z);
        profileEditIdFragment.setArguments(bundle);
        return profileEditIdFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2abd, viewGroup, false);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        this.mTitleBar = buttonTitleBar;
        buttonTitleBar.setTitle(getString(R.string.__res_0x7f1129e5));
        new ProfileEditIdFragment_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ImageView imageView = this.mClearAllBtn;
        if (imageView != null) {
            imageView.setContentDescription(imageView.getContext().getString(R.string.__res_0x7f1162e8));
        }
        this.mIdInput.addTextChangedListener(new TextWatcher() { // from class: X.1HFc
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable.length() > 0) {
                    if (!TextUtils.equals(editable.toString(), this.a.mOriginDouyinId)) {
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

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ProfileEditIdFragment profileEditIdFragment = this.a;
                profileEditIdFragment.checkLength(profileEditIdFragment.mIdInput, 16);
                ProfileEditIdFragment profileEditIdFragment2 = this.a;
                profileEditIdFragment2.mIdEditLengthText.setText(profileEditIdFragment2.getString(R.string.__res_0x7f1111f4, Integer.valueOf(profileEditIdFragment2.mIdInput.length()), 16));
            }
        });
        this.mIdInput.setText(this.mOriginDouyinId);
        EditText editText = this.mIdInput;
        editText.setSelection(editText.getText().length());
        this.mIdEditLengthText.setText(getString(R.string.__res_0x7f1111f4, Integer.valueOf(this.mOriginDouyinId.length()), 16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getStartBtn(), new ACListenerS87S0100000_51(this, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getEndBtn(), new ACListenerS87S0100000_51(this, 11));
        initBeforeRequest();
        ProfileEditPromptApi.LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ProfileEditPromptApi.ProfileEditPromptResponse>() { // from class: X.1HFd
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.a.mCompositeDisposable.add(disposable);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.doAllowEdit(((ProfileLimitHintTextStruct) ProfileEditLimitHintTextSetting.LIZIZ.getValue()).getUserIdPrompt());
            }

            @Override // io.reactivex.Observer
            public final void onNext(ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse) {
                ProfileEditPromptApi.ProfileEditPromptResponse profileEditPromptResponse2 = profileEditPromptResponse;
                if (profileEditPromptResponse2.getUpdateUserId() != null && profileEditPromptResponse2.getUserNew()) {
                    ProfileEditPromptApi.FreqCheckResult updateUserId = profileEditPromptResponse2.getUpdateUserId();
                    if (updateUserId.getCode() == 1) {
                        this.a.doPreventEdit(updateUserId.getPrompt());
                        return;
                    } else {
                        this.a.doAllowEdit(updateUserId.getPrompt());
                        return;
                    }
                }
                this.a.doOldEditLimit();
            }
        });
        initLargeFontMode();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
