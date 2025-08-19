package com.bytedance.bdp.app.miniapp.se.business.aweme;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS72S0100000_35;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.InnerEventHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AwemeFollowDialog extends Dialog {
    public final Activity activity;
    public final BdpAppContext appContext;
    public final String awemeId;
    public final FollowAwemeCallback callback;
    public final View closeBtn;
    public final View followBtn;
    public final ImageView iconImageView;
    public final String iconUrl;
    public final ImageView iconVerifyImageView;
    public final String name;
    public final TextView nameTextView;
    public final String secUid;
    public final String uid;
    public final int verifyIconRes;

    public void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final FollowAwemeCallback getCallback() {
        return this.callback;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getVerifyIconRes() {
        return this.verifyIconRes;
    }

    public final void openProfileForResult() {
        ((AwemeService) this.appContext.getService(AwemeService.class)).openAwemeUserProfile(this.activity, this.uid, this.secUid, this.appContext.getAppInfo().getAppId(), true, new FollowAwemeCallback() { // from class: X.0wkW
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(Boolean bool) {
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2)) {
                    InnerEventHelper.mpAwemeFollowPopupClickResult(this.LIZ.getAppContext(), this.LIZ.getUid(), this.LIZ.getAwemeId(), this.LIZ.getName(), "success_by_profile");
                    FollowAwemeCallback callback = this.LIZ.getCallback();
                    if (callback != null) {
                        callback.onFollowAwemeResult(Boolean.FALSE);
                    }
                    this.LIZ.dismiss();
                    InnerEventHelper.mpAwemeFollowResult(this.LIZ.getAppContext(), this.LIZ.getAwemeId(), this.LIZ.getName(), this.LIZ.getUid(), bool2, ProfileManager.VERSION, null, "cp_function_api");
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
            public final void onFailure(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open profile fail, code:");
                sb.append(i);
                sb.append(", msg:");
                sb.append(str);
                BdpLogger.i("AwemeFollowDialog", StringBuilderCache.release(sb));
                InnerEventHelper.mpAwemeFollowPopupClickResult(this.LIZ.getAppContext(), this.LIZ.getUid(), this.LIZ.getAwemeId(), this.LIZ.getName(), "fail");
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AwemeFollowDialog awemeFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeFollowDialog, false);
        }
        awemeFollowDialog.com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AwemeFollowDialog awemeFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeFollowDialog, true);
        }
        awemeFollowDialog.com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AwemeFollowDialog awemeFollowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeFollowDialog, false);
        }
        awemeFollowDialog.com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeFollowDialog(BdpAppContext appContext, Activity activity, FollowAwemeCallback followAwemeCallback, String uid, String secUid, String str, String str2, String awemeId, int i) {
        super(activity, R.style.__res_0x7f12067e);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.appContext = appContext;
        this.activity = activity;
        this.callback = followAwemeCallback;
        this.uid = uid;
        this.secUid = secUid;
        this.iconUrl = str;
        this.name = str2;
        this.awemeId = awemeId;
        this.verifyIconRes = i;
        final String appId = appContext.getAppInfo().getAppId();
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d24dd, (ViewGroup) null), new ViewGroup.LayoutParams((int) UIUtils.dip2Px(appContext.getApplicationContext(), 280.0f), (int) UIUtils.dip2Px(appContext.getApplicationContext(), 276.0f)));
        setCancelable(false);
        View viewFindViewById = findViewById(R.id.q21);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.microapp_m_follow_user_name)");
        TextView textView = (TextView) viewFindViewById;
        this.nameTextView = textView;
        View viewFindViewById2 = findViewById(R.id.q20);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.microapp_m_follow_user_icon)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.iconImageView = imageView;
        View viewFindViewById3 = findViewById(R.id.q8j);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.microapp_m_user_verify_icon)");
        ImageView imageView2 = (ImageView) viewFindViewById3;
        this.iconVerifyImageView = imageView2;
        View viewFindViewById4 = findViewById(R.id.q2y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.microa…_follow_dialog_close_btn)");
        this.closeBtn = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q2z);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.microa…ollow_dialog_confirm_btn)");
        this.followBtn = viewFindViewById5;
        if (str2 != null) {
            textView.setText(str2);
        }
        if (str != null) {
            int i2 = imageView.getLayoutParams().width / 2;
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str);
            bdpLoadImageOptions.into(imageView);
            bdpLoadImageOptions.angle(UIUtils.dip2Px(getContext(), i2));
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        }
        imageView2.setImageResource(i);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0wkY
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InnerEventHelper.mpAwemeFollowPopupShow(this.a.getAppContext(), this.a.getUid(), this.a.getAwemeId(), this.a.getName());
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS72S0100000_35(this, 7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS72S0100000_35(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS72S0100000_35(this, 9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new View.OnClickListener() { // from class: X.0wkV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1796800wkV.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1796800wkV viewOnClickListenerC1796800wkV, View view) {
                String simpleName;
                InnerEventHelper.mpAwemeFollowPopupClick(viewOnClickListenerC1796800wkV.a.getAppContext(), viewOnClickListenerC1796800wkV.a.getUid(), viewOnClickListenerC1796800wkV.a.getAwemeId(), viewOnClickListenerC1796800wkV.a.getName(), "follow");
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                String uid2 = viewOnClickListenerC1796800wkV.a.getUid();
                String secUid2 = viewOnClickListenerC1796800wkV.a.getSecUid();
                final AwemeFollowDialog awemeFollowDialog = viewOnClickListenerC1796800wkV.a;
                bdpAwemeService.followAwemeAccountWithOutJump(uid2, secUid2, 1, 329, -1, null, 329, null, new BdpAwemeService.FollowStatusListener() { // from class: X.0wkX
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.FollowStatusListener
                    public final void onFollow(int i3) {
                        boolean z = true;
                        if (i3 != 1 && i3 != 2) {
                            z = false;
                        }
                        if (z) {
                            BasicUiService basicUiService = (BasicUiService) awemeFollowDialog.getAppContext().getService(BasicUiService.class);
                            String string = awemeFollowDialog.getAppContext().getApplicationContext().getString(R.string.__res_0x7f115ad7);
                            Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…_m_string_follow_success)");
                            basicUiService.showToast(string, 800L, BdpToast.TOAST_ICON_TYPE_SUCCESS);
                            InnerEventHelper.mpAwemeFollowPopupClickResult(awemeFollowDialog.getAppContext(), awemeFollowDialog.getUid(), awemeFollowDialog.getAwemeId(), awemeFollowDialog.getName(), "success_by_follow");
                            FollowAwemeCallback callback = awemeFollowDialog.getCallback();
                            if (callback != null) {
                                callback.onFollowAwemeResult(Boolean.FALSE);
                            }
                            InnerEventHelper.mpAwemeFollowResult(awemeFollowDialog.getAppContext(), awemeFollowDialog.getAwemeId(), awemeFollowDialog.getName(), awemeFollowDialog.getUid(), Boolean.TRUE, ProfileManager.VERSION, null, "cp_function_api");
                            return;
                        }
                        BasicUiService basicUiService2 = (BasicUiService) awemeFollowDialog.getAppContext().getService(BasicUiService.class);
                        String string2 = awemeFollowDialog.getAppContext().getApplicationContext().getString(R.string.__res_0x7f115ad6);
                        Intrinsics.checkNotNullExpressionValue(string2, "appContext.applicationCo…app_m_string_follow_fail)");
                        basicUiService2.showToast(string2, 800L);
                        InnerEventHelper.mpAwemeFollowPopupClickResult(awemeFollowDialog.getAppContext(), awemeFollowDialog.getUid(), awemeFollowDialog.getAwemeId(), awemeFollowDialog.getName(), "fail");
                        InnerEventHelper.mpAwemeFollowResult(awemeFollowDialog.getAppContext(), awemeFollowDialog.getAwemeId(), awemeFollowDialog.getName(), awemeFollowDialog.getUid(), Boolean.FALSE, ProfileManager.VERSION, "native_exception", "cp_function_api");
                        FollowAwemeCallback callback2 = awemeFollowDialog.getCallback();
                        if (callback2 == null) {
                            return;
                        }
                        callback2.onFailure(-1, "follow fail");
                    }
                }, appId);
                viewOnClickListenerC1796800wkV.a.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1796800wkV.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.aw.AwemeFollowDialog$7", "com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
