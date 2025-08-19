package com.ss.android.ugc.aweme.dsp.guide;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C21415518kg;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1349780l7V;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LeadToMyMusicGuideDialog extends BottomSheetDialog {
    public InterfaceC1349780l7V callback;
    public final DspParam dspParam;
    public String enterFrom;
    public boolean isFromDigg;
    public TextView mCancelButton;
    public FrameLayout mCloseButton;
    public CompleteMethod mCompleteMethod;
    public TextView mConfirmButton;
    public TextView mGuideDesc;
    public TextView mGuideTitle;
    public boolean mIsGoToDsp;
    public final DspTutorialType mTutorialType;
    public final String secUserId;
    public final boolean useMiniLuna;
    public final String userId;
    public final String userName;

    public final void goToDsp() {
        TabInfo tabInfo;
        if (this.useMiniLuna) {
            tabInfo = TabInfo.DSP_MY_COLLECTION;
        } else {
            tabInfo = null;
        }
        DspHelper dspHelper = new DspHelper();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dspHelper.LIZLLL(context, this.userId, this.secUserId, this.userName, tabInfo, null, this.dspParam, this.useMiniLuna, null, MediaResourceType.TRACK, null);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d243f);
        String str = this.enterFrom;
        if (str == null) {
            str = "";
        }
        DspTutorialType tutorialType = this.mTutorialType;
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String strName = tutorialType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("tutorial_type", lowerCase);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tutorial_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "logTutorialShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/guider/DspTutorialType;)V", "0");
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initView() {
        TextView textView;
        this.mCancelButton = (TextView) findViewById(R.id.epr);
        this.mConfirmButton = (TextView) findViewById(R.id.epq);
        this.mGuideTitle = (TextView) findViewById(R.id.epv);
        this.mGuideDesc = (TextView) findViewById(R.id.ept);
        this.mCloseButton = (FrameLayout) findViewById(R.id.eps);
        if (this.isFromDigg && (textView = this.mGuideDesc) != null) {
            textView.setText(R.string.__res_0x7f111a48);
        }
        TextView textView2 = this.mCancelButton;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1924));
        }
        FrameLayout frameLayout = this.mCloseButton;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1925));
        }
        ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
        C21415518kg.LIZ.getClass();
        if (C21415518kg.LIZ().LIZIZ() == 2) {
            TextView textView3 = this.mGuideTitle;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f111c50);
            }
            TextView textView4 = this.mGuideDesc;
            if (textView4 != null) {
                textView4.setText(R.string.__res_0x7f111c4f);
            }
            TextView textView5 = this.mCancelButton;
            if (textView5 != null) {
                textView5.setText(R.string.__res_0x7f111b3d);
            }
            TextView textView6 = this.mConfirmButton;
            if (textView6 != null) {
                textView6.setText(R.string.__res_0x7f111c4e);
            }
            TextView textView7 = this.mConfirmButton;
            if (textView7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS16S0200000_2(this, iSettingServiceLIZ, 446));
                return;
            }
            return;
        }
        TextView textView8 = this.mConfirmButton;
        if (textView8 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 1926));
    }

    public final LeadToMyMusicGuideDialog isGoToDsp(boolean z) {
        this.mIsGoToDsp = z;
        return this;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 8));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_LeadToMyMusicGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeadToMyMusicGuideDialog(Context context, String str, String str2, String str3, DspParam dspParam, InterfaceC1349780l7V interfaceC1349780l7V, String str4, boolean z, boolean z2) {
        DspTutorialType dspTutorialType;
        super(context, R.style.__res_0x7f1206ef);
        Intrinsics.checkNotNullParameter(context, "context");
        this.userId = str;
        this.secUserId = str2;
        this.userName = str3;
        this.dspParam = dspParam;
        this.enterFrom = str4;
        this.isFromDigg = z;
        this.useMiniLuna = z2;
        this.mCompleteMethod = CompleteMethod.OTHERS;
        C21415518kg.LIZ.getClass();
        if (C21415518kg.LIZ().LIZIZ() == 2) {
            dspTutorialType = DspTutorialType.OPEN_AND_TO_MY_MUSIC;
        } else {
            dspTutorialType = DspTutorialType.TO_MY_MUSIC;
        }
        this.mTutorialType = dspTutorialType;
        this.mIsGoToDsp = true;
    }
}
