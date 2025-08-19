package com.ss.android.ugc.aweme.compliance.business.guestmode.ui;

import X.AbstractC1414005Yp;
import X.C0XNL;
import X.C1105290elA;
import X.C1261570ipE;
import X.C1413905Yo;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.api.GuestModeApi;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class ExitGuestModeDialog extends Dialog {
    public static final C1413905Yo Companion = new Object() { // from class: X.05Yo
    };

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void setNavigationBarAndStatusBarTranslucent() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 201326592);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 1792);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setStatusBarColor(0);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window6, 0);
        }
        Window window7 = getWindow();
        if (window7 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window7)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1536);
        }
    }

    private final void initSubTitle() {
        TextView textView = (TextView) findViewById(R.id.content);
        String string = getContext().getString(R.string.__res_0x7f11b605);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getContext().getString(R.string.__res_0x7f11b5f8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getContext().getString(R.string.__res_0x7f112c66, string, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        SpannableString spannableString = new SpannableString(string3);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string3, string, 0, false, 6, (Object) null);
        int length = string.length() + iIndexOf$default;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string3, string2, 0, false, 6, (Object) null);
        int length2 = string2.length() + iIndexOf$default2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f4)), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f4)), iIndexOf$default2, length2, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, length, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default2, length2, 33);
        final Context context = getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1414005Yp(context) { // from class: X.05ix
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1414005Yp
            public final void LIZ(Context context2) {
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.putExtra("hide_nav_bar", true);
                String userAgreementProtocol = ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol();
                if (userAgreementProtocol == null) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
                    }
                    userAgreementProtocol = (String) callScope.getCallResult().value;
                }
                intent.setData(Uri.parse(userAgreementProtocol));
                AppBaseUtils.LIZJ(context2, intent);
            }
        }, iIndexOf$default, length, 33);
        final Context context2 = getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC1414005Yp(context2) { // from class: X.0jXN
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1414005Yp
            public final void LIZ(Context context3) {
                String str;
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.putExtra("hide_nav_bar", true);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "https://www.douyin.com/falcon/douyin_falcon/privacy_agreement/";
                }
                String str2 = (String) callScope.getCallResult().value;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("?disable_guest_mode_entry=");
                if (ComplianceServiceProvider.businessService().enableGuestModeEntry()) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String privacyPolicyProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyProtocol();
                if (privacyPolicyProtocol != null) {
                    strRelease = privacyPolicyProtocol;
                }
                intent.setData(Uri.parse(strRelease));
                AppBaseUtils.LIZJ(context3, intent);
                boolean z = JankDataManager.LJFF;
                C819780Vz3.LIZ().getClass();
                C997103oM.LIZ.LJ = false;
                WarmBootLogger.LIZ = false;
                C1289400jY7.LIZ();
            }
        }, iIndexOf$default2, length2, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitGuestModeDialog(Context context) {
        super(context, R.style.__res_0x7f120af1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ExitGuestModeDialog exitGuestModeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(exitGuestModeDialog, false);
        }
        exitGuestModeDialog.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ExitGuestModeDialog exitGuestModeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(exitGuestModeDialog, true);
        }
        exitGuestModeDialog.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ExitGuestModeDialog exitGuestModeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(exitGuestModeDialog, false);
        }
        exitGuestModeDialog.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b7e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d5y), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.ExitGuestModeDialog.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.getClass();
                C1105290elA c1105290elA = GuestModeApi.LIZ;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.ExitGuestModeDialog.onCreate.1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                c1105290elA.getClass();
                C1105290elA.LIZ(bDNetworkTagContextProviderAdapter, 9);
                GuestModeUtils.LIZ();
                ExitGuestModeDialog.this.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ui.ExitGuestModeDialog$onCreate$1", "com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.ExitGuestModeDialog.onCreate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.getClass();
                C1105290elA c1105290elA = GuestModeApi.LIZ;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.ExitGuestModeDialog.onCreate.2.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                c1105290elA.getClass();
                C1105290elA.LIZ(bDNetworkTagContextProviderAdapter, 10);
                ExitGuestModeDialog.this.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ui.ExitGuestModeDialog$onCreate$2", "com_ss_android_ugc_aweme_compliance_business_guestmode_ui_ExitGuestModeDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initSubTitle();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.05Yn
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GuestModeUtils.LIZ = false;
            }
        });
        setNavigationBarAndStatusBarTranslucent();
    }
}
