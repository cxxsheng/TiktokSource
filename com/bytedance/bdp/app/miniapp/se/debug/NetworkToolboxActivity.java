package com.bytedance.bdp.app.miniapp.se.debug;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS4S0400000_6;
import android.app.Application;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestDebugger;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.se.debug.NetworkToolboxActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.impl.constant.legal.NetLegalConstant$SpecificDomain;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.util.ClipboardManagerUtil;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public final class NetworkToolboxActivity extends TriggerMiniAppOnStopBaseActivity {
    public final String a = "NetworkToolboxActivity";
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public final boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void showToast(String str) {
        DuxToast.showText(this, str, 17, 0, 0, 0, 0);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String appId;
        int i;
        IAppInfo appInfo;
        IAppInfo appInfo2;
        String name = NetworkToolboxActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b6);
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(getIntent().getStringExtra("key_unique_id"));
        this.mAppContext = appContextByUniqueId;
        if (appContextByUniqueId != null) {
            View viewFindViewById = findViewById(R.id.v4g);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            final TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.a1q);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            final TextView textView2 = (TextView) viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id.lvu);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.Switch");
            Switch r13 = (Switch) viewFindViewById3;
            View viewFindViewById4 = findViewById(R.id.lvw);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.RadioGroup");
            final RadioGroup radioGroup = (RadioGroup) viewFindViewById4;
            View viewFindViewById5 = findViewById(R.id.v3n);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.Switch");
            Switch r10 = (Switch) viewFindViewById5;
            View viewFindViewById6 = findViewById(R.id.r3n);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.RadioGroup");
            final RadioGroup radioGroup2 = (RadioGroup) viewFindViewById6;
            AppbrandNetConfigService appbrandNetConfigService = (AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class);
            BdpAppContext bdpAppContext = this.mAppContext;
            Intrinsics.checkNotNull(bdpAppContext);
            Application applicationContext = bdpAppContext.getApplicationContext();
            BdpAppContext bdpAppContext2 = this.mAppContext;
            if (bdpAppContext2 != null && (appInfo2 = bdpAppContext2.getAppInfo()) != null) {
                appId = appInfo2.getAppId();
            } else {
                appId = null;
            }
            final BdpRequestType tTRequestType = appbrandNetConfigService.getTTRequestType(applicationContext, appId);
            Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(App…ext?.appInfo?.getAppId())");
            textView.setText(tTRequestType.getValue());
            BdpAppContext bdpAppContext3 = this.mAppContext;
            if (bdpAppContext3 != null && (appInfo = bdpAppContext3.getAppInfo()) != null && appInfo.isInnerApp()) {
                i = R.string.__res_0x7f11591b;
            } else {
                i = R.string.__res_0x7f11591d;
            }
            final String string = ResUtils.getString(i);
            CpRequestDebugger.INSTANCE.getClass();
            if (CpRequestDebugger.LIZIZ() == -1) {
                textView2.setText(string);
                r13.setChecked(false);
                W3(radioGroup, false);
            } else {
                r13.setChecked(true);
                View childAt = radioGroup.getChildAt(CpRequestDebugger.LIZIZ());
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.RadioButton");
                CompoundButton compoundButton = (CompoundButton) childAt;
                compoundButton.setChecked(true);
                textView2.setText(compoundButton.getText());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r13, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5r
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                    if (z) {
                        NetworkToolboxActivity networkToolboxActivity = this.a;
                        RadioGroup radioGroup3 = radioGroup;
                        networkToolboxActivity.getClass();
                        NetworkToolboxActivity.W3(radioGroup3, true);
                        return;
                    }
                    radioGroup.clearCheck();
                    NetworkToolboxActivity networkToolboxActivity2 = this.a;
                    RadioGroup radioGroup4 = radioGroup;
                    networkToolboxActivity2.getClass();
                    NetworkToolboxActivity.W3(radioGroup4, false);
                    textView.setText(string);
                    CpRequestDebugger.INSTANCE.getClass();
                    CpRequestDebugger.LIZJ(-1);
                }
            });
            int childCount = radioGroup.getChildCount();
            for (final int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = radioGroup.getChildAt(i2);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.RadioButton");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) childAt2, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5s
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                        if (z) {
                            textView2.setText(compoundButton2.getText());
                            CpRequestDebugger cpRequestDebugger = CpRequestDebugger.INSTANCE;
                            int i3 = i2;
                            cpRequestDebugger.getClass();
                            CpRequestDebugger.LIZJ(i3);
                        }
                    }
                });
            }
            int netLib = CpRequestDebugger.INSTANCE.getNetLib();
            if (netLib == -1) {
                r10.setChecked(false);
                W3(radioGroup2, false);
            } else {
                r10.setChecked(true);
                View childAt3 = radioGroup2.getChildAt(netLib);
                Intrinsics.checkNotNull(childAt3, "null cannot be cast to non-null type android.widget.RadioButton");
                CompoundButton compoundButton2 = (CompoundButton) childAt3;
                compoundButton2.setChecked(true);
                textView.setText(compoundButton2.getText());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r10, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5q
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                    if (z) {
                        NetworkToolboxActivity networkToolboxActivity = this.a;
                        RadioGroup radioGroup3 = radioGroup2;
                        networkToolboxActivity.getClass();
                        NetworkToolboxActivity.W3(radioGroup3, true);
                        return;
                    }
                    radioGroup2.clearCheck();
                    NetworkToolboxActivity networkToolboxActivity2 = this.a;
                    RadioGroup radioGroup4 = radioGroup2;
                    networkToolboxActivity2.getClass();
                    NetworkToolboxActivity.W3(radioGroup4, false);
                    textView.setText(tTRequestType.getValue());
                    CpRequestDebugger.INSTANCE.setNetLib(-1);
                }
            });
            int childCount2 = radioGroup2.getChildCount();
            for (final int i3 = 0; i3 < childCount2; i3++) {
                View childAt4 = radioGroup2.getChildAt(i3);
                Intrinsics.checkNotNull(childAt4, "null cannot be cast to non-null type android.widget.RadioButton");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) childAt4, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5t
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                        if (z) {
                            textView.setText(compoundButton3.getText());
                            CpRequestDebugger.INSTANCE.setNetLib(i3);
                        }
                    }
                });
            }
        }
        View viewFindViewById7 = findViewById(R.id.zn8);
        Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.Switch");
        Switch r1 = (Switch) viewFindViewById7;
        CpRequestDebugger cpRequestDebugger = CpRequestDebugger.INSTANCE;
        r1.setChecked(cpRequestDebugger.isGlobalCaptureRequest());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r1, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5u
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalCaptureRequest(z);
                this.a.showToast("success");
            }
        });
        View viewFindViewById8 = findViewById(R.id.zmc);
        Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type android.widget.Switch");
        Switch r12 = (Switch) viewFindViewById8;
        r12.setChecked(cpRequestDebugger.isGlobalAddHostLoginCookie());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r12, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalAddHostLoginCookie(z);
                this.a.showToast("success");
            }
        });
        View viewFindViewById9 = findViewById(R.id.zmb);
        Intrinsics.checkNotNull(viewFindViewById9, "null cannot be cast to non-null type android.widget.Switch");
        Switch r14 = (Switch) viewFindViewById9;
        r14.setChecked(cpRequestDebugger.isGlobalAddHostDomainCookie());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r14, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5v
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalAddDomainCookie(z);
                this.a.showToast("success");
            }
        });
        View viewFindViewById10 = findViewById(R.id.zmi);
        Intrinsics.checkNotNull(viewFindViewById10, "null cannot be cast to non-null type android.widget.Switch");
        Switch r15 = (Switch) viewFindViewById10;
        r15.setChecked(cpRequestDebugger.isGlobalAddBdpCommonParams());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r15, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5y
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalAddBdpCommonParams(z);
                this.a.showToast("success");
            }
        });
        View viewFindViewById11 = findViewById(R.id.zmj);
        Intrinsics.checkNotNull(viewFindViewById11, "null cannot be cast to non-null type android.widget.Switch");
        Switch r16 = (Switch) viewFindViewById11;
        r16.setChecked(cpRequestDebugger.isGlobalAddHostCommonParams());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r16, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5z
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalAddHostCommonParams(z);
                this.a.showToast("success");
            }
        });
        View viewFindViewById12 = findViewById(R.id.zmf);
        Intrinsics.checkNotNull(viewFindViewById12, "null cannot be cast to non-null type android.widget.Switch");
        Switch r17 = (Switch) viewFindViewById12;
        r17.setChecked(cpRequestDebugger.isGlobalIpcMainRequest());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r17, new CompoundButton.OnCheckedChangeListener() { // from class: X.1C5x
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                CpRequestDebugger.INSTANCE.setGlobalIpcMainRequest(z);
                this.a.showToast("success");
            }
        });
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List<String> add_common_params_whitelist_domain = NetLegalConstant$SpecificDomain.INSTANCE.getADD_COMMON_PARAMS_WHITELIST_DOMAIN();
        View viewFindViewById13 = findViewById(R.id.est);
        Intrinsics.checkNotNull(viewFindViewById13, "null cannot be cast to non-null type android.widget.ImageView");
        View viewFindViewById14 = findViewById(R.id.esu);
        Intrinsics.checkNotNull(viewFindViewById14, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById15 = findViewById(R.id.esv);
        Intrinsics.checkNotNull(viewFindViewById15, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById15;
        textView3.setText(CollectionsKt___CollectionsKt.joinToString$default(add_common_params_whitelist_domain, "\n", null, null, 0, null, null, 62, null));
        textView3.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById14, new ACListenerS4S0300000_2(booleanRef, (ImageView) viewFindViewById13, textView3, 29));
        if (this.mAppContext != null) {
            View viewFindViewById16 = findViewById(R.id.bs5);
            Intrinsics.checkNotNull(viewFindViewById16, "null cannot be cast to non-null type android.widget.LinearLayout");
            View viewFindViewById17 = findViewById(R.id.bs4);
            Intrinsics.checkNotNull(viewFindViewById17, "null cannot be cast to non-null type android.widget.ImageView");
            View viewFindViewById18 = findViewById(R.id.bs6);
            Intrinsics.checkNotNull(viewFindViewById18, "null cannot be cast to non-null type android.widget.TextView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById16, new ACListenerS4S0300000_2(this, (ImageView) viewFindViewById17, (TextView) viewFindViewById18, 26));
        }
        if (this.mAppContext != null) {
            View viewFindViewById19 = findViewById(R.id.kra);
            Intrinsics.checkNotNull(viewFindViewById19, "null cannot be cast to non-null type android.widget.LinearLayout");
            View viewFindViewById20 = findViewById(R.id.kq__res_0x7f0a4923);
            Intrinsics.checkNotNull(viewFindViewById20, "null cannot be cast to non-null type android.widget.ImageView");
            final ImageView imageView = (ImageView) viewFindViewById20;
            View viewFindViewById21 = findViewById(R.id.krb);
            Intrinsics.checkNotNull(viewFindViewById21, "null cannot be cast to non-null type android.widget.TextView");
            final TextView textView4 = (TextView) viewFindViewById21;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById19, new View.OnClickListener() { // from class: com.bytedance.bdp.app.miniapp.se.debug.NetworkToolboxActivity$showHostLoginCookie$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, NetworkToolboxActivity$showHostLoginCookie$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(NetworkToolboxActivity$showHostLoginCookie$1 networkToolboxActivity$showHostLoginCookie$1, View view) {
                    String simpleName;
                    NetworkToolboxActivity networkToolboxActivity = networkToolboxActivity$showHostLoginCookie$1.a;
                    boolean z = !networkToolboxActivity.c;
                    networkToolboxActivity.c = z;
                    if (z) {
                        imageView.setRotation(0.0f);
                        textView4.setVisibility(8);
                    } else {
                        BdpPool.execute(new ALambdaS536S0200000_11(imageView, textView4, 30));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(networkToolboxActivity$showHostLoginCookie$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostLoginCookie$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostLoginCookie$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView4, new View.OnLongClickListener() { // from class: X.0B7a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC287110B7a.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC287110B7a viewOnLongClickListenerC287110B7a, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC287110B7a.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostLoginCookie$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostLoginCookie$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC287110B7a.getClass();
                    try {
                        ClipboardManagerUtil.set(textView4.getText().toString(), this);
                        this.showToast("Copied to clipboard");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostLoginCookie$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostLoginCookie$2__onLongClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e(this.a, th);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        if (this.mAppContext != null) {
            View viewFindViewById22 = findViewById(R.id.kq7);
            Intrinsics.checkNotNull(viewFindViewById22, "null cannot be cast to non-null type android.widget.LinearLayout");
            View viewFindViewById23 = findViewById(R.id.kq6);
            Intrinsics.checkNotNull(viewFindViewById23, "null cannot be cast to non-null type android.widget.ImageView");
            final ImageView imageView2 = (ImageView) viewFindViewById23;
            View viewFindViewById24 = findViewById(R.id.kq8);
            Intrinsics.checkNotNull(viewFindViewById24, "null cannot be cast to non-null type android.widget.TextView");
            final TextView textView5 = (TextView) viewFindViewById24;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById22, new View.OnClickListener() { // from class: com.bytedance.bdp.app.miniapp.se.debug.NetworkToolboxActivity$showHostDomainCookie$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, NetworkToolboxActivity$showHostDomainCookie$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(NetworkToolboxActivity$showHostDomainCookie$1 networkToolboxActivity$showHostDomainCookie$1, View view) {
                    String simpleName;
                    NetworkToolboxActivity networkToolboxActivity = networkToolboxActivity$showHostDomainCookie$1.a;
                    boolean z = !networkToolboxActivity.d;
                    networkToolboxActivity.d = z;
                    if (z) {
                        imageView2.setRotation(0.0f);
                        textView5.setVisibility(8);
                    } else {
                        BdpPool.execute(new ALambdaS536S0200000_11(imageView2, textView5, 29));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(networkToolboxActivity$showHostDomainCookie$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostDomainCookie$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostDomainCookie$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView5, new View.OnLongClickListener() { // from class: X.0B7Z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0B7Z.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0B7Z c0b7z, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0b7z.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostDomainCookie$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostDomainCookie$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c0b7z.getClass();
                    try {
                        ClipboardManagerUtil.set(textView5.getText().toString(), this);
                        this.showToast("Copied to clipboard");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showHostDomainCookie$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showHostDomainCookie$2__onLongClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e(this.a, th);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        View viewFindViewById25 = findViewById(R.id.lv5);
        Intrinsics.checkNotNull(viewFindViewById25, "null cannot be cast to non-null type android.widget.TextView");
        View viewFindViewById26 = findViewById(R.id.lv3);
        Intrinsics.checkNotNull(viewFindViewById26, "null cannot be cast to non-null type android.widget.ImageView");
        View viewFindViewById27 = findViewById(R.id.lv4);
        Intrinsics.checkNotNull(viewFindViewById27, "null cannot be cast to non-null type android.widget.LinearLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById27, new ACListenerS4S0300000_2(this, (ImageView) viewFindViewById26, (TextView) viewFindViewById25, 28));
        BdpAppContext bdpAppContext4 = this.mAppContext;
        if (bdpAppContext4 != null) {
            View viewFindViewById28 = findViewById(R.id.raj);
            Intrinsics.checkNotNull(viewFindViewById28, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView6 = (TextView) viewFindViewById28;
            View viewFindViewById29 = findViewById(R.id.rah);
            Intrinsics.checkNotNull(viewFindViewById29, "null cannot be cast to non-null type android.widget.ImageView");
            View viewFindViewById30 = findViewById(R.id.rai);
            Intrinsics.checkNotNull(viewFindViewById30, "null cannot be cast to non-null type android.widget.LinearLayout");
            View viewFindViewById31 = findViewById(R.id.rag);
            Intrinsics.checkNotNull(viewFindViewById31, "null cannot be cast to non-null type android.widget.Button");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById30, new ACListenerS4S0400000_6(this, (ImageView) viewFindViewById29, textView6, bdpAppContext4, 10));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById31, new ACListenerS19S0200000_6(bdpAppContext4, textView6, 60));
        }
        View viewFindViewById32 = findViewById(R.id.c3a);
        Intrinsics.checkNotNull(viewFindViewById32, "null cannot be cast to non-null type android.widget.TextView");
        final TextView textView7 = (TextView) viewFindViewById32;
        View viewFindViewById33 = findViewById(R.id.c2_);
        Intrinsics.checkNotNull(viewFindViewById33, "null cannot be cast to non-null type android.widget.ImageView");
        View viewFindViewById34 = findViewById(R.id.c2__res_0x7f0a1820);
        Intrinsics.checkNotNull(viewFindViewById34, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById35 = findViewById(R.id.c2__res_0x7f0a181d);
        Intrinsics.checkNotNull(viewFindViewById35, "null cannot be cast to non-null type android.widget.Button");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById34, new ACListenerS4S0300000_2(this, (ImageView) viewFindViewById33, textView7, 27));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView7, new View.OnLongClickListener() { // from class: X.0B7Y
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0B7Y.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0B7Y c0b7y, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0b7y.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showCaptureRequest$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showCaptureRequest$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c0b7y.getClass();
                try {
                    ClipboardManagerUtil.set(textView7.getText().toString(), this);
                    this.showToast("Copied to clipboard");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showCaptureRequest$2", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showCaptureRequest$2__onLongClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e(this.a, th);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById35, new ACListenerS40S0100000_2(textView7, 1028));
    }

    public static void W3(RadioGroup radioGroup, boolean z) {
        int childCount = radioGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = radioGroup.getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.RadioButton");
            ((TextView) childAt).setEnabled(z);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NetworkToolboxActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
