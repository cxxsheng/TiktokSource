package com.bytedance.android.shopping.store.home.view;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C601300NbR;
import X.C601310NbS;
import X.C601330NbU;
import X.C617710O4o;
import X.C617720O4p;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.dialog.BtmDialogUtils;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.store.home.entity.ToolType;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopToolDialog extends BottomSheetDialog {
    public static final C617720O4p Companion = new Object() { // from class: X.0O4p
    };
    public final C601310NbS couponData;
    public final List<C617710O4o> entryList;
    public ViewGroup lynxContainer;
    public final ECStoreViewModel viewModel;

    public final C601310NbS getCouponData() {
        return this.couponData;
    }

    public final ECStoreViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        BtmDialogUtils.INSTANCE.dismiss(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        BtmDialogUtils.INSTANCE.show(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    private final int getDp(int i) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (int) (i * PluginResourcesKt.pluginContext(context, true).getResources().getDisplayMetrics().density);
    }

    private final void setTransparentStatusBar(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | OpenOptimizeTakePhotoMaxH.OPTION_H);
        window.setStatusBarColor(0);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_shopping_store_home_view_ECShopToolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    private final View createActionView(C617710O4o c617710O4o) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        Configuration configuration = new Configuration(linearLayout.getContext().getResources().getConfiguration());
        configuration.uiMode = 16 | (configuration.uiMode & (-49));
        ImageView imageView = new ImageView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(linearLayout.getContext(), configuration));
        imageView.setImageResource(c617710O4o.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(getDp(48), getDp(48)));
        linearLayout.addView(imageView);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextView textView = new TextView(PluginResourcesKt.pluginContext(context, true));
        textView.setText(c617710O4o.LIZLLL);
        textView.setTextSize(11.0f);
        textView.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = getDp(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginContext(context2, true).getResources(), R.color.__res_0x7f061677));
        linearLayout.addView(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(c617710O4o, this, 165));
        return linearLayout;
    }

    private final void initLynxCard(C601310NbS c601310NbS) {
        String str;
        String str2 = c601310NbS.LIZIZ;
        if (str2 != null && str2.length() != 0 && (str = c601310NbS.LIZ) != null && str.length() != 0 && !Intrinsics.areEqual(c601310NbS.LIZIZ, "\"null\"")) {
            ViewGroup viewGroup = this.lynxContainer;
            if (viewGroup == null) {
                return;
            }
            final ECLynxCard eCLynxCard = new ECLynxCard();
            viewGroup.setVisibility(0);
            Map<String, Object> tabMetaInfo = this.viewModel.f.getTabMetaInfo(null, null);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("coupon_data", c601310NbS.LIZIZ);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str3 = c601310NbS.LIZ;
            Intrinsics.checkNotNull(str3);
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, str3, viewGroup);
            builder.timeoutThreshold(2000L);
            builder.initData(ECHybridGsonUtilKt.toJSONString(jsonObject));
            builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0MzR
                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRealSuccess() {
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onDestroy() {
                    IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onFirstScreen() {
                    IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadStart() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRuntimeReady() {
                    IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadSuccess() {
                    ECLynxCard eCLynxCard2 = eCLynxCard;
                    if (eCLynxCard2 != null) {
                        ECLynxCard.LJII(eCLynxCard2, true, "", "", true, false, false, 0, false, ReportExperiment.MASK_REPORT);
                    }
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void createViewDuration(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onCreateKitViewEnd(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onPreCreateView(boolean z) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onReceivedError(LynxServiceError lynxServiceError) {
                    IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void useCache(String str4) {
                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str4);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str4) {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str4);
                }
            });
            builder.sceneID(this.viewModel.D4);
            builder.ecGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("meta_info", MapsKt__MapsKt.toMap(tabMetaInfo))));
            eCLynxCard.load(builder.build());
            return;
        }
        ViewGroup viewGroup2 = this.lynxContainer;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmDialogUtils.INSTANCE.registerPage(this, "a1.b6269");
        Window window = getWindow();
        if (window != null) {
            setTransparentStatusBar(window);
        }
        View viewFindViewById = findViewById(R.id.g3h);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 917));
        }
        this.lynxContainer = (ViewGroup) findViewById(R.id.g3c);
        initLynxCard(this.couponData);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.g3d);
        int i = 0;
        for (Object obj : this.entryList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C617710O4o c617710O4o = (C617710O4o) obj;
            if (viewGroup != null) {
                viewGroup.addView(createActionView(c617710O4o));
            }
            onShowToolEntrance(viewGroup, c617710O4o);
            if (i != CollectionsKt__CollectionsKt.getLastIndex(this.entryList) && viewGroup != null) {
                Space space = new Space(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getDp(0), getDp(0));
                layoutParams.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, layoutParams);
                viewGroup.addView(space);
            }
            i = i2;
        }
    }

    private final void onShowToolEntrance(View view, C617710O4o c617710O4o) {
        ToolType toolType;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1.b6269.c25145.d289907", pageFinderVia);
        ArrayList arrayList = new ArrayList(mapCreateReportParams.size());
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
        }
        Map<String, String> map = MapsKt__MapsKt.toMap(arrayList);
        ECStoreViewModel eCStoreViewModel = this.viewModel;
        Pair<String, String>[] pairArr = new Pair[1];
        C601330NbU c601330NbU = ToolType.Companion;
        int i = c617710O4o.LJ;
        c601330NbU.getClass();
        ToolType[] toolTypeArrValues = ToolType.values();
        int length = toolTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                toolType = toolTypeArrValues[i2];
                if (toolType.getType() == i) {
                    break;
                } else {
                    i2++;
                }
            } else {
                toolType = ToolType.UNKNOWN;
                break;
            }
        }
        pairArr[0] = TuplesKt.to("entry_name", C601300NbR.LIZ(toolType));
        eCStoreViewModel.doEventAction("shop_tools_panel_entrance_show", map, pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopToolDialog(Context context, ECStoreViewModel viewModel, C601310NbS couponData, List<C617710O4o> entryList) {
        super(context, R.style.__res_0x7f120595);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(couponData, "couponData");
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        this.viewModel = viewModel;
        this.couponData = couponData;
        this.entryList = entryList;
        setContentView(R.layout.__res_0x7f0d0e42);
        setCancelable(true);
    }
}
