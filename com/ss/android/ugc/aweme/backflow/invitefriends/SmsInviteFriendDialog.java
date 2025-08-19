package com.ss.android.ugc.aweme.backflow.invitefriends;

import X.C0W3D;
import X.C1261570ipE;
import X.C1350900l9J;
import X.C1B0H;
import X.C2249061Cth;
import X.C818860VxZ;
import X.C819590Vyk;
import X.InterfaceC1350940l9N;
import X.InterfaceC1351000l9T;
import X.InterfaceC19319110bK;
import X.InterfaceC1992507kW;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes22.dex */
public class SmsInviteFriendDialog extends Dialog implements InterfaceC1350940l9N {
    public Activity mActivity;
    public AvatarImageView mAvatarView;
    public Button mConfirmButton;
    public TextView mDescription;
    public InterfaceC1351000l9T mPresenter;
    public final User mUser;
    public TextView mUserName;

    public void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void onCloseClick() {
        dismiss();
    }

    private boolean isDoubleFollow() {
        if (this.mUser.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    private boolean isFollowed() {
        if (this.mUser.getFollowStatus() == 1 || this.mUser.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__onStop$___twin___() {
        super.onStop();
        InterfaceC1351000l9T interfaceC1351000l9T = this.mPresenter;
        if (interfaceC1351000l9T != null) {
            C1350900l9J c1350900l9J = (C1350900l9J) interfaceC1351000l9T;
            c1350900l9J.LIZ = null;
            InterfaceC19319110bK interfaceC19319110bK = c1350900l9J.LIZIZ;
            if (interfaceC19319110bK != null) {
                interfaceC19319110bK.unBindModel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onConfirmButtonClick$0() {
        ((C1350900l9J) this.mPresenter).LIZ();
        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
        String uid = this.mUser.getUid();
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        followUserEvent.LIZJ = "invite_friend_popup";
        followUserEvent.LJJLI = "follow_button";
        followUserEvent.LJ("scene_id", "1032", InterfaceC1992507kW.LIZ);
        followUserEvent.post();
    }

    private void onGotoProfileEvent() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "invite_friend_popup");
        eventMapBuilderNewBuilder.appendParam("scene_id", "1038");
        eventMapBuilderNewBuilder.appendParam("to_user_id", this.mUser.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", this.mUser.getFollowStatus());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.invitefriends.SmsInviteFriendDialog", "com.ss.android.ugc.aweme.backflow.invitefriends.SmsInviteFriendDialog", "onGotoProfileEvent", "()V", "0");
    }

    public void onConfirmButtonClick() {
        if (!((C1350900l9J) this.mPresenter).LJIIIIZZ && !isDoubleFollow() && !isFollowed()) {
            final ARunnableS364S0100000_28 aRunnableS364S0100000_28 = new ARunnableS364S0100000_28(this, 4);
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this.mActivity, "", "click_follow", null, new AccountProxyService.OnLoginCallback() { // from class: X.0l9P
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        aRunnableS364S0100000_28.run();
                    }
                });
            } else {
                aRunnableS364S0100000_28.run();
            }
        }
    }

    public void onGotoProfile() {
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        Activity activity = this.mActivity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(this.mUser.getUid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("sec_user_id", this.mUser.getSecUid());
        c2249061Cth.LJI(activity, c1b0h.LIZJ());
        onGotoProfileEvent();
        dismiss();
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowingStatus() {
        this.mConfirmButton.setEnabled(false);
        this.mConfirmButton.setText(R.string.__res_0x7f114f29);
        this.mConfirmButton.setBackgroundResource(R.drawable.__res_0x7f08411e);
        this.mConfirmButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060005));
        this.mDescription.setText(R.string.__res_0x7f118499);
    }

    private void initView() {
        int i;
        if (isFollowed()) {
            Button button = this.mConfirmButton;
            if (this.mUser.getFollowStatus() == 1) {
                i = R.string.__res_0x7f1132a2;
            } else {
                i = R.string.__res_0x7f1125ba;
            }
            button.setText(i);
            this.mConfirmButton.setBackgroundResource(R.drawable.__res_0x7f084121);
            this.mConfirmButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.BGPrimary));
            this.mDescription.setText(R.string.__res_0x7f114f30);
        }
        this.mUserName.setText(this.mUser.getNickname());
        FrescoHelper.LJIIJJI(C0W3D.LIZ(this.mUser), this.mAvatarView);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SmsInviteFriendDialog smsInviteFriendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(smsInviteFriendDialog, false);
        }
        smsInviteFriendDialog.com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SmsInviteFriendDialog smsInviteFriendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(smsInviteFriendDialog, true);
        }
        smsInviteFriendDialog.com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SmsInviteFriendDialog smsInviteFriendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(smsInviteFriendDialog, false);
        }
        smsInviteFriendDialog.com_ss_android_ugc_aweme_backflow_invitefriends_SmsInviteFriendDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0bb4);
        new SmsInviteFriendDialog_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        User user = this.mUser;
        if (user == null) {
            dismiss();
        } else {
            this.mPresenter = new C1350900l9J(this, user.getFollowStatus(), this.mUser.getUid(), this.mUser.getSecUid());
            initView();
        }
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowFailStatus(Exception exc) {
        this.mConfirmButton.setEnabled(true);
        this.mConfirmButton.setText(R.string.__res_0x7f114f29);
        C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f11316d);
        this.mConfirmButton.setBackgroundResource(R.drawable.__res_0x7f08411e);
        this.mConfirmButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060005));
        this.mDescription.setText(R.string.__res_0x7f118499);
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowOKStatus(FollowStatus followStatus) {
        int i;
        this.mConfirmButton.setEnabled(true);
        Button button = this.mConfirmButton;
        if (followStatus.getFollowStatus() == 1) {
            i = R.string.__res_0x7f1132a2;
        } else {
            i = R.string.__res_0x7f1125ba;
        }
        button.setText(i);
        this.mConfirmButton.setBackgroundResource(R.drawable.__res_0x7f084121);
        this.mConfirmButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.BGPrimary));
        this.mDescription.setText(R.string.__res_0x7f114f2f);
    }

    public SmsInviteFriendDialog(Activity activity, User user) {
        super(activity, R.style.__res_0x7f120946);
        this.mActivity = activity;
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        this.mUser = user;
    }
}
