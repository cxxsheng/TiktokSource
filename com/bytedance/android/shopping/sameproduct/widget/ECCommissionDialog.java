package com.bytedance.android.shopping.sameproduct.widget;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes53.dex */
public final class ECCommissionDialog extends AppCompatDialog implements View.OnClickListener {
    public TextView tvConfirmBtn;
    public TextView tvDialogContent;
    public TextView tvDialogTitle;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initView() {
        setContentView(R.layout.__res_0x7f0d0d80);
        this.tvDialogTitle = (TextView) findViewById(R.id.gx3);
        this.tvDialogContent = (TextView) findViewById(R.id.gx2);
        TextView textView = (TextView) findViewById(R.id.gx1);
        this.tvConfirmBtn = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        setCanceledOnTouchOutside(false);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity activity;
        Activity activity2;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && activity.isFinishing()) {
            return;
        }
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null && activity2.isDestroyed()) {
            return;
        }
        super.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDialog() {
        /*
            r8 = this;
            com.bytedance.android.ec.core.utils.JsonUtil r2 = com.bytedance.android.ec.core.utils.JsonUtil.INSTANCE
            java.lang.String r1 = "{\"title\":\"分佣说明\",\"content\":\"查看同款商品能力旨在促进用户成交，推荐的商品以联盟商品为主，并且靠前排序，成交后会同样给视频作者分佣。\",\"button_text\":\"我知道了\"}"
            java.lang.Class<com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo> r0 = com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo.class
            java.lang.Object r2 = r2.fromJson(r1, r0)
            com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo r2 = (com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo) r2
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "get53pro9com40dia2"
            java.lang.String r4 = "c.b.a.sh.f.ab.set3"
            if (r2 == 0) goto L4b
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = "same_product_commission_dialog_content"
            if (r0 == 0) goto L34
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L46
            java.lang.Class<com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo> r1 = com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L2f
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L46
        L2f:
            java.lang.Object r2 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r3, r0, r2)     // Catch: java.lang.Throwable -> L46
            goto L7c
        L34:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L46
            java.lang.Class<com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo> r1 = com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto L7b
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L46
            goto L7b
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            goto L7c
        L4b:
            r2 = 0
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L72
            java.lang.String r3 = " same_product_commission_dialog_content"
            if (r0 == 0) goto L65
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L72
            java.lang.Class<com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo> r1 = com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L72
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L72
            java.lang.Object r2 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r3, r0)     // Catch: java.lang.Throwable -> L72
            goto L76
        L65:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L72
            java.lang.Class<com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo> r1 = com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L72
            java.lang.Object r2 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r3, r1, r2, r0)     // Catch: java.lang.Throwable -> L72
            goto L76
        L72:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L76:
            com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo r2 = (com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo) r2
            if (r2 == 0) goto La4
            goto L80
        L7b:
            r2 = r0
        L7c:
            com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo r2 = (com.bytedance.android.shopping.sameproduct.model.ECCommissionDialogInfo) r2
            if (r2 == 0) goto L4b
        L80:
            android.widget.TextView r1 = r8.tvDialogTitle
            if (r1 == 0) goto L8b
            java.lang.String r0 = r2.getTitle()
            r1.setText(r0)
        L8b:
            android.widget.TextView r1 = r8.tvDialogContent
            if (r1 == 0) goto L96
            java.lang.String r0 = r2.getContent()
            r1.setText(r0)
        L96:
            android.widget.TextView r1 = r8.tvConfirmBtn
            if (r1 == 0) goto La1
            java.lang.String r0 = r2.getButtonText()
            r1.setText(r0)
        La1:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r8)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sameproduct.widget.ECCommissionDialog.showDialog():void");
    }

    public ECCommissionDialog(Context context) {
        super(context);
        initView();
    }

    public void com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog__onClick$___twin___(View view) {
        if (view != null && view.getId() == R.id.gx1) {
            dismiss();
        }
    }

    public static void com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ECCommissionDialog eCCommissionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCCommissionDialog, view);
        } else {
            OperateMonitor.onClick(view, eCCommissionDialog.getClass().getName());
            com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCCommissionDialog, view);
        }
    }

    public static void com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ECCommissionDialog eCCommissionDialog, View view) {
        String simpleName;
        eCCommissionDialog.com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCCommissionDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sameproduct.w.ECCommissionDialog", "com_bytedance_android_shopping_sameproduct_widget_ECCommissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
