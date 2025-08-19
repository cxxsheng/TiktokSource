package com.ss.android.ugc.aweme.compliance.business.guestmode.ui;

import X.AbstractC13315052w;
import X.C052W;
import X.C0XNL;
import X.C1105290elA;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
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
import com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.api.GuestModeApi;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class PrivacyDialogRefuseExitGuestModeDialogPreinstall extends Dialog {
    public static final C052W Companion = new Object() { // from class: X.052W
    };

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void initSubTitle() {
        TextView textView = (TextView) findViewById(R.id.content);
        String string = getContext().getString(R.string.__res_0x7f11b605);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getContext().getString(R.string.__res_0x7f11b5f8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getContext().getString(R.string.__res_0x7f111de2, string, string2);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC13315052w(context) { // from class: X.05iv
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC13315052w
            public final void LIZ(Context context2) {
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.putExtra("hide_nav_bar", true);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
                }
                intent.setData(Uri.parse((String) callScope.getCallResult().value));
                AppBaseUtils.LIZJ(context2, intent);
            }
        }, iIndexOf$default, length, 33);
        final Context context2 = getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC13315052w(context2) { // from class: X.0jXM
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC13315052w
            public final void LIZ(Context context3) {
                String str;
                Intent intent = new Intent();
                intent.putExtra("show_load_dialog", true);
                intent.putExtra("hide_nav_bar", true);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/b3c04bde-924d-44b1-88f2-d673532ec4b9.html";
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
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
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
    public PrivacyDialogRefuseExitGuestModeDialogPreinstall(Context context) {
        super(context, R.style.__res_0x7f120af1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PrivacyDialogRefuseExitGuestModeDialogPreinstall privacyDialogRefuseExitGuestModeDialogPreinstall) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyDialogRefuseExitGuestModeDialogPreinstall, false);
        }
        privacyDialogRefuseExitGuestModeDialogPreinstall.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PrivacyDialogRefuseExitGuestModeDialogPreinstall privacyDialogRefuseExitGuestModeDialogPreinstall) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyDialogRefuseExitGuestModeDialogPreinstall, true);
        }
        privacyDialogRefuseExitGuestModeDialogPreinstall.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PrivacyDialogRefuseExitGuestModeDialogPreinstall privacyDialogRefuseExitGuestModeDialogPreinstall) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyDialogRefuseExitGuestModeDialogPreinstall, false);
        }
        privacyDialogRefuseExitGuestModeDialogPreinstall.com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b80);
        TextView textView = (TextView) findViewById(R.id.d5y);
        textView.setText(textView.getContext().getString(R.string.__res_0x7f111ddd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1 privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1, View view) {
                String simpleName;
                privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1.getClass();
                C1105290elA c1105290elA = GuestModeApi.LIZ;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                c1105290elA.getClass();
                C1105290elA.LIZ(bDNetworkTagContextProviderAdapter, 9);
                GuestModeUtils.LIZ();
                privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1.a.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1", "com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView2 = (TextView) findViewById(R.id.b5b);
        textView2.setText(textView2.getContext().getString(R.string.__res_0x7f111ddc));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1 privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1, View view) {
                String simpleName;
                privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1.getClass();
                C1105290elA c1105290elA = GuestModeApi.LIZ;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                c1105290elA.getClass();
                C1105290elA.LIZ(bDNetworkTagContextProviderAdapter, 10);
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    topActivity.finishAffinity();
                }
                privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1.a.dismiss();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(privacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1", "com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f20), new ACListenerS40S0100000_2(this, 1721));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f2z), new View.OnClickListener() { // from class: X.04gS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1202904gS.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1202904gS viewOnClickListenerC1202904gS, View view) {
                String simpleName;
                viewOnClickListenerC1202904gS.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1202904gS.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$4", "com_ss_android_ugc_aweme_compliance_business_guestmode_ui_PrivacyDialogRefuseExitGuestModeDialogPreinstall$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initSubTitle();
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.052V
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GuestModeUtils.LIZ = false;
            }
        });
    }
}
