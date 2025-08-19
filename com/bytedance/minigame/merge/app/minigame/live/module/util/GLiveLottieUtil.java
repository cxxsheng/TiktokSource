package com.bytedance.minigame.merge.app.minigame.live.module.util;

import X.C472780IZd;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveLottieUtil {
    public static final GLiveLottieUtil INSTANCE = new GLiveLottieUtil();
    public static final String SETTINGS_K_BAR_ICON_ANIM;
    public static final String SETTINGS_K_GUIDE_ANIM;
    public static final String SETTINGS_K_GUIDE_ANIM_COVER;

    public final int getIconAnimImage() {
        return R.drawable.__res_0x7f0847db;
    }

    static {
        String string = GameSettings.BdpGameLiveConfig.GUIDE_ANIM.toString();
        Intrinsics.checkNotNullExpressionValue(string, "GUIDE_ANIM.toString()");
        SETTINGS_K_GUIDE_ANIM = string;
        String string2 = GameSettings.BdpGameLiveConfig.GUIDE_ANIM_COVER.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "GUIDE_ANIM_COVER.toString()");
        SETTINGS_K_GUIDE_ANIM_COVER = string2;
        String string3 = GameSettings.BdpGameLiveConfig.BAR_ICON_ANIM.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "BAR_ICON_ANIM.toString()");
        SETTINGS_K_BAR_ICON_ANIM = string3;
    }

    public final Object getGuideAnim(Context appCtx) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        return getAnim(appCtx, SETTINGS_K_GUIDE_ANIM, "minigame/.glive_anim/guide/");
    }

    public final Object getIconAnim(Context appCtx) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        return getAnim(appCtx, SETTINGS_K_BAR_ICON_ANIM, "minigame/.glive_anim/icon/");
    }

    public final void loadGuideAnim(GameLiveServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        loadAnim(service, SETTINGS_K_GUIDE_ANIM, "minigame/.glive_anim/guide/");
    }

    public final void loadIconAnim(GameLiveServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        loadAnim(service, SETTINGS_K_BAR_ICON_ANIM, "minigame/.glive_anim/icon/");
    }

    public final String getGuideAnimImage(GameLiveServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        JSONObject cfgFromHostFirst = service.getMCfgHelper$minigame_ext_live_stream_release().getCfgFromHostFirst();
        if (cfgFromHostFirst == null) {
            cfgFromHostFirst = new JSONObject();
        }
        String strOptString = cfgFromHostFirst.optString(SETTINGS_K_GUIDE_ANIM_COVER, service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158bb));
        Intrinsics.checkNotNullExpressionValue(strOptString, "dataCfg.optString(SETTIN…oapp_g_live_guide_image))");
        return strOptString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object getAnim(Context context, String str, String str2) {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_GAME_LIVE_CONFIG.toString());
        if (jSONObjectLIZIZ == null) {
            jSONObjectLIZIZ = new JSONObject();
        }
        String strOptString = jSONObjectLIZIZ.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        File ctxFilesDir = MglStorageUtils.getCtxFilesDir(context, str2);
        if (ctxFilesDir.exists() && ctxFilesDir.canRead()) {
            File file = new File(ctxFilesDir, CharacterUtils.md5Hex(strOptString));
            synchronized (this) {
                if (file.exists()) {
                    if (file.canRead()) {
                        strOptString = file;
                    }
                }
            }
        }
        return strOptString;
    }

    private final void loadAnim(GameLiveServiceImpl gameLiveServiceImpl, String str, String str2) throws NoSuchAlgorithmException {
        JSONObject cfgFromHostFirst = gameLiveServiceImpl.getMCfgHelper$minigame_ext_live_stream_release().getCfgFromHostFirst();
        if (cfgFromHostFirst == null) {
            cfgFromHostFirst = new JSONObject();
        }
        String strOptString = cfgFromHostFirst.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            BdpLogger.e("GLive.client.m.entrance.anim", "loadAnim: empty animUrl");
            return;
        }
        final File ctxFilesDir = MglStorageUtils.getCtxFilesDir(gameLiveServiceImpl.getAppContext().getApplicationContext(), str2);
        if (!ctxFilesDir.exists() && !ctxFilesDir.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadAnim: cannot create dirs(");
            sb.append(ctxFilesDir.getAbsolutePath());
            sb.append(')');
            BdpLogger.e("GLive.client.m.entrance.anim", StringBuilderCache.release(sb));
            return;
        }
        String strMd5Hex = CharacterUtils.md5Hex(strOptString);
        final File file = new File(ctxFilesDir, strMd5Hex);
        synchronized (this) {
            if (file.exists() && file.canRead()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadAnim: already loaded(");
                sb2.append(file.getAbsolutePath());
                sb2.append(')');
                BdpLogger.i("GLive.client.m.entrance.anim", StringBuilderCache.release(sb2));
                return;
            }
            IOUtils.clearDir(ctxFilesDir);
            BdpDownloadFileTask bdpDownloadFileTask = new BdpDownloadFileTask();
            bdpDownloadFileTask.setUrl(strOptString);
            bdpDownloadFileTask.setSaveDir(ctxFilesDir.getCanonicalPath());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strMd5Hex);
            sb3.append(".download");
            bdpDownloadFileTask.setTargetFileName(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("loadAnim: start loading(");
            sb4.append(strMd5Hex);
            sb4.append(')');
            BdpLogger.i("GLive.client.m.entrance.anim", StringBuilderCache.release(sb4));
            ((BdpDownloadFileService) BdpManager.getInst().getService(BdpDownloadFileService.class)).downloadFile(bdpDownloadFileTask, new BdpDownloadFileListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveLottieUtil.loadAnim.2
                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadProgress(BdpDownloadFileTask task, long j, long j2) {
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public final /* synthetic */ void onReceiveRequestLog(String str3, String str4) {
                    BdpDownloadFileListener.CC.$default$onReceiveRequestLog(this, str3, str4);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadCanceled(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadCanceled:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.d("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadPaused(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadPaused:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.d("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadPrepared(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadPrepared:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.d("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadStart(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadStart:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.d("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadSuccess(BdpDownloadFileTask task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadSuccess:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.i("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                    File file2 = new File(ctxFilesDir, task.getTargetFileName());
                    if (file2.exists() && file2.canWrite()) {
                        GLiveLottieUtil gLiveLottieUtil = GLiveLottieUtil.INSTANCE;
                        File file3 = file;
                        synchronized (gLiveLottieUtil) {
                            file2.renameTo(file3);
                        }
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadActions(String action, BdpDownloadFileTask task, Object obj) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadActions:");
                    sb5.append(action);
                    sb5.append(',');
                    sb5.append(task.getTargetFileName());
                    BdpLogger.d("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener
                public void onDownloadFailed(BdpDownloadFileTask task, String str3, Throwable th) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onDownloadFailed:");
                    sb5.append(task.getTargetFileName());
                    BdpLogger.e("GLive.client.m.entrance.anim", StringBuilderCache.release(sb5));
                }
            });
        }
    }
}
