package com.minigame.merge.miniapp.game.follow;

import X.C0XNL;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2223431BtS;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FollowConfirmationDialog extends Dialog {
    public static final C2223431BtS Companion = new Object() { // from class: X.1BtS
    };
    public static final long DELAY_TIME = 5000;
    public static final long SHOW_TIME = 1500;
    public static boolean sHasDialogShowing;
    public final FollowAwemeModel awemeModel;
    public boolean clickFollowing;
    public final AwemeFollowServiceImpl followService;
    public final int followedBtnColor;
    public Boolean hasFollowed;
    public final int mCloseBtnColor;
    public final int mDialogHeight;
    public final RelativeLayout.LayoutParams mDialogLayoutParams;
    public final int mDialogWidth;
    public final int mFollowBtnColor;
    public final float mFollowBtnRadius;
    public final int mMaxNameLength;
    public final String mTextBegin;
    public final String mTextEnd;
    public ProgressBar processBar;
    public ProgressBar progressBar;
    public TextView textView;
    public final int unFollowBtnColor;

    public void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FollowAwemeModel getAwemeModel() {
        return this.awemeModel;
    }

    public final AwemeFollowServiceImpl getFollowService() {
        return this.followService;
    }

    public final Boolean getHasFollowed() {
        return this.hasFollowed;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        setOwnerActivityAlpha(1.0f);
        sHasDialogShowing = false;
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        if (sHasDialogShowing) {
            return;
        }
        sHasDialogShowing = true;
        setOwnerActivityAlpha(0.4f);
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void changeFollowStatus() {
        boolean zBooleanValue;
        int i;
        String string;
        Boolean bool = this.hasFollowed;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        TextView textView = this.textView;
        if (textView != null) {
            textView.setEnabled(!zBooleanValue);
            if (zBooleanValue) {
                i = this.followedBtnColor;
            } else {
                i = this.unFollowBtnColor;
            }
            textView.setTextColor(i);
            if (zBooleanValue) {
                string = textView.getResources().getString(R.string.__res_0x7f115883);
            } else {
                string = textView.getResources().getString(R.string.__res_0x7f115881);
            }
            Intrinsics.checkNotNullExpressionValue(string, "if (followed) resources.…microapp_g_follow_string)");
            textView.setText(string);
        }
    }

    public final void setHasFollowed(Boolean bool) {
        this.hasFollowed = bool;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FollowConfirmationDialog followConfirmationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followConfirmationDialog, false);
        }
        followConfirmationDialog.com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__hide$___twin___();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FollowConfirmationDialog followConfirmationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followConfirmationDialog, true);
        }
        followConfirmationDialog.com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__onStart$___twin___();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FollowConfirmationDialog followConfirmationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followConfirmationDialog, false);
        }
        followConfirmationDialog.com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog__onStop$___twin___();
    }

    public final void tryChangeFollowStatus(Boolean bool) {
        this.hasFollowed = bool;
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 137));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private final void initCloseBtn(AwemeFollowServiceImpl awemeFollowServiceImpl) {
        ImageView imageView = (ImageView) findViewById(R.id.qy__res_0x7f0a704f);
        if (imageView != null) {
            Drawable drawableMutate = imageView.getResources().getDrawable(R.drawable.__res_0x7f084852).mutate();
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(this.mCloseBtnColor, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageDrawable(drawableMutate);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1221));
        }
    }

    private final void initFollowBtn(final AwemeFollowServiceImpl awemeFollowServiceImpl) {
        this.textView = (TextView) findViewById(R.id.qy__res_0x7f0a7050);
        this.processBar = (ProgressBar) findViewById(R.id.qtz);
        final TextView textView = this.textView;
        if (textView != null) {
            changeFollowStatus();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog$initFollowBtn$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FollowConfirmationDialog$initFollowBtn$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(FollowConfirmationDialog$initFollowBtn$1$1 followConfirmationDialog$initFollowBtn$1$1, View view) {
                    ComponentActivity componentActivity;
                    FollowConfirmationDialog followConfirmationDialog = followConfirmationDialog$initFollowBtn$1$1.a;
                    String simpleName = null;
                    if (!followConfirmationDialog.clickFollowing) {
                        followConfirmationDialog.clickFollowing = true;
                        ProgressBar progressBar = followConfirmationDialog.processBar;
                        if (progressBar != null) {
                            progressBar.setVisibility(0);
                        }
                        textView.setText("");
                        Activity ownerActivity = followConfirmationDialog$initFollowBtn$1$1.a.getOwnerActivity();
                        if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null) {
                            BdpPool.postMain(componentActivity, FollowConfirmationDialog.DELAY_TIME, new ALambdaS320S0300000_47(followConfirmationDialog$initFollowBtn$1$1.a, awemeFollowServiceImpl, textView, 18));
                        }
                        AwemeFollowServiceImpl awemeFollowServiceImpl2 = awemeFollowServiceImpl;
                        Context context = textView.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        awemeFollowServiceImpl2.followAwemeAccountForDialog((Activity) context, new ALambdaS251S0300000_28(followConfirmationDialog$initFollowBtn$1$1.a, awemeFollowServiceImpl, textView, 1));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(followConfirmationDialog$initFollowBtn$1$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.fo.FollowConfirmationDialog$initFollowBtn$1$1", "com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog$initFollowBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    private final void setOwnerActivityAlpha(float f) {
        WindowManager.LayoutParams attributes;
        Window window;
        Window window2;
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity != null && (window2 = ownerActivity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            attributes.alpha = f;
        } else {
            attributes = null;
        }
        Activity ownerActivity2 = getOwnerActivity();
        if (ownerActivity2 != null && (window = ownerActivity2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowConfirmationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    private final void initIconImageView(String str) {
        View viewFindViewById = findViewById(R.id.qza);
        if (viewFindViewById != null) {
            if (str != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.qza);
                int i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width / 2;
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str);
                bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                bdpLoadImageOptions.angle(DensityUtil.dip2px(viewFindViewById.getContext(), i));
                bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.1BtR
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public final void onFail(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public final void onSuccess() {
                    }
                });
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(viewFindViewById.getContext(), bdpLoadImageOptions);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1222));
        }
    }

    private final void initTextView(String str) {
        String strRelease;
        StringBuilder sb = new StringBuilder();
        sb.append(this.mTextBegin);
        if (str != null) {
            if (str.length() > this.mMaxNameLength) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 12304);
                String strSubstring = str.substring(0, this.mMaxNameLength);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                sb2.append("...】");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((char) 12304);
                sb3.append(str);
                sb3.append((char) 12305);
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        sb.append(this.mTextEnd);
        ((TextView) findViewById(R.id.qzc)).setText(sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowConfirmationDialog(Context context, String str, String str2, Boolean bool, AwemeFollowServiceImpl followService, FollowAwemeModel awemeModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(followService, "followService");
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        this.hasFollowed = bool;
        this.followService = followService;
        this.awemeModel = awemeModel;
        int iDip2px = DensityUtil.dip2px(context, 290.0f);
        this.mDialogWidth = iDip2px;
        int iDip2px2 = DensityUtil.dip2px(context, 282.0f);
        this.mDialogHeight = iDip2px2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2px, iDip2px2);
        this.mDialogLayoutParams = layoutParams;
        this.mTextBegin = UIUtils.getString(context, R.string.__res_0x7f11587f);
        this.mTextEnd = UIUtils.getString(context, R.string.__res_0x7f115880);
        this.mMaxNameLength = 12;
        this.mCloseBtnColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#999999");
        this.mFollowBtnColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        this.followedBtnColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        this.unFollowBtnColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        this.mFollowBtnRadius = DensityUtil.dip2px(context, 4.0f);
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2564, (ViewGroup) null), layoutParams);
        setCancelable(false);
        initIconImageView(str2);
        initCloseBtn(followService);
        initFollowBtn(followService);
        initTextView(str);
    }
}
