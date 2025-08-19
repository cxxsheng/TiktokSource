package com.ss.android.ugc.aweme.commerce.sdk.share.view;

import X.C0WFW;
import X.C1027220cjF;
import X.C1075830dze;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1919770zwq;
import X.C20660615mD;
import X.C20665815n3;
import X.C20665915n4;
import X.C20666415n9;
import X.C20666915nE;
import X.C20667315nI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC20666515nA;
import X.InterfaceC562640LvH;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.backflow.views.ReportTextViewNewStyle;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.feed.share.GoodsReflowTemplateView;
import com.ss.android.ugc.aweme.share.command.CommandGood;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareShoppingLynxDialog extends IShareShoppingDialog {
    public static final C20667315nI Companion = new Object() { // from class: X.15nI
    };
    public final String beforeReturnData;
    public final String clipStr;
    public final String command;
    public FrameLayout dialogContainer;
    public RemoteImageView ecAvatar;
    public DmtTextView ecButton;
    public View ecClose;
    public TextView ecFriendRecommendInfo;
    public TextView ecMarkingPrice;
    public DmtTextView ecPrice;
    public TextView ecPriceDesc;
    public ReportTextViewNewStyle ecReportTextView;
    public DmtTextView ecTitle;
    public GoodsReflowTemplateView lynxDialog;
    public ConstraintLayout lynxDialogContainer;
    public ConstraintLayout nativeDialogContainer;
    public final C20665915n4 response;
    public final Schema schema;
    public final String tag;
    public TextView textView;
    public final String type;
    public final String userId;

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void gotoNextPage() {
        goToAnchorV3("jump_directly");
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
        iCommandServiceLIZJ.LJIIL(context, this.type, this.tag, this.command, new InterfaceC562640LvH() { // from class: X.15nF
            @Override // X.InterfaceC562640LvH
            public final void onFinish() {
                this.LIZ.dismiss();
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C20666415n9.LIZJ(C1075830dze.LIZ(this.schema, this.type, this.command, "3"));
    }

    public final void unbindLynxDialog() {
        GoodsReflowTemplateView goodsReflowTemplateView = this.lynxDialog;
        if (goodsReflowTemplateView != null) {
            EventCenter.unregisterJsEventSubscriber("goodsReflowDialogClickReport", goodsReflowTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsReflowDialogJumpToTarget", goodsReflowTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsReflowDialogClose", goodsReflowTemplateView);
        }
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
            layoutParams.height = (int) UIUtils.dip2Px(frameLayout.getContext(), iLIZ);
            layoutParams.width = (int) UIUtils.dip2Px(frameLayout.getContext(), iLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
    }

    private final void initViews() {
        this.ecAvatar = (RemoteImageView) findViewById(R.id.grc);
        this.ecTitle = (DmtTextView) findViewById(R.id.e0z);
        this.ecPrice = (DmtTextView) findViewById(R.id.g10);
        this.ecClose = findViewById(R.id.gse);
        this.ecButton = (DmtTextView) findViewById(R.id.gzs);
        this.ecReportTextView = (ReportTextViewNewStyle) findViewById(R.id.g2c);
        this.ecMarkingPrice = (TextView) findViewById(R.id.g1j);
        this.ecPriceDesc = (TextView) findViewById(R.id.g12);
        this.ecFriendRecommendInfo = (TextView) findViewById(R.id.gzo);
        this.lynxDialog = (GoodsReflowTemplateView) findViewById(R.id.qaq);
        this.lynxDialogContainer = (ConstraintLayout) findViewById(R.id.vt5);
        this.nativeDialogContainer = (ConstraintLayout) findViewById(R.id.ryo);
        this.dialogContainer = (FrameLayout) findViewById(R.id.dialog_container);
    }

    private final void initData() {
        CommandGood goods;
        SchemaDetail schemeDetail;
        String shareUserName;
        int i;
        boolean z;
        TextPaint paint;
        TextPaint paint2;
        C20665815n3 c20665815n3LIZ;
        C20665915n4 c20665915n4 = this.response;
        if (c20665915n4 == null || (c20665815n3LIZ = c20665915n4.LIZ()) == null || (goods = c20665815n3LIZ.LIZJ()) == null) {
            Schema schema = this.schema;
            if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null) {
                goods = schemeDetail.getGoods();
            } else {
                goods = null;
            }
        }
        if (goods != null) {
            initLynxDialog(goods, this.tag);
            FrescoHelper.LJIIJJI(goods.getImg(), this.ecAvatar);
            RemoteImageView remoteImageView = this.ecAvatar;
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS50S0100000_13(this, 71));
            }
            DmtTextView dmtTextView = this.ecTitle;
            if (dmtTextView != null) {
                dmtTextView.setText(goods.getTitle());
            }
            if (goods.getDiscountMinPrice() != 0) {
                DmtTextView dmtTextView2 = this.ecPrice;
                if (dmtTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 165);
                    sb.append(getPrice(goods.getDiscountMinPrice()));
                    dmtTextView2.setText(getPriceTextSpan(StringBuilderCache.release(sb)));
                }
                TextView textView = this.ecPriceDesc;
                if (textView != null) {
                    textView.setText(goods.getDiscountPricePrefix());
                }
                DmtTextView dmtTextView3 = this.ecPrice;
                if (dmtTextView3 != null) {
                    ViewExtentionKt.LIZIZ(dmtTextView3, !Intrinsics.areEqual(goods.getDiscountPricePrefix(), "预售中"));
                }
                TextView textView2 = this.ecMarkingPrice;
                if (textView2 != null) {
                    textView2.setText(getPrice(goods.getMarkingPrice()));
                }
                TextView textView3 = this.ecMarkingPrice;
                if (textView3 != null && (paint2 = textView3.getPaint()) != null) {
                    paint2.setFlags(16);
                }
                TextView textView4 = this.ecMarkingPrice;
                if (textView4 != null && (paint = textView4.getPaint()) != null) {
                    paint.setAntiAlias(true);
                }
                TextView textView5 = this.ecMarkingPrice;
                if (textView5 != null) {
                    if (goods.getMarkingPrice() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ViewExtentionKt.LIZIZ(textView5, z);
                }
            } else {
                DmtTextView dmtTextView4 = this.ecPrice;
                if (dmtTextView4 != null) {
                    Context context = getContext();
                    if (goods.getMinPrice() == goods.getMaxPrice()) {
                        i = R.string.__res_0x7f118146;
                    } else {
                        i = R.string.__res_0x7f118147;
                    }
                    String string = context.getString(i, getPrice(goods.getMinPrice()));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    dmtTextView4.setText(getPriceTextSpan(string));
                }
            }
        }
        Schema schema2 = this.schema;
        if (schema2 == null || (shareUserName = schema2.getShareUserName()) == null) {
            shareUserName = "朋友";
        }
        TextView textView6 = this.ecFriendRecommendInfo;
        if (textView6 != null) {
            textView6.setText(getContext().getString(R.string.__res_0x7f1180d5, shareUserName));
        }
        DmtTextView dmtTextView5 = this.ecButton;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS50S0100000_13(this, 72));
        }
        View view = this.ecClose;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 73));
        }
        ReportTextViewNewStyle reportTextViewNewStyle = this.ecReportTextView;
        if (reportTextViewNewStyle != null) {
            ReportTextViewNewStyle.LJIL(reportTextViewNewStyle, this, this.type, this.tag, this.command);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        super.show();
        DialogLancet.injectIfEnable(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iShareShoppingDialog);
        C1254790ieI.LIZ(iShareShoppingDialog);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, onDismissListener);
        reportClickEvent("mask");
        unbindLynxDialog();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        Intrinsics.checkNotNull(iShareShoppingDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IShareShoppingDialog iShareShoppingDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        } else {
            ModalEventMonitor.record(3, iShareShoppingDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d33d2);
        initViews();
        initData();
        updateContainerSize();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iShareShoppingDialog);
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

    private final SpannableString getPriceTextSpan(String str) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 12.0f)), 0, 1, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(getContext(), 17.0f)), 1, spannableString.length(), 17);
        return spannableString;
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iShareShoppingDialog);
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
        C20665815n3 c20665815n3LIZ;
        C20660615mD c20660615mDLJ;
        String strLJIIJ;
        C20665815n3 c20665815n3LIZ2;
        C20660615mD c20660615mDLJ2;
        String strLJIIJ2;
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
            if (c20665915n42 != null && (c20665815n3LIZ2 = c20665915n42.LIZ()) != null && (c20660615mDLJ2 = c20665815n3LIZ2.LJ()) != null && (strLJIIJ2 = c20660615mDLJ2.LJIIJ()) != null && StringExtKt.isNotNullOrEmpty(strLJIIJ2)) {
                z = true;
            }
            String str3 = "";
            if (z) {
                C20665915n4 c20665915n43 = this.response;
                if (c20665915n43 != null && (c20665815n3LIZ = c20665915n43.LIZ()) != null && (c20660615mDLJ = c20665815n3LIZ.LJ()) != null && (strLJIIJ = c20660615mDLJ.LJIIJ()) != null) {
                    str3 = strLJIIJ;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.v.sha104", "gotancv3", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(IShareShoppingDialog iShareShoppingDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(iShareShoppingDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(IShareShoppingDialog iShareShoppingDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.v.sha104", "INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_view_ShareShoppingLynxDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    public final void initLynxDialog(CommandGood goods, String dialogTag) {
        String strLIZIZ;
        String shareUserName;
        C20665815n3 c20665815n3LIZ;
        C1919770zwq c1919770zwqLIZIZ;
        Intrinsics.checkNotNullParameter(goods, "goods");
        Intrinsics.checkNotNullParameter(dialogTag, "dialogTag");
        if (!C1027220cjF.LIZIZ().getShareExperimentService().LIZJ()) {
            ConstraintLayout constraintLayout = this.lynxDialogContainer;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            ConstraintLayout constraintLayout2 = this.nativeDialogContainer;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout3 = this.nativeDialogContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.lynxDialogContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        GoodsReflowTemplateView goodsReflowTemplateView = this.lynxDialog;
        if (goodsReflowTemplateView != null) {
            goodsReflowTemplateView.setLynxUrlLoadCallBack(new ALambdaS926S0100000_42(this, 183));
            C20665915n4 c20665915n4 = this.response;
            if (c20665915n4 == null || (c20665815n3LIZ = c20665915n4.LIZ()) == null || (c1919770zwqLIZIZ = c20665815n3LIZ.LIZIZ()) == null || (strLIZIZ = c1919770zwqLIZIZ.LJFF()) == null) {
                strLIZIZ = C20666915nE.LIZIZ();
            }
            Schema schema = this.schema;
            if (schema == null || (shareUserName = schema.getShareUserName()) == null) {
                shareUserName = "朋友";
            }
            goodsReflowTemplateView.LJJ(strLIZIZ, C20666915nE.LIZ(goods, shareUserName, this.beforeReturnData, this.userId));
            goodsReflowTemplateView.setGoToReportCallBack(new ALambdaS926S0100000_42(this, 184));
            goodsReflowTemplateView.setDialogCloseCallBack(new ALambdaS138S1100000_13(this, dialogTag, 6));
            goodsReflowTemplateView.setDialogJumpToTargetCallBack(new ALambdaS138S1100000_13(this, dialogTag, 7));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareShoppingLynxDialog(Context context, Schema schema, String type, String tag, String command, String beforeReturnData, String userId, C20665915n4 c20665915n4, String clipStr) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(beforeReturnData, "beforeReturnData");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.beforeReturnData = beforeReturnData;
        this.userId = userId;
        this.response = c20665915n4;
        this.clipStr = clipStr;
    }
}
