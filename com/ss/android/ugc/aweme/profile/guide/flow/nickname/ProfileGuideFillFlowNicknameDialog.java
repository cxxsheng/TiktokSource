package com.ss.android.ugc.aweme.profile.guide.flow.nickname;

import X.C1220130hkO;
import X.C1323870kRi;
import X.InterfaceC1327330kXI;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogNextButton;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFlowParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowNicknameDialog extends AbsProfileGuideFillFlowSinglePageDialog implements TextWatcher {
    public static final C1323870kRi Companion = new C1323870kRi();
    public ImageView mClearView;
    public DmtEditText mEditTextView;
    public final Lazy flowParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 592));
    public final String dialogType = "nickname";

    @JvmStatic
    public static final ProfileGuideFillFlowNicknameDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1323870kRi.LIZ(fragmentManager, bundle);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowNicknameDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public String getTitleText() {
        return "你的名字是？";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    private final ProfileGuideFlowParam getFlowParam() {
        return (ProfileGuideFlowParam) this.flowParam$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void disableContentView() {
        DmtEditText dmtEditText = this.mEditTextView;
        ImageView imageView = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.setFocusable(false);
        ImageView imageView2 = this.mClearView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
        } else {
            imageView = imageView2;
        }
        imageView.setEnabled(false);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DmtEditText dmtEditText = this.mEditTextView;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText = null;
            }
            C1220130hkO.LIZJ(activity, dmtEditText);
        }
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            DmtEditText dmtEditText = this.mEditTextView;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText = null;
            }
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.0kRk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!activity.isFinishing()) {
                        FragmentActivity fragmentActivity = activity;
                        DmtEditText dmtEditText2 = this.mEditTextView;
                        if (dmtEditText2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                            dmtEditText2 = null;
                        }
                        C1220130hkO.LIZJ(fragmentActivity, dmtEditText2);
                    }
                }
            }, 200L);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void onDialogShow() {
        super.onDialogShow();
        DmtEditText dmtEditText = this.mEditTextView;
        DmtEditText dmtEditText2 = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        dmtEditText.requestFocus();
        DmtEditText dmtEditText3 = this.mEditTextView;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
        } else {
            dmtEditText2 = dmtEditText3;
        }
        C1220130hkO.LJ(1, dmtEditText2);
        mobGuideProfileName("impression");
    }

    private final void checkLength() {
        DmtEditText dmtEditText = this.mEditTextView;
        DmtEditText dmtEditText2 = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        Editable text = dmtEditText.getText();
        if (text != null && text.length() > 20) {
            toast("已超出最大字数限制");
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            DmtEditText dmtEditText3 = this.mEditTextView;
            if (dmtEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText3 = null;
            }
            dmtEditText3.setText(strSubstring);
            DmtEditText dmtEditText4 = this.mEditTextView;
            if (dmtEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            } else {
                dmtEditText2 = dmtEditText4;
            }
            Editable text2 = dmtEditText2.getText();
            if (text2 == null) {
                return;
            }
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onNextBtnClick() {
        String string;
        DmtEditText dmtEditText = this.mEditTextView;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
            dmtEditText = null;
        }
        Editable text = dmtEditText.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (StringsKt__StringsKt.isBlank(string)) {
            toast("昵称不能为空");
        } else {
            if (Intrinsics.areEqual(string, getCurrentUser().getNickname())) {
                dismiss("click_next");
                return;
            }
            onLoading();
            getUserPresenter().updateNickName(string);
            mobGuideProfileName("finish");
        }
    }

    private final void setClearViewVisible(boolean z) {
        int i;
        ImageView imageView = this.mClearView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            imageView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z;
        if (editable != null && editable.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        FlowDialogNextButton nextBtn = getNextBtn();
        if (nextBtn != null) {
            nextBtn.setEnable(!z);
        }
        setClearViewVisible(!z);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void enableContentView(boolean z) {
        if (!z) {
            DmtEditText dmtEditText = this.mEditTextView;
            ImageView imageView = null;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText = null;
            }
            dmtEditText.setFocusableInTouchMode(true);
            ImageView imageView2 = this.mClearView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            } else {
                imageView = imageView2;
            }
            imageView.setEnabled(true);
        }
    }

    private final void initClearView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mClearView = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClearView");
            imageView = null;
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS912S0100000_28(this, 343));
    }

    private final void initEditTextView(View view) {
        String nickNameHint;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.edit_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mEditTextView = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ProfileGuideFlowParam flowParam = getFlowParam();
        DmtEditText dmtEditText = null;
        if (flowParam != null && (nickNameHint = flowParam.getNickNameHint()) != null && nickNameHint.length() > 0) {
            DmtEditText dmtEditText2 = this.mEditTextView;
            if (dmtEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
                dmtEditText2 = null;
            }
            dmtEditText2.setHint(nickNameHint);
        }
        DmtEditText dmtEditText3 = this.mEditTextView;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
        } else {
            dmtEditText = dmtEditText3;
        }
        dmtEditText.addTextChangedListener(this);
    }

    private final void mobGuideProfileName(String str) {
        String enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        InterfaceC1327330kXI mScene = getMScene();
        String enterMethod = null;
        if (mScene != null) {
            enterFrom = mScene.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        InterfaceC1327330kXI mScene2 = getMScene();
        if (mScene2 != null) {
            enterMethod = mScene2.getEnterMethod();
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_profile_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.nickname.ProfileGuideFillFlowNicknameDialog", "com.ss.android.ugc.aweme.profile.guide.flow.nickname.ProfileGuideFillFlowNicknameDialog", "mobGuideProfileName", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        super.onHitIllegalMsg(str, z);
        mobGuideProfileName("upload_fail");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        super.onUserUpdateFailed(exc, i);
        mobGuideProfileName("upload_fail");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initClearView(view);
        initEditTextView(view);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public View getContentView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad6, container, false);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        checkLength();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        super.onUserInfoReviewResult(i, user, toast, z, i2);
        mobGuideProfileName("upload_success");
    }
}
