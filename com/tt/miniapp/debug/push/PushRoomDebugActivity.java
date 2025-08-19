package com.tt.miniapp.debug.push;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.util.UIUtils;
import com.tt.miniapphost.view.BaseActivity;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class PushRoomDebugActivity extends BaseActivity {
    public static final Companion Companion = new Companion();

    public boolean com_tt_miniapp_debug_push_PushRoomDebugActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_debug_push_PushRoomDebugActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_debug_push_PushRoomDebugActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_debug_push_PushRoomDebugActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
    }

    public void com_tt_miniapp_debug_push_PushRoomDebugActivity__onStart$___twin___() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        super.onStart();
    }

    public final PushRoomParams getParamsFromIntent() {
        if (Build.VERSION.SDK_INT >= 33) {
            return (PushRoomParams) getIntent().getParcelableExtra("params", PushRoomParams.class);
        }
        return (PushRoomParams) getIntent().getParcelableExtra("params");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    public final void showErrorDialog(final boolean z) {
        TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.showErrorDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                ((TextView) PushRoomDebugActivity.this.findViewById(R.id.q2j)).setText(R.string.__res_0x7f11597e);
                PushRoomDebugActivity pushRoomDebugActivity = PushRoomDebugActivity.this;
                View viewInflate = View.inflate(pushRoomDebugActivity, R.layout.__res_0x7f0d24d4, null);
                boolean z2 = z;
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u9t)).setText(R.string.__res_0x7f115a70);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u9w);
                if (z2) {
                    i = R.string.__res_0x7f115a71;
                } else {
                    i = R.string.__res_0x7f115a72;
                }
                textView.setText(i);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u9v)).setText(R.string.__res_0x7f115a7b);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(this, R.layout.m…ebug_retry)\n            }");
                pushRoomDebugActivity.showDialogView(viewInflate);
            }
        });
    }

    public static void com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PushRoomDebugActivity pushRoomDebugActivity) {
        com_tt_miniapp_debug_push_PushRoomDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(pushRoomDebugActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pushRoomDebugActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.pus.PushRoomDebugActivity", "com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PushRoomDebugActivity pushRoomDebugActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(pushRoomDebugActivity);
        pushRoomDebugActivity.com_tt_miniapp_debug_push_PushRoomDebugActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PushRoomDebugActivity pushRoomDebugActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(pushRoomDebugActivity);
        pushRoomDebugActivity.com_tt_miniapp_debug_push_PushRoomDebugActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_debug_push_PushRoomDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PushRoomDebugActivity pushRoomDebugActivity) {
        pushRoomDebugActivity.com_tt_miniapp_debug_push_PushRoomDebugActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(pushRoomDebugActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.deb.pus.PushRoomDebugActivity", "com_tt_miniapp_debug_push_PushRoomDebugActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void showDialogView(final View view) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.__res_0x7f120973).setView(view).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.showDialogView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object parent;
                ViewParent parent2 = view.getParent();
                if (parent2 != null && (parent = parent2.getParent()) != null) {
                    ((View) parent).setBackgroundColor(0);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u9y), new View.OnClickListener() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.showDialogView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2__onClick$___twin___(View view2) {
                alertDialogCreate.dismiss();
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434992 viewOnClickListenerC2434992, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434992, view2);
                } else {
                    OperateMonitor.onClick(view2, viewOnClickListenerC2434992.getClass().getName());
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434992, view2);
                }
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434992 viewOnClickListenerC2434992, View view2) {
                String simpleName;
                viewOnClickListenerC2434992.com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434992.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.PushRoomDebugActivity$showDialogView$2", "com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u9v), new View.OnClickListener() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.showDialogView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3__onClick$___twin___(View view2) {
                alertDialogCreate.dismiss();
                PushRoomDebugServer pushRoomDebugServer = PushRoomDebugServer.INSTANCE;
                PushRoomDebugActivity pushRoomDebugActivity = this;
                PushRoomParams paramsFromIntent = pushRoomDebugActivity.getParamsFromIntent();
                Intrinsics.checkNotNull(paramsFromIntent);
                pushRoomDebugServer.onConfirm(pushRoomDebugActivity, paramsFromIntent);
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                }
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.PushRoomDebugActivity$showDialogView$3", "com_tt_miniapp_debug_push_PushRoomDebugActivity$showDialogView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void showWarnDialog(PushRoomParams pushRoomParams) {
        int i;
        int i2;
        String string;
        if (pushRoomParams.appType == 1) {
            i = R.string.__res_0x7f115a25;
        } else {
            i = R.string.__res_0x7f115a26;
        }
        String string2 = getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "if (params.appType == Pu…ing.microapp_m_microgame)");
        if (pushRoomParams.type == 0) {
            i2 = R.string.__res_0x7f115a85;
        } else {
            i2 = R.string.__res_0x7f115a81;
        }
        String string3 = getString(i2, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(\n            i…  appTypeString\n        )");
        if (pushRoomParams.appType == 1) {
            string = getString(R.string.__res_0x7f115a79, string3);
        } else {
            string = getString(R.string.__res_0x7f115b85, string3);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (params.appType == Pu…ind, titleText)\n        }");
        View viewInflate = View.inflate(this, R.layout.__res_0x7f0d24d4, null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u9w)).setText(string);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(this, R.layout.m….text = warnTip\n        }");
        showDialogView(viewInflate);
    }

    public void com_tt_miniapp_debug_push_PushRoomDebugActivity__onCreate$___twin___(Bundle bundle) {
        int i;
        int i2;
        int i3;
        overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24bb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        final PushRoomParams paramsFromIntent = getParamsFromIntent();
        if (paramsFromIntent == null) {
            BdpLogger.i("PushRoomDebugActivity", "server is null");
            finish();
            return;
        }
        if (paramsFromIntent.appType == 1) {
            i = R.string.__res_0x7f115a25;
        } else {
            i = R.string.__res_0x7f115a26;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "if (params.appType == Pu…ing.microapp_m_microgame)");
        if (paramsFromIntent.type == 0) {
            i2 = R.string.__res_0x7f115a85;
        } else {
            i2 = R.string.__res_0x7f115a81;
        }
        String string2 = getString(i2, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(\n            i…  appTypeString\n        )");
        ((TextView) findViewById(R.id.q7s)).setText(string2);
        String strRelease = paramsFromIntent.developer;
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(' ');
            sb.append(paramsFromIntent);
            sb.append(".appid");
            strRelease = StringBuilderCache.release(sb);
        }
        ((TextView) findViewById(R.id.q3g)).setText(strRelease);
        if (paramsFromIntent.type == 0) {
            i3 = R.string.__res_0x7f115a84;
        } else {
            i3 = R.string.__res_0x7f115a83;
        }
        String string3 = getString(i3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(if (params.typ…remote_invite_debug_desc)");
        ((TextView) findViewById(R.id.q3f)).setText(string3);
        String str = paramsFromIntent.appid;
        if (str != null) {
            string = str;
        }
        ((TextView) findViewById(R.id.nkl)).setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q7r), new View.OnClickListener() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1__onClick$___twin___(View view) {
                PushRoomDebugActivity.this.finish();
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass1.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.PushRoomDebugActivity$onCreate$1", "com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q2j), new View.OnClickListener() { // from class: com.tt.miniapp.debug.push.PushRoomDebugActivity.onCreate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2__onClick$___twin___(View view) {
                PushRoomDebugActivity.this.showWarnDialog(paramsFromIntent);
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass2.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.PushRoomDebugActivity$onCreate$2", "com_tt_miniapp_debug_push_PushRoomDebugActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static final class Companion {
        public final Intent genIntent(Context context, PushRoomParams params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intent = new Intent(context, (Class<?>) PushRoomDebugActivity.class);
            intent.putExtra("params", params);
            return intent;
        }
    }

    public static void com_tt_miniapp_debug_push_PushRoomDebugActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(PushRoomDebugActivity pushRoomDebugActivity, Bundle bundle) {
        String name = pushRoomDebugActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(pushRoomDebugActivity.getSupportFragmentManager());
        }
        pushRoomDebugActivity.com_tt_miniapp_debug_push_PushRoomDebugActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_debug_push_PushRoomDebugActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PushRoomDebugActivity pushRoomDebugActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), pushRoomDebugActivity.getClass().getName(), null);
        }
        return pushRoomDebugActivity.com_tt_miniapp_debug_push_PushRoomDebugActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
