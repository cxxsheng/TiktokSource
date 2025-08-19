package com.tt.miniapp.guide;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.IBackPress;
import com.tt.miniapp.guide.reenter.FileConfig;
import com.tt.miniapp.guide.reenter.ReenterDialog;
import com.tt.miniapp.guide.reenter.ReenterSetting;
import com.tt.miniapp.popup.BdpDialogFragmentPopupTask;
import com.tt.miniapp.popup.BdpPopupService;
import com.tt.miniapp.popup.IPopupTask;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.thread.ThreadUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ReenterGuideHelper extends ContextService<BdpAppContext> implements IBackPress {
    public static final int DEFAULT_COUNT = 0;
    public static final long MILLIS_GAP = 86400000;
    public String sPreloadImage;
    public long sShowTimestamp;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public ReenterGuideHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void callback(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public FileConfig getFileConfig(final Context context) {
        FutureTask futureTask = new FutureTask(new Callable<FileConfig>() { // from class: com.tt.miniapp.guide.ReenterGuideHelper.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FileConfig call() {
                return ReenterGuideHelper.this.readFromFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), ".reuse_cnt"));
            }
        });
        ThreadPools.defaults().execute(futureTask);
        try {
            return (FileConfig) futureTask.get(1800L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree", "gficon", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("__Reenter__Helper", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.tt.miniapp.guide.reenter.FileConfig readFromFile(java.io.File r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.guide.ReenterGuideHelper.readFromFile(java.io.File):com.tt.miniapp.guide.reenter.FileConfig");
    }

    public void updateFileConfig(final Context context, final boolean z) {
        ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.guide.ReenterGuideHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("__Reenter__Helper", "r64091: updateFileConfig");
                }
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), ".reuse_cnt");
                FileConfig fileConfig = ReenterGuideHelper.this.getFileConfig(context);
                if (fileConfig == null) {
                    return;
                }
                if (z) {
                    fileConfig.gameCnt++;
                } else {
                    fileConfig.appCnt++;
                }
                ReenterGuideHelper reenterGuideHelper = ReenterGuideHelper.this;
                fileConfig.timestamp = reenterGuideHelper.sShowTimestamp;
                reenterGuideHelper.writeToFile(file, fileConfig);
            }
        }, ThreadPools.longIO());
    }

    private boolean prepareFileFailed(File file, boolean z) throws Throwable {
        if (file == null) {
            return true;
        }
        if (file.exists()) {
            return false;
        }
        try {
            if (file.createNewFile() && z) {
                writeToFile(file, new FileConfig());
            }
            return false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree", "pre2fifai", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("__Reenter__Helper", e);
            return true;
        }
    }

    private ReenterSetting getSetting(Context context, boolean z) {
        JSONObject jSONObject;
        ReenterSetting reenterSetting = new ReenterSetting();
        if (z) {
            jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_REENTER_TIPS, Settings.BdpReenterTips.TMG);
        } else {
            jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_REENTER_TIPS, Settings.BdpReenterTips.TMA);
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("r64091: setting json: ");
            sb.append(String.valueOf(jSONObject));
            BdpLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
        }
        if (jSONObject == null) {
            return reenterSetting;
        }
        reenterSetting.image = jSONObject.optString("image", reenterSetting.image);
        reenterSetting.buttonColor = jSONObject.optString("buttonColor", reenterSetting.buttonColor);
        reenterSetting.buttonText = jSONObject.optString("buttonText", reenterSetting.buttonText);
        reenterSetting.title = jSONObject.optString(MiPushMessage.KEY_TITLE, reenterSetting.title);
        reenterSetting.count = jSONObject.optInt("count", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("blackList");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    reenterSetting.blackList.add(strOptString);
                }
            }
        }
        reenterSetting.styleCode = jSONObject.optInt("styleCode", 0);
        return reenterSetting;
    }

    public boolean checkReenterGuideTip(Activity activity, Runnable runnable) {
        ReenterSetting reenterSettingCheckNull4Stop;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip");
        }
        if (!(activity instanceof FragmentActivity) || activity.isFinishing() || activity.isDestroyed() || (reenterSettingCheckNull4Stop = checkNull4Stop(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), getAppContext().getAppInfo())) == null) {
            return false;
        }
        if (!TextUtils.equals(this.sPreloadImage, reenterSettingCheckNull4Stop.image)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip: can't dialog(!preload)");
            }
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("r64091: checkReenterGuideTip: dialog(cnt=");
            sb.append(reenterSettingCheckNull4Stop.nowCnt);
            sb.append(",max=");
            sb.append(reenterSettingCheckNull4Stop.count);
            sb.append(")");
            BdpLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
        }
        showGuideDialog((FragmentActivity) activity, runnable, reenterSettingCheckNull4Stop, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeToFile(java.io.File r14, com.tt.miniapp.guide.reenter.FileConfig r15) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "wrtfi"
            java.lang.String r3 = "c.tt.m.gu.ree"
            java.lang.String r5 = "__Reenter__Helper"
            com.tt.miniapphost.util.TimeMeter r12 = com.tt.miniapphost.util.TimeMeter.newAndStart()
            r4 = 0
            boolean r0 = r13.prepareFileFailed(r14, r4)
            if (r0 == 0) goto L17
            return
        L17:
            r11 = 0
            r2 = 1
            java.io.RandomAccessFile r10 = new java.io.RandomAccessFile     // Catch: java.io.IOException -> L44 java.lang.Throwable -> Lcc
            java.lang.String r0 = "rw"
            r10.<init>(r14, r0)     // Catch: java.io.IOException -> L44 java.lang.Throwable -> Lcc
            java.nio.channels.FileChannel r0 = r10.getChannel()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La8
            java.nio.channels.FileLock r11 = r0.lock()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La8
            r15.cfg2File(r14)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La8
            if (r11 == 0) goto L3c
            r11.release()     // Catch: java.io.IOException -> L31
            goto L3c
        L31:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
        L3c:
            r10.close()     // Catch: java.io.IOException -> L73
            goto L7e
        L40:
            r9 = move-exception
            r1 = r11
            r11 = r10
            goto L46
        L44:
            r9 = move-exception
            r1 = r11
        L46:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r3, r6, r7, r8)     // Catch: java.lang.Throwable -> La4
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> La4
            r0[r4] = r9     // Catch: java.lang.Throwable -> La4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L61
            r1.release()     // Catch: java.io.IOException -> L56
            goto L61
        L56:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
        L61:
            if (r11 == 0) goto L7e
            r11.close()     // Catch: java.io.IOException -> L67
            goto L7e
        L67:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
            goto L7e
        L73:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
        L7e:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            if (r0 == 0) goto La3
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "r64091: writeT2File: "
            r2.<init>(r0)
            r2.append(r15)
            java.lang.String r0 = ", ms: "
            r2.append(r0)
            long r0 = com.tt.miniapphost.util.TimeMeter.stop(r12)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r3[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r3)
        La3:
            return
        La4:
            r9 = move-exception
            r10 = r11
            r11 = r1
            goto La9
        La8:
            r9 = move-exception
        La9:
            if (r11 == 0) goto Lba
            r11.release()     // Catch: java.io.IOException -> Laf
            goto Lba
        Laf:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
        Lba:
            if (r10 == 0) goto Lcd
            r10.close()     // Catch: java.io.IOException -> Lc0
            throw r9
        Lc0:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
            throw r9
        Lcc:
            r9 = move-exception
        Lcd:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.guide.ReenterGuideHelper.writeToFile(java.io.File, com.tt.miniapp.guide.reenter.FileConfig):void");
    }

    private ReenterSetting checkNull4Stop(Context context, IAppInfo iAppInfo) {
        boolean z;
        boolean z2 = true;
        if (context != null && iAppInfo != null) {
            ReenterSetting setting = getSetting(context, false);
            if (!TextUtils.isEmpty(setting.image) && setting.count > 0 && !TextUtils.isEmpty(setting.title) && !TextUtils.isEmpty(setting.buttonColor) && !TextUtils.isEmpty(setting.buttonText)) {
                if (!setting.blackList.isEmpty() && setting.blackList.contains(iAppInfo.getAppId())) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("__Reenter__Helper", "r64091: checkNull4Stop: app is in blacklist");
                    }
                    return null;
                }
                FileConfig fileConfig = getFileConfig(context);
                if (fileConfig != null && fileConfig.appCnt >= 0) {
                    setting.nowCnt = Integer.MIN_VALUE;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Integer.MIN_VALUE < setting.count && jCurrentTimeMillis > fileConfig.timestamp + MILLIS_GAP) {
                        return setting;
                    }
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("r64091: checkNull4Stop: need't dialog(cnt=");
                        sb.append(Integer.MIN_VALUE);
                        sb.append(",max=");
                        sb.append(setting.count);
                        sb.append(";tg:");
                        sb.append(jCurrentTimeMillis - fileConfig.timestamp);
                        sb.append(" )");
                        BdpLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
                    }
                    return null;
                }
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("r64091: checkNull4Stop: can't dialog(cnt=");
                    sb2.append(Integer.MIN_VALUE);
                    sb2.append(",cgf=");
                    sb2.append(fileConfig);
                    sb2.append(")");
                    BdpLogger.d("__Reenter__Helper", StringBuilderCache.release(sb2));
                }
                return null;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("r64091: checkNull4Stop: ");
                sb3.append(setting);
                BdpLogger.d("__Reenter__Helper", StringBuilderCache.release(sb3));
            }
            return null;
        }
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[1];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("r64091: checkNull4Stop: ctx null?");
            if (context == null) {
                z = true;
            } else {
                z = false;
            }
            sb4.append(z);
            sb4.append(", info null?");
            if (iAppInfo != null) {
                z2 = false;
            }
            sb4.append(z2);
            objArr[0] = StringBuilderCache.release(sb4);
            BdpLogger.d("__Reenter__Helper", objArr);
        }
        return null;
    }

    @Override // com.tt.frontendapiinterface.IBackPress
    public boolean onBackPressed(final int i, final ExitReason exitReason, final String str) {
        Activity currentActivity;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip");
        }
        if (i == 3 || (currentActivity = getAppContext().getCurrentActivity()) == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return false;
        }
        return checkReenterGuideTip(currentActivity, new Runnable() { // from class: com.tt.miniapp.guide.ReenterGuideHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((LaunchScheduler) ReenterGuideHelper.this.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, exitReason, str);
            }
        });
    }

    private void showGuideDialog(FragmentActivity fragmentActivity, final Runnable runnable, ReenterSetting reenterSetting, final boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("key_image_uri", reenterSetting.image);
        bundle.putString("key_text_title", reenterSetting.title);
        bundle.putString("key_btn_color", reenterSetting.buttonColor);
        bundle.putString("key_btn_text", reenterSetting.buttonText);
        bundle.putInt("key_layout_style", reenterSetting.styleCode);
        ReenterDialog reenterDialog = new ReenterDialog();
        reenterDialog.setArguments(bundle);
        reenterDialog.setAppContext(getAppContext());
        this.sShowTimestamp = System.currentTimeMillis();
        reenterDialog.setDismissCallback(new ReenterDialog.DismissCallback() { // from class: com.tt.miniapp.guide.ReenterGuideHelper.2
            @Override // com.tt.miniapp.guide.reenter.ReenterDialog.DismissCallback
            public void onDismiss() {
                ReenterGuideHelper.this.callback(runnable);
                ReenterGuideHelper reenterGuideHelper = ReenterGuideHelper.this;
                reenterGuideHelper.updateFileConfig(reenterGuideHelper.getAppContext().getApplicationContext(), z);
            }
        });
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            try {
                ((BdpPopupService) getAppContext().getService(BdpPopupService.class)).submit(new BdpDialogFragmentPopupTask(reenterDialog, fragmentActivity, IPopupTask.Const.getPRIORITY_REENTER()));
                return;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.gu.ree", "sgudi", "java/lang/IllegalStateException", ProfileManager.VERSION);
                BdpLogger.e("__Reenter__Helper", "show reenter dialog exp", e);
                callback(runnable);
                return;
            }
        }
        callback(runnable);
    }
}
