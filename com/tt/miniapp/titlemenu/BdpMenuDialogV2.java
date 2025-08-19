package com.tt.miniapp.titlemenu;

import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.about.AboutInfo;
import com.tt.miniapp.about.AboutService;
import com.tt.miniapp.about.OfficialDyAccountPageHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.titlemenu.item.BackHomeMenuItem;
import com.tt.miniapp.titlemenu.item.ClearCacheMenuItem;
import com.tt.miniapp.titlemenu.item.ExitXPluginDebugMenuItem;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import com.tt.miniapp.titlemenu.item.JoinFansGroupMenuItem;
import com.tt.miniapp.titlemenu.item.LiveCastMenuItem;
import com.tt.miniapp.titlemenu.item.MiniAppAboutMenuItem;
import com.tt.miniapp.titlemenu.item.MiniAppFavoriteMenuItem;
import com.tt.miniapp.titlemenu.item.MiniAppRestartMenuItem;
import com.tt.miniapp.titlemenu.item.MiniAppVConsoleMenuItem;
import com.tt.miniapp.titlemenu.item.ProjectModeMenuItem;
import com.tt.miniapp.titlemenu.item.RecordProblemMenuItem;
import com.tt.miniapp.titlemenu.item.SeeProfileMenuItem;
import com.tt.miniapp.titlemenu.item.SettingsMenuItem;
import com.tt.miniapp.titlemenu.item.ShareMenuItem;
import com.tt.miniapp.titlemenu.item.ShareToDailyMenuItem;
import com.tt.miniapp.titlemenu.item.ShortcutMenuItem;
import com.tt.miniapp.titlemenu.view.MenuAdapterV2;
import com.tt.miniapp.titlemenu.view.contact.ContactShareLayout;
import com.tt.miniapp.trade.MicroAppCommentOverviewModel;
import com.tt.miniapp.trade.TradeEvaluationContextService;
import com.tt.miniapp.trade.TradeEvaluationHelper;
import com.tt.miniapp.trade.TradeEvaluationLayoutV1;
import com.tt.miniapp.trade.TradeEvaluationRequestKt;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.DistrustedCallback;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpMenuDialogV2 extends BdpNewMenuDialog {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public boolean hasReportedMenuDialogTradeShow;
    public final boolean isSaas;
    public ContactShareLayout mContactShareLayout;
    public LinearLayout mOperationContainer;
    public TradeEvaluationContextService.DataListener<? super MicroAppCommentOverviewModel> tradeDataListener;
    public final TradeEvaluationHelper tradeHelper;

    public static final class Companion {
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.tt.miniapp.titlemenu.BdpMenuDialogV2.createMainInfoTopLayout()");
    }

    public static void android_widget_LinearLayout_fork_by_sceneContext_setId(LinearLayout linearLayout, int i) {
        linearLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.tt.miniapp.titlemenu.BdpMenuDialogV2.createMainInfoTopLayout()");
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public int getBackgroundColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
    }

    private final void setDialogInputMode() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public float getBackgroundCorner() {
        return UIUtils.dip2Px(getContext(), 20.0f);
    }

    private final void setDialogNavigationBar() {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public void dismissDirectly() {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("BdpMenuDialogV2", "dismiss");
        }
        super.dismiss();
    }

    private final boolean getShouldShowContactListShare() {
        if (((HostInfoService) this.appContext.getService(HostInfoService.class)).getHostAppUserInfo().isLogin() && ((ShareService) this.appContext.getService(ShareService.class)).showShareButton()) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        LinearLayout linearLayout = this.mOperationContainer;
        if (linearLayout != null && linearLayout.getVisibility() == 8) {
            switchFriendListShareStatus();
            return;
        }
        if (DebugUtil.DEBUG) {
            BdpLogger.d("BdpMenuDialogV2", "dismiss");
        }
        super.dismiss();
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public void setDialogSize() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(this.mAppContext.getCurrentActivity());
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (DebugUtil.DEBUG) {
            BdpLogger.d("BdpMenuDialogV2", "show");
        }
        if (!getShouldShowContactListShare()) {
            InnerEventHelper.mpMenuDialogShow(this.appContext, Boolean.FALSE);
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 666));
        }
    }

    public final void switchFriendListShareStatus() {
        boolean z;
        if (this.mContactShareLayout != null) {
            LinearLayout linearLayout = this.mOperationContainer;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LinearLayout linearLayout2 = this.mOperationContainer;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                ContactShareLayout contactShareLayout = this.mContactShareLayout;
                if (contactShareLayout != null) {
                    contactShareLayout.showEdit();
                    return;
                }
                return;
            }
            LinearLayout linearLayout3 = this.mOperationContainer;
            if (linearLayout3 == null || linearLayout3.getVisibility() != 8) {
                return;
            }
            ContactShareLayout contactShareLayout2 = this.mContactShareLayout;
            if (contactShareLayout2 != null) {
                contactShareLayout2.hideKeyboardAndEdit();
            }
            LinearLayout linearLayout4 = this.mOperationContainer;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            ContactShareLayout contactShareLayout3 = this.mContactShareLayout;
            if (contactShareLayout3 != null) {
                contactShareLayout3.resetSelectedContact();
            }
            BdpAppContext bdpAppContext = this.appContext;
            ShareErr shareErr = ShareErr.SHARE_CANCEL;
            InnerEventHelper.mpShareResult(bdpAppContext, "friend_list", "quick_share", "cancel", "link", "", "", shareErr.getErrorMsg(), shareErr.getErrCode(), shareErr.getErrorType(), false, false);
            return;
        }
        LinearLayout linearLayout5 = this.mOperationContainer;
        if (linearLayout5 == null) {
            return;
        }
        linearLayout5.setVisibility(0);
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public List<BdpMenuItem<BdpAppContext>> createDefaultItemList() {
        return CollectionsKt__CollectionsKt.mutableListOf(new LiveCastMenuItem(this.mAppContext), new JoinFansGroupMenuItem(this.mAppContext), new ShareMenuItem(this.mAppContext), new ShareToDailyMenuItem(this.mAppContext), new ShortcutMenuItem(this.mAppContext), new MiniAppFavoriteMenuItem(this.mAppContext), new BackHomeMenuItem(this.mAppContext), new MiniAppRestartMenuItem(this.mAppContext), new SettingsMenuItem(this.mAppContext), new FeedbackAndHelperMenuItem(this.mAppContext, FeedbackAndHelperMenuItem.Entrance.MORE), new MiniAppAboutMenuItem(this.mAppContext), new ExitXPluginDebugMenuItem(this.mAppContext), new MiniAppVConsoleMenuItem(this.mAppContext), new ProjectModeMenuItem(this.mAppContext), new RecordProblemMenuItem(this.mAppContext), new SeeProfileMenuItem(this.mAppContext), new ClearCacheMenuItem(this.mAppContext));
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public void generateMenuDialogView() throws Resources.NotFoundException {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        LinearLayout linearLayout = new LinearLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setLayoutDirection(0);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.addView(getTopView(context));
        FrameLayout frameLayoutCreateTradeLayout = createTradeLayout(context);
        if (frameLayoutCreateTradeLayout != null) {
            linearLayout2.addView(frameLayoutCreateTradeLayout);
        }
        View viewCreateContactShareView = createContactShareView(this.appContext);
        if (viewCreateContactShareView != null) {
            linearLayout2.addView(viewCreateContactShareView);
        }
        linearLayout2.addView(createOperationContainer(context, this.appContext));
        linearLayout2.setBackground(generateMenuBackground(context));
        linearLayout.addView(getOutsideTranslucentView(context));
        linearLayout.addView(linearLayout2);
        setContentView(linearLayout);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setDialogInputMode();
        setDialogNavigationBar();
        setDialogLocation();
        setDialogSize();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2.generateMenuDialogView.3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpMenuDialogV2 bdpMenuDialogV2 = BdpMenuDialogV2.this;
                bdpMenuDialogV2.hasReportedMenuDialogTradeShow = false;
                ((TradeEvaluationContextService) bdpMenuDialogV2.getAppContext().getService(TradeEvaluationContextService.class)).unregisterTradeDataListener(BdpMenuDialogV2.this.tradeDataListener);
            }
        });
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        super.show();
        DialogLancet.injectIfEnable(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bdpNewMenuDialog);
        C1254790ieI.LIZ(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        Intrinsics.checkNotNull(bdpNewMenuDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bdpNewMenuDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bdpNewMenuDialog);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bdpNewMenuDialog);
        } else {
            ModalEventMonitor.record(3, bdpNewMenuDialog.getClass().getName());
            INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bdpNewMenuDialog);
        }
    }

    private final View getOutsideTranslucentView(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$getOutsideTranslucentView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1__onClick$___twin___(View view) {
                this.this$0.dismiss();
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$getOutsideTranslucentView$1$1 bdpMenuDialogV2$getOutsideTranslucentView$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$getOutsideTranslucentView$1$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$getOutsideTranslucentView$1$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$getOutsideTranslucentView$1$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$getOutsideTranslucentView$1$1 bdpMenuDialogV2$getOutsideTranslucentView$1$1, View view) {
                String simpleName;
                bdpMenuDialogV2$getOutsideTranslucentView$1$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$getOutsideTranslucentView$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$getOutsideTranslucentView$1$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$getOutsideTranslucentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return linearLayout;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        DialogType dialogType;
        INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bdpNewMenuDialog);
        if (bdpNewMenuDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bdpNewMenuDialog instanceof BottomSheetDialog) || (bdpNewMenuDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bdpNewMenuDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bdpNewMenuDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bdpNewMenuDialog);
    }

    private final ImageView createArrowView(Context context) {
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.sp2Px(context, 12.0f), (int) UIUtils.sp2Px(context, 12.0f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0846cd));
        imageView.setContentDescription(ResUtils.getString(R.string.__res_0x7f110cbf));
        return imageView;
    }

    private final TextView createCompanyText(Context context) {
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        textView.setTextSize(12.0f);
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f060450));
        textView.setText(getCompanyName());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createCompanyText$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1__onClick$___twin___(View view) {
                BdpMenuItem menuItemById = this.this$0.getMenuItemById("about");
                if (menuItemById != null) {
                    menuItemById.onItemClick();
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createCompanyText$1$1 bdpMenuDialogV2$createCompanyText$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createCompanyText$1$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createCompanyText$1$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createCompanyText$1$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createCompanyText$1$1 bdpMenuDialogV2$createCompanyText$1$1, View view) {
                String simpleName;
                bdpMenuDialogV2$createCompanyText$1$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createCompanyText$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createCompanyText$1$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createCompanyText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return textView;
    }

    private final boolean isDyAccountBound(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            if (new JSONArray(str).length() > 0) {
                return true;
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tit2.bdp111", "isdyacc1bou3", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public View getOneLine(Context context) {
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 0.5f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 16.0f);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(context, 16.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundColor(ResUtils.getColor(R.color.__res_0x7f060442));
        return view;
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public View getSecrecyTipView(Context context) {
        final BdpMenuItem menuItemById = getMenuItemById("setting");
        if (menuItemById != null && ((SecrecyUIHelper) this.appContext.getService(SecrecyUIHelper.class)).getShownEntity() != null) {
            View viewCreateShareTestSecrecyTipView = ((SecrecyUIHelper) this.appContext.getService(SecrecyUIHelper.class)).createShareTestSecrecyTipView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreateShareTestSecrecyTipView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$getSecrecyTipView$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1__onClick$___twin___(View view) {
                    menuItemById.onItemClick();
                }

                public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$getSecrecyTipView$1$1 bdpMenuDialogV2$getSecrecyTipView$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$getSecrecyTipView$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, bdpMenuDialogV2$getSecrecyTipView$1$1.getClass().getName());
                        com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$getSecrecyTipView$1$1, view);
                    }
                }

                public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$getSecrecyTipView$1$1 bdpMenuDialogV2$getSecrecyTipView$1$1, View view) {
                    String simpleName;
                    bdpMenuDialogV2$getSecrecyTipView$1$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(bdpMenuDialogV2$getSecrecyTipView$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$getSecrecyTipView$1$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return viewCreateShareTestSecrecyTipView;
        }
        return null;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_BdpMenuDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bdpNewMenuDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bdpNewMenuDialog instanceof Dialog) && bdpNewMenuDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bdpNewMenuDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bdpNewMenuDialog instanceof Dialog) && bdpNewMenuDialog != null) {
                c2252541CzJ.LJIIIIZZ(bdpNewMenuDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bdpNewMenuDialog instanceof Dialog) && bdpNewMenuDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bdpNewMenuDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bdpNewMenuDialog instanceof Dialog) && bdpNewMenuDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bdpNewMenuDialog));
        }
    }

    private final View createContactShareView(BdpAppContext bdpAppContext) {
        if (this.isSaas || !getShouldShowContactListShare()) {
            return null;
        }
        ContactShareLayout contactShareLayout = this.mContactShareLayout;
        if (contactShareLayout != null) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("BdpMenuDialogV2", "use cache shareLayout");
            }
            contactShareLayout.removeFromParent();
            LinearLayout rootLayout = contactShareLayout.getRootLayout();
            if (rootLayout != null) {
                return rootLayout;
            }
        }
        ContactShareLayout contactShareLayout2 = new ContactShareLayout(this, bdpAppContext);
        if (DebugUtil.DEBUG) {
            BdpLogger.i("BdpMenuDialogV2", "render shareLayout");
        }
        this.mContactShareLayout = contactShareLayout2;
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
        return contactShareLayout2.render(layoutInflater);
    }

    private final RoundedImageView createIconView(Context context) {
        RoundedImageView roundedImageView = new RoundedImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView, new LinearLayout.LayoutParams((int) UIUtils.sp2Px(context, 48.0f), (int) UIUtils.sp2Px(context, 48.0f)));
        roundedImageView.setIsOval(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedImageView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createIconView$icon$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1__onClick$___twin___(View view) {
                BdpMenuItem menuItemById = this.this$0.getMenuItemById("about");
                if (menuItemById != null) {
                    menuItemById.onItemClick();
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createIconView$icon$1$1 bdpMenuDialogV2$createIconView$icon$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createIconView$icon$1$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createIconView$icon$1$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createIconView$icon$1$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createIconView$icon$1$1 bdpMenuDialogV2$createIconView$icon$1$1, View view) {
                String simpleName;
                bdpMenuDialogV2$createIconView$icon$1$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createIconView$icon$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createIconView$icon$1$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createIconView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon());
        bdpLoadImageOptions.into(roundedImageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
        return roundedImageView;
    }

    private final TextView createTitleText(Context context) {
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setTextSize(17.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f0602ad));
        textView.setText(this.appContext.getAppInfo().getAppName());
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    private final FrameLayout createTradeLayout(Context context) {
        if (this.isSaas) {
            return null;
        }
        final TradeEvaluationLayoutV1 tradeEvaluationLayoutV1 = new TradeEvaluationLayoutV1(context, null, 0);
        tradeEvaluationLayoutV1.setTradeEvaluationHelper(this.tradeHelper);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tradeEvaluationLayoutV1, new LinearLayout.LayoutParams(-1, -2));
        tradeEvaluationLayoutV1.setBackgroundColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tradeEvaluationLayoutV1, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1__onClick$___twin___(View view) {
                BdpMenuDialogV2 bdpMenuDialogV2 = this.this$0;
                bdpMenuDialogV2.tradeHelper.toDetailPage(bdpMenuDialogV2.getAppContext(), "more_panel", false, "");
                this.this$0.tradeHelper.reportMenuDialogTradeEvaluationClick(MiPushMessage.KEY_CONTENT);
                this.this$0.dismissDirectly();
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1 bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1 bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1, View view) {
                String simpleName;
                bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        tradeEvaluationLayoutV1.setCommentTotalCountClickListener(new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2__onClick$___twin___(View view) {
                BdpMenuDialogV2 bdpMenuDialogV2 = this.this$0;
                bdpMenuDialogV2.tradeHelper.toDetailPage(bdpMenuDialogV2.getAppContext(), "more_panel", false, "");
                this.this$0.tradeHelper.reportMenuDialogTradeEvaluationClick("link_text");
                this.this$0.dismissDirectly();
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2 bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2 bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2, View view) {
                String simpleName;
                bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createTradeLayout$tradeLayout$1$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTradeLayout$tradeLayout$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.tradeDataListener = new TradeEvaluationContextService.DataListener<MicroAppCommentOverviewModel>() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2.createTradeLayout.1
            @Override // com.tt.miniapp.trade.TradeEvaluationContextService.DataListener
            public void onFailure(Throwable th) {
            }

            @Override // com.tt.miniapp.trade.TradeEvaluationContextService.DataListener
            public void onSuccess(MicroAppCommentOverviewModel data) {
                Intrinsics.checkNotNullParameter(data, "data");
                tradeEvaluationLayoutV1.update(data);
                if (TradeEvaluationRequestKt.canShow(data)) {
                    BdpMenuDialogV2 bdpMenuDialogV2 = this;
                    if (!bdpMenuDialogV2.hasReportedMenuDialogTradeShow) {
                        bdpMenuDialogV2.hasReportedMenuDialogTradeShow = true;
                        bdpMenuDialogV2.tradeHelper.reportMenuDialogTradeEvaluationShown(TradeEvaluationRequestKt.canShowChooseComment(data));
                    }
                }
            }
        };
        TradeEvaluationContextService tradeEvaluationContextService = (TradeEvaluationContextService) this.appContext.getService(TradeEvaluationContextService.class);
        TradeEvaluationContextService.DataListener<? super MicroAppCommentOverviewModel> dataListener = this.tradeDataListener;
        Intrinsics.checkNotNull(dataListener);
        tradeEvaluationContextService.registerTradeDataListener(dataListener);
        return tradeEvaluationLayoutV1;
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public View getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 56.0f)));
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f0602ad));
        textView.setTextSize(17.0f);
        textView.setText(context.getString(R.string.__res_0x7f115a29));
        textView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2.getBottomView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1__onClick$___twin___(View view) {
                BdpMenuDialogV2.this.dismiss();
                Event.Builder builder = Event.builder("mp_more_selected_btn_click", BdpMenuDialogV2.this.mAppContext, null, null);
                builder.kv("btn_type", "cancel");
                builder.flush();
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2437491 viewOnClickListenerC2437491, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437491, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2437491.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437491, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2437491 viewOnClickListenerC2437491, View view) {
                String simpleName;
                viewOnClickListenerC2437491.com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2437491.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$getBottomView$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return textView;
    }

    private final RelativeLayout createMainInfoTopLayout(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 2.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
        int iGenerateViewId = View.generateViewId();
        int iGenerateViewId2 = View.generateViewId();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        android_widget_LinearLayout_fork_by_sceneContext_setId(linearLayout, iGenerateViewId2);
        linearLayout.addView(createTitleText(context));
        ImageView imageViewCreateTrustView = createTrustView(context);
        if (imageViewCreateTrustView != null) {
            linearLayout.addView(imageViewCreateTrustView);
        }
        linearLayout.addView(createArrowView(context));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2.createMainInfoTopLayout.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2__onClick$___twin___(View view) {
                BdpMenuItem menuItemById = BdpMenuDialogV2.this.getMenuItemById("about");
                if (menuItemById != null) {
                    menuItemById.onItemClick();
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createMainInfoTopLayout$2", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createMainInfoTopLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(9);
        layoutParams2.addRule(13);
        relativeLayout.addView(linearLayout, layoutParams2);
        View secrecyTipView = getSecrecyTipView(context);
        if (secrecyTipView != null) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.leftMargin = (int) UIUtils.dip2Px(context, 12.0f);
            layoutParams3.addRule(11);
            layoutParams3.addRule(13);
            relativeLayout.addView(secrecyTipView, layoutParams3);
            android_view_View_fork_by_sceneContext_setId(secrecyTipView, iGenerateViewId);
        }
        return relativeLayout;
    }

    private final ImageView createTrustView(Context context) {
        MetaInfo metaInfo;
        TrustExtra trustExtra;
        Drawable drawable;
        if (!((BdpTrustService) BdpManager.getInst().getService(BdpTrustService.class)).handleAppDistrusted(this.mAppContext, "firstPage", null, DistrustUIType.MORE_DIALOG, null, new DistrustedCallback() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTrustView$trustMoreDialogIcon$1
            @Override // com.tt.miniapp.trust.DistrustedCallback
            public void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
            }
        }) || (metaInfo = this.appContext.getAppInfo().getMetaInfo()) == null || (trustExtra = metaInfo.trustExtra()) == null || !trustExtra.isInTrustLevel()) {
            return null;
        }
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.sp2Px(context, 16.0f), (int) UIUtils.sp2Px(context, 16.0f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (metaInfo.trustExtra().isInTrustWhiteLevel()) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084717);
        } else if (!metaInfo.trustExtra().isInTrustGreyLevel() && metaInfo.trustExtra().isInTrustBlackLevel()) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08470f);
        } else {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084716);
        }
        imageView.setImageDrawable(drawable);
        return imageView;
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        linearLayout.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float backgroundCorner = getBackgroundCorner();
        gradientDrawable.setCornerRadii(new float[]{backgroundCorner, backgroundCorner, backgroundCorner, backgroundCorner, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(-1);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.addView(createIconView(context));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(8388611);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        linearLayout2.addView(createMainInfoTopLayout(context));
        String employeeListJson = ((SuffixMetaServiceInterface) this.appContext.getService(SuffixMetaServiceInterface.class)).get().employeeListJson;
        if (isDyAccountBound(employeeListJson)) {
            Intrinsics.checkNotNullExpressionValue(employeeListJson, "employeeListJson");
            linearLayout2.addView(createTagLayout(context, employeeListJson));
            InnerEventHelper.mpOfficialAccountShow(this.mAppContext, "more_selected_page");
        } else {
            linearLayout2.addView(createCompanyText(context));
        }
        linearLayout.addView(linearLayout2);
        linearLayout.requestLayout();
        return linearLayout;
    }

    private final LinearLayout createTagLayout(final Context context, final String str) {
        String string = ResUtils.getString(R.string.__res_0x7f11590d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…bout_subject_information)");
        View viewCreateTag = createTag(R.drawable.__res_0x7f084682, string, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTagLayout$subjectInfoTag$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1__onClick$___twin___(View view) {
                AboutService aboutService = (AboutService) this.this$0.getAppContext().getService(AboutService.class);
                Context context2 = context;
                String appId = this.this$0.getAppContext().getAppInfo().getAppId();
                final BdpMenuDialogV2 bdpMenuDialogV2 = this.this$0;
                aboutService.getAboutInfoDirectly(context2, appId, new AboutService.OnAboutInfoGetListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTagLayout$subjectInfoTag$1.1
                    @Override // com.tt.miniapp.about.AboutService.OnAboutInfoGetListener
                    public void onFail() {
                        BdpLogger.e("BdpMenuDialogV2", "get aboutInfo fail");
                    }

                    @Override // com.tt.miniapp.about.AboutService.OnAboutInfoGetListener
                    public void onSuccess(AboutInfo aboutInfo) {
                        if (aboutInfo != null) {
                            bdpMenuDialogV2.dismissDirectly();
                            BdpPool.postMain(new ALambdaS536S0200000_11(bdpMenuDialogV2, aboutInfo, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                        } else {
                            BdpLogger.d("BdpMenuDialogV2", "aboutInfo is null");
                        }
                    }
                });
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createTagLayout$subjectInfoTag$1 bdpMenuDialogV2$createTagLayout$subjectInfoTag$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTagLayout$subjectInfoTag$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createTagLayout$subjectInfoTag$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTagLayout$subjectInfoTag$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createTagLayout$subjectInfoTag$1 bdpMenuDialogV2$createTagLayout$subjectInfoTag$1, View view) {
                String simpleName;
                bdpMenuDialogV2$createTagLayout$subjectInfoTag$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createTagLayout$subjectInfoTag$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createTagLayout$subjectInfoTag$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$subjectInfoTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCreateTag2 = createTag(R.drawable.__res_0x7f084681, OfficialDyAccountPageHelper.INSTANCE.getTitle(), new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1__onClick$___twin___(View view) throws JSONException {
                this.this$0.dismissDirectly();
                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                BdpAppContext appContext = this.this$0.getAppContext();
                String schema = OfficialDyAccountPageHelper.INSTANCE.getSchema();
                JSONObject jSONObject = new JSONObject();
                String str2 = str;
                BdpMenuDialogV2 bdpMenuDialogV2 = this.this$0;
                jSONObject.put("employee_list", str2);
                jSONObject.put("official_account_enter_from", "more_selected_page");
                jSONObject.put("mp_id", bdpMenuDialogV2.getAppContext().getAppInfo().getAppId());
                jSONObject.put("mp_name", bdpMenuDialogV2.getAppContext().getAppInfo().getAppName());
                bdpBulletService.openMiniAppDynamicContainer(appContext, new StartUpParam("official_dy_account_page", "lynx_popup", "app", schema, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), false), new IBulletLifecycleListener() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1.2
                    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                    public void onOpen() {
                        BdpLogger.i("BdpMenuDialogV2", "bullet onOpen");
                    }

                    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                    public void onClose(String containerId) {
                        Intrinsics.checkNotNullParameter(containerId, "containerId");
                        BdpLogger.i("BdpMenuDialogV2", "bullet onCLose");
                    }

                    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                    public void onLoadFailed(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        BdpLogger.i("BdpMenuDialogV2", "bullet onLoadFailed");
                    }

                    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                    public void onLoadSuccess(String containerId) {
                        Intrinsics.checkNotNullParameter(containerId, "containerId");
                        BdpLogger.i("BdpMenuDialogV2", "bullet onLoadSuccess");
                    }

                    @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
                    public void onLoadFailed(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bullet onLoadFailed:");
                        sb.append(msg);
                        BdpLogger.i("BdpMenuDialogV2", StringBuilderCache.release(sb));
                    }
                });
                InnerEventHelper.mpOfficialAccountClick(this.this$0.mAppContext, "more_selected_page");
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1 bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1, View view) throws JSONException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1 bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1, View view) throws JSONException {
                String simpleName;
                bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1.com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpMenuDialogV2$createTagLayout$officialDyAccountTag$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1", "com_tt_miniapp_titlemenu_BdpMenuDialogV2$createTagLayout$officialDyAccountTag$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(viewCreateTag);
        if (!this.isSaas) {
            linearLayout.addView(viewCreateTag2);
        }
        return linearLayout;
    }

    private final LinearLayout createOperationContainer(Context context, BdpAppContext bdpAppContext) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutDirection(0);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        List<BdpMenuItem> mMenuItemList = this.mMenuItemList;
        Intrinsics.checkNotNullExpressionValue(mMenuItemList, "mMenuItemList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : mMenuItemList) {
            BdpMenuItem bdpMenuItem = (BdpMenuItem) obj;
            if (bdpMenuItem.isItemVisible() && bdpMenuItem.isInteractOperation()) {
                arrayList.add(obj);
            }
        }
        List<BdpMenuItem> mMenuItemList2 = this.mMenuItemList;
        Intrinsics.checkNotNullExpressionValue(mMenuItemList2, "mMenuItemList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mMenuItemList2) {
            BdpMenuItem bdpMenuItem2 = (BdpMenuItem) obj2;
            if (bdpMenuItem2.isItemVisible() && !bdpMenuItem2.isInteractOperation()) {
                arrayList2.add(obj2);
            }
        }
        int itemSpace = MenuHelper.INSTANCE.getItemSpace(context, bdpAppContext, Math.max(arrayList.size(), arrayList2.size()));
        RecyclerView recyclerViewCreateMenuItemRecyclerView = createMenuItemRecyclerView(context, arrayList, itemSpace);
        if (recyclerViewCreateMenuItemRecyclerView != null) {
            linearLayout.addView(recyclerViewCreateMenuItemRecyclerView);
        }
        RecyclerView recyclerViewCreateMenuItemRecyclerView2 = createMenuItemRecyclerView(context, arrayList2, itemSpace);
        if (recyclerViewCreateMenuItemRecyclerView2 != null) {
            linearLayout.addView(recyclerViewCreateMenuItemRecyclerView2);
        }
        View oneLine = getOneLine(context);
        ViewGroup.LayoutParams layoutParams = oneLine.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = (int) UIUtils.dip2Px(context, 16.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(oneLine, layoutParams2);
        linearLayout.addView(oneLine);
        linearLayout.addView(getBottomView(context));
        this.mOperationContainer = linearLayout;
        return linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpMenuDialogV2(BdpAppContext appContext, int i, String companyName) {
        super(appContext, i, false, companyName);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        this.appContext = appContext;
        this.tradeHelper = new TradeEvaluationHelper(appContext);
        this.isSaas = ((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas();
    }

    private final RecyclerView createMenuItemRecyclerView(Context context, final List<? extends BdpMenuItem<BdpAppContext>> list, final int i) {
        if (list.isEmpty()) {
            return null;
        }
        RecyclerView recyclerView = new RecyclerView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        recyclerView.setPadding(0, (int) UIUtils.dip2Px(context, 16.0f), 0, 0);
        recyclerView.setAdapter(new MenuAdapterV2(list));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tt.miniapp.titlemenu.BdpMenuDialogV2.createMenuItemRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                float fDip2Px;
                float fDip2Px2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition > 0) {
                    fDip2Px = UIUtils.dip2Px(BdpMenuDialogV2.this.getAppContext().getApplicationContext(), i / 2);
                } else {
                    fDip2Px = UIUtils.dip2Px(BdpMenuDialogV2.this.getAppContext().getApplicationContext(), 8.0f);
                }
                outRect.left = (int) fDip2Px;
                if (childAdapterPosition < list.size() - 1) {
                    fDip2Px2 = UIUtils.dip2Px(BdpMenuDialogV2.this.getAppContext().getApplicationContext(), i / 2);
                } else {
                    fDip2Px2 = UIUtils.dip2Px(BdpMenuDialogV2.this.getAppContext().getApplicationContext(), 8.0f);
                }
                outRect.right = (int) fDip2Px2;
            }
        });
        return recyclerView;
    }

    private final View createTag(int i, String str, View.OnClickListener onClickListener) {
        View tagView = getLayoutInflater().inflate(R.layout.__res_0x7f0d2520, (ViewGroup) null);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.q7f);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.q7g);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tagView, onClickListener);
        imageView.setImageDrawable(ResUtils.getDrawable(i));
        textView.setText(str);
        Intrinsics.checkNotNullExpressionValue(tagView, "tagView");
        return tagView;
    }
}
