package com.minigame.merge.miniapp.guide;

import X.C0J9U;
import X.C0JJS;
import X.C1780470wKA;
import X.C1797210wlA;
import X.C1797240wlD;
import X.C1797280wlH;
import X.C485420Iu1;
import X.C496360JRv;
import X.InterfaceC1797330wlM;
import Y.ACallableS128S0200000_35;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.minigame.merge.miniapp.guide.reenter.ReenterDialog;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ReenterGuideHelper extends ContextService<BdpAppContext> {
    public static final int DEFAULT_COUNT = 0;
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

    public C1780470wKA getFileConfig(Context context) {
        FutureTask futureTask = new FutureTask(new ACallableS128S0200000_35(context, this, 5));
        ThreadPools.defaults().execute(futureTask);
        try {
            return (C1780470wKA) futureTask.get(1800L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree", "gficon", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("__Reenter__Helper", e);
            return null;
        }
    }

    public boolean onBackPressed(final int i) {
        Activity currentActivity;
        AppBrandLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip");
        if (i == 3 || (currentActivity = getAppContext().getCurrentActivity()) == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return false;
        }
        return checkReenterGuideTip(currentActivity, new Runnable() { // from class: X.0Ipg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((LaunchScheduler) this.b.getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, ExitReason.POPUP, "ReenterGuide");
            }
        });
    }

    public void preload(Context context) {
        AppBrandLogger.d("__Reenter__Helper", "r64091: preload");
        this.sPreloadImage = null;
        final C1797210wlA c1797210wlALIZ = LIZ(context, getAppContext().getAppInfo());
        if (c1797210wlALIZ == null) {
            AppBrandLogger.d("__Reenter__Helper", "r64091: need't preload");
            return;
        }
        Resources resources = ResUtils.getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b5);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b4);
        int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(context, true);
        float fLIZIZ = (dimensionPixelSize2 / dimensionPixelSize) * C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        float fLIZIZ2 = C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        final ImageView imageView = new ImageView(context);
        int i = (int) fLIZIZ2;
        int i2 = (int) fLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(i, i2));
        AppBrandLogger.d("__Reenter__Helper", "r64091: preload start.");
        try {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(c1797210wlALIZ.LIZ);
            bdpLoadImageOptions.placeholder(new ColorDrawable(0));
            bdpLoadImageOptions.resize(i, i2);
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0wlB
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                    this.LIZJ.sPreloadImage = c1797210wlALIZ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("r64091: preload: succeed.");
                    sb.append(imageView.hashCode());
                    AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception exc) {
                    this.LIZJ.sPreloadImage = null;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("r64091: preload: failed.");
                    sb.append(imageView.hashCode());
                    AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
                }
            });
            bdpLoadImageOptions.into(imageView);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree", "pre", "java/lang/RuntimeException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("__Reenter__Helper", "r64091: preload error", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1780470wKA readFromFile(java.io.File r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.guide.ReenterGuideHelper.readFromFile(java.io.File):X.0wKA");
    }

    public void updateFileConfig(final Context context, final boolean z) {
        C0J9U.LJFF(new Runnable() { // from class: X.0wKr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                AppBrandLogger.d("__Reenter__Helper", "r64091: updateFileConfig");
                File file = new File(MglStorageUtils.getCtxFilesDir(context, null), ".reuse_cnt");
                C1780470wKA fileConfig = this.c.getFileConfig(context);
                if (fileConfig == null) {
                    return;
                }
                if (z) {
                    fileConfig.LIZJ++;
                } else {
                    fileConfig.LIZIZ++;
                }
                ReenterGuideHelper reenterGuideHelper = this.c;
                fileConfig.LIZ = reenterGuideHelper.sShowTimestamp;
                reenterGuideHelper.writeToFile(file, fileConfig);
            }
        }, ThreadPools.longIO(), true);
    }

    public final boolean prepareFileFailed(File file, boolean z) throws Throwable {
        if (file == null) {
            return true;
        }
        if (file.exists()) {
            return false;
        }
        try {
            if (file.createNewFile() && z) {
                writeToFile(file, new C1780470wKA());
            }
            return false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree", "pre2fifai", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("__Reenter__Helper", e);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeToFile(java.io.File r14, X.C1780470wKA r15) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "wrtfi"
            java.lang.String r3 = "c.mi.me.m.gu.ree"
            java.lang.String r5 = "__Reenter__Helper"
            com.tt.miniapphost.util.TimeMeter r12 = com.tt.miniapphost.util.TimeMeter.newAndStart()
            r4 = 0
            boolean r0 = r13.prepareFileFailed(r14, r4)
            if (r0 == 0) goto L17
            return
        L17:
            r11 = 0
            r2 = 1
            java.io.RandomAccessFile r10 = new java.io.RandomAccessFile     // Catch: java.io.IOException -> L44 java.lang.Throwable -> Lc8
            java.lang.String r0 = "rw"
            r10.<init>(r14, r0)     // Catch: java.io.IOException -> L44 java.lang.Throwable -> Lc8
            java.nio.channels.FileChannel r0 = r10.getChannel()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La4
            java.nio.channels.FileLock r11 = r0.lock()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La4
            r15.LIZ(r14)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> La4
            if (r11 == 0) goto L3c
            r11.release()     // Catch: java.io.IOException -> L31
            goto L3c
        L31:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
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
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r3, r6, r7, r8)     // Catch: java.lang.Throwable -> La0
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> La0
            r0[r4] = r9     // Catch: java.lang.Throwable -> La0
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)     // Catch: java.lang.Throwable -> La0
            if (r1 == 0) goto L61
            r1.release()     // Catch: java.io.IOException -> L56
            goto L61
        L56:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
        L61:
            if (r11 == 0) goto L7e
            r11.close()     // Catch: java.io.IOException -> L67
            goto L7e
        L67:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
            goto L7e
        L73:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
        L7e:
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
            com.tt.miniapphost.AppBrandLogger.d(r5, r3)
            return
        La0:
            r9 = move-exception
            r10 = r11
            r11 = r1
            goto La5
        La4:
            r9 = move-exception
        La5:
            if (r11 == 0) goto Lb6
            r11.release()     // Catch: java.io.IOException -> Lab
            goto Lb6
        Lab:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
        Lb6:
            if (r10 == 0) goto Lc9
            r10.close()     // Catch: java.io.IOException -> Lbc
            throw r9
        Lbc:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r6, r7, r8)
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r0[r4] = r1
            com.tt.miniapphost.AppBrandLogger.e(r5, r0)
            throw r9
        Lc8:
            r9 = move-exception
        Lc9:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.guide.ReenterGuideHelper.writeToFile(java.io.File, X.0wKA):void");
    }

    public final C1797210wlA LIZ(Context context, IAppInfo iAppInfo) {
        boolean z;
        JSONObject jSONObjectLIZLLL;
        int i;
        boolean z2 = true;
        if (context != null && iAppInfo != null) {
            boolean zIsGame = iAppInfo.isGame();
            C1797210wlA c1797210wlA = new C1797210wlA();
            if (zIsGame) {
                jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_REENTER_TIPS, GameSettings.BdpReenterTips.TMG);
            } else {
                jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_REENTER_TIPS, GameSettings.BdpReenterTips.TMA);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("r64091: setting json: ");
            sb.append(String.valueOf(jSONObjectLIZLLL));
            AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
            if (jSONObjectLIZLLL != null) {
                c1797210wlA.LIZ = jSONObjectLIZLLL.optString("image", c1797210wlA.LIZ);
                c1797210wlA.LIZJ = jSONObjectLIZLLL.optString("buttonColor", c1797210wlA.LIZJ);
                c1797210wlA.LIZLLL = jSONObjectLIZLLL.optString("buttonText", c1797210wlA.LIZLLL);
                c1797210wlA.LIZIZ = jSONObjectLIZLLL.optString(MiPushMessage.KEY_TITLE, c1797210wlA.LIZIZ);
                c1797210wlA.LJ = jSONObjectLIZLLL.optInt("count", 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("blackList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            c1797210wlA.LJFF.add(strOptString);
                        }
                    }
                }
                c1797210wlA.LJI = jSONObjectLIZLLL.optInt("styleCode", 0);
            }
            if (!TextUtils.isEmpty(c1797210wlA.LIZ) && c1797210wlA.LJ > 0 && !TextUtils.isEmpty(c1797210wlA.LIZIZ) && !TextUtils.isEmpty(c1797210wlA.LIZJ) && !TextUtils.isEmpty(c1797210wlA.LIZLLL)) {
                if (!c1797210wlA.LJFF.isEmpty() && c1797210wlA.LJFF.contains(iAppInfo.getAppId())) {
                    AppBrandLogger.d("__Reenter__Helper", "r64091: checkNull4Stop: app is in blacklist");
                    return null;
                }
                C1780470wKA fileConfig = getFileConfig(context);
                if (fileConfig != null) {
                    if (iAppInfo.isGame()) {
                        i = fileConfig.LIZJ;
                    } else {
                        i = fileConfig.LIZIZ;
                    }
                    if (i >= 0) {
                        c1797210wlA.LJII = i;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (i < c1797210wlA.LJ && jCurrentTimeMillis > fileConfig.LIZ + 86400000) {
                            return c1797210wlA;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("r64091: checkNull4Stop: need't dialog(cnt=");
                        sb2.append(i);
                        sb2.append(",max=");
                        sb2.append(c1797210wlA.LJ);
                        sb2.append(";tg:");
                        sb2.append(jCurrentTimeMillis - fileConfig.LIZ);
                        sb2.append(" )");
                        AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb2));
                        return null;
                    }
                } else {
                    i = Integer.MIN_VALUE;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("r64091: checkNull4Stop: can't dialog(cnt=");
                sb3.append(i);
                sb3.append(",cgf=");
                sb3.append(fileConfig);
                sb3.append(")");
                AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb3));
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("r64091: checkNull4Stop: ");
            sb4.append(c1797210wlA);
            AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb4));
            return null;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("r64091: checkNull4Stop: ctx null?");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb5.append(z);
        sb5.append(", info null?");
        if (iAppInfo != null) {
            z2 = false;
        }
        sb5.append(z2);
        objArr[0] = StringBuilderCache.release(sb5);
        AppBrandLogger.d("__Reenter__Helper", objArr);
        return null;
    }

    public boolean checkReenterGuideTip(Activity activity, Runnable runnable) {
        AppBrandLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip");
        if (((IGameLiveService) getAppContext().getService(IGameLiveService.class)).handleUserQuit(runnable)) {
            AppBrandLogger.d("__Reenter__Helper", "checkReenterGuideTip: handled by game-live");
            return true;
        }
        if (!(activity instanceof FragmentActivity) || activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        IAppInfo appInfo = getAppContext().getAppInfo();
        String appId = appInfo.getAppId();
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        if (appInfo.isGame() && bdpMiniAppService != null && !TextUtils.isEmpty(appId) && bdpMiniAppService.showReenterDialog(getAppContext(), activity, appId, runnable)) {
            return true;
        }
        C1797210wlA c1797210wlALIZ = LIZ(HostAppInfoUtil.getHostApplication(), appInfo);
        if (c1797210wlALIZ == null) {
            return false;
        }
        if (!TextUtils.equals(this.sPreloadImage, c1797210wlALIZ.LIZ)) {
            AppBrandLogger.d("__Reenter__Helper", "r64091: checkReenterGuideTip: can't dialog(!preload)");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("r64091: checkReenterGuideTip: dialog(cnt=");
        sb.append(c1797210wlALIZ.LJII);
        sb.append(",max=");
        sb.append(c1797210wlALIZ.LJ);
        sb.append(")");
        AppBrandLogger.d("__Reenter__Helper", StringBuilderCache.release(sb));
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        boolean zIsGame = appInfo.isGame();
        Bundle bundle = new Bundle();
        bundle.putString("key_image_uri", c1797210wlALIZ.LIZ);
        bundle.putString("key_text_title", c1797210wlALIZ.LIZIZ);
        bundle.putString("key_btn_color", c1797210wlALIZ.LIZJ);
        bundle.putString("key_btn_text", c1797210wlALIZ.LIZLLL);
        bundle.putInt("key_layout_style", c1797210wlALIZ.LJI);
        ReenterDialog reenterDialog = new ReenterDialog();
        reenterDialog.setArguments(bundle);
        reenterDialog.setAppContext(getAppContext());
        this.sShowTimestamp = System.currentTimeMillis();
        reenterDialog.setDismissCallback(new C1797240wlD(this, runnable, zIsGame));
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
            try {
                BdpPopupService bdpPopupService = (BdpPopupService) getAppContext().getService(BdpPopupService.class);
                InterfaceC1797330wlM.LLLZZ.getClass();
                bdpPopupService.submit(new C1797280wlH(reenterDialog, fragmentActivity, C0JJS.LJFF));
                return true;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gu.ree", "sgudi", "java/lang/IllegalStateException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("__Reenter__Helper", "show reenter dialog exp", e);
                callback(runnable);
                return true;
            }
        }
        callback(runnable);
        return true;
    }
}
