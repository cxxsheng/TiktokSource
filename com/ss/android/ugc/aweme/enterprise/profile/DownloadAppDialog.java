package com.ss.android.ugc.aweme.enterprise.profile;

import X.C0GEF;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C19589311do;
import X.C2226908hE;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS76S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class DownloadAppDialog extends AppCompatDialog implements DownloadStatusChangeListener {
    public static final C0GEF Companion = new C0GEF();
    public final C19589311do appInfo;
    public int downloadStatus;
    public final String downloadUrl;
    public final HashMap<String, String> extraParams;

    @JvmStatic
    public static final void openDownLoadAppDialog(Context context, String str, String str2, HashMap<String, String> map) {
        Companion.getClass();
        C0GEF.LIZ(context, str, str2, map);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }

    private final int getToken() {
        return findViewById(R.id.hs6).hashCode();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        TTDownloader.inst(getContext()).unbind(this.downloadUrl, getToken());
    }

    public final long getAdId() {
        try {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            return Long.parseLong(curUserId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.pr.dow59", "gadid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 1L;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.getAttributes().gravity = 80;
        }
        setCanceledOnTouchOutside(true);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.extraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_dialog_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "show", "()V", "0");
    }

    private final String getDownloadImmediatelyText() {
        int iIntValue;
        Integer numLJIIIIZZ = this.appInfo.LJIIIIZZ();
        if (numLJIIIIZZ != null) {
            iIntValue = numLJIIIIZZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtilKt.getString(R.string.__res_0x7f112b9c));
            String str = String.format(ResUtilKt.getString(R.string.__res_0x7f112b9e), Arrays.copyOf(new Object[]{getSizeInUnitOfM(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return ResUtilKt.getString(R.string.__res_0x7f112b9c);
    }

    private final void initDownloadButton() {
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setAdId(getAdId());
        builder.setDownloadUrl(this.downloadUrl);
        builder.setPackageName(this.appInfo.LJFF());
        builder.setAppName(this.appInfo.LIZ());
        builder.setAppIcon(this.appInfo.LJ());
        builder.setVersionName(this.appInfo.LJIIIZ());
        builder.setIsAd(false);
        builder.setCallScene(3);
        builder.setBizLineType(BizLineType.AD);
        TTDownloader.inst(getContext()).bind(getToken(), this, builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hr__res_0x7f0a361d), new ACListenerS76S0100000_39(this, 17));
    }

    public final void mobOnclick() {
        int i = this.downloadStatus;
        if (i != 0) {
            if (i != 4) {
                if (i == 5) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.extraParams);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_dialog_open_immediately_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "mobOnclick", "()V", "0");
                    return;
                }
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) this.extraParams);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_dialog_install_immediately_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "mobOnclick", "()V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam((HashMap<? extends String, ? extends String>) this.extraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_dialog_download_immediately_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "mobOnclick", "()V", "0");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onIdle() {
        this.downloadStatus = 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.extraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_dialog_download_immediately_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "onIdle", "()V", "0");
        findViewById(R.id.hsf).setVisibility(8);
        findViewById(R.id.hta).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.hs6);
        textView.setText(getDownloadImmediatelyText());
        textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
    }

    private final void initView() {
        String string;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(this.appInfo.LJ(), CollectionsKt__CollectionsKt.mutableListOf(this.appInfo.LJ())));
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.hsy));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.hsz)).setText(this.appInfo.LIZ());
        ((TextView) findViewById(R.id.hs5)).setText(this.appInfo.LIZLLL());
        ((TextView) findViewById(R.id.hs1)).setText(this.appInfo.LJIIIZ());
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.hs0);
        dmtTextView.setText(ResUtilKt.getString(R.string.__res_0x7f112b7a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, this, 465));
        DmtTextView dmtTextView2 = (DmtTextView) findViewById(R.id.hsg);
        dmtTextView2.setText(ResUtilKt.getString(R.string.__res_0x7f112bd4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS16S0200000_2(dmtTextView2, this, 466));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hr__res_0x7f0a361f), new ACListenerS40S0100000_2(this, 1981));
        DmtTextView dmtTextView3 = (DmtTextView) findViewById(R.id.hs4);
        String strLIZIZ = this.appInfo.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            string = this.appInfo.LIZIZ();
        } else {
            string = ResUtilKt.getString(R.string.__res_0x7f112b9b);
        }
        dmtTextView3.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, new ACListenerS16S0200000_2(dmtTextView3, this, 467));
        initDownloadButton();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0fac);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        this.downloadStatus = 2;
        findViewById(R.id.hsf).setVisibility(8);
        findViewById(R.id.hta).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.hs6);
        textView.setText(ResUtilKt.getString(R.string.__res_0x7f112bda));
        textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_enterprise_profile_DownloadAppDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    private final String getSizeInUnitOfM(int i) {
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(i / 1048576.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(str, "0", false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            String strSubstring = str.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        this.downloadStatus = 4;
        TrackerAttributionWrapper.LIZLLL("e_profile_download_dialog_install_immediately_show", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "onDownloadFinished", "(Lcom/ss/android/download/api/model/DownloadShortInfo;)V", "0");
        TrackerAttributionWrapper.LIZLLL("e_profile_download_dialog_download_finish", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "onDownloadFinished", "(Lcom/ss/android/download/api/model/DownloadShortInfo;)V", "0");
        findViewById(R.id.hsf).setVisibility(8);
        findViewById(R.id.hta).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.hs6);
        textView.setText(ResUtilKt.getString(R.string.__res_0x7f112bbc));
        textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onInstalled(DownloadShortInfo downloadShortInfo) {
        this.downloadStatus = 5;
        TrackerAttributionWrapper.LIZLLL("e_profile_download_dialog_open_immediately_show", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "onInstalled", "(Lcom/ss/android/download/api/model/DownloadShortInfo;)V", "0");
        TrackerAttributionWrapper.LIZLLL("e_profile_download_dialog_install_finish", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog", "onInstalled", "(Lcom/ss/android/download/api/model/DownloadShortInfo;)V", "0");
        findViewById(R.id.hsf).setVisibility(8);
        findViewById(R.id.hta).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.hs6);
        textView.setText(ResUtilKt.getString(R.string.__res_0x7f112bc7));
        textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.downloadStatus = 3;
        findViewById(R.id.hsf).setVisibility(0);
        ((ProgressBar) findViewById(R.id.hsf)).setProgress(i);
        findViewById(R.id.hta).setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.hs6);
        String str = String.format(ResUtilKt.getString(R.string.__res_0x7f112b9d), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        textView.setTextColor(ResUtilKt.getColor(R.color.TextReverse3));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        this.downloadStatus = 1;
        findViewById(R.id.hsf).setVisibility(0);
        ((ProgressBar) findViewById(R.id.hsf)).setProgress(i);
        findViewById(R.id.hta).setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.hs6);
        textView.setText(ResUtilKt.getString(R.string.__res_0x7f112b96));
        textView.setTextColor(ResUtilKt.getColor(R.color.TextReverse3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadAppDialog(C19589311do appInfo, String downloadUrl, Context context, HashMap<String, String> map) {
        super(context, R.style.__res_0x7f120771);
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        this.appInfo = appInfo;
        this.downloadUrl = downloadUrl;
        this.extraParams = map;
    }
}
