package com.minigame.merge.miniapp.settings;

import X.C0JEW;
import X.C0JHA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C492520JDb;
import X.C492540JDd;
import X.C496360JRv;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS4S0400000_6;
import Y.AObjectS302S0100000_11;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.File;
import java.util.List;

/* loaded from: classes4.dex */
public class ProjectSettingsActivity extends C0JHA {
    public static final /* synthetic */ int h = 0;
    public LinearLayout f;
    public BdpAppContext g;

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.mgl_i_slide_none, C496360JRv.LJIIJ());
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.set1.ProjectSettingsActivity", "com_minigame_merge_miniapp_settings_ProjectSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.set1.ProjectSettingsActivity", "com_minigame_merge_miniapp_settings_ProjectSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2576);
        ((ViewGroup) findViewById(R.id.q4z)).addView(C0JEW.LIZIZ(this, getString(R.string.__res_0x7f11598a), new AObjectS302S0100000_11(this, 12)).getRootView(), 0);
        Intent intent = getIntent();
        if (intent != null) {
            this.g = AppContextManager.getAppContextByUniqueId(intent.getStringExtra("key_unique_id"));
        }
        Window window = getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        this.f = (LinearLayout) findViewById(R.id.nmw);
        File appBaseDir = MiniAppFileManager.getAppBaseDir(this);
        if (appBaseDir != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2591, this.f, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb);
            textView.setTextColor(-12556903);
            textView.setText(appBaseDir.getPath());
            textView.setTextIsSelectable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3).setVisibility(8);
            this.f.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Button button = new Button(this);
        this.f.addView(button, new LinearLayout.LayoutParams(-1, -1));
        button.setText(getString(R.string.__res_0x7f115b09));
        button.setBackgroundColor(-1);
        button.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 4546));
        if (this.g != null) {
            Button button2 = new Button(this);
            this.f.addView(button2, new LinearLayout.LayoutParams(-1, -1));
            button2.setText(getString(R.string.__res_0x7f115b22));
            button2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061372));
            button2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061317));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(this, 4547));
        }
        Button button3 = new Button(this);
        this.f.addView(button3, new LinearLayout.LayoutParams(-1, -1));
        button3.setText(getString(R.string.__res_0x7f115b0e));
        button3.setBackgroundColor(-1);
        button3.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS4S0400000_6(new File(MglStorageUtils.getCtxFilesDir(this, null), "bdp/launchcache"), new File(MglStorageUtils.getCtxFilesDir(this, null), "bdp/plugincache"), new File(MglStorageUtils.getCtxFilesDir(this, null), "minigame/.prefetch_cache"), this, 12));
        Button button4 = new Button(this);
        this.f.addView(button4, new LinearLayout.LayoutParams(-1, -1));
        button4.setText(getString(R.string.__res_0x7f115b0b));
        button4.setBackgroundColor(-1);
        button4.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS43S0100000_6(this, 628));
        if (this.g != null) {
            Button button5 = new Button(this);
            this.f.addView(button5, new LinearLayout.LayoutParams(-1, -1));
            button5.setText(getString(R.string.__res_0x7f115b10));
            button5.setBackgroundColor(-1);
            button5.setTextColor(-12556903);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, new ACListenerS43S0100000_6(this, 629));
        }
        BdpAppContext bdpAppContext = this.g;
        if (bdpAppContext != null && bdpAppContext.getAppInfo().getMetaInfo() != null) {
            Button button6 = new Button(this);
            this.f.addView(button6, new LinearLayout.LayoutParams(-1, -1));
            button6.setText(getString(R.string.__res_0x7f115b0f));
            button6.setBackgroundColor(-1);
            button6.setTextColor(-12556903);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button6, new ACListenerS43S0100000_6(this, 630));
        }
        if (this.g != null) {
            Button button7 = new Button(this);
            this.f.addView(button7, new LinearLayout.LayoutParams(-1, -1));
            button7.setText(getString(R.string.__res_0x7f115b11));
            button7.setBackgroundColor(-1);
            button7.setTextColor(-12556903);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button7, new ACListenerS43S0100000_6(this, 631));
        }
        EditText editText = new EditText(this);
        this.f.addView(editText, new LinearLayout.LayoutParams(-1, -1));
        editText.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        Button button8 = new Button(this);
        this.f.addView(button8, new LinearLayout.LayoutParams(-1, -1));
        button8.setText(getString(R.string.__res_0x7f115b24));
        button8.setBackgroundColor(-1);
        button8.setTextColor(-12556903);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button8, new ACListenerS40S0100000_2(editText, 4548));
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static StringBuilder W3(String str, File file, StringBuilder sb) {
        if (file != null && file.exists()) {
            sb.append(str);
            sb.append(file.getName());
            sb.append("\n");
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append("---");
                    W3(StringBuilderCache.release(sb2), file2, sb);
                }
            }
        }
        return sb;
    }
}
