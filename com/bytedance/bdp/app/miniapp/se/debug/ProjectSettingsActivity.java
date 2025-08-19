package com.bytedance.bdp.app.miniapp.se.debug;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C477680IhX;
import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS302S0100000_11;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.se.debug.ProjectSettingsActivity;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.view.SubPageTitleBarKt;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class ProjectSettingsActivity extends TriggerMiniAppOnStopBaseActivity {
    public static final /* synthetic */ int c = 0;
    public LinearLayout a;
    public View b;

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public final boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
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
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.deb.ProjectSettingsActivity", "com_bytedance_bdp_app_miniapp_se_debug_ProjectSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.deb.ProjectSettingsActivity", "com_bytedance_bdp_app_miniapp_se_debug_ProjectSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void W3(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    W3(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24ba);
        ((ViewGroup) findViewById(R.id.q4z)).addView(SubPageTitleBarKt.initSubPageTitleBar(this, getString(R.string.__res_0x7f11598a), new AObjectS302S0100000_11(this, 1)).getRootView(), 0);
        Intent intent = getIntent();
        if (intent != null && intent.getStringExtra("key_unique_id") != null) {
            this.mAppContext = AppContextManager.getAppContextByUniqueId(intent.getStringExtra("key_unique_id"));
        }
        Window window = getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.nmw);
        this.a = linearLayout;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d24eb, linearLayout, false);
        File appBaseDir = MiniAppFileManager.getAppBaseDir(this);
        if (appBaseDir != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d24e9, this.a, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb);
            textView.setTextColor(-12556903);
            textView.setText(appBaseDir.getPath());
            textView.setTextIsSelectable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3).setVisibility(8);
            this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Button button = new Button(this);
        this.a.addView(button, new LinearLayout.LayoutParams(-1, -1));
        button.setText(getString(R.string.__res_0x7f115b09));
        button.setBackgroundColor(-1);
        button.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 1027));
        Button button2 = new Button(this);
        this.a.addView(button2, new LinearLayout.LayoutParams(-1, -1));
        button2.setText(getString(R.string.__res_0x7f115b0b));
        button2.setBackgroundColor(-1);
        button2.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS43S0100000_6(this, 327));
        if (this.mAppContext != null) {
            Button button3 = new Button(this);
            this.a.addView(button3, new LinearLayout.LayoutParams(-1, -1));
            button3.setText(getString(R.string.__res_0x7f115b10));
            button3.setBackgroundColor(-1);
            button3.setTextColor(-12556903);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS43S0100000_6(this, 328));
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && bdpAppContext.getAppInfo().getMetaInfo() != null) {
            Button button4 = new Button(this);
            this.a.addView(button4, new LinearLayout.LayoutParams(-1, -1));
            button4.setText(getString(R.string.__res_0x7f115b0f));
            button4.setBackgroundColor(-1);
            button4.setTextColor(-12556903);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS43S0100000_6(this, 329));
        }
        if (this.mAppContext != null) {
            Button button5 = new Button(this);
            this.a.addView(button5, new LinearLayout.LayoutParams(-1, -1));
            button5.setText(getString(R.string.__res_0x7f115b23));
            button5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, new ACListenerS40S0100000_2(this, 1029));
        }
        if (this.mAppContext != null) {
            Button button6 = new Button(this);
            this.a.addView(button6, new LinearLayout.LayoutParams(-1, -1));
            button6.setText(getString(R.string.__res_0x7f115b21));
            button6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button6, new ACListenerS40S0100000_2(this, 1030));
        }
        if (this.mAppContext != null) {
            Button button7 = new Button(this);
            this.a.addView(button7, new LinearLayout.LayoutParams(-1, -1));
            button7.setText(getString(R.string.__res_0x7f115b22));
            button7.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button7, new ACListenerS40S0100000_2(this, 1022));
        }
        if (this.mAppContext != null) {
            Button button8 = new Button(this);
            this.a.addView(button8, new LinearLayout.LayoutParams(-1, -1));
            button8.setText(getString(R.string.__res_0x7f115b1a));
            button8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button8, new ACListenerS40S0100000_2(this, 1023));
        }
        if (this.mAppContext != null) {
            Button button9 = new Button(this);
            this.a.addView(button9, new LinearLayout.LayoutParams(-1, -1));
            button9.setText(getString(R.string.__res_0x7f115b1f));
            button9.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button9, new ACListenerS40S0100000_2(this, 1024));
        }
        BdpAppContext bdpAppContext2 = this.mAppContext;
        if (bdpAppContext2 != null && bdpAppContext2.getAppInfo().getAppId() != null) {
            Button button10 = new Button(this);
            this.a.addView(button10, new LinearLayout.LayoutParams(-1, -1));
            button10.setText(getString(R.string.__res_0x7f115b0a));
            button10.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button10, new ACListenerS43S0100000_6(this, 326));
        }
        BdpAppContext bdpAppContext3 = this.mAppContext;
        if (bdpAppContext3 != null && bdpAppContext3.getAppInfo().getAppId() != null) {
            Button button11 = new Button(this);
            this.a.addView(button11, new LinearLayout.LayoutParams(-1, -1));
            button11.setText(getString(R.string.__res_0x7f115b0c));
            button11.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button11, new ACListenerS40S0100000_2(this, 1025));
        }
        final CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q40);
        final CheckBox checkBox2 = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q42);
        final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q41);
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(this, "meta_request_host_sp");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("metaRequest", "projectSettingsActivity get sp: ", sharedPreferences);
        }
        final SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i = sharedPreferences.getInt("meta_request_host_type", 3);
        editText.setText(sharedPreferences.getString("meta_request_boe_env", "prod"));
        if (i == 2) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("metaRequest", "check Meta is BOE");
            }
            checkBox.setChecked(true);
        } else if (i == 6) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("metaRequest", "check Meta is PPE");
            }
            checkBox2.setChecked(true);
        } else {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("metaRequest", "check Meta is Normal");
            }
            checkBox.setChecked(false);
            checkBox2.setChecked(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0BJm
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (compoundButton.isChecked()) {
                    editorEdit.putInt("meta_request_host_type", 2).putString("meta_request_boe_env", editText.getText().toString()).apply();
                    checkBox2.setChecked(false);
                } else {
                    editorEdit.putInt("meta_request_host_type", 3).apply();
                }
                ProjectSettingsActivity projectSettingsActivity = this.d;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0BJn
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (compoundButton.isChecked()) {
                    editorEdit.putInt("meta_request_host_type", 6).putString("meta_request_boe_env", editText.getText().toString()).apply();
                    checkBox.setChecked(false);
                } else {
                    editorEdit.putInt("meta_request_host_type", 3).apply();
                }
                ProjectSettingsActivity projectSettingsActivity = this.d;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        CompoundButton compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q23);
        compoundButton.setChecked(SpUtils.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0J5p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), SwitchManager.VCONSOLE_FORCE_OPEN_SP_NAME).edit().putBoolean("force_open", compoundButton2.isChecked()).apply();
                ProjectSettingsActivity projectSettingsActivity = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        CompoundButton compoundButton2 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q6l);
        C477680IhX c477680IhX = RegulusManager.LIZ;
        compoundButton2.setChecked(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_debug_config", 1).getBoolean("enable", false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0J5o
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                boolean zIsChecked = compoundButton3.isChecked();
                C477680IhX c477680IhX2 = RegulusManager.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_debug_config", 1).storeBoolean("enable", zIsChecked);
                RegulusManager.LJIIJ = zIsChecked;
            }
        });
        CompoundButton compoundButton3 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q2__res_0x7f0a70ef);
        final SharedPreferences sharedPreferences2 = KVUtil.getSharedPreferences(this, "hide_debug_view");
        compoundButton3.setChecked(sharedPreferences2.getBoolean("hide", false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0B7g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton4, boolean z) {
                sharedPreferences2.edit().putBoolean("hide", compoundButton4.isChecked()).apply();
                ProjectSettingsActivity projectSettingsActivity = this.b;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        CompoundButton compoundButton4 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q7k);
        final SharedPreferences sharedPreferences3 = KVUtil.getSharedPreferences(this, "share_mode_effect");
        compoundButton4.setChecked(sharedPreferences3.getBoolean("value", true));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton4, new CompoundButton.OnCheckedChangeListener() { // from class: X.05iX
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton5, boolean z) {
                sharedPreferences3.edit().putBoolean("value", compoundButton5.isChecked()).apply();
                ProjectSettingsActivity projectSettingsActivity = this.b;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        CompoundButton compoundButton5 = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.q7j);
        final SharedPreferences sharedPreferences4 = KVUtil.getSharedPreferences(this, "page_pause_component_pause");
        compoundButton5.setChecked(sharedPreferences4.getBoolean("value", true));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(compoundButton5, new CompoundButton.OnCheckedChangeListener() { // from class: X.05iY
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton6, boolean z) {
                sharedPreferences4.edit().putBoolean("value", compoundButton6.isChecked()).apply();
                ProjectSettingsActivity projectSettingsActivity = this.b;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(projectSettingsActivity, projectSettingsActivity.getString(R.string.__res_0x7f115af2), 0));
            }
        });
        Button button12 = new Button(this);
        this.a.addView(button12, new LinearLayout.LayoutParams(-1, -1));
        button12.setText("删除 sp 文件 (仅支持 BdpAppKVUtil 获取的 sp)");
        button12.setAllCaps(false);
        button12.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
        button12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button12, new ACListenerS20S0200000_7(this, layoutInflaterFrom, 38));
        Button button13 = new Button(this);
        this.a.addView(button13, new LinearLayout.LayoutParams(-1, -1));
        button13.setText("删除 TTWebView");
        button13.setAllCaps(false);
        button13.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
        button13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button13, new View.OnClickListener() { // from class: X.05iZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1470805iZ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1470805iZ viewOnClickListenerC1470805iZ, View view) {
                String simpleName;
                if (Build.VERSION.SDK_INT < 24) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(viewOnClickListenerC1470805iZ.a, "Android 版本过低", 0));
                } else {
                    File dataDir = viewOnClickListenerC1470805iZ.a.getDataDir();
                    File file = new File(dataDir, "files/webview_bytedance");
                    if (file.exists() && file.isDirectory()) {
                        ProjectSettingsActivity.W3(file);
                    }
                    for (String str : Arrays.asList("TTWebView_Json_Config_Manager.xml", "WebViewBytedancePrefs.xml", "TTWebViewHotReloadSdkPrefs.xml", "TTWebView_Json_Config_Manager.xml")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shared_prefs/");
                        sb.append(str);
                        File file2 = new File(dataDir, StringBuilderCache.release(sb));
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(viewOnClickListenerC1470805iZ.a, "清理完成", 1));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1470805iZ.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.ProjectSettingsActivity$22", "com_bytedance_bdp_app_miniapp_se_debug_ProjectSettingsActivity$22_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.a.addView(this.b);
        EditText editText2 = new EditText(this);
        this.a.addView(editText2, new LinearLayout.LayoutParams(-1, -1));
        editText2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        Button button14 = new Button(this);
        this.a.addView(button14, new LinearLayout.LayoutParams(-1, -1));
        button14.setText(getString(R.string.__res_0x7f115b24));
        button14.setBackgroundColor(-1);
        button14.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button14, new ACListenerS40S0100000_2(editText2, 1026));
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, immersedStatusBarConfig);
        immersedStatusBarHelper.setup(true);
        immersedStatusBarHelper.setUseLightStatusBarInternal(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
