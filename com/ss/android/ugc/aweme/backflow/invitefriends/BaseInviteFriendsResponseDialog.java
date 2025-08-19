package com.ss.android.ugc.aweme.backflow.invitefriends;

import X.C1261570ipE;
import X.C1350610l8q;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseInviteFriendsResponseDialog extends Dialog {
    public final boolean isInCurrentShareUserPage;
    public AvatarImageView mAvatarView;
    public ImageView mClose;
    public Button mConfirmButton;
    public DmtTextView mDescTv;
    public String mEnterFrom;
    public final C1350610l8q mParams;
    public ReportTextView mReportTextView;
    public DmtTextView mUserName;

    public void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract boolean enableEnterProfilePageByAvatar();

    public abstract int getResId();

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public void initObservers() {
    }

    public abstract void onConfirmButtonClick();

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void setDescText();

    public final AvatarImageView getMAvatarView() {
        return this.mAvatarView;
    }

    public final ImageView getMClose() {
        return this.mClose;
    }

    public final Button getMConfirmButton() {
        return this.mConfirmButton;
    }

    public final DmtTextView getMDescTv() {
        return this.mDescTv;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    public final ReportTextView getMReportTextView() {
        return this.mReportTextView;
    }

    public final DmtTextView getMUserName() {
        return this.mUserName;
    }

    public void initData() {
        setDescText();
    }

    public final boolean isFollowed() {
        SchemaDetail schemeDetail;
        SchemaDetail schemeDetail2;
        Schema schema = this.mParams.LIZ;
        if (schema != null && (schemeDetail2 = schema.getSchemeDetail()) != null && schemeDetail2.getFollowStatus() == 1) {
            return true;
        }
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null && (schemeDetail = schema2.getSchemeDetail()) != null && schemeDetail.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    private final void mobEnterPersonalDetail() {
        String str;
        Object objValueOf;
        SchemaDetail schemeDetail;
        String shareUserId;
        if (TextUtils.equals(this.mEnterFrom, "token_find_popup")) {
            str = "close_friends_token_find_popup";
        } else {
            str = this.mEnterFrom;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        Schema schema = this.mParams.LIZ;
        if (schema != null && (shareUserId = schema.getShareUserId()) != null) {
            str2 = shareUserId;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null && (schemeDetail = schema2.getSchemeDetail()) != null) {
            objValueOf = Integer.valueOf(schemeDetail.getFollowStatus());
        } else {
            objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog", "com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog", "mobEnterPersonalDetail", "()V", "0");
    }

    public final void goToPersonPage() {
        String shareUserId;
        Serializable serializableValueOf;
        SchemaDetail schemeDetail;
        String secUid;
        mobEnterPersonalDetail();
        if (this.isInCurrentShareUserPage) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://user/profile/");
        String str = this.mEnterFrom;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("enter_from", str);
        Schema schema = this.mParams.LIZ;
        if (schema == null || (shareUserId = schema.getShareUserId()) == null) {
            shareUserId = "";
        }
        smartRouteBuildRoute.withParam("uid", shareUserId);
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null && (secUid = schema2.getSecUid()) != null) {
            str2 = secUid;
        }
        smartRouteBuildRoute.withParam("sec_user_id", str2);
        Schema schema3 = this.mParams.LIZ;
        if (schema3 != null && (schemeDetail = schema3.getSchemeDetail()) != null) {
            serializableValueOf = Integer.valueOf(schemeDetail.getFollowStatus());
        } else {
            serializableValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        smartRouteBuildRoute.withParam("relation_tag", serializableValueOf);
        smartRouteBuildRoute.open();
    }

    private final void initView() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        AvatarImageView avatarImageView = (AvatarImageView) findViewById(R.id.iv_avatar);
        this.mAvatarView = avatarImageView;
        FrescoHelper.LJIIJJI(this.mParams.LJ, avatarImageView);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.title);
        this.mUserName = dmtTextView;
        if (dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(this.mParams.LIZLLL);
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
        this.mDescTv = (DmtTextView) findViewById(R.id.ehv);
        this.mConfirmButton = (Button) findViewById(R.id.f2m);
        this.mReportTextView = (ReportTextView) findViewById(R.id.v3a);
        this.mClose = (ImageView) findViewById(R.id.close);
        AvatarImageView avatarImageView2 = this.mAvatarView;
        if (avatarImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView2, new ACListenerS40S0100000_2(this, 1467));
        }
        DmtTextView dmtTextView2 = this.mUserName;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 1468));
        }
        Button button = this.mConfirmButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 1469));
        }
        ImageView imageView = this.mClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1470));
        }
        ReportTextView reportTextView = this.mReportTextView;
        if (reportTextView != null) {
            C1350610l8q c1350610l8q = this.mParams;
            String str = c1350610l8q.LIZIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c1350610l8q.LIZJ;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c1350610l8q.LJFF;
            if (str4 != null) {
                str2 = str4;
            }
            reportTextView.LJJ(this, str, str3, str2, null, null);
        }
    }

    public final void setMAvatarView(AvatarImageView avatarImageView) {
        this.mAvatarView = avatarImageView;
    }

    public final void setMClose(ImageView imageView) {
        this.mClose = imageView;
    }

    public final void setMConfirmButton(Button button) {
        this.mConfirmButton = button;
    }

    public final void setMDescTv(DmtTextView dmtTextView) {
        this.mDescTv = dmtTextView;
    }

    public final void setMEnterFrom(String str) {
        this.mEnterFrom = str;
    }

    public final void setMReportTextView(ReportTextView reportTextView) {
        this.mReportTextView = reportTextView;
    }

    public final void setMUserName(DmtTextView dmtTextView) {
        this.mUserName = dmtTextView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseInviteFriendsResponseDialog baseInviteFriendsResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseInviteFriendsResponseDialog, false);
        }
        baseInviteFriendsResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseInviteFriendsResponseDialog baseInviteFriendsResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseInviteFriendsResponseDialog, true);
        }
        baseInviteFriendsResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseInviteFriendsResponseDialog baseInviteFriendsResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseInviteFriendsResponseDialog, false);
        }
        baseInviteFriendsResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_BaseInviteFriendsResponseDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getResId());
        initView();
        initData();
        initObservers();
    }

    public final void updateViewStyleByState(boolean z) {
        if (z) {
            Button button = this.mConfirmButton;
            if (button != null) {
                button.setBackgroundResource(R.drawable.__res_0x7f0859fc);
            }
            Button button2 = this.mConfirmButton;
            if (button2 != null) {
                button2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
                return;
            }
            return;
        }
        Button button3 = this.mConfirmButton;
        if (button3 != null) {
            button3.setBackgroundResource(R.drawable.__res_0x7f0859fd);
        }
        Button button4 = this.mConfirmButton;
        if (button4 == null) {
            return;
        }
        button4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060005));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInviteFriendsResponseDialog(Context context, C1350610l8q mParams, boolean z, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        this.mParams = mParams;
        this.isInCurrentShareUserPage = z;
    }
}
