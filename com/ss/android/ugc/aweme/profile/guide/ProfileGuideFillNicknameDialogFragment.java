package com.ss.android.ugc.aweme.profile.guide;

import X.C108Q;
import X.C19400310oQ;
import X.C19401010oX;
import X.C19401110oY;
import X.C1DE0;
import X.C2256591DDy;
import X.C819590Vyk;
import X.InterfaceC1145690foK;
import Y.ACListenerS259S0200000_38;
import Y.ACListenerS560S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.model.EditAvatarNameConfig;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileGuideFillNicknameDialogFragment extends ProfileGuideBottomSheetDialogFragment implements C108Q, TextWatcher, ViewTreeObserver.OnGlobalLayoutListener {
    public static final C19400310oQ Companion = new C19400310oQ();
    public EditAvatarNameConfig config;
    public InterfaceC1145690foK dismissListener;
    public DmtTextView mAction;
    public View mClear;
    public final String mCurrentNickname;
    public boolean mNeedFillUniqueId;
    public EditText mNickname;
    public View mRootLayout;
    public DmtStatusView mStatusView;
    public TextView mSubTitle;
    public TextView mTitle;
    public C19401010oX mTwiceCheck;
    public final UserPresenter mUserPresenter;
    public boolean mUserUpdateSuccess;
    public int dataCode = 2;
    public String dataMsg = "";
    public final int peekHeight = UnitUtils.dp2px(229.0d);
    public final String eventName = "guide_profile_name";
    public final Rect mRawRect = new Rect();
    public final int mKeyboardThresholdHeight = UnitUtils.dp2px(80.0d);

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C19400310oQ.LIZ(fragmentManager, bundle);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getFlowType() {
        return "nickname";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideFillNicknameDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideFillNicknameDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getEventName() {
        return this.eventName;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    public final void actionSave() {
        mobFinish();
        saveNickname();
    }

    private final boolean getCompleteAvatar() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("complete_avatar");
        }
        return false;
    }

    @JvmStatic
    public static final ProfileGuideFillNicknameDialogFragment newInstance() {
        Companion.getClass();
        return new ProfileGuideFillNicknameDialogFragment();
    }

    private final boolean isEnterFromPersonalHomepage() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "personal_homepage");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 8.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void onDialogShow() {
        super.onDialogShow();
        View view = this.mRootLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, this.mRawRect);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        View view = this.mRootLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        View view = this.mRootLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
    }

    private final boolean hasCompleteUserProfileEntrance() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_method");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "click_edit_btn") && !Intrinsics.areEqual(string, "click_avatar")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void mobExit() {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "exit");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_profile_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "mobExit", "()V", "0");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        boolean z;
        Rect rect = new Rect();
        View view = this.mRootLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
        if (this.mRawRect.bottom - rect.bottom > this.mKeyboardThresholdHeight) {
            z = true;
        } else {
            z = false;
        }
        setCanDrag(!z);
    }

    public final void saveNickname() {
        EditText editText = this.mNickname;
        DmtStatusView dmtStatusView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNickname");
            editText = null;
        }
        String string = editText.getText().toString();
        DmtStatusView dmtStatusView2 = this.mStatusView;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.showLoading();
        this.mUserPresenter.updateNickName(string);
    }

    public ProfileGuideFillNicknameDialogFragment() {
        UserPresenter userPresenter = new UserPresenter();
        userPresenter.bindView(this);
        this.mUserPresenter = userPresenter;
        this.mCurrentNickname = AccountProxyService.userService().getCurUser().getNickname();
        this.mNeedFillUniqueId = AccountProxyService.userService().getCurUser().uniqueIdUpdateReminder();
    }

    private final void checkLength() {
        EditText editText = this.mNickname;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNickname");
            editText = null;
        }
        Editable text = editText.getText();
        if (text.length() > 20) {
            DmtToast.makeNegativeToast(getActivity(), getString(R.string.__res_0x7f1156d5, "20")).show();
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, 20);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            EditText editText3 = this.mNickname;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNickname");
                editText3 = null;
            }
            editText3.setText(strSubstring);
            EditText editText4 = this.mNickname;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNickname");
            } else {
                editText2 = editText4;
            }
            Editable text2 = editText2.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    private final void mobFinish() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "finish");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "mobFinish", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        int i;
        ProfileGuideBottomSheetDialogFragment.QuitToastType currentQuitType = getCurrentQuitType();
        EditText editText = this.mNickname;
        DmtTextView dmtTextView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNickname");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        DmtTextView dmtTextView2 = this.mAction;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
        } else {
            dmtTextView = dmtTextView2;
        }
        if (dmtTextView.isEnabled() && currentQuitType != ProfileGuideBottomSheetDialogFragment.QuitToastType.SLIDE_DOWN_TYPE) {
            int i2 = C19401110oY.LIZ[currentQuitType.ordinal()];
            if (i2 != 1) {
                i = R.string.__res_0x7f110cca;
                if (i2 != 2 && i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = R.string.__res_0x7f113616;
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS560S0100000_38(this, 2));
            builder.setNegativeButton(i, new ACListenerS259S0200000_38(currentQuitType, this, 4));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.setEnableClose(false);
            Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
            dialogShowDefaultDialog.setCancelable(false);
            dialogShowDefaultDialog.setCanceledOnTouchOutside(false);
            return;
        }
        dismiss(true);
    }

    public final void mobAbandon() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "abandon");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "mobAbandon", "()V", "0");
    }

    public final void mobSave() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "save");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment", "mobSave", "()V", "0");
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z;
        int i = 0;
        boolean z2 = true;
        if (editable != null && editable.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z3 = !Intrinsics.areEqual(this.mCurrentNickname, String.valueOf(editable));
        DmtTextView dmtTextView = this.mAction;
        View view = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
            dmtTextView = null;
        }
        if (z || !z3) {
            z2 = false;
        }
        dmtTextView.setEnabled(z2);
        View view2 = this.mClear;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClear");
        } else {
            view = view2;
        }
        if (z) {
            i = 4;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void dismiss(boolean z) {
        EditText editText = this.mNickname;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNickname");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        super.dismiss(z);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView(android.view.View r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment.initView(android.view.View):void");
    }

    public final void setParam(EditAvatarNameConfig editAvatarNameConfig, InterfaceC1145690foK interfaceC1145690foK) {
        this.config = editAvatarNameConfig;
        this.dismissListener = interfaceC1145690foK;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        mobUploadUserResult(false);
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DmtToast.makeNegativeToast(context, str).show();
        if (z) {
            dismiss(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        mobUploadUserResult(false);
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
        if (exc == null) {
            return;
        }
        if (!TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.10oS
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.getActivity() != null) {
                    DmtToast.makeNeutralToast(this.a.getActivity(), R.string.__res_0x7f1170f7).show();
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C19401010oX c19401010oX = this.a.mTwiceCheck;
                if (c19401010oX != null) {
                    c19401010oX.LIZ.actionSave();
                }
            }
        }) && i != 116) {
            C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f1170f7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a64, viewGroup, false);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        checkLength();
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle, EditAvatarNameConfig editAvatarNameConfig, InterfaceC1145690foK interfaceC1145690foK) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ProfileGuideFillNicknameDialogFragment profileGuideFillNicknameDialogFragmentLIZ = C19400310oQ.LIZ(fragmentManager, bundle);
        Intrinsics.checkNotNull(profileGuideFillNicknameDialogFragmentLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment");
        profileGuideFillNicknameDialogFragmentLIZ.setParam(editAvatarNameConfig, interfaceC1145690foK);
        return profileGuideFillNicknameDialogFragmentLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    @Override // X.C108Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUserInfoReviewResult(int r8, com.ss.android.ugc.aweme.profile.model.User r9, java.lang.String r10, boolean r11, int r12) {
        /*
            r7 = this;
            java.lang.String r0 = "toast"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 2
            if (r8 != r0) goto Lc
            r7.onHitIllegalMsg(r10, r11)
            return
        Lc:
            r2 = 1
            if (r8 != r2) goto L12
            r7.onHitIllegalMsg(r10, r11)
        L12:
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            if (r0 != 0) goto L28
            com.ss.aweme.paas.CallResult r1 = r3.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L28:
            r3.getCallResult()
            com.bytedance.keva.Keva r0 = X.C539690KzM.LIZ
            r7.mUserUpdateSuccess = r2
            r7.mobUploadUserResult(r2)
            boolean r0 = r7.isViewValid()
            r6 = 0
            if (r0 == 0) goto L46
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r7.mStatusView
            if (r0 != 0) goto L43
            java.lang.String r0 = "mStatusView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r6
        L43:
            r0.reset()
        L46:
            boolean r0 = r7.getCompleteAvatar()
            r5 = 0
            if (r0 == 0) goto L63
            androidx.fragment.app.FragmentManager r2 = r7.getFragmentManager()
            if (r2 == 0) goto L5f
            X.10oT r1 = com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment.Companion
            android.os.Bundle r0 = r7.getArguments()
            r1.getClass()
            X.C19400610oT.LIZ(r2, r0)
        L5f:
            r7.dismiss(r5)
            return
        L63:
            boolean r0 = r7.mNeedFillUniqueId
            if (r0 == 0) goto L90
            boolean r0 = r7.isEnterFromPersonalHomepage()
            if (r0 == 0) goto L90
            java.lang.String r0 = X.C10TL.LIZIZ
            X.10TL r0 = X.C10TK.LIZ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "profile_guide_fill_unique_id_times_v2"
            int r0 = r1.getInt(r0, r5)
            if (r0 >= r2) goto L90
            androidx.fragment.app.FragmentManager r2 = r7.getFragmentManager()
            if (r2 == 0) goto L5f
            X.10oU r1 = com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment.Companion
            android.os.Bundle r0 = r7.getArguments()
            r1.getClass()
            X.C19400710oU.LIZ(r2, r0)
            goto L5f
        L90:
            java.lang.String r4 = r7.getFlowType()
            android.os.Bundle r1 = r7.getArguments()
            java.lang.String r3 = ""
            if (r1 == 0) goto La4
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r1.getString(r0)
            if (r2 != 0) goto La5
        La4:
            r2 = r3
        La5:
            android.os.Bundle r1 = r7.getArguments()
            if (r1 == 0) goto Lb4
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto Lb4
            r3 = r0
        Lb4:
            java.lang.String r0 = "end"
            X.C1323900kRl.LIZIZ(r4, r0, r2, r3, r6)
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment.onUserInfoReviewResult(int, com.ss.android.ugc.aweme.profile.model.User, java.lang.String, boolean, int):void");
    }
}
