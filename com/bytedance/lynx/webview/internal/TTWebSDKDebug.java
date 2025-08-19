package com.bytedance.lynx.webview.internal;

import O.O;
import X.C0B7O;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C21699319pM;
import X.C21701019pd;
import X.C21701619pj;
import X.C21702119po;
import X.C21702719pu;
import X.InterfaceC21706719qY;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.internal.TTWebSDKDebug;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes41.dex */
public class TTWebSDKDebug extends Activity {
    public Switch a;
    public TTWebSDKDebug b;
    public C21701019pd c;
    public TextView d;
    public TextView e;

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void LJ() throws IOException {
        LIZLLL();
        LIZ(getString(R.string.__res_0x7f113600));
        final C21701619pj c21701619pjLJ = C21701619pj.LJ();
        SdkSharedPrefs sdkSharedPrefs = TTWebContext.getInstance().getSdkSharedPrefs();
        sdkSharedPrefs.LIZIZ(sdkSharedPrefs.LIZLLL(), "clearUrl");
        synchronized (TTWebContext.class) {
        }
        TTWebContext.LJIIIZ().LJFF(new TTWebSdk.LoadListener() { // from class: X.19px
            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDecompress() {
                TTWebSDKDebug tTWebSDKDebug = this.LIZIZ;
                tTWebSDKDebug.LIZ(tTWebSDKDebug.getString(R.string.__res_0x7f110d21));
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDex2Oat() {
                TTWebSDKDebug tTWebSDKDebug = this.LIZIZ;
                tTWebSDKDebug.LIZ(tTWebSDKDebug.getString(R.string.__res_0x7f110d20));
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onSuccess() {
                Setting.LJIIJJI = false;
                TTWebSDKDebug tTWebSDKDebug = this.LIZIZ;
                tTWebSDKDebug.LIZ(tTWebSDKDebug.getString(R.string.__res_0x7f11b545));
                C21701619pj c21701619pj = c21701619pjLJ;
                C21701019pd c21701019pd = this.LIZIZ.c;
                C21701819pl c21701819pl = c21701619pj.LIZIZ;
                if (c21701819pl != null && c21701019pd != null) {
                    synchronized (c21701819pl.LIZ) {
                        ((HashSet) c21701819pl.LIZ).remove(c21701019pd);
                    }
                }
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDownloadProgress(long j, long j2) {
                TTWebSDKDebug tTWebSDKDebug = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ.getString(R.string.__res_0x7f111f35));
                sb.append(" ");
                sb.append((j * 100) / j2);
                sb.append("%");
                tTWebSDKDebug.LIZ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onFail(int i, String str) {
                Setting.LJIIJJI = false;
                TTWebSDKDebug tTWebSDKDebug = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ.getString(R.string.__res_0x7f111f36));
                sb.append(" code: ");
                sb.append(i);
                sb.append(" msg: ");
                sb.append(str);
                sb.append("|");
                sb.append(C21702119po.LIZJ());
                tTWebSDKDebug.LIZ(StringBuilderCache.release(sb));
                C21701619pj c21701619pj = c21701619pjLJ;
                C21701019pd c21701019pd = this.LIZIZ.c;
                C21701819pl c21701819pl = c21701619pj.LIZIZ;
                if (c21701819pl != null && c21701019pd != null) {
                    synchronized (c21701819pl.LIZ) {
                        ((HashSet) c21701819pl.LIZ).remove(c21701019pd);
                    }
                }
            }
        });
        LIZ(getString(R.string.__res_0x7f116b9b));
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.TTWebSDKDebug", "com_bytedance_lynx_webview_internal_TTWebSDKDebug_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ly.we.in.TTWebSDKDebug", "com_bytedance_lynx_webview_internal_TTWebSDKDebug_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.19pd] */
    public final void LIZJ() throws IOException {
        this.b = this;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d43c4);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._3_i_res_0x7f0ac496);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.p0z);
        this.e = textView;
        textView.setText(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C21702119po.LIZJ()));
        this.a = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._3zg_res_0x7f0ac260);
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.vh0);
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.u76);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.u7q), new View.OnClickListener() { // from class: X.19qn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NumberFormatException, IOException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC21708219qn.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00b9  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC21708219qn r23, android.view.View r24) throws java.lang.NumberFormatException, java.io.IOException {
                /*
                    Method dump skipped, instructions count: 490
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC21708219qn.LIZ(X.19qn, android.view.View):void");
            }
        });
        final C21701619pj c21701619pjLJ = C21701619pj.LJ();
        LIZLLL();
        this.a.setChecked(TTWebContext.getInstance().getSdkSharedPrefs().getEnableStatus());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new View.OnClickListener() { // from class: X.0B7S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0B7S.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0B7S c0b7s, View view) {
                String simpleName;
                c0b7s.getClass();
                TTWebContext.getInstance().getSdkSharedPrefs().LJIIL("Switched by SdkDebug", ((CompoundButton) view).isChecked());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0b7s.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$3", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById, new C0B7O(this));
        this.c = new InterfaceC21706719qY() { // from class: X.19pd
            @Override // X.InterfaceC21706719qY
            public final void LIZ(JSONObject jSONObject) {
                TTWebSDKDebug tTWebSDKDebug = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.getString(R.string.__res_0x7f117eb9));
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                sb.append("|");
                sb.append(C21702119po.LIZJ());
                tTWebSDKDebug.LIZ(StringBuilderCache.release(sb));
                TTWebSDKDebug tTWebSDKDebug2 = this.LIZ;
                tTWebSDKDebug2.LIZIZ(tTWebSDKDebug2.getString(R.string.__res_0x7f117eb9));
            }

            @Override // X.InterfaceC21706719qY
            public final void LIZIZ(JSONObject jSONObject, boolean z) throws IOException {
                String strLJI = TTWebContext.getInstance().getSdkSharedPrefs().LJI("uptoSoVersioncode", "0620010001");
                String strLIZJ = TTWebContext.getInstance().getSdkSharedPrefs().LIZJ();
                try {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "sdk_upto_so_versioncode");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "sdk_upto_so_md5");
                    Setting.LIZLLL().LJIILLIIL(jSONObject);
                    if (strLJI.equals(string) && strLIZJ.equals(string2)) {
                        TTWebSDKDebug tTWebSDKDebug = this.LIZ;
                        tTWebSDKDebug.LIZIZ(tTWebSDKDebug.getString(R.string.__res_0x7f114f60));
                        return;
                    }
                    TTWebSDKDebug tTWebSDKDebug2 = this.LIZ;
                    tTWebSDKDebug2.LIZIZ(tTWebSDKDebug2.getString(R.string.__res_0x7f113600));
                    this.LIZ.LJ();
                    Setting settingLIZLLL = Setting.LIZLLL();
                    if (settingLIZLLL.LIZ == null || settingLIZLLL.LJII("sdk_upto_so_md5").equals(Setting.LJIILL.LIZJ())) {
                        return;
                    }
                    settingLIZLLL.LJIILIIL(0L);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$5", "onConfigLoaded", "org/json/JSONException", ProfileManager.VERSION);
                    TTWebSDKDebug tTWebSDKDebug3 = this.LIZ;
                    new StringBuilder();
                    tTWebSDKDebug3.LIZIZ(O.C(this.LIZ.getString(R.string.__res_0x7f117353), e.toString()));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById2, new View.OnClickListener() { // from class: X.12d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC19839112d0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC19839112d0 viewOnClickListenerC19839112d0, View view) {
                String simpleName;
                viewOnClickListenerC19839112d0.b.LIZ("");
                Setting.LJIIJJI = true;
                TTWebContext.LJJ = true;
                c21701619pjLJ.LIZ(viewOnClickListenerC19839112d0.b.c);
                c21701619pjLJ.LJIIIIZZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC19839112d0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$6", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final Switch r3 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._3y7_res_0x7f0ac253);
        final File file = new File(C21702719pu.LJFF(), "ttnet_boe.flag");
        r3.setChecked(file.exists());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, new View.OnClickListener() { // from class: X.05iI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1469105iI.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1469105iI viewOnClickListenerC1469105iI, View view) throws IOException {
                String simpleName;
                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
                viewOnClickListenerC1469105iI.getClass();
                try {
                    if (((CompoundButton) view).isChecked()) {
                        zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = file.createNewFile();
                    } else {
                        zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$7", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$7__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (!zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
                    viewOnClickListenerC1469105iI.c.LIZIZ("modify ttnet_boe.flag failed");
                    r3.setChecked(file.exists());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1469105iI.toString());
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
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.TTWebSDKDebug$7", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final Switch r32 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.hpo);
        final File file2 = new File(C21702719pu.LIZ(), "webview-command-line");
        r32.setChecked(file2.exists());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r32, new View.OnClickListener() { // from class: X.0HvT
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC460840HvT.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC460840HvT viewOnClickListenerC460840HvT, View view) throws IOException {
                String simpleName;
                String str;
                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
                viewOnClickListenerC460840HvT.getClass();
                boolean zIsChecked = ((CompoundButton) view).isChecked();
                try {
                    if (zIsChecked) {
                        zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = file2.createNewFile();
                        String packageName = view.getContext().getPackageName();
                        String str2 = String.format("_ --log-net-log=\"/data/user/0/%s/app_webviewbytedance_%s/netlog.json\" --net-log-capture-mode=\"Default\"", packageName, packageName, packageName, packageName);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(str2.getBytes(StandardCharsets.UTF_8));
                        fileOutputStream.close();
                    } else {
                        zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$8", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$8__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (!zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
                    TTWebSDKDebug tTWebSDKDebug = viewOnClickListenerC460840HvT.c;
                    if (zIsChecked) {
                        str = "enable netlog failed.";
                    } else {
                        str = "disable netlog failed.";
                    }
                    tTWebSDKDebug.LIZIZ(str);
                    r32.setChecked(file2.exists());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC460840HvT.toString());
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
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.TTWebSDKDebug$8", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Switch r33 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.x_6_res_0x7f0a9ea2);
        r33.setChecked(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("should_override_origin_setting_for_debug", false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r33, new View.OnClickListener() { // from class: X.0B7T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0B7T.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0B7T c0b7t, View view) {
                String simpleName;
                c0b7t.getClass();
                TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putBoolean("should_override_origin_setting_for_debug", ((CompoundButton) view).isChecked()).apply();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0b7t.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$9", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Switch r1 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.fsa);
        r1.setChecked(EventStatistics.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, new View.OnClickListener() { // from class: X.056T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C056T.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C056T c056t, View view) {
                String simpleName;
                LinkedList<Map<String, Object>> linkedList;
                c056t.getClass();
                boolean zIsChecked = ((CompoundButton) view).isChecked();
                EventStatistics.LIZJ = zIsChecked;
                if (!zIsChecked && (linkedList = EventStatistics.LIZLLL) != null) {
                    linkedList.clear();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c056t.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug$10", "com_bytedance_lynx_webview_internal_TTWebSDKDebug$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.TTWebSDKDebug.LIZLLL():void");
    }

    public final void LIZ(final String str) {
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.0B7R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTWebSDKDebug tTWebSDKDebug = this.b;
                if (tTWebSDKDebug.b != null) {
                    TextView textView = tTWebSDKDebug.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.b.getString(R.string.__res_0x7f111f38));
                    sb.append(str);
                    textView.setText(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public final void LIZIZ(final String str) {
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.0B7Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTWebSDKDebug tTWebSDKDebug = this.b.b;
                if (tTWebSDKDebug != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(tTWebSDKDebug, str, 0));
                }
            }
        });
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws NoSuchAlgorithmException, IOException {
        String strLIZ;
        String str;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebSDKDebug", "INVOKESPECIAL_com_bytedance_lynx_webview_internal_TTWebSDKDebug_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Intent intent = getIntent();
        if (intent.getBooleanExtra("forDebug", false)) {
            LIZJ();
            return;
        }
        String stringExtra = intent.getStringExtra("token");
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
            return;
        }
        try {
            byte[] bytes = String.valueOf(System.currentTimeMillis() / 10000000).getBytes("utf-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            strLIZ = C21699319pM.LIZ(messageDigest.digest());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.TTWebSDKDebug", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            strLIZ = "";
        }
        if (!strLIZ.equals(stringExtra)) {
            if (System.currentTimeMillis() % 10000000 < 180000) {
                str = "二维码可能刚刚过期, 请刷新网址再试。";
            } else {
                str = "请检查手机时间是否正确";
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(TTWebContext.getInstance().LIZ, str, 1));
            finish();
            return;
        }
        LIZJ();
        String stringExtra2 = getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty(stringExtra2)) {
            try {
                for (String str2 : new URL(stringExtra2).getQuery().split("&")) {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length == 2 && strArrSplit[0].equals("setting")) {
                        Setting.LIZLLL().LIZ(new JSONObject(URLDecoder.decode(strArrSplit[1], "UTF-8")));
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.TTWebSDKDebug", "applyJsonConfig", "java/lang/Exception", ProfileManager.VERSION);
                LIZIZ("配置应用失败" + e3);
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
