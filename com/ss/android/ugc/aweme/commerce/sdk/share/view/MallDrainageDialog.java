package com.ss.android.ugc.aweme.commerce.sdk.share.view;

import X.C1027220cjF;
import X.C1075830dze;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1HGI;
import X.C20660615mD;
import X.C20665815n3;
import X.C20665915n4;
import X.C20666415n9;
import X.C20666715nC;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.CommandGood;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MallDrainageDialog extends IShareShoppingDialog {
    public static final C20666715nC Companion = new Object() { // from class: X.15nC
    };
    public final String clipStr;
    public final String command;
    public RemoteImageView ecAvatar;
    public DmtTextView ecButton;
    public View ecClose;
    public DmtTextView ecPrice;
    public ReportTextView ecReportTextView;
    public DmtTextView ecSales;
    public DmtTextView ecTitle;
    public final C20665915n4 response;
    public final Schema schema;
    public final String tag;
    public TextView textView;
    public final String type;

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void gotoNextPage() {
        goToAnchorV3("jump_directly");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        reportClickEvent("mask");
    }

    @Override // android.app.Dialog
    public void show() {
        Map<String, String> mapLIZLLL;
        C20665815n3 c20665815n3LIZ;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C20666415n9.LIZJ(C1075830dze.LIZ(this.schema, this.type, this.command, "0"));
        Schema schema = this.schema;
        String str = this.type;
        String str2 = this.command;
        C20665915n4 c20665915n4 = this.response;
        if (c20665915n4 != null && (c20665815n3LIZ = c20665915n4.LIZ()) != null) {
            mapLIZLLL = c20665815n3LIZ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C20666415n9.LIZLLL(schema, str, str2, C20666415n9.LIZ(mapLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "0"))));
    }

    private final void initViews() {
        this.ecAvatar = (RemoteImageView) findViewById(R.id.grc);
        this.ecTitle = (DmtTextView) findViewById(R.id.e0z);
        this.ecPrice = (DmtTextView) findViewById(R.id.g10);
        this.ecClose = findViewById(R.id.gse);
        this.ecSales = (DmtTextView) findViewById(R.id.g2k);
        this.ecButton = (DmtTextView) findViewById(R.id.gzs);
        this.ecReportTextView = (ReportTextView) findViewById(R.id.g2c);
    }

    private final void initData() {
        Schema schema;
        SchemaDetail schemeDetail;
        CommandGood goods;
        int i;
        C20665815n3 c20665815n3LIZ;
        C1027220cjF.LIZIZ().getECShareMonitorService().LIZJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "0")));
        C20665915n4 c20665915n4 = this.response;
        if ((c20665915n4 != null && (c20665815n3LIZ = c20665915n4.LIZ()) != null && (goods = c20665815n3LIZ.LIZJ()) != null) || ((schema = this.schema) != null && (schemeDetail = schema.getSchemeDetail()) != null && (goods = schemeDetail.getGoods()) != null)) {
            FrescoHelper.LJIIJJI(goods.getImg(), this.ecAvatar);
            RemoteImageView remoteImageView = this.ecAvatar;
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS50S0100000_13(this, 62));
            }
            DmtTextView dmtTextView = this.ecTitle;
            if (dmtTextView != null) {
                dmtTextView.setText(goods.getTitle());
            }
            DmtTextView dmtTextView2 = this.ecSales;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(getContext().getString(R.string.__res_0x7f11816a, C1HGI.LIZIZ(goods.getSales())));
            }
            DmtTextView dmtTextView3 = this.ecPrice;
            if (dmtTextView3 != null) {
                Context context = getContext();
                if (goods.getMinPrice() == goods.getMaxPrice()) {
                    i = R.string.__res_0x7f118146;
                } else {
                    i = R.string.__res_0x7f118147;
                }
                SpannableString spannableString = new SpannableString(context.getString(i, getPrice(goods.getMinPrice())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, 1, 17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 14.0f)), 1, spannableString.length(), 17);
                dmtTextView3.setText(spannableString);
            }
        }
        DmtTextView dmtTextView4 = this.ecButton;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS50S0100000_13(this, 63));
        }
        View view = this.ecClose;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 64));
        }
        ReportTextView reportTextView = this.ecReportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, this.schema, new ALambdaS844S0100000_13(this, 153));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        super.show();
        DialogLancet.injectIfEnable(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iShareShoppingDialog);
        C1254790ieI.LIZ(iShareShoppingDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33d1);
        initViews();
        initData();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        Intrinsics.checkNotNull(iShareShoppingDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IShareShoppingDialog iShareShoppingDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        } else {
            ModalEventMonitor.record(3, iShareShoppingDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iShareShoppingDialog);
        if (iShareShoppingDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((iShareShoppingDialog instanceof BottomSheetDialog) || (iShareShoppingDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (iShareShoppingDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(iShareShoppingDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(iShareShoppingDialog);
    }

    public final void reportClickEvent(String clickFrom) {
        Map<String, String> mapLIZLLL;
        C20665815n3 c20665815n3LIZ;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Schema schema = this.schema;
        String str = this.type;
        String str2 = this.command;
        C20665915n4 c20665915n4 = this.response;
        if (c20665915n4 != null && (c20665815n3LIZ = c20665915n4.LIZ()) != null) {
            mapLIZLLL = c20665815n3LIZ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C20666415n9.LIZIZ(schema, str, str2, C20666415n9.LIZ(mapLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "0"), TuplesKt.to("click_from", clickFrom))));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_MallDrainageDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iShareShoppingDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((iShareShoppingDialog instanceof Dialog) && iShareShoppingDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(iShareShoppingDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (iShareShoppingDialog instanceof Dialog) && iShareShoppingDialog != null) {
                c2252541CzJ.LJIIIIZZ(iShareShoppingDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (iShareShoppingDialog instanceof Dialog) && iShareShoppingDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(iShareShoppingDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (iShareShoppingDialog instanceof Dialog) && iShareShoppingDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(iShareShoppingDialog));
        }
    }

    private final String getPrice(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void goToAnchorV3(String clickFrom) {
        String strLJIIJ;
        C20665815n3 c20665815n3LIZ;
        C20660615mD c20660615mDLJ;
        Map<String, String> mapLIZLLL;
        C20665815n3 c20665815n3LIZ2;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        try {
            ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
            Schema schema = this.schema;
            if (schema != null) {
                schema.toString();
            }
            iCommandServiceLIZJ.LJIIJJI();
            Schema schema2 = this.schema;
            String rid = null;
            if (schema2 != null) {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                String str = this.type;
                String str2 = this.command;
                C20665915n4 c20665915n4 = this.response;
                if (c20665915n4 != null && (c20665815n3LIZ2 = c20665915n4.LIZ()) != null) {
                    mapLIZLLL = c20665815n3LIZ2.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                shareService.LJII(schema2, str, str2, C20666415n9.LIZ(mapLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_from", clickFrom))), this.clipStr);
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_token", this.type);
            Schema schema3 = this.schema;
            if (schema3 != null) {
                rid = schema3.getRid();
            }
            intent.putExtra("token_request_id", rid);
            C20665915n4 c20665915n42 = this.response;
            if (c20665915n42 == null || (c20665815n3LIZ = c20665915n42.LIZ()) == null || (c20660615mDLJ = c20665815n3LIZ.LJ()) == null || (strLJIIJ = c20660615mDLJ.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            intent.setData(Uri.parse(strLJIIJ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.v.mal27", "gotancv3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MallDrainageDialog(Context context, Schema schema, String type, String tag, String command, C20665915n4 response, String clipStr) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.response = response;
        this.clipStr = clipStr;
    }
}
