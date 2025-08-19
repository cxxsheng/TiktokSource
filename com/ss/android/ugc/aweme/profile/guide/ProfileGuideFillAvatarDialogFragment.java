package com.ss.android.ugc.aweme.profile.guide;

import X.C05CB;
import X.C108Q;
import X.C19400610oT;
import X.C19400910oW;
import X.C539690KzM;
import X.C819590Vyk;
import X.InterfaceC1145690foK;
import X.InterfaceC539680KzL;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS75S0100000_38;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.model.EditAvatarNameConfig;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileGuideFillAvatarDialogFragment extends ProfileGuideBottomSheetDialogFragment implements InterfaceC539680KzL, C108Q {
    public static final C19400610oT Companion = new C19400610oT();
    public EditAvatarNameConfig config;
    public InterfaceC1145690foK dismissListener;
    public boolean isNeedShowNicknameDialog;
    public DmtTextView mAction;
    public final int mAvatarBorderWidth;
    public String mAvatarPathCache;
    public final AvatarPresenter mAvatarPresenter;
    public boolean mNeedFillNickname;
    public boolean mNeedFillUniqueId;
    public String mShowType;
    public TextView mSubTitle;
    public TextView mTitle;
    public C19400910oW mTwiceCheck;
    public RemoteImageView mUploadAvatarImageView;
    public View mUploadAvatarLayout;
    public DmtTextView mUploadAvatarTextView;
    public final UserPresenter mUserPresenter;
    public int dataCode = 2;
    public String dataMsg = "";
    public final int peekHeight = -2;
    public final String eventName = "guide_profile_photo";

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C19400610oT.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getFlowType() {
        return "avatar";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideFillAvatarDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideFillAvatarDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_guide_ProfileGuideFillAvatarDialogFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void setPeekHeight() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getEventName() {
        return this.eventName;
    }

    public final C19400910oW getMTwiceCheck() {
        return this.mTwiceCheck;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    @JvmStatic
    public static final ProfileGuideFillAvatarDialogFragment newInstance() {
        Companion.getClass();
        return new ProfileGuideFillAvatarDialogFragment();
    }

    public final boolean isEnterFromPersonalHomepage() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "personal_homepage");
    }

    public final boolean isEnterMethodAvatarClick() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_method");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "click_avatar");
    }

    public void onChooseAvatarFailed() {
        mobUploadUserResult(false);
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.dismissProgressDialog();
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

    public ProfileGuideFillAvatarDialogFragment() {
        AvatarPresenter avatarPresenter = new AvatarPresenter();
        avatarPresenter.bindView(this);
        this.mAvatarPresenter = avatarPresenter;
        UserPresenter userPresenter = new UserPresenter();
        userPresenter.bindView(this);
        this.mUserPresenter = userPresenter;
        this.mAvatarBorderWidth = UnitUtils.dp2px(1.0d);
        this.mNeedFillNickname = AccountProxyService.userService().getCurUser().nicknameUpdateReminder();
        this.mNeedFillUniqueId = AccountProxyService.userService().getCurUser().uniqueIdUpdateReminder();
        this.mShowType = "show_type_default";
    }

    public final void mobClickUploadAvatar() {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_guide");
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment", "mobClickUploadAvatar", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_guide");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_profile_photo", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment", "mobClickUploadAvatar", "()V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    private final void initData() {
        TextView textView;
        DmtTextView dmtTextView = null;
        if (Intrinsics.areEqual(this.mShowType, "show_type_profile_post_guide") && !AccountProxyService.userService().getCurUser().avatarUpdateReminder()) {
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            afterSettingAvatar(curUser);
            View view = getView();
            if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)) != null) {
                textView.setText(R.string.__res_0x7f116e9d);
            }
            this.mNeedFillNickname = true;
        } else {
            RemoteImageView remoteImageView = this.mUploadAvatarImageView;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarImageView");
                remoteImageView = null;
            }
            FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f0850e2);
        }
        if (this.mNeedFillNickname && !isEnterMethodAvatarClick()) {
            DmtTextView dmtTextView2 = this.mAction;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAction");
            } else {
                dmtTextView = dmtTextView2;
            }
            dmtTextView.setText(R.string.__res_0x7f110e8b);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void setMTwiceCheck(C19400910oW c19400910oW) {
        this.mTwiceCheck = c19400910oW;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mAvatarPresenter.initHeadUploadHelper(activity, this);
        }
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.dismissProgressDialog();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void dismiss(boolean z) {
        super.dismiss(z);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadFailed(Exception exc) {
        mobUploadUserResult(false);
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.dismissProgressDialog();
        C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1101c1);
    }

    @Override // X.InterfaceC539680KzL
    public void onChooseAvatarSuccess(String str) {
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.showProgressDialog();
        this.mAvatarPathCache = str;
        this.mAvatarPresenter.uploadAvatar();
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadSuccess(AvatarUri avatarUri) {
        if (!isViewValid()) {
            return;
        }
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f1101c1).show();
            return;
        }
        C19400910oW c19400910oW = this.mTwiceCheck;
        if (c19400910oW != null) {
            c19400910oW.LIZ = avatarUri;
        }
        this.mUserPresenter.updateAvatar(avatarUri.getUri());
    }

    private final void afterSettingAvatar(User user) {
        RemoteImageView remoteImageView = this.mUploadAvatarImageView;
        DmtTextView dmtTextView = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarImageView");
            remoteImageView = null;
        }
        FrescoHelper.LJIIJJI(user.getAvatarMedium(), remoteImageView);
        RemoteImageView remoteImageView2 = this.mUploadAvatarImageView;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarImageView");
            remoteImageView2 = null;
        }
        RoundingParams roundingParams = remoteImageView2.getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.LineReverse2));
            roundingParams.setBorderWidth(this.mAvatarBorderWidth);
        }
        DmtTextView dmtTextView2 = this.mUploadAvatarTextView;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarTextView");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(R.string.__res_0x7f111135);
        DmtTextView dmtTextView3 = this.mUploadAvatarTextView;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarTextView");
            dmtTextView3 = null;
        }
        Context context2 = getContext();
        if (context2 == null) {
            context2 = AppContextManager.INSTANCE.getApplicationContext();
        }
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse3));
        DmtTextView dmtTextView4 = this.mAction;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
        } else {
            dmtTextView = dmtTextView4;
        }
        dmtTextView.setEnabled(true);
    }

    private final void initView(View view) {
        String string;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mAction = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ojj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mUploadAvatarLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lh__res_0x7f0a4e1d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mUploadAvatarImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0eq_res_0x7f0aac22);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mUploadAvatarTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        DmtTextView dmtTextView = this.mAction;
        TextView textView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS75S0100000_38(this, 24));
        View view2 = this.mUploadAvatarLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarLayout");
            view2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new C05CB(0.5f, 0L));
        View view3 = this.mUploadAvatarLayout;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarLayout");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS43S0100000_6(this, 551));
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("enter_method")) != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -2056089362) {
                if (iHashCode == -1117124324 && string.equals("comment_guide")) {
                    TextView textView2 = this.mTitle;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                        textView2 = null;
                    }
                    textView2.setText(R.string.__res_0x7f111677);
                    TextView textView3 = this.mSubTitle;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
                    } else {
                        textView = textView3;
                    }
                    textView.setText(R.string.__res_0x7f11167a);
                }
            } else if (string.equals("follow_guide")) {
                TextView textView4 = this.mTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                    textView4 = null;
                }
                textView4.setText(R.string.__res_0x7f1131f4);
                TextView textView5 = this.mSubTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
                } else {
                    textView = textView5;
                }
                textView.setText(R.string.__res_0x7f1131f7);
            }
        }
        this.mTwiceCheck = new C19400910oW(this);
    }

    public final void setParam(EditAvatarNameConfig editAvatarNameConfig, InterfaceC1145690foK interfaceC1145690foK) {
        this.config = editAvatarNameConfig;
        this.dismissListener = interfaceC1145690foK;
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        mobUploadUserResult(false);
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.dismissProgressDialog();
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

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    @Override // X.C108Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUserUpdateFailed(java.lang.Exception r4, int r5) {
        /*
            r3 = this;
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L16
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L16:
            r2.getCallResult()
            r0 = 0
            r3.mobUploadUserResult(r0)
            boolean r0 = r3.isViewValid()
            if (r0 != 0) goto L24
            return
        L24:
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r3.mAvatarPresenter
            r0.dismissProgressDialog()
            r0 = 4
            if (r0 != r5) goto L5f
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L63
            r0 = r4
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r1 = r0.getErrorCode()
            r0 = 20022(0x4e36, float:2.8057E-41)
            if (r1 != r0) goto L46
            android.content.Context r2 = r3.getContext()
            java.lang.String r1 = "profile_image_setting"
            java.lang.String r0 = "review_failure"
            com.ss.android.common.lib.MobClickCombiner.onEvent(r2, r1, r0)
        L46:
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            if (r0 == 0) goto L63
            X.10oR r2 = new X.10oR
            r2.<init>()
            com.ss.android.ugc.aweme.account.service.ITwiceVerifyService r1 = com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager.LIZIZ()
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            boolean r0 = r1.LIZ(r0, r4, r2)
            if (r0 != 0) goto L6d
        L5f:
            r0 = 116(0x74, float:1.63E-43)
            if (r5 == r0) goto L6d
        L63:
            android.content.Context r1 = r3.getContext()
            r0 = 2131849463(0x7f1170f7, float:1.933246E38)
            X.C819590Vyk.LJFF(r1, r4, r0)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment.onUserUpdateFailed(java.lang.Exception, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("show_type")) == null) {
            string = "show_type_default";
        }
        this.mShowType = string;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11382f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg)).setText(string2);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        initView(view);
        initData();
    }

    public void com_ss_android_ugc_aweme_profile_guide_ProfileGuideFillAvatarDialogFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        this.mAvatarPresenter.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a63, viewGroup, false);
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle, EditAvatarNameConfig editAvatarNameConfig, InterfaceC1145690foK interfaceC1145690foK) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ProfileGuideFillAvatarDialogFragment profileGuideFillAvatarDialogFragmentLIZ = C19400610oT.LIZ(fragmentManager, bundle);
        Intrinsics.checkNotNull(profileGuideFillAvatarDialogFragmentLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment");
        profileGuideFillAvatarDialogFragmentLIZ.setParam(editAvatarNameConfig, interfaceC1145690foK);
        return profileGuideFillAvatarDialogFragmentLIZ;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Keva keva = C539690KzM.LIZ;
        mobUploadUserResult(true);
        if (!isViewValid()) {
            return;
        }
        this.mAvatarPresenter.dismissProgressDialog();
        if (i2 == 4) {
            if (user != null) {
                afterSettingAvatar(user);
            }
            if (i == 0) {
                Context context = getContext();
                if (context == null) {
                    context = AppContextManager.INSTANCE.getApplicationContext();
                }
                DmtToast.makePositiveToast(context, R.string.__res_0x7f117086).show();
            }
            AccountProxyService.userService().updateCurUser(user, "profile_guide_fill_avatar");
        }
    }
}
