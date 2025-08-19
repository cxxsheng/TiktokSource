package com.ss.android.ugc.aweme.update;

import O.O;
import X.AnonymousClass1204;
import X.C0I88;
import X.C0WHN;
import X.C0XNL;
import X.C120J;
import X.C120L;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19818512Zg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS76S0100000_39;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.clientreport.data.Config;
import defpackage.v2;
import java.io.File;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class UpdateActivity extends C0WHN implements WeakHandler.IHandler {
    public UpdateHelper b;
    public WeakHandler c;
    public C120J d;
    public String e;
    public Button f;
    public Button g;
    public Button h;
    public Button i;
    public Button j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f13666m;
    public TextView n;
    public View o;
    public View p;
    public TextView q;
    public String r = "";

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C120J c120j = this.d;
        if (c120j != null) {
            c120j.LIZLLL();
        }
    }

    public final void Z3() {
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        this.g.setVisibility(8);
        this.f.setVisibility(8);
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void X3() {
        String str;
        UpdateHelper updateHelper = this.b;
        synchronized (updateHelper) {
            if (!updateHelper.LJIIJ) {
                updateHelper.LJIIL();
                updateHelper.LJIIJ = true;
            }
            str = updateHelper.LJIIZILJ;
        }
        String strLJIILJJIL = UpdateHelper.LJIILJJIL(str);
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        this.q.setText(strLJIILJJIL);
    }

    public final void d4() {
        this.k.setText(String.format(getString(R.string.__res_0x7f118586), this.e));
        this.o.setVisibility(8);
        this.l.setVisibility(8);
        this.p.setVisibility(4);
        Z3();
        this.f.setVisibility(0);
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.UpdateActivity", "com_ss_android_ugc_aweme_update_UpdateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.upd.UpdateActivity", "com_ss_android_ugc_aweme_update_UpdateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() {
        String strLJ = this.b.LJ();
        this.k.setText(String.format(getString(R.string.__res_0x7f118583), this.e, strLJ));
        this.p.setVisibility(0);
        X3();
        Z3();
        this.j.setVisibility(0);
        this.f.setVisibility(0);
        this.o.setVisibility(0);
        this.l.setVisibility(0);
        this.f13666m.setProgress(0);
        this.n.setText(" ");
    }

    public final void a4() {
        if (this.b.LJIIJJI()) {
            C120J c120j = this.d;
            if (c120j != null) {
                c120j.LIZLLL();
            }
            C120J c120j2 = new C120J(this);
            this.d = c120j2;
            ThreadMethodProxy.start(c120j2);
            c4();
            return;
        }
        if (!this.b.LJIIJ()) {
            d4();
            return;
        }
        if (this.b.LJII() != null) {
            String strLJ = this.b.LJ();
            this.k.setText(String.format(getString(R.string.__res_0x7f118587), this.e, strLJ));
            this.o.setVisibility(0);
            this.l.setVisibility(8);
            this.p.setVisibility(0);
            X3();
            Z3();
            this.i.setVisibility(0);
            this.g.setVisibility(0);
            return;
        }
        String strLJ2 = this.b.LJ();
        if (strLJ2 == null) {
            strLJ2 = "";
        }
        this.k.setText(String.format(getString(R.string.__res_0x7f118583), this.e, strLJ2));
        this.o.setVisibility(0);
        this.l.setVisibility(8);
        this.p.setVisibility(0);
        X3();
        Z3();
        this.h.setVisibility(0);
        this.g.setVisibility(0);
    }

    public static String Y3(long j) {
        if (j >= Config.DEFAULT_MAX_FILE_LENGTH) {
            return String.format("%.2f MB", Float.valueOf(j / 1048576.0f));
        }
        if (j >= 1024) {
            return String.format("%.2f KB", Float.valueOf(j / 1024.0f));
        }
        return String.format("%d B", Long.valueOf(j));
    }

    public final void h4(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
        if (!this.b.LJIIJ()) {
            d4();
            return;
        }
        AnonymousClass1204 anonymousClass1204 = this.b.LJ;
        if (anonymousClass1204 != null) {
            anonymousClass1204.sendEmptyMessage(11);
        }
        File fileLJII = this.b.LJII();
        if (fileLJII != null) {
            AnonymousClass1204 anonymousClass12042 = this.b.LJ;
            if (anonymousClass12042 != null) {
                anonymousClass12042.sendEmptyMessage(10);
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(1);
            intent.setDataAndType(C0I88.LIZ(this, fileLJII), "application/vnd.android.package-archive");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            finish();
            return;
        }
        this.b.LJIJJ(bDNetworkTagContextProviderAdapter, true);
        C120J c120j = this.d;
        if (c120j != null) {
            c120j.LIZLLL();
        }
        C120J c120j2 = new C120J(this);
        this.d = c120j2;
        ThreadMethodProxy.start(c120j2);
        c4();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C120L c120l;
        int i;
        if (!isViewValid()) {
            return;
        }
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 == 2) {
                a4();
                return;
            }
            return;
        }
        Object obj = message.obj;
        if (obj != null && (obj instanceof C120L)) {
            c120l = (C120L) obj;
        } else {
            c120l = new C120L();
        }
        long j = c120l.LIZ;
        long j2 = c120l.LIZIZ;
        String strY3 = this.r;
        if (j > 0) {
            i = 10;
        } else {
            i = 0;
        }
        if (j2 > 0) {
            strY3 = Y3(j2);
            i = (int) ((100 * j) / j2);
            if (i > 99) {
                i = 99;
            }
        }
        new StringBuilder();
        String strY32 = Y3(j);
        this.f13666m.setProgress(i);
        this.n.setText(O.C(strY32, " / ", strY3));
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        Bundle extras;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4412);
        UpdateHelper.LJIIIIZZ();
        this.b = UpdateHelper.LJJJ;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "UpdateActivity_com_ss_android_ugc_aweme_update_UpdateActivity__onCreate$___twin____mHandler");
        this.c = weakHandler;
        this.e = AppContextManager.INSTANCE.getStringAppName();
        this.r = getString(R.string.__res_0x7f11858b);
        this.k = (TextView) findViewById(R.id.update_title);
        this.o = findViewById(R.id.s4b);
        this.l = findViewById(R.id.uv6);
        this.f13666m = (ProgressBar) findViewById(R.id.progress);
        this.n = (TextView) findViewById(R.id.e8);
        this.p = findViewById(R.id._4_p_res_0x7f0aca9e);
        this.q = (TextView) findViewById(R.id._4_o_res_0x7f0aca9d);
        Button button = (Button) findViewById(R.id.back_btn);
        this.f = button;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 4354));
        Button button2 = (Button) findViewById(R.id.cancel_btn);
        this.g = button2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(this, 4355));
        Button button3 = (Button) findViewById(R.id._3vf_res_0x7f0ac1bf);
        this.h = button3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.update.UpdateActivity.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                UpdateActivity.this.h4(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.UpdateActivity.3.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                });
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.UpdateActivity$3", "com_ss_android_ugc_aweme_update_UpdateActivity$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Button button4 = (Button) findViewById(R.id.y6j);
        this.j = button4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS76S0100000_39(this, 22));
        Button button5 = (Button) findViewById(R.id.l0y);
        this.i = button5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.update.UpdateActivity.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                UpdateActivity.this.h4(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.UpdateActivity.5.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                });
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.UpdateActivity$5", "com_ss_android_ugc_aweme_update_UpdateActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        a4();
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && extras.getBoolean("from_update_avail")) {
            C19818512Zg.onEvent(this, "more_tab", "notify_version_click");
        }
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
