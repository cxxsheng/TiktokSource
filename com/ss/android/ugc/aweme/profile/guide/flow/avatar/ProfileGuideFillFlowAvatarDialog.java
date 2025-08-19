package com.ss.android.ugc.aweme.profile.guide.flow.avatar;

import X.C1324080kS3;
import X.C539520Kz5;
import X.C819590Vyk;
import X.InterfaceC1327330kXI;
import X.InterfaceC539680KzL;
import Y.ACallableS19S1200000_12;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogNextButton;
import com.ss.android.ugc.aweme.profile.guide.flow.FlowDialogPreviousButton;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowAvatarDialog extends AbsProfileGuideFillFlowSinglePageDialog implements InterfaceC539680KzL {
    public static final C1324080kS3 Companion = new C1324080kS3();
    public final String dialogType;
    public CircleImageView mAvatar;
    public View mAvatarAndPublishLayout;
    public final AvatarPresenter mAvatarPresenter;
    public String mAvatarUrl;
    public String mFilePath;
    public boolean mPublished;
    public View mShareToStoryContainer;
    public CheckBox mStoryCheckbox;
    public View mUploadAvatarLayout;

    @JvmStatic
    public static final ProfileGuideFillFlowAvatarDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1324080kS3.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void disableContentView() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void enableContentView(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowAvatarDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public String getTitleText() {
        return "添加你的头像";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public boolean needForceInterruptFlow() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_guide_flow_avatar_ProfileGuideFillFlowAvatarDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    public void onChooseAvatarFailed() {
        this.mAvatarPresenter.dismissProgressDialog();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void retry() {
        String str = this.mAvatarUrl;
        if (str != null) {
            updateAvatar(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void onDialogShow() {
        super.onDialogShow();
        mobGuideProfilePhoto("impression");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onNextBtnClick() {
        asyncPublishStoryIfNeeded();
        dismiss("click_next");
    }

    public ProfileGuideFillFlowAvatarDialog() {
        AvatarPresenter avatarPresenter = new AvatarPresenter();
        avatarPresenter.bindView(this);
        this.mAvatarPresenter = avatarPresenter;
        this.mFilePath = "";
        this.mAvatarUrl = "";
        this.dialogType = "avatar";
    }

    private final void bindUploadAvatarLayout() {
        View view = this.mUploadAvatarLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadAvatarLayout");
            view = null;
        }
        ViewExtentionKt.LIZIZ(view, Intrinsics.areEqual(getDialogState(), "empty"));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        String dialogState = getDialogState();
        if (!Intrinsics.areEqual(dialogState, "uploaded_no_publish") && !Intrinsics.areEqual(dialogState, "uploaded_and_published")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog
    public void onLoading() {
        FlowDialogPreviousButton previousBtn = getPreviousBtn();
        if (previousBtn != null) {
            previousBtn.setEnable(false);
        }
        FlowDialogNextButton nextBtn = getNextBtn();
        if (nextBtn != null) {
            nextBtn.setEnable(false);
        }
    }

    private final void bindAvatarAndPublishLayout() {
        View view = this.mAvatarAndPublishLayout;
        CircleImageView circleImageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarAndPublishLayout");
            view = null;
        }
        ViewExtentionKt.LIZIZ(view, !Intrinsics.areEqual(getDialogState(), "empty"));
        CircleImageView circleImageView2 = this.mAvatar;
        if (circleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
        } else {
            circleImageView = circleImageView2;
        }
        FrescoHelper.LJIIJJI(getCurrentUser().getAvatarMedium(), circleImageView);
        bindShareToStoryContainer();
    }

    private final void bindShareToStoryContainer() {
        String dialogState = getDialogState();
        View view = this.mShareToStoryContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShareToStoryContainer");
            view = null;
        }
        ViewExtentionKt.LIZIZ(view, false);
        ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS153S1100000_28(dialogState, this, 11));
        bindStoryCheckbox();
    }

    private final String getDialogState() {
        if (!(!getCurrentUser().avatarUpdateReminder())) {
            if (!this.mPublished) {
                return "empty";
            }
            return "unknown";
        }
        if (!this.mPublished) {
            return "uploaded_no_publish";
        }
        if (this.mPublished) {
            return "uploaded_and_published";
        }
        return "unknown";
    }

    private final void asyncPublishStoryIfNeeded() {
        String str;
        CheckBox checkBox = this.mStoryCheckbox;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
            checkBox = null;
        }
        if (!checkBox.isChecked()) {
            return;
        }
        try {
            String str2 = this.mAvatarUrl;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && (str = this.mFilePath) != null && !StringsKt__StringsKt.isBlank(str)) {
                Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(str, 1080, 1080);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Task.callInBackground(new ACallableS19S1200000_12(bitmapFromSD, str2, activity, 1));
                    this.mPublished = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.ava.pro234", "aspubsto3ifnee1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ProfileGuideFillFlowAvatarDialog", "parse file path error!");
        }
    }

    private final void bindStoryCheckbox() {
        CheckBox checkBox = null;
        if (Intrinsics.areEqual(getDialogState(), "uploaded_and_published")) {
            CheckBox checkBox2 = this.mStoryCheckbox;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
                checkBox2 = null;
            }
            checkBox2.setChecked(false);
            CheckBox checkBox3 = this.mStoryCheckbox;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
            } else {
                checkBox = checkBox3;
            }
            checkBox.setAlpha(0.4f);
            return;
        }
        CheckBox checkBox4 = this.mStoryCheckbox;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
            checkBox4 = null;
        }
        checkBox4.setChecked(false);
        CheckBox checkBox5 = this.mStoryCheckbox;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStoryCheckbox");
        } else {
            checkBox = checkBox5;
        }
        checkBox.setAlpha(1.0f);
    }

    public final void mobReplaceProfilePhoto() {
        String enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InterfaceC1327330kXI mScene = getMScene();
        String enterFrom2 = null;
        if (mScene != null) {
            enterFrom = mScene.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "profile_edit")) {
            enterFrom2 = "personal_homepage";
        } else {
            InterfaceC1327330kXI mScene2 = getMScene();
            if (mScene2 != null) {
                enterFrom2 = mScene2.getEnterFrom();
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "profile_flow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog", "com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog", "mobReplaceProfilePhoto", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onAllUpdateFinish(boolean z) {
        this.mAvatarPresenter.dismissProgressDialog();
    }

    private final void setOnClickAvatarImageListener(View view) {
        ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS912S0100000_28(this, 338));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mAvatarPresenter.initHeadUploadHelper(activity, this);
        }
    }

    @Override // X.InterfaceC539680KzL
    public void onChooseAvatarSuccess(String str) {
        this.mFilePath = str;
        AvatarPresenter avatarPresenter = this.mAvatarPresenter;
        avatarPresenter.showProgressDialog();
        onLoading();
        avatarPresenter.uploadAvatar();
    }

    private final void initAvatar(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        CircleImageView circleImageView = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mAvatar = circleImageView;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            circleImageView = null;
        }
        setOnClickAvatarImageListener(circleImageView);
    }

    private final void initUploadAvatarLayout(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3x5_res_0x7f0ac229);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mUploadAvatarLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setOnClickAvatarImageListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        bindUploadAvatarLayout();
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadFailed(Exception exc) {
        this.mAvatarPresenter.dismissProgressDialog();
        resetLoading(false);
        C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1101c1);
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadSuccess(AvatarUri avatarUri) {
        if (avatarUri == null) {
            toast(R.string.__res_0x7f1101c1);
            return;
        }
        String uri = avatarUri.getUri();
        this.mAvatarUrl = uri;
        if (uri != null) {
            updateAvatar(uri);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void resetLoading(boolean z) {
        FlowDialogPreviousButton previousBtn = getPreviousBtn();
        if (previousBtn != null) {
            previousBtn.setEnable(true);
        }
        FlowDialogNextButton nextBtn = getNextBtn();
        if (nextBtn != null) {
            nextBtn.setEnable(true);
        }
    }

    private final void initAvatarAndPublishLayout(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bc5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mAvatarAndPublishLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        initAvatar(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mShareToStoryContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y9q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mStoryCheckbox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        bindAvatarAndPublishLayout();
    }

    private final void mobGuideProfilePhoto(String str) {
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog", "com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog", "mobGuideProfilePhoto", "(Ljava/lang/String;)V", "0");
    }

    private final void updateAvatar(String str) {
        String enterFrom;
        InterfaceC1327330kXI mScene = getMScene();
        String enterMethod = null;
        if (mScene != null) {
            enterMethod = mScene.getEnterMethod();
        }
        String str2 = "homepage_task_card";
        if (!Intrinsics.areEqual(enterMethod, "homepage_task_card")) {
            str2 = "profile_flow";
        }
        Pair[] pairArr = new Pair[2];
        InterfaceC1327330kXI mScene2 = getMScene();
        if (mScene2 == null || (enterFrom = mScene2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("enter_method", str2);
        HashMap<String, String> extraMob = MapsKt__MapsKt.hashMapOf(pairArr);
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        C539520Kz5.LIZLLL = extraMob;
        mobGuideProfilePhoto("finish");
        getUserPresenter().updateAvatar(str);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public View getContentView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad0, container, false);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        this.mAvatarPresenter.dismissProgressDialog();
        mobGuideProfilePhoto("upload_fail");
        resetLoading(false);
        toast(str);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        this.mAvatarPresenter.dismissProgressDialog();
        mobGuideProfilePhoto("upload_fail");
        resetLoading(false);
        twiceVerify(exc);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowSinglePageDialog, com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initAvatarAndPublishLayout(view);
        initUploadAvatarLayout(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u61);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setText(ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f11872a, MomentStoryDisplayName.INSTANCE.getName()));
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5k)).setText(ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f11872a, MomentStoryDisplayName.INSTANCE.getName()));
    }

    public void com_ss_android_ugc_aweme_profile_guide_flow_avatar_ProfileGuideFillFlowAvatarDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        String stringExtra = intent.getStringExtra("enter_from");
        if (stringExtra == null || StringsKt__StringsKt.isBlank(stringExtra)) {
            intent.putExtra("enter_from", "profile_flow");
        }
        this.mAvatarPresenter.onActivityResult(i, i2, intent);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.mAvatarPresenter.dismissProgressDialog();
        resetLoading(true);
        if (i2 == 4) {
            this.mPublished = false;
            bindAvatarAndPublishLayout();
            bindUploadAvatarLayout();
            Function0<Unit> mProfileUpdateListener = getMProfileUpdateListener();
            if (mProfileUpdateListener != null) {
                mProfileUpdateListener.invoke();
            }
            mobGuideProfilePhoto("upload_success");
            mobEditProfileSave();
        }
    }
}
