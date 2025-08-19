package com.tt.miniapp.titlemenu;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.tt.miniapp.event.InnerEventHelper;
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
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.DistrustedCallback;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppMenuDialog extends BdpNewMenuDialog {
    @Override // com.tt.miniapp.titlemenu.MenuDialog, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InnerEventHelper.mpMenuDialogShow(this.mAppContext, Boolean.FALSE);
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

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public List<BdpMenuItem<BdpAppContext>> createDefaultItemList() {
        return CollectionsKt__CollectionsKt.mutableListOf(new BackHomeMenuItem(this.mAppContext), new ShareMenuItem(this.mAppContext), new ShareToDailyMenuItem(this.mAppContext), new JoinFansGroupMenuItem(this.mAppContext), new MiniAppFavoriteMenuItem(this.mAppContext), new ShortcutMenuItem(this.mAppContext), new MiniAppRestartMenuItem(this.mAppContext), new SettingsMenuItem(this.mAppContext), new FeedbackAndHelperMenuItem(this.mAppContext, FeedbackAndHelperMenuItem.Entrance.MORE), new MiniAppAboutMenuItem(this.mAppContext), new ExitXPluginDebugMenuItem(this.mAppContext), new MiniAppVConsoleMenuItem(this.mAppContext), new SeeProfileMenuItem(this.mAppContext), new ProjectModeMenuItem(this.mAppContext), new LiveCastMenuItem(this.mAppContext), new RecordProblemMenuItem(this.mAppContext), new ClearCacheMenuItem(this.mAppContext));
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        super.show();
        DialogLancet.injectIfEnable(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bdpNewMenuDialog);
        C1254790ieI.LIZ(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        Intrinsics.checkNotNull(bdpNewMenuDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bdpNewMenuDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bdpNewMenuDialog);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bdpNewMenuDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bdpNewMenuDialog);
        } else {
            ModalEventMonitor.record(3, bdpNewMenuDialog.getClass().getName());
            INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bdpNewMenuDialog);
        }
    }

    @Override // com.tt.miniapp.titlemenu.BdpNewMenuDialog, com.tt.miniapp.titlemenu.MenuDialog
    public void addTrustView(final ViewGroup viewGroup) {
        ((BdpTrustService) BdpManager.getInst().getService(BdpTrustService.class)).handleAppDistrusted(this.mAppContext, "firstPage", null, DistrustUIType.MORE_DIALOG, null, new DistrustedCallback() { // from class: com.tt.miniapp.titlemenu.MiniAppMenuDialog.addTrustView.1
            @Override // com.tt.miniapp.trust.DistrustedCallback
            public void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
                MetaInfo metaInfo;
                TrustExtra trustExtra;
                Drawable drawable;
                if (z && (metaInfo = MiniAppMenuDialog.this.mAppContext.getAppInfo().getMetaInfo()) != null && (trustExtra = metaInfo.trustExtra()) != null && trustExtra.isInTrustLevel()) {
                    ImageView imageView = new ImageView(MiniAppMenuDialog.this.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams((int) UIUtils.dip2Px(imageView.getContext(), 18.0f), (int) UIUtils.dip2Px(imageView.getContext(), 14.0f)));
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    if (metaInfo.trustExtra().isInTrustWhiteLevel()) {
                        drawable = imageView.getContext().getDrawable(R.drawable.__res_0x7f084717);
                    } else if (!metaInfo.trustExtra().isInTrustGreyLevel() && metaInfo.trustExtra().isInTrustBlackLevel()) {
                        drawable = imageView.getContext().getDrawable(R.drawable.__res_0x7f08470f);
                    } else {
                        drawable = imageView.getContext().getDrawable(R.drawable.__res_0x7f084716);
                    }
                    imageView.setImageDrawable(drawable);
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(imageView);
                    }
                }
            }
        });
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        DialogType dialogType;
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bdpNewMenuDialog);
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

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BdpNewMenuDialog bdpNewMenuDialog) throws Resources.NotFoundException {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MiniAppMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bdpNewMenuDialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppMenuDialog(BdpAppContext appContext, int i, boolean z, String companyName) {
        super(appContext, i, z, companyName);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
    }
}
