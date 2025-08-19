package com.ss.android.ugc.aweme.backflow.invitefriends;

import X.C1261570ipE;
import X.C1350530l8i;
import X.C1350610l8q;
import X.C1350900l9J;
import X.C1350930l9M;
import X.C556160Lkp;
import X.C818860VxZ;
import X.C819590Vyk;
import X.InterfaceC1350940l9N;
import X.InterfaceC19319110bK;
import X.InterfaceC1992507kW;
import Y.AObjectS165S0100000_28;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.invitefriends.InviteFriendResponseDialog;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes22.dex */
public class InviteFriendResponseDialog extends Dialog implements InterfaceC1350940l9N {
    public View.OnClickListener closeListener;
    public final Observer<FollowStatus> followStatusObserver;
    public final Activity mActivity;
    public TextView mConfirmButton;
    public TextView mDescription;
    public final C1350610l8q mInviteFriendResponseParams;
    public C1350900l9J mPresenter;

    public void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void registerFollowStatusChanged() {
        C556160Lkp.LIZ.LJJIII(this.followStatusObserver);
    }

    private void unRegisterFollowStatusChanged() {
        C556160Lkp.LIZ.LIZIZ(this.followStatusObserver);
    }

    public void dismissWrap() {
        unRegisterFollowStatusChanged();
        dismiss();
    }

    private int getChannelId() {
        if (isProfileScreenShotScene()) {
            return 300144;
        }
        return -1;
    }

    private int getFollowFromPre() {
        if (isProfileScreenShotScene()) {
            return 6;
        }
        return -1;
    }

    private void initDescription() {
        this.mDescription = (TextView) findViewById(R.id.ehv);
        updateDescription();
    }

    private void updateDescription() {
        TextView textView = this.mDescription;
        if (textView != null) {
            textView.setText(getDescription());
        }
    }

    private void initAvatar() {
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(R.id.iv_avatar);
        if (remoteImageView != null) {
            FrescoHelper.LJIIJJI(this.mInviteFriendResponseParams.LJ, remoteImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new DebounceOnClickListener() { // from class: X.0l9I
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    C1350530l8i c1350530l8i = C1350530l8i.LIZ;
                    C1350610l8q c1350610l8q = this.a.mInviteFriendResponseParams;
                    c1350530l8i.LIZ(c1350610l8q.LIZ, "cross", "invite", c1350610l8q.LIZIZ, "cover");
                    if (this.a.isCoinTaskScene()) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://user/profile/");
                        smartRouteBuildRoute.withParam("enter_from", "coin_task");
                        smartRouteBuildRoute.withParam("uid", this.a.mInviteFriendResponseParams.LJI);
                        smartRouteBuildRoute.withParam("sec_user_id", this.a.mInviteFriendResponseParams.LJII);
                        smartRouteBuildRoute.open();
                        return;
                    }
                    SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://user/profile/");
                    smartRouteBuildRoute2.withParam("uid", this.a.mInviteFriendResponseParams.LJI);
                    smartRouteBuildRoute2.withParam("sec_user_id", this.a.mInviteFriendResponseParams.LJII);
                    smartRouteBuildRoute2.withParam("enter_from", "token");
                    smartRouteBuildRoute2.withParam("follow_from_type_pre", this.a.getFollowFrom());
                    smartRouteBuildRoute2.withParam("invite_token_type", this.a.getTokenType());
                    smartRouteBuildRoute2.open();
                }
            });
        }
    }

    private void initClose() {
        View viewFindViewById = findViewById(R.id.close);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new DebounceOnClickListener() { // from class: X.0l9H
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    View.OnClickListener onClickListener = this.a.closeListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    C1350530l8i c1350530l8i = C1350530l8i.LIZ;
                    C1350610l8q c1350610l8q = this.a.mInviteFriendResponseParams;
                    c1350530l8i.LIZ(c1350610l8q.LIZ, "cross", "invite", c1350610l8q.LIZIZ, "close");
                    this.a.dismissWrap();
                }
            });
        }
    }

    private void initPresenter() {
        int followStatus = this.mInviteFriendResponseParams.LIZ.getSchemeDetail().getFollowStatus();
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        this.mPresenter = new C1350900l9J(this, followStatus, c1350610l8q.LJI, c1350610l8q.LJII);
    }

    private boolean isFollowed() {
        Schema schema;
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        if (c1350610l8q != null && (schema = c1350610l8q.LIZ) != null && schema.getSchemeDetail() != null && this.mInviteFriendResponseParams.LIZ.getSchemeDetail().getFollowStatus() != 0) {
            return true;
        }
        return false;
    }

    public void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__onStop$___twin___() {
        super.onStop();
        C1350900l9J c1350900l9J = this.mPresenter;
        if (c1350900l9J != null) {
            c1350900l9J.LIZ = null;
            InterfaceC19319110bK interfaceC19319110bK = c1350900l9J.LIZIZ;
            if (interfaceC19319110bK != null) {
                interfaceC19319110bK.unBindModel();
            }
        }
    }

    public int getFollowFrom() {
        if (isCoinTaskScene()) {
            return 44;
        }
        if (isProfileScreenShotScene()) {
            return 21;
        }
        return 6;
    }

    public String getTokenType() {
        if (this.mInviteFriendResponseParams == null) {
            return "";
        }
        return CommandServiceImpl.LIZJ().LJFF(this.mInviteFriendResponseParams.LIZIZ);
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowingStatus() {
        updateButton(new C1350930l9M(false, R.string.__res_0x7f114f29, R.drawable.__res_0x7f0859fb, R.color.__res_0x7f060005));
        updateDescription();
    }

    private void initButton() {
        C1350930l9M c1350930l9M;
        TextView textView = (TextView) findViewById(R.id.button);
        this.mConfirmButton = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new DebounceOnClickListener() { // from class: X.0l9O
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    this.a.onConfirmButtonClick();
                }
            });
            if (isFollowed()) {
                c1350930l9M = new C1350930l9M(true, R.string.__res_0x7f114f2c, R.drawable.__res_0x7f084122, R.color.__res_0x7f0601ae);
            } else {
                c1350930l9M = new C1350930l9M(true, R.string.__res_0x7f114f29, R.drawable.__res_0x7f0859fb, R.color.__res_0x7f060005);
            }
            updateButton(c1350930l9M);
        }
    }

    private void initUserName() {
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@");
            sb.append(this.mInviteFriendResponseParams.LIZLLL);
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    private boolean isProfileScreenShotScene() {
        Schema schema;
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        if (c1350610l8q != null && (schema = c1350610l8q.LIZ) != null && !TextUtils.isEmpty(schema.getSchema()) && TextUtils.equals(Uri.parse(this.mInviteFriendResponseParams.LIZ.getSchema()).getQueryParameter("share_entry"), "profile_screenshot")) {
            return true;
        }
        return false;
    }

    private boolean isRequested() {
        Schema schema;
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        if (c1350610l8q != null && (schema = c1350610l8q.LIZ) != null && schema.getSchemeDetail() != null && this.mInviteFriendResponseParams.LIZ.getSchemeDetail().getFollowStatus() == 4) {
            return true;
        }
        return false;
    }

    private void toProfile() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://user/profile/");
        smartRouteBuildRoute.withParam("from_token", this.mInviteFriendResponseParams.LIZIZ);
        smartRouteBuildRoute.withParam("uid", this.mInviteFriendResponseParams.LJI);
        smartRouteBuildRoute.withParam("sec_user_id", this.mInviteFriendResponseParams.LJII);
        smartRouteBuildRoute.open();
    }

    public boolean isCoinTaskScene() {
        Schema schema;
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        if (c1350610l8q != null && (schema = c1350610l8q.LIZ) != null && !TextUtils.isEmpty(schema.getSchema()) && TextUtils.equals(Uri.parse(this.mInviteFriendResponseParams.LIZ.getSchema()).getQueryParameter("share_scene"), "social_coin_task_invite_friend")) {
            return true;
        }
        return false;
    }

    private String getDescription() {
        if (isFollowed()) {
            if (isRequested()) {
                return getContext().getString(R.string.__res_0x7f114f31);
            }
            return getContext().getString(R.string.__res_0x7f114f30);
        }
        if (isCoinTaskScene()) {
            return getContext().getString(R.string.__res_0x7f114f32);
        }
        if (TextUtils.equals(this.mInviteFriendResponseParams.LIZIZ, "link")) {
            return getContext().getString(R.string.__res_0x7f1180fb);
        }
        return getContext().getString(R.string.__res_0x7f114f2e);
    }

    private void initReportTextView() {
        String str;
        if (TextUtils.equals(this.mInviteFriendResponseParams.LIZIZ, "link")) {
            str = "这不是我复制的链接";
        } else {
            str = "这不是我复制的口令";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("我要举报");
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f4)), str.length(), str.length() + 4, 33);
        TextView textView = (TextView) findViewById(R.id.v3a);
        if (textView != null) {
            textView.setText(spannableString);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new DebounceOnClickListener() { // from class: X.0l97
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Context context = this.a.getContext();
                    InviteFriendResponseDialog inviteFriendResponseDialog = this.a;
                    C1350610l8q c1350610l8q = inviteFriendResponseDialog.mInviteFriendResponseParams;
                    C562090LuO.LIZ(context, inviteFriendResponseDialog, c1350610l8q.LIZIZ, c1350610l8q.LIZJ, c1350610l8q.LJFF, null, null);
                }
            });
        }
    }

    public void goToPersonPage() {
        try {
            Schema schema = this.mInviteFriendResponseParams.LIZ;
            if (schema != null && schema.getSchemaType() == 46) {
                toProfile();
                return;
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_token", this.mInviteFriendResponseParams.LIZIZ);
            intent.putExtra("token_request_id", this.mInviteFriendResponseParams.LIZ.getRid());
            intent.setData(Uri.parse(this.mInviteFriendResponseParams.LIZ.getSchema()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.inv2.inv3", "gotper9pag", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onConfirmButtonClick$0() {
        String str;
        String str2;
        C1350900l9J c1350900l9J = this.mPresenter;
        if (c1350900l9J != null) {
            c1350900l9J.LJII = getChannelId();
            this.mPresenter.LJFF = getFollowFrom();
            this.mPresenter.LJI = getFollowFromPre();
        }
        if (isCoinTaskScene()) {
            str = "coin_task_popup";
            str2 = "coin_task";
        } else {
            str = "token";
            str2 = "qr_code";
        }
        C1350900l9J c1350900l9J2 = this.mPresenter;
        if (c1350900l9J2 != null) {
            c1350900l9J2.LIZ();
        }
        FollowUserEvent followUserEvent = new FollowUserEvent("follow");
        followUserEvent.LIZJ = str;
        followUserEvent.LJJLI = "follow_button";
        followUserEvent.LJJJJZI = str2;
        followUserEvent.LJJJLIIL = "other_places";
        followUserEvent.LJJJLZIJ = this.mInviteFriendResponseParams.LIZ.getRid();
        String str3 = this.mInviteFriendResponseParams.LJI;
        followUserEvent.LJJJLL = str3;
        followUserEvent.LLFII = str3;
        if (!TextUtils.isEmpty(getTokenType())) {
            followUserEvent.LIZLLL("token_type", getTokenType());
        }
        followUserEvent.LJ("log_pb", GsonProtectorUtils.toJson(new Gson(), this.mInviteFriendResponseParams.LIZ.getLogPbBean()), InterfaceC1992507kW.LIZ);
        followUserEvent.post();
    }

    public void onConfirmButtonClick() {
        C1350900l9J c1350900l9J = this.mPresenter;
        if ((c1350900l9J == null || !c1350900l9J.LJIIIIZZ) && !isFollowed()) {
            final ARunnableS364S0100000_28 aRunnableS364S0100000_28 = new ARunnableS364S0100000_28(this, 3);
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this.mActivity, "", "story_reflow", null, new AccountProxyService.OnLoginCallback() { // from class: X.0l9K
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        aRunnableS364S0100000_28.run();
                    }
                });
                return;
            } else {
                aRunnableS364S0100000_28.run();
                return;
            }
        }
        String str = this.mInviteFriendResponseParams.LIZIZ;
        if (isCoinTaskScene()) {
            str = "coin_task";
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.inv2.inv3", "ocon13butcl", "java/lang/Exception", ProfileManager.VERSION);
        } catch (Throwable th) {
            dismissWrap();
            throw th;
        }
        if (this.mInviteFriendResponseParams.LIZ.getSchemaType() == 46) {
            toProfile();
            dismissWrap();
            return;
        }
        Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.putExtra("from_token", str);
        intent.putExtra("token_request_id", this.mInviteFriendResponseParams.LIZ.getRid());
        intent.setData(Uri.parse(this.mInviteFriendResponseParams.LIZ.getSchema()));
        C1350530l8i c1350530l8i = C1350530l8i.LIZ;
        C1350610l8q c1350610l8q = this.mInviteFriendResponseParams;
        c1350530l8i.LIZ(c1350610l8q.LIZ, "go", "invite", c1350610l8q.LIZIZ, "open");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        dismissWrap();
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InviteFriendResponseDialog inviteFriendResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteFriendResponseDialog, false);
        }
        inviteFriendResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InviteFriendResponseDialog inviteFriendResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteFriendResponseDialog, true);
        }
        inviteFriendResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InviteFriendResponseDialog inviteFriendResponseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteFriendResponseDialog, false);
        }
        inviteFriendResponseDialog.com_ss_android_ugc_aweme_backflow_invitefriends_InviteFriendResponseDialog__onStop$___twin___();
    }

    private int getConfirmBtnTextAfterFollow(FollowStatus followStatus) {
        if (followStatus == null || followStatus.getFollowStatus() == 1) {
            return R.string.__res_0x7f114f2a;
        }
        if (followStatus.getFollowStatus() == 4) {
            return R.string.__res_0x7f114f2d;
        }
        return R.string.__res_0x7f114f2b;
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowFailStatus(Exception exc) {
        updateButton(new C1350930l9M(true, R.string.__res_0x7f114f29, R.drawable.__res_0x7f0859fb, R.color.__res_0x7f060005));
        updateDescription();
        C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f11316d);
    }

    @Override // X.InterfaceC1350940l9N
    public void showFollowOKStatus(FollowStatus followStatus) {
        updateButton(new C1350930l9M(true, getConfirmBtnTextAfterFollow(followStatus), R.drawable.__res_0x7f084122, R.color.__res_0x7f0601ae));
        this.mDescription.setText(R.string.__res_0x7f114f2f);
    }

    private void updateButton(C1350930l9M c1350930l9M) {
        TextView textView = this.mConfirmButton;
        if (textView != null) {
            textView.setEnabled(c1350930l9M.LIZ);
            this.mConfirmButton.setText(c1350930l9M.LIZIZ);
            this.mConfirmButton.setBackgroundResource(c1350930l9M.LIZJ);
            this.mConfirmButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), c1350930l9M.LIZLLL));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFollowStatus(FollowStatus followStatus) {
        C1350610l8q c1350610l8q;
        if (followStatus != null && followStatus.isFollowSuccess() && (c1350610l8q = this.mInviteFriendResponseParams) != null && c1350610l8q.LIZ != null && TextUtils.equals(followStatus.getUserId(), this.mInviteFriendResponseParams.LJI)) {
            if (this.mInviteFriendResponseParams.LIZ.getSchemeDetail() != null) {
                this.mInviteFriendResponseParams.LIZ.getSchemeDetail().setFollowStatus(followStatus.getFollowStatus());
            }
            C1350900l9J c1350900l9J = this.mPresenter;
            if (c1350900l9J != null) {
                c1350900l9J.LIZJ = followStatus.getFollowStatus();
            }
            if (followStatus.getFollowStatus() == 0) {
                C1350900l9J c1350900l9J2 = this.mPresenter;
                if (c1350900l9J2 != null) {
                    c1350900l9J2.LJIIIIZZ = false;
                }
                updateButton(new C1350930l9M(true, R.string.__res_0x7f114f29, R.drawable.__res_0x7f0859fb, R.color.__res_0x7f060005));
                updateDescription();
                return;
            }
            showFollowOKStatus(followStatus);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Schema schema = this.mInviteFriendResponseParams.LIZ;
        if (schema != null && schema.getSchemeDetail() != null) {
            setContentView(R.layout.__res_0x7f0d3370);
            initAvatar();
            initClose();
            initUserName();
            initDescription();
            initButton();
            initReportTextView();
            initPresenter();
            registerFollowStatusChanged();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InviteFriendResponseDialog show, token_type=");
            sb.append(getTokenType());
            sb.append(", back_schema_type=");
            sb.append(this.mInviteFriendResponseParams.LIZIZ);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InviteFriendResponseDialog_onCreate");
        transmitHandler.post(new ARunnableS364S0100000_28(this, 2));
    }

    public InviteFriendResponseDialog(Activity activity, C1350610l8q c1350610l8q) {
        super(activity, R.style.__res_0x7f120946);
        this.followStatusObserver = new AObjectS165S0100000_28(this, 6);
        this.mActivity = activity;
        this.mInviteFriendResponseParams = c1350610l8q;
        setCanceledOnTouchOutside(false);
        setCancelable(true);
    }
}
