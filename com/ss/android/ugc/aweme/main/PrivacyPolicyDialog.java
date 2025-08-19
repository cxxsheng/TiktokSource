package com.ss.android.ugc.aweme.main;

import X.AbstractC1417180msD;
import X.C1105310elC;
import X.C1221690hmu;
import X.C1245740iPh;
import X.C1254790ieI;
import X.C1255790ifu;
import X.C1259390ili;
import X.C1261570ipE;
import X.C1690670tzK;
import X.C1865307Ce;
import X.C1865690yXc;
import X.C1CYZ;
import X.C20209013vZ;
import X.C2250281Cvf;
import X.C2252401Cz5;
import X.C2252411Cz6;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C997103oM;
import Y.ACListenerS84S0100000_48;
import Y.AObjectS138S0000000_48;
import Y.AObjectS45S1000000_48;
import Y.AObjectS50S0000000_48;
import Y.ARunnableS384S0100000_48;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonkit.Timon;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.PrivacyFeedDescFlashOpt;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.main.experiment.PrivacyDialogStyleExperimentLite;
import com.ss.android.ugc.aweme.main.privacydialog.PrivacyPolicyApi;
import com.ss.android.ugc.aweme.main.privacydialog.service.DefaultPrivacyDialogUIService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class PrivacyPolicyDialog extends Dialog {
    public static boolean isHotsoon = ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(1))).booleanValue();
    public static boolean ishubbel = ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(2))).booleanValue();
    public TextView cancelTv;
    public IComplianceBusinessService complianceBusinessService;
    public TextView confirmTv;
    public TextView content;
    public LinearLayout contentLayout;
    public TextView exitTv;
    public TextView guestTipsTv;
    public Boolean isDetainment;
    public String mActionEnterFrom;
    public final Activity mActivity;
    public FeedPanelStateViewModel mFeedPanelStateViewModel;
    public Handler mHandler;
    public boolean mPausedByMe;
    public boolean mShouldPausePlayerSelf;
    public TextView title;
    public TextView tvSubTitle;
    public TextView useBasicModeTv;

    public void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$6() {
        this.confirmTv.performClick();
    }

    private int createContentView() {
        if (PrivacyDialogStyleExperimentLite.LIZIZ()) {
            return R.layout.__res_0x7f0d0ba4;
        }
        return R.layout.__res_0x7f0d0ba1;
    }

    private Pair<String, AbstractC1417180msD> getSubTitleSecondProtocol() {
        return DefaultPrivacyDialogUIService.LIZ().getSubTitleSecondProtocol(getContext(), this.mActivity);
    }

    private void initSubTitleAndContent() {
        initSubTitle();
        initContent();
        resetDialogHeightIfNeed();
    }

    private boolean needThreeButtonByExperiment() {
        return PrivacyDialogBusinessService.LIZJ().enableThreeButton();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
    }

    private void exitApp() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.pri6", "exiapp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$tryPausePlayer$13() {
        if (!isShowing()) {
            return;
        }
        if (C1690670tzK.LJII().isPlaying()) {
            C1690670tzK.LJII().LJIIIZ();
            this.mPausedByMe = true;
        } else {
            tryPausePlayer();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setDimAmount(0.5f);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        EventBusWrapper.unregister(this);
        if (this.mPausedByMe && !ComplianceServiceProvider.businessService().isGuestMode()) {
            C1690670tzK.LJII().resumePlay();
            this.mPausedByMe = false;
        }
        FeedPanelStateViewModel feedPanelStateViewModel = this.mFeedPanelStateViewModel;
        if (feedPanelStateViewModel != null) {
            feedPanelStateViewModel.getPrivacyPolicyDialogShowing().setValue(Boolean.FALSE);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        boolean zIsFastbotRun = LocalTest.get().isFastbotRun(getContext());
        C1221690hmu.LIZ.getClass();
        if (zIsFastbotRun) {
            this.confirmTv.performClick();
        }
        C997103oM.LIZ.LJIIZILJ = System.currentTimeMillis();
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).onPrivacyDialogShow();
    }

    public void tryPausePlayer() {
        if (C1690670tzK.LJII().isPlaying()) {
            C1690670tzK.LJII().LJIIIZ();
            this.mPausedByMe = true;
        } else {
            this.mHandler.postDelayed(new ARunnableS384S0100000_48(this, 0), 1000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Integer] */
    private List<Integer> getPrivacyVids() {
        ArrayList arrayList = new ArrayList();
        if (PrivacyDialogStyleExperimentLite.LIZ() != null) {
            arrayList.add(PrivacyDialogStyleExperimentLite.LIZ());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Integer.valueOf(ABManager.getInstance().getIntValue(true, "privacy_dialog_show_ahead_v3", ClientExpManager.privacy_dialog_show_ahead_v3()) + 8730261);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        if (callScope.getCallResult().value != 0) {
            arrayList.add(PrivacyDialogStyleExperimentLite.LIZ());
        }
        return arrayList;
    }

    private void initContent() {
        String string = getContext().getString(R.string.__res_0x7f11b5f8);
        String privacyContent = DefaultPrivacyDialogUIService.LIZ().getPrivacyContent(getContext(), string);
        DefaultHomepageCommonFlavorService.LJIILIIL().LJ(privacyContent);
        SpannableString spannableString = new SpannableString(privacyContent);
        int iIndexOf = privacyContent.indexOf(string);
        int length = string.length() + iIndexOf;
        if (iIndexOf != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf, length, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2252401Cz5(this.mActivity), iIndexOf, length, 33);
        }
        this.content.setMovementMethod(LinkMovementMethod.getInstance());
        this.content.setText(spannableString);
    }

    private void initViewByExperiment() {
        this.title = (TextView) findViewById(R.id.title);
        this.content = (TextView) findViewById(R.id.content);
        this.tvSubTitle = (TextView) findViewById(R.id.uvg);
        this.contentLayout = (LinearLayout) findViewById(R.id.content_layout);
        findViewById(R.id.uol).setVisibility(0);
        this.confirmTv = (TextView) findViewById(R.id.ew1);
        this.cancelTv = (TextView) findViewById(R.id._1uh_res_0x7f0ab4fc);
        TextView textView = (TextView) findViewById(R.id.ka1);
        this.guestTipsTv = textView;
        textView.setVisibility(8);
        this.exitTv = (TextView) findViewById(R.id._1_g_res_0x7f0ab77b);
        this.useBasicModeTv = (TextView) findViewById(R.id._3ii_res_0x7f0abfaf);
    }

    private void initSubTitle() {
        String string = getContext().getString(R.string.__res_0x7f11b605);
        Pair<String, AbstractC1417180msD> subTitleSecondProtocol = getSubTitleSecondProtocol();
        String str = (String) subTitleSecondProtocol.first;
        String privacySubtitle = DefaultPrivacyDialogUIService.LIZ().getPrivacySubtitle(getContext(), string, str);
        SpannableString spannableString = new SpannableString(privacySubtitle);
        int iIndexOf = privacySubtitle.indexOf(string);
        int length = string.length() + iIndexOf;
        int iIndexOf2 = privacySubtitle.indexOf(str);
        int length2 = str.length() + iIndexOf2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2252411Cz6(this.mActivity), iIndexOf, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0601f4)), iIndexOf2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, subTitleSecondProtocol.second, iIndexOf2, length2, 33);
        this.tvSubTitle.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvSubTitle.setText(spannableString);
    }

    private void resetDialogHeightIfNeed() {
        View viewFindViewById;
        View viewFindViewById2;
        try {
            int screenHeight = UIUtils.getScreenHeight(this.mActivity);
            if (screenHeight <= 0) {
                return;
            }
            AhaUtil.LIZIZ();
            if (screenHeight < C1865690yXc.LIZ(550.0f)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.contentLayout.getLayoutParams();
                AhaUtil.LIZIZ();
                layoutParams.height = C1865690yXc.LIZ(200.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentLayout, layoutParams);
                if (PrivacyDialogStyleExperimentLite.LIZIZ()) {
                    viewFindViewById2 = findViewById(R.id.f3n);
                } else {
                    viewFindViewById2 = findViewById(R.id.f3m);
                }
                LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                AhaUtil.LIZIZ();
                int iLIZ = C1865690yXc.LIZ(6.0f);
                layoutParams2.setMargins(iLIZ, iLIZ, iLIZ, iLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                return;
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.contentLayout.getLayoutParams();
            if (this.isDetainment.booleanValue()) {
                layoutParams3.height = -2;
            } else {
                AhaUtil.LIZIZ();
                layoutParams3.height = C1865690yXc.LIZ(326.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentLayout, layoutParams3);
            if (PrivacyDialogStyleExperimentLite.LIZIZ()) {
                viewFindViewById = findViewById(R.id.f3n);
            } else {
                viewFindViewById = findViewById(R.id.f3m);
            }
            LinearLayout linearLayout2 = (LinearLayout) viewFindViewById;
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
            AhaUtil.LIZIZ();
            int iLIZ2 = C1865690yXc.LIZ(56.0f);
            layoutParams4.setMargins(iLIZ2, iLIZ2, iLIZ2, iLIZ2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.pri6", "res6diheifnee", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e4, code lost:
    
        if (r2.startsWith("huawei_568863") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        if (r2.startsWith("xiaomi_568863") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f4, code lost:
    
        if (r2.startsWith("baidu_568863") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fc, code lost:
    
        if (r2.startsWith("huawei_561124") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0104, code lost:
    
        if (r2.startsWith("oppo_561124") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010c, code lost:
    
        if (r2.startsWith("icon_561124") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0114, code lost:
    
        if (r2.startsWith("xiaomi_561124") != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
    
        if (isBaiduChannel(r2) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0120, code lost:
    
        if (needThreeButtonByExperiment() == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showDetainment() {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.showDetainment():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDetainment$11(View view) {
        exitApp();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PrivacyPolicyDialog privacyPolicyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialog, false);
        }
        privacyPolicyDialog.com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PrivacyPolicyDialog privacyPolicyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialog, true);
        }
        privacyPolicyDialog.com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PrivacyPolicyDialog privacyPolicyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialog, false);
        }
        privacyPolicyDialog.com_ss_android_ugc_aweme_main_PrivacyPolicyDialog__onStop$___twin___();
    }

    private boolean isBaiduChannel(final String str) {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1CzF
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrivacyPolicyDialog.lambda$isBaiduChannel$18(str, (CallScope) obj);
            }
        })).booleanValue();
    }

    public static /* synthetic */ Boolean lambda$isBaiduChannel$14(String str) {
        return Boolean.valueOf(str.startsWith("bd_"));
    }

    public static /* synthetic */ Boolean lambda$isBaiduChannel$15(String str) {
        return Boolean.valueOf(str.startsWith("bd_"));
    }

    public static /* synthetic */ Boolean lambda$isBaiduChannel$16(String str) {
        return Boolean.valueOf(str.contains("dyss-and-bqt-cs-jm-rlx-tt-01"));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDetainment$10(View view) {
        C1105310elC.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.8
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, 1005, this.mActionEnterFrom, getPrivacyVids());
        ComplianceServiceProvider.businessService().openGuestMode("enter_from_privacy_dialog_refuse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDetainment$12(View view) {
        C1105310elC.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.9
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, 1005, this.mActionEnterFrom, getPrivacyVids());
        ComplianceServiceProvider.businessService().openGuestMode("enter_from_privacy_dialog_refuse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDetainment$9(View view) {
        C1105310elC.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.7
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, 1005, this.mActionEnterFrom, getPrivacyVids());
        dismiss();
        exitApp();
    }

    public static /* synthetic */ CallResult lambda$static$2(CallScope callScope) {
        callScope.on(3, new AObjectS50S0000000_48(3));
        return callScope.onDefault(new AObjectS50S0000000_48(4));
    }

    public static /* synthetic */ CallResult lambda$static$5(CallScope callScope) {
        callScope.on(6, new AObjectS50S0000000_48(5));
        return callScope.onDefault(new AObjectS50S0000000_48(7));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRejectable1$8(View view) {
        PrivacyPolicyApi privacyPolicyApi = C1105310elC.LIZ;
        C1105310elC.LIZ(2, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.5
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, this.mActionEnterFrom);
        C1105310elC.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.6
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, 1002, this.mActionEnterFrom, getPrivacyVids());
        this.isDetainment = Boolean.TRUE;
        showDetainment();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onOpenGuestModeEvent(C2250281Cvf c2250281Cvf) {
        C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", false);
        C1255790ifu.LIZ();
        Timon.LJ();
        ((MainTabPreferences) HomeSpManager.getSP(this.mActivity, MainTabPreferences.class)).setShouldShowPrivacyPolicyDialog(false);
        AppLog.setEnableEventInTouristMode(ComplianceBusinessServiceImpl.LIZ().openAppLogInBasicMode());
        AppLog.setTouristMode(true);
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).initStatisticLogger();
        SecApiImpl.LIZ().setParams();
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_PrivacyPolicyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(createContentView());
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        EventBusWrapper.register(this);
        initViewByExperiment();
        showRejectable1(false);
        if (C1255790ifu.LIZ.getBoolean("disable_privacy_dialog", false)) {
            TimonTransmit.android_view_View_post(this.confirmTv, new ARunnableS384S0100000_48(this, 1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.confirmTv, new ACListenerS84S0100000_48(this, 21));
        C1105310elC.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.4
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, 1000, this.mActionEnterFrom, getPrivacyVids());
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PrivacyPolicyDialog_onCreate_mHandler");
        this.mHandler = transmitHandler;
        FeedPanelStateViewModel feedPanelStateViewModel = this.mFeedPanelStateViewModel;
        if (feedPanelStateViewModel != null) {
            feedPanelStateViewModel.getPrivacyPolicyDialogShowing().setValue(Boolean.TRUE);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (this.mShouldPausePlayerSelf) {
                tryPausePlayer();
            }
            resetDialogHeightIfNeed();
        } else if (AppMonitor.INSTANCE.getCurrentActivity() != null) {
            PrivacyPolicyApi privacyPolicyApi = C1105310elC.LIZ;
            C1105310elC.LIZ(4, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }, "");
        }
        if (JXNewUserFirstLaunchOptAB.LIZIZ()) {
            IPadUIService.Companion companion = IPadUIService.LIZ;
            if (!companion.getInstance().isPad() && !companion.getInstance().isFold()) {
                MLVideoChannelImpl.LJJIL().LJIIJ();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$7(View view) {
        int i;
        if (this.mActivity == null) {
            return;
        }
        PrivacyFeedDescFlashOpt.LIZ = true;
        C20209013vZ.LIZ = System.currentTimeMillis();
        C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", false);
        Timon.LJ();
        C1255790ifu.LIZ();
        ((MainTabPreferences) HomeSpManager.getSP(this.mActivity, MainTabPreferences.class)).setShouldShowPrivacyPolicyDialog(false);
        CommonFeedServiceImpl.LJJJ().exitGuestMode();
        dismiss();
        ProfileServiceImpl.LIZ().userConfirmPrivacyDialog();
        C997103oM.LIZ.LJIJ = System.currentTimeMillis();
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).actionAfterAgreePrivacyPolicy(getContext());
        AppLog.onResume(this.mActivity);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.PrivacyPolicyDialog", "com.ss.android.ugc.aweme.main.PrivacyPolicyDialog", "lambda$onCreate$7", "(Landroid/view/View;)V", "0");
        PrivacyPolicyApi privacyPolicyApi = C1105310elC.LIZ;
        C1105310elC.LIZ(1, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, this.mActionEnterFrom);
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        TextView textView = this.tvSubTitle;
        if (textView != null && textView.getVisibility() == 0) {
            i = 1001;
        } else {
            i = 1004;
        }
        C1105310elC.LIZIZ(bDNetworkTagContextProviderAdapter, i, this.mActionEnterFrom, getPrivacyVids());
        C1CYZ.LIZIZ.LIZLLL();
    }

    public void showRejectable1(boolean z) {
        if (z) {
            this.content.setGravity(8388611);
            initContent();
            this.confirmTv.setText(getContext().getString(R.string.__res_0x7f113a67));
            this.cancelTv.setText(getContext().getString(R.string.__res_0x7f11256f));
            this.title.setText(getContext().getString(R.string.__res_0x7f11b604));
            this.guestTipsTv.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.contentLayout.getLayoutParams();
            AhaUtil.LIZIZ();
            layoutParams.height = C1865690yXc.LIZ(326.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentLayout, layoutParams);
            this.cancelTv.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.exitTv, null);
            this.exitTv.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.useBasicModeTv, null);
            this.useBasicModeTv.setVisibility(8);
        }
        this.isDetainment = Boolean.FALSE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.cancelTv, new ACListenerS84S0100000_48(this, 22));
        this.tvSubTitle.setVisibility(0);
        initSubTitleAndContent();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrivacyPolicyDialog(Activity activity, boolean z) {
        int i;
        if (ishubbel) {
            i = R.style.__res_0x7f120861;
        } else {
            i = R.style.__res_0x7f120860;
        }
        super(activity, i);
        this.mPausedByMe = false;
        this.mActionEnterFrom = "homepage_hot";
        this.isDetainment = Boolean.FALSE;
        this.complianceBusinessService = ComplianceBusinessServiceImpl.LIZ();
        this.mActivity = activity;
        this.mShouldPausePlayerSelf = z;
        if (activity instanceof FragmentActivity) {
            this.mFeedPanelStateViewModel = (FeedPanelStateViewModel) ViewModelProviders.of((FragmentActivity) activity).get(FeedPanelStateViewModel.class);
        }
    }

    public static /* synthetic */ CallResult lambda$isBaiduChannel$18(String str, CallScope callScope) {
        callScope.on(5, new AObjectS45S1000000_48(str, 0));
        callScope.on(4, new AObjectS45S1000000_48(str, 1));
        callScope.on(6, new AObjectS45S1000000_48(str, 2));
        return callScope.onDefault(new AObjectS50S0000000_48(6));
    }

    public static boolean shouldShow(IESSettingsProxy iESSettingsProxy, Context context) {
        boolean shouldShowPrivacyPolicyDialog = ((MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true);
        if (shouldShowPrivacyPolicyDialog && C1259390ili.LIZ()) {
            C1245740iPh.LIZ().LJIIJJI("app_agreement_scene", false);
            C1255790ifu.LIZ();
            ((MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class)).setShouldShowPrivacyPolicyDialog(false);
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).actionAfterAgreePrivacyPolicy(context);
            AppLog.onResume(context);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("secret_notify_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.main.PrivacyPolicyDialog", "com.ss.android.ugc.aweme.main.PrivacyPolicyDialog", "shouldShow", "(Lcom/ss/android/ugc/aweme/global/config/settings/pojo/IESSettingsProxy;Landroid/content/Context;)Z", ProfileManager.VERSION);
            PrivacyPolicyApi privacyPolicyApi = C1105310elC.LIZ;
            C1105310elC.LIZ(1, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.main.PrivacyPolicyDialog.12
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }, "homepage_hot");
            return false;
        }
        return shouldShowPrivacyPolicyDialog;
    }
}
