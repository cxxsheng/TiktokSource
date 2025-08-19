package com.bytedance.android.shopping.searchsimilar.view;

import X.C02YF;
import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C342110DMo;
import X.C342130DMq;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.detail.vo.AuthorizationDialogImageInfo;
import com.bytedance.android.shopping.anchorv3.detail.vo.DialogImageInfo;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SearchSimilarAuthorizationDialog extends AppCompatDialog implements View.OnClickListener {
    public boolean hasClickBtn;
    public boolean hasPermission;
    public View ivCloseBtn;
    public SimpleDraweeView svDialogImage;
    public TextView tvCancel;
    public TextView tvConfirm;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        String str;
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
            return;
        }
        if (!this.hasClickBtn) {
            if (this.hasPermission) {
                str = "open";
            } else {
                str = "close";
            }
            C342110DMo.LIZIZ(str, "quit");
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        String str;
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
            return;
        }
        INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.hasPermission) {
            str = "open";
        } else {
            str = "close";
        }
        C342130DMq c342130DMq = new C342130DMq("similar_product_notice_show");
        c342130DMq.a = str;
        c342130DMq.post(null, null);
    }

    private final void initView() {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.width = -1;
            attributes.height = -2;
            attributes.windowAnimations = R.style.__res_0x7f12068e;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        setContentView(R.layout.__res_0x7f0d0e3c);
        this.svDialogImage = (SimpleDraweeView) findViewById(R.id.g_4_res_0x7f0a331d);
        this.tvCancel = (TextView) findViewById(R.id.g20);
        this.tvConfirm = (TextView) findViewById(R.id.g21);
        this.ivCloseBtn = findViewById(R.id.g0k);
        setCanceledOnTouchOutside(true);
        setAuthorizationInfo();
        TextView textView = this.tvCancel;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = this.tvConfirm;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        View view = this.ivCloseBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
    }

    private final void setAuthorizationInfo() {
        DialogImageInfo values;
        boolean z = true;
        if (C02YF.LIZ() == 1 || C02YF.LIZ() == 2) {
            z = false;
        }
        this.hasPermission = z;
        AuthorizationDialogImageInfo search_similar_dialog_image = SettingKeys.getSEARCH_SIMILAR_DIALOG_IMAGE();
        if (search_similar_dialog_image != null && (values = search_similar_dialog_image.getValues()) != null) {
            if (this.hasPermission) {
                SimpleDraweeView simpleDraweeView = this.svDialogImage;
                if (simpleDraweeView != null) {
                    ECFrescoHelper.bindImage(simpleDraweeView, values.getCloseStatusImage());
                }
            } else {
                SimpleDraweeView simpleDraweeView2 = this.svDialogImage;
                if (simpleDraweeView2 != null) {
                    ECFrescoHelper.bindImage(simpleDraweeView2, values.getOpenStatusImage());
                }
            }
        }
        if (this.hasPermission) {
            TextView textView = this.tvCancel;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f112977);
            }
            TextView textView2 = this.tvConfirm;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f11297a);
                return;
            }
            return;
        }
        TextView textView3 = this.tvCancel;
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11297f);
        }
        TextView textView4 = this.tvConfirm;
        if (textView4 == null) {
            return;
        }
        textView4.setText(R.string.__res_0x7f11297e);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    public void com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.g20) {
                if (this.hasPermission) {
                    IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService != null) {
                        iEShoppingHostService.setSearchSimilarProductSettings(getContext(), false);
                    }
                    UIUtils.displayToast(getContext(), R.string.__res_0x7f112980);
                    C342110DMo.LIZIZ("open", "close");
                    this.hasClickBtn = true;
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() == R.id.g21) {
                if (!this.hasPermission) {
                    IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService2 != null) {
                        iEShoppingHostService2.setSearchSimilarProductSettings(getContext(), true);
                    }
                    UIUtils.displayToast(getContext(), R.string.__res_0x7f112981);
                    C342110DMo.LIZIZ("close", "open");
                    this.hasClickBtn = true;
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.g0k) {
                return;
            }
            dismiss();
        }
    }

    public SearchSimilarAuthorizationDialog(Context context, boolean z) {
        super(context);
        this.hasPermission = z;
        initView();
    }

    public static void com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SearchSimilarAuthorizationDialog searchSimilarAuthorizationDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchSimilarAuthorizationDialog, view);
        } else {
            OperateMonitor.onClick(view, searchSimilarAuthorizationDialog.getClass().getName());
            com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(searchSimilarAuthorizationDialog, view);
        }
    }

    public static void com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SearchSimilarAuthorizationDialog searchSimilarAuthorizationDialog, View view) {
        String simpleName;
        searchSimilarAuthorizationDialog.com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(searchSimilarAuthorizationDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sea261.v.SearchSimilarAuthorizationDialog", "com_bytedance_android_shopping_searchsimilar_view_SearchSimilarAuthorizationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
