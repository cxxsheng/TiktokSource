package com.ss.android.ugc.aweme.commerce.sdk.share;

import X.C047S;
import X.C1027220cjF;
import X.C1046003wF;
import X.C1075830dze;
import X.C1214150hak;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C20660615mD;
import X.C20660815mF;
import X.C20661315mK;
import X.C20664715ms;
import X.C20666415n9;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C963820b4z;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.Tag;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class ExplosiveSubsidyChannelDialog extends IShareShoppingDialog {
    public static final C20664715ms Companion = new Object() { // from class: X.15ms
    };
    public final String clipStr;
    public final String command;
    public RemoteImageView ecAvatar;
    public RemoteImageView ecBackground;
    public TextView ecBenefitDesc;
    public LinearLayout ecBenefitDescLayout;
    public DmtTextView ecButton;
    public RemoteImageView ecChannelBadgeBackground;
    public View ecClose;
    public ImageView ecIcon;
    public RemoteImageView ecMainHead;
    public TextView ecMarketPrice;
    public TextView ecPrice;
    public RemoteImageView ecPriceBackground;
    public FrameLayout ecPriceContainer;
    public ConstraintLayout ecProductCardContainer;
    public ReportTextView ecReportTextView;
    public LinearLayout ecStatus;
    public TextView ecStatusText;
    public LinearLayout ecSubHead;
    public TextView ecTime;
    public DmtTextView ecTitle;
    public final C20660615mD productData;
    public final Schema schema;
    public ImageView slogan;
    public final String tag;
    public final String type;

    @Override // com.ss.android.ugc.aweme.backflow.IShareShoppingDialog
    public void gotoNextPage() {
        goToChannel("jump_directly");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        reportClickEvent("mask");
    }

    private final void setIconGray() {
        FrameLayout frameLayout = this.ecPriceContainer;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.5f);
        }
        ImageView imageView = this.ecIcon;
        if (imageView != null) {
            imageView.setAlpha(0.5f);
        }
        LinearLayout linearLayout = this.ecStatus;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C20666415n9.LIZJ(C1075830dze.LIZ(this.schema, this.type, this.command, ProfileManager.VERSION));
        C20666415n9.LIZLLL(this.schema, this.type, this.command, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", ProfileManager.VERSION)));
    }

    private final void checkProductStatus() {
        C20660815mF c20660815mFLIZJ;
        Integer numLJI;
        Integer numLJI2;
        C20660815mF c20660815mFLIZJ2;
        Integer numLJI3;
        Integer numLJII = this.productData.LJII();
        if (numLJII != null && numLJII.intValue() == 2 && (c20660815mFLIZJ2 = this.productData.LIZJ()) != null && (numLJI3 = c20660815mFLIZJ2.LJI()) != null && numLJI3.intValue() == 1) {
            setIconGray();
            TextView textView = this.ecStatusText;
            if (textView != null) {
                textView.setText(getContext().getString(R.string.__res_0x7f1118f0));
                return;
            }
            return;
        }
        C20660815mF c20660815mFLIZJ3 = this.productData.LIZJ();
        if (c20660815mFLIZJ3 != null && (numLJI2 = c20660815mFLIZJ3.LJI()) != null && numLJI2.intValue() == 1) {
            setIconGray();
            TextView textView2 = this.ecStatusText;
            if (textView2 == null) {
                return;
            }
            textView2.setText(getContext().getString(R.string.__res_0x7f1116cd));
            return;
        }
        Integer numLJII2 = this.productData.LJII();
        if ((numLJII2 != null && numLJII2.intValue() == 1) || (c20660815mFLIZJ = this.productData.LIZJ()) == null || (numLJI = c20660815mFLIZJ.LJI()) == null || numLJI.intValue() != 0) {
            return;
        }
        setIconGray();
        TextView textView3 = this.ecStatusText;
        if (textView3 == null) {
            return;
        }
        textView3.setText(getContext().getString(R.string.__res_0x7f1118f0));
    }

    private final void initView() {
        TextPaint paint;
        TextPaint paint2;
        this.ecClose = findViewById(R.id.gr1);
        this.ecTitle = (DmtTextView) findViewById(R.id.gsc);
        this.ecPrice = (TextView) findViewById(R.id.gr7);
        this.ecMarketPrice = (TextView) findViewById(R.id.gr6);
        this.ecButton = (DmtTextView) findViewById(R.id.g1y);
        this.ecAvatar = (RemoteImageView) findViewById(R.id.gry);
        this.ecReportTextView = (ReportTextView) findViewById(R.id.gr__res_0x7f0a2fdb);
        this.ecSubHead = (LinearLayout) findViewById(R.id.gsa);
        this.ecMainHead = (RemoteImageView) findViewById(R.id.gr5);
        this.ecTime = (TextView) findViewById(R.id.gsb);
        this.ecBackground = (RemoteImageView) findViewById(R.id.gr0);
        this.ecPriceBackground = (RemoteImageView) findViewById(R.id.gr8);
        this.ecPriceContainer = (FrameLayout) findViewById(R.id.gr9);
        this.ecStatus = (LinearLayout) findViewById(R.id.gr__res_0x7f0a2fdd);
        this.ecStatusText = (TextView) findViewById(R.id.gr__res_0x7f0a2fde);
        this.ecProductCardContainer = (ConstraintLayout) findViewById(R.id.g13);
        TextView textView = this.ecMarketPrice;
        if (textView != null && (paint2 = textView.getPaint()) != null) {
            paint2.setFlags(16);
        }
        TextView textView2 = this.ecMarketPrice;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            paint.setAntiAlias(true);
        }
        this.ecChannelBadgeBackground = (RemoteImageView) findViewById(R.id.grz);
        this.ecBenefitDesc = (TextView) findViewById(R.id.grh);
        this.ecBenefitDescLayout = (LinearLayout) findViewById(R.id.gri);
        this.slogan = (ImageView) findViewById(R.id._00x_res_0x7f0aafb5);
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    private final void initData() {
        String str;
        String str2;
        String str3;
        String str4;
        long jLongValue;
        String strLIZJ;
        String strLIZIZ;
        int i;
        Long lLIZ;
        Long lLIZIZ;
        Integer numLJI;
        List<String> urlList;
        ECUrlModel eCUrlModelLJ;
        List<String> urlList2;
        ECUrlModel eCUrlModelLIZ;
        List<String> urlList3;
        ECUrlModel eCUrlModelLJIIJ;
        List<String> urlList4;
        String strLJFF;
        Long lLIZLLL;
        DmtTextView dmtTextView;
        checkProductStatus();
        checkIsTimeLimit(this.productData);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        getSubHeadView(context, this.ecSubHead);
        String strLJIILJJIL = this.productData.LJIILJJIL();
        if (strLJIILJJIL != null && (dmtTextView = this.ecTitle) != null) {
            dmtTextView.setText(strLJIILJJIL);
        }
        TextView textView = this.ecTime;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1116cd));
        }
        C20660815mF c20660815mFLIZJ = this.productData.LIZJ();
        if (c20660815mFLIZJ != null && (lLIZLLL = c20660815mFLIZJ.LIZLLL()) != null) {
            long jLongValue2 = lLIZLLL.longValue();
            TextView textView2 = this.ecTime;
            if (textView2 != null) {
                textView2.setText(getContext().getString(R.string.__res_0x7f1118ca, getDateToString(jLongValue2)));
            }
        }
        DmtTextView dmtTextView2 = this.ecButton;
        String strLIZIZ2 = null;
        if (dmtTextView2 != null) {
            C20660815mF c20660815mFLIZJ2 = this.productData.LIZJ();
            if (c20660815mFLIZJ2 != null) {
                strLJFF = c20660815mFLIZJ2.LJFF();
            } else {
                strLJFF = null;
            }
            dmtTextView2.setText(strLJFF);
        }
        RemoteImageView remoteImageView = this.ecMainHead;
        C20660815mF c20660815mFLIZJ3 = this.productData.LIZJ();
        if (c20660815mFLIZJ3 != null && (eCUrlModelLJIIJ = c20660815mFLIZJ3.LJIIJ()) != null && (urlList4 = eCUrlModelLJIIJ.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList4);
        } else {
            str = null;
        }
        FrescoHelper.bindImage(remoteImageView, str);
        RemoteImageView remoteImageView2 = this.ecBackground;
        C20660815mF c20660815mFLIZJ4 = this.productData.LIZJ();
        if (c20660815mFLIZJ4 != null && (eCUrlModelLIZ = c20660815mFLIZJ4.LIZ()) != null && (urlList3 = eCUrlModelLIZ.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3);
        } else {
            str2 = null;
        }
        FrescoHelper.bindImage(remoteImageView2, str2);
        RemoteImageView remoteImageView3 = this.ecPriceBackground;
        C20660815mF c20660815mFLIZJ5 = this.productData.LIZJ();
        if (c20660815mFLIZJ5 != null && (eCUrlModelLJ = c20660815mFLIZJ5.LJ()) != null && (urlList2 = eCUrlModelLJ.getUrlList()) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str3 = null;
        }
        FrescoHelper.bindImage(remoteImageView3, str3);
        RemoteImageView remoteImageView4 = this.ecAvatar;
        ECUrlModel eCUrlModelLJFF = this.productData.LJFF();
        if (eCUrlModelLJFF != null && (urlList = eCUrlModelLJFF.getUrlList()) != null) {
            str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str4 = null;
        }
        FrescoHelper.bindImage(remoteImageView4, str4);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C20660815mF c20660815mFLIZJ6 = this.productData.LIZJ();
        if (c20660815mFLIZJ6 != null && (numLJI = c20660815mFLIZJ6.LJI()) != null) {
            numLJI.intValue();
        }
        C20661315mK c20661315mKLJI = this.productData.LJI();
        long jLongValue3 = 0;
        if (c20661315mKLJI != null && (lLIZIZ = c20661315mKLJI.LIZIZ()) != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C20661315mK c20661315mKLJI2 = this.productData.LJI();
        if (c20661315mKLJI2 != null && (lLIZ = c20661315mKLJI2.LIZ()) != null) {
            jLongValue3 = lLIZ.longValue();
        }
        C20661315mK c20661315mKLJI3 = this.productData.LJI();
        if (c20661315mKLJI3 != null) {
            strLIZJ = c20661315mKLJI3.LIZJ();
        } else {
            strLIZJ = null;
        }
        TextView textView3 = this.ecPrice;
        if (textView3 != null) {
            String price = getPrice(jLongValue);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            textView3.setText(getPriceTextSpan(price, strLIZJ));
        }
        TextView textView4 = this.ecMarketPrice;
        if (textView4 != null) {
            textView4.setText(getContext().getString(R.string.__res_0x7f1118cf, getPrice(jLongValue3)));
        }
        TextView textView5 = this.ecMarketPrice;
        if (textView5 != null) {
            if (jLongValue3 > jLongValue) {
                i = 0;
            } else {
                i = 4;
            }
            textView5.setVisibility(i);
        }
        C20660615mD c20660615mD = this.productData;
        if (c20660615mD != null) {
            strLIZIZ = c20660615mD.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(strLIZIZ)) {
            LinearLayout linearLayout = this.ecBenefitDescLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView6 = this.ecBenefitDesc;
            if (textView6 != null) {
                C20660615mD c20660615mD2 = this.productData;
                if (c20660615mD2 != null) {
                    strLIZIZ2 = c20660615mD2.LIZIZ();
                }
                textView6.setText(strLIZIZ2);
            }
        } else {
            LinearLayout linearLayout2 = this.ecBenefitDescLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        DmtTextView dmtTextView3 = this.ecButton;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS50S0100000_13(this, 56));
        }
        ConstraintLayout constraintLayout = this.ecProductCardContainer;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS50S0100000_13(this, 57));
        }
        View view = this.ecClose;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 58));
        }
        ReportTextView reportTextView = this.ecReportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, this.schema, new ALambdaS844S0100000_13(this, 151));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        super.show();
        DialogLancet.injectIfEnable(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iShareShoppingDialog);
        C1254790ieI.LIZ(iShareShoppingDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0739);
        initView();
        initData();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        Intrinsics.checkNotNull(iShareShoppingDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iShareShoppingDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iShareShoppingDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IShareShoppingDialog iShareShoppingDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        } else {
            ModalEventMonitor.record(3, iShareShoppingDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iShareShoppingDialog);
        }
    }

    private final String getDateToString(long j) {
        String str = new SimpleDateFormat("MM.dd HH:mm", Locale.CHINA).format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getSavePrice(long j) {
        if (j > 999900) {
            String string = getContext().getString(R.string.__res_0x7f1118c5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return getPrice(j);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iShareShoppingDialog);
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
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        C20666415n9.LIZIZ(this.schema, this.type, this.command, C20666415n9.LIZ(null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dialog_type", ProfileManager.VERSION), TuplesKt.to("click_from", clickFrom))));
    }

    public final void repostECShareBack(String clickFrom) {
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        if (this.schema != null) {
            C1027220cjF.LIZIZ().getShareService().LJII(this.schema, this.type, this.command, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_from", clickFrom)), this.clipStr);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IShareShoppingDialog iShareShoppingDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_ExplosiveSubsidyChannelDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iShareShoppingDialog);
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

    public final void goToChannel(String str) {
        String rid;
        repostECShareBack(str);
        Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.putExtra("from_token", this.type);
        Schema schema = this.schema;
        if (schema != null) {
            rid = schema.getRid();
        } else {
            rid = null;
        }
        intent.putExtra("token_request_id", rid);
        String strLJIIJ = this.productData.LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        intent.setData(Uri.parse(strLJIIJ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
    }

    private final void checkIsTimeLimit(C20660615mD c20660615mD) {
        boolean zBooleanValue;
        Long lLIZLLL;
        List<String> urlList;
        C20660815mF c20660815mFLIZJ;
        C963820b4z c963820b4zLIZIZ;
        Boolean boolLIZ;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.g___res_0x7f0a334c);
        if (c20660615mD != null && (c20660815mFLIZJ = c20660615mD.LIZJ()) != null && (c963820b4zLIZIZ = c20660815mFLIZJ.LIZIZ()) != null && (boolLIZ = c963820b4zLIZIZ.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ArrayList<Tag> arrayListLJIILIIL = null;
        str = null;
        String str = null;
        if (zBooleanValue) {
            RemoteImageView remoteImageView = this.ecChannelBadgeBackground;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView2 = this.ecChannelBadgeBackground;
            ECUrlModel eCUrlModelLIZ = c20660615mD.LIZ();
            if (eCUrlModelLIZ != null && (urlList = eCUrlModelLIZ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
            FrescoHelper.bindImage(remoteImageView2, str);
            TextView textView = this.ecTime;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.ecTime;
            if (textView2 != null) {
                textView2.setText(getContext().getString(R.string.__res_0x7f1116cd));
            }
            C20660815mF c20660815mFLIZJ2 = c20660615mD.LIZJ();
            if (c20660815mFLIZJ2 != null && (lLIZLLL = c20660815mFLIZJ2.LIZLLL()) != null) {
                long jLongValue = lLIZLLL.longValue();
                TextView textView3 = this.ecTime;
                if (textView3 != null) {
                    textView3.setText(getContext().getString(R.string.__res_0x7f1118ca, getDateToString(jLongValue)));
                    return;
                }
                return;
            }
            return;
        }
        TextView textView4 = this.ecTime;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        RemoteImageView remoteImageView3 = this.ecChannelBadgeBackground;
        if (remoteImageView3 != null) {
            remoteImageView3.setVisibility(8);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        if (c20660615mD != null) {
            arrayListLJIILIIL = c20660615mD.LJIILIIL();
        }
        initUserBenefitLayout(arrayListLJIILIIL, linearLayout);
    }

    private final SpannableString getPriceTextSpan(String str, String str2) {
        String strSubstringAfter$default;
        String str3 = str;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            String strSubstring = str3.substring(0, iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str3, ".", (String) null, 2, (Object) null);
            str3 = strSubstring;
        } else {
            strSubstringAfter$default = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("¥");
        sb.append(str3);
        sb.append(strSubstringAfter$default);
        sb.append(str2);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f)), 0, 1, 17);
        int length = str3.length() + 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 19.0f)), 1, length, 17);
        int length2 = strSubstringAfter$default.length() + length;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f)), length, length2, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f)), length2, str2.length() + length2, 17);
        return spannableString;
    }

    private final void getSubHeadView(Context context, ViewGroup viewGroup) {
        List<String> listLJIIIIZZ;
        if (viewGroup == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 0.5f), (int) UIUtils.dip2Px(context, 8.0f));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 4.0f);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(context, 4.0f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 1.5f);
        C20660815mF c20660815mFLIZJ = this.productData.LIZJ();
        if (c20660815mFLIZJ != null && (listLJIIIIZZ = c20660815mFLIZJ.LJIIIIZZ()) != null) {
            int size = listLJIIIIZZ.size();
            for (int i = 0; i < size; i++) {
                String str = listLJIIIIZZ.get(i);
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    TextView textView = new TextView(context);
                    View view = new View(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                    textView.setText(listLJIIIIZZ.get(i));
                    textView.setTextSize(1, 12.0f);
                    textView.setTextColor(-1);
                    textView.setAlpha(0.6f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    view.setBackgroundColor(-1);
                    view.setAlpha(0.6f);
                    viewGroup.addView(textView);
                    if (i < CollectionsKt__CollectionsKt.getLastIndex(listLJIIIIZZ)) {
                        viewGroup.addView(view);
                    }
                }
            }
        }
    }

    private final void initUserBenefitLayout(ArrayList<Tag> arrayList, LinearLayout linearLayout) {
        if (arrayList != null) {
            Iterator<Tag> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Tag next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Tag tag = next;
                Integer numLIZIZ = tag.LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                    C1046003wF c1046003wF = new C1046003wF(UGFileUtilsKt.getContext());
                    String strLIZ = tag.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    TextView textView = c1046003wF.a;
                    if (textView != null) {
                        textView.setText(strLIZ);
                    }
                    if (i != 0) {
                        C1214150hak.LJI(c1046003wF, C047S.LIZ(4));
                    }
                    if (linearLayout != null) {
                        linearLayout.addView(c1046003wF);
                    }
                } else {
                    Integer numLIZIZ2 = tag.LIZIZ();
                    if (numLIZIZ2 != null && numLIZIZ2.intValue() == 2) {
                        DuxTextView duxTextView = new DuxTextView(UGFileUtilsKt.getContext(), null, 0);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        if (i != 0) {
                            layoutParams.leftMargin = C047S.LIZ(4);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                        duxTextView.setText(tag.LIZ());
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getResources(), R.color.__res_0x7f060753));
                        duxTextView.setBackgroundResource(R.drawable.__res_0x7f081150);
                        duxTextView.setLineHeight(C047S.LIZ(14));
                        duxTextView.setTextSize(1, 10.0f);
                        duxTextView.setPadding(C047S.LIZ(4), C047S.LIZ(2), C047S.LIZ(4), C047S.LIZ(2));
                        if (linearLayout != null) {
                            linearLayout.addView(duxTextView);
                        }
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplosiveSubsidyChannelDialog(Context context, Schema schema, String type, String tag, String command, C20660615mD productData, String clipStr) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(productData, "productData");
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.productData = productData;
        this.clipStr = clipStr;
    }
}
