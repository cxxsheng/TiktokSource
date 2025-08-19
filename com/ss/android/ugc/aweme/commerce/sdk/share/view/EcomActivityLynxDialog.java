package com.ss.android.ugc.aweme.commerce.sdk.share.view;

import X.C1027220cjF;
import X.C1075830dze;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1919770zwq;
import X.C20665815n3;
import X.C20665915n4;
import X.C20666415n9;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC20666515nA;
import X.InterfaceC562640LvH;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.feed.share.EcomActivityReflowTemplateView;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EcomActivityLynxDialog extends IShareShoppingDialog {
    public final String command;
    public FrameLayout dialogContainer;
    public EcomActivityReflowTemplateView lynxDialog;
    public ConstraintLayout lynxDialogContainer;
    public final C20665915n4 response;
    public final Schema schema;
    public final String tag;
    public final String type;
    public final String userId;

    private final void initData() throws JSONException {
        initLynxDialog(this.tag);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        unbindLynxDialog();
    }

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void gotoNextPage() {
        goToPage("jump_directly");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        reportClickEvent("mask");
    }

    public final void goToReport() {
        ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iCommandServiceLIZJ.LJIIL(context, this.type, this.tag, this.command, new InterfaceC562640LvH() { // from class: X.15nG
            @Override // X.InterfaceC562640LvH
            public final void onFinish() {
                this.LIZ.dismiss();
            }
        });
    }

    public final void unbindLynxDialog() {
        EcomActivityReflowTemplateView ecomActivityReflowTemplateView = this.lynxDialog;
        if (ecomActivityReflowTemplateView != null) {
            EventCenter.unregisterJsEventSubscriber("ecomActivityReflowDialogClickReport", ecomActivityReflowTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityReflowDialogJumpToTarget", ecomActivityReflowTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityReflowDialogClose", ecomActivityReflowTemplateView);
        }
    }

    private final void initViews() {
        this.dialogContainer = (FrameLayout) findViewById(R.id.dialog_container);
        this.lynxDialog = (EcomActivityReflowTemplateView) findViewById(R.id.qaq);
        this.lynxDialogContainer = (ConstraintLayout) findViewById(R.id.vt5);
        updateContainerSize();
    }

    @Override // android.app.Dialog
    public void show() {
        String schema;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Schema schema2 = this.schema;
        if (schema2 == null || (schema = schema2.getSchema()) == null) {
            schema = "";
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C20666415n9.LIZJ(C20666415n9.LIZ(C1075830dze.LIZIZ(uri), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "4"))));
    }

    public final void updateContainerSize() {
        int iLIZ;
        FrameLayout frameLayout;
        C20665815n3 c20665815n3LIZ;
        C1919770zwq c1919770zwqLIZIZ;
        C20665815n3 c20665815n3LIZ2;
        C1919770zwq c1919770zwqLIZIZ2;
        C20665915n4 c20665915n4 = this.response;
        int iLIZIZ = 0;
        if (c20665915n4 != null && (c20665815n3LIZ2 = c20665915n4.LIZ()) != null && (c1919770zwqLIZIZ2 = c20665815n3LIZ2.LIZIZ()) != null) {
            iLIZ = c1919770zwqLIZIZ2.LIZ();
        } else {
            iLIZ = 0;
        }
        C20665915n4 c20665915n42 = this.response;
        if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (c1919770zwqLIZIZ = c20665815n3LIZ.LIZIZ()) != null) {
            iLIZIZ = c1919770zwqLIZIZ.LIZIZ();
        }
        if (iLIZ != 0 && iLIZIZ != 0 && (frameLayout = this.dialogContainer) != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = (int) UIUtils.dip2Px(context, iLIZ);
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.width = (int) UIUtils.dip2Px(context2, iLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        super.show();
        DialogLancet.injectIfEnable(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iShareShoppingDialog);
        C1254790ieI.LIZ(iShareShoppingDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3387);
        initViews();
        initData();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        Intrinsics.checkNotNull(iShareShoppingDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IShareShoppingDialog iShareShoppingDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        } else {
            ModalEventMonitor.record(3, iShareShoppingDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iShareShoppingDialog);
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
        C20666415n9.LIZIZ(schema, str, str2, C20666415n9.LIZ(mapLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "3"), TuplesKt.to("click_from", clickFrom))));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_EcomActivityLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iShareShoppingDialog);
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

    public final void reportClick(String clickFrom) {
        String schema;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Schema schema2 = this.schema;
        String str = this.type;
        String str2 = this.command;
        if (schema2 == null || (schema = schema2.getSchema()) == null) {
            schema = "";
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C20666415n9.LIZIZ(schema2, str, str2, C20666415n9.LIZ(C1075830dze.LIZIZ(uri), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", "4"), TuplesKt.to("click_from", clickFrom))));
    }

    public final void goToPage(String clickFrom) {
        C20665815n3 c20665815n3LIZ;
        C1919770zwq c1919770zwqLIZIZ;
        String strLIZLLL;
        C20665815n3 c20665815n3LIZ2;
        C1919770zwq c1919770zwqLIZIZ2;
        String strLIZLLL2;
        Map<String, String> mapLIZLLL;
        C20665815n3 c20665815n3LIZ3;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        try {
            ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
            Schema schema = this.schema;
            if (schema != null) {
                schema.toString();
            }
            iCommandServiceLIZJ.LJIIJJI();
            Schema schema2 = this.schema;
            boolean z = false;
            String rid = null;
            if (schema2 != null) {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                String str = this.type;
                String str2 = this.command;
                C20665915n4 c20665915n4 = this.response;
                if (c20665915n4 != null && (c20665815n3LIZ3 = c20665915n4.LIZ()) != null) {
                    mapLIZLLL = c20665815n3LIZ3.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                shareService.LJII(schema2, str, str2, C20666415n9.LIZ(mapLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_from", clickFrom))), "");
            }
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            intent.putExtra("from_token", this.type);
            Schema schema3 = this.schema;
            if (schema3 != null) {
                rid = schema3.getRid();
            }
            intent.putExtra("token_request_id", rid);
            C20665915n4 c20665915n42 = this.response;
            if (c20665915n42 != null && (c20665815n3LIZ2 = c20665915n42.LIZ()) != null && (c1919770zwqLIZIZ2 = c20665815n3LIZ2.LIZIZ()) != null && (strLIZLLL2 = c1919770zwqLIZIZ2.LIZLLL()) != null && StringExtKt.isNotNullOrEmpty(strLIZLLL2)) {
                z = true;
            }
            String str3 = "";
            if (z) {
                C20665915n4 c20665915n43 = this.response;
                if (c20665915n43 != null && (c20665815n3LIZ = c20665915n43.LIZ()) != null && (c1919770zwqLIZIZ = c20665815n3LIZ.LIZIZ()) != null && (strLIZLLL = c1919770zwqLIZIZ.LIZLLL()) != null) {
                    str3 = strLIZLLL;
                }
                intent.setData(Uri.parse(str3));
            } else {
                Schema schema4 = this.schema;
                if (schema4 != null) {
                    InterfaceC20666515nA shareService2 = C1027220cjF.LIZIZ().getShareService();
                    String schema5 = schema4.getSchema();
                    if (schema5 == null) {
                        schema5 = "";
                    }
                    String strLJIILIIL = shareService2.LJIILIIL(schema4, schema5, this.type, this.command);
                    if (strLJIILIIL != null) {
                        str3 = strLJIILIIL;
                    }
                }
                intent.setData(Uri.parse(str3));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.v.eco24", "gotpag", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void initLynxDialog(String dialogTag) throws JSONException {
        String strLJFF;
        String shareUserName;
        String strLIZIZ;
        C20665815n3 c20665815n3LIZ;
        C1919770zwq c1919770zwqLIZIZ;
        Intrinsics.checkNotNullParameter(dialogTag, "dialogTag");
        EcomActivityReflowTemplateView ecomActivityReflowTemplateView = this.lynxDialog;
        if (ecomActivityReflowTemplateView != null) {
            ecomActivityReflowTemplateView.setLynxUrlLoadCallBack(new ALambdaS926S0100000_42(this, 180));
            C20665915n4 c20665915n4 = this.response;
            String str = "";
            if (c20665915n4 == null || (c20665815n3LIZ = c20665915n4.LIZ()) == null || (c1919770zwqLIZIZ = c20665815n3LIZ.LIZIZ()) == null || (strLJFF = c1919770zwqLIZIZ.LJFF()) == null) {
                strLJFF = "";
            }
            Schema schema = this.schema;
            if (schema == null || (shareUserName = schema.getShareUserName()) == null) {
                shareUserName = "朋友";
            }
            C20665915n4 c20665915n42 = this.response;
            if (c20665915n42 == null || (strLIZIZ = c20665915n42.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("before_return_info", strLIZIZ);
                jSONObject.put("share_user_name", shareUserName);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ut.sha88", "gecacdij", "java/lang/Exception", ProfileManager.VERSION);
            }
            ecomActivityReflowTemplateView.LJJ(strLJFF, str);
            ecomActivityReflowTemplateView.setGoToReportCallBack(new ALambdaS167S1100000_42(this, dialogTag, 5));
            ecomActivityReflowTemplateView.setDialogCloseCallBack(new ALambdaS167S1100000_42(this, dialogTag, 6));
            ecomActivityReflowTemplateView.setDialogJumpToTargetCallBack(new ALambdaS167S1100000_42(this, dialogTag, 7));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivityLynxDialog(Context context, Schema schema, String type, String tag, String command, String userId, C20665915n4 c20665915n4) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.userId = userId;
        this.response = c20665915n4;
    }
}
