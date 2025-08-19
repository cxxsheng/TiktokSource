package com.minigame.merge.miniapp;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;

/* loaded from: classes30.dex */
public class GameRecordVideoService extends ContextService<BdpAppContext> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getMergeVideoFilePath() {
        try {
            File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
            if (currentContextTempDir == null) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentContextTempDir.getCanonicalPath());
            sb.append(File.separator);
            sb.append("merged.mp4");
            return StringBuilderCache.release(sb);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam22", "gmervifipat", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("GameRecordVideoService", e);
            return "";
        }
    }

    public String getPreEditVideoPath() {
        try {
            File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
            if (currentContextTempDir == null) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentContextTempDir.getCanonicalPath());
            sb.append(File.separator);
            sb.append("preEditedShareVideo.mp4");
            return StringBuilderCache.release(sb);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam22", "gpre1edvipat", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("GameRecordVideoService", e);
            return "";
        }
    }

    public String getVideoFilePath() {
        try {
            File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
            if (currentContextTempDir == null) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentContextTempDir.getCanonicalPath());
            sb.append(File.separator);
            sb.append("shareVideo.mp4");
            return StringBuilderCache.release(sb);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam22", "gvifipat", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("GameRecordVideoService", e);
            return "";
        }
    }

    public GameRecordVideoService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
