package com.minigame.merge.miniapp;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.minigame.merge.miniapp.GamePkgPreloadHandler;
import com.minigame.merge.miniapp.base.MiniGamePredefineAB;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GamePkgPreloadHandler {
    public static int LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(316));

    @JvmStatic
    public static final void LIZ(List<? extends BdpAppPreloadEntity> list, ExtraParams extraParams, boolean z, final BdpAppPreloadListener bdpAppPreloadListener) {
        PreloadTask.PreloadStateListener preloadStateListener = new PreloadTask.PreloadStateListener() { // from class: X.0IYS
            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadPause(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadPause("no_reason");
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadResume(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadResume();
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadStart(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadStart();
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadProgress(PreloadTask preloadTask, int i) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadProgress(i);
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadCancel(PreloadTask preloadTask, String reason) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(reason, "reason");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(-2, reason, null);
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFail(PreloadTask preloadTask, String errMsg) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(-1, errMsg, null);
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao fileDao) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                BdpAppPreloadListener bdpAppPreloadListener2 = bdpAppPreloadListener;
                if (bdpAppPreloadListener2 != null) {
                    bdpAppPreloadListener2.onPreloadFinish(0, "", fileDao.metaInfo.allData);
                }
                if (preloadTask.triggerType != TriggerType.silence) {
                    Lazy lazy = GamePkgPreloadHandler.LIZIZ;
                    if (!ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), fileDao.metaInfo.appId) && !ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), "*")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preloadTaskId:");
                        sb.append(preloadTask.taskId);
                        sb.append(" preloadPkgCache enable:");
                        Lazy lazy2 = MiniGamePredefineAB.LIZ;
                        sb.append(((Boolean) lazy2.getValue()).booleanValue());
                        sb.append(" groupPriority:");
                        sb.append(preloadTask.groupPriority);
                        sb.append(" curPriority:");
                        sb.append(GamePkgPreloadHandler.LIZ);
                        BdpLogger.i("GamePkgPreloadHandler", StringBuilderCache.release(sb));
                        if (fileDao.metaInfo.isScGame) {
                            if (!((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(fileDao.metaInfo)) {
                                BdpLogger.i("GamePkgPreloadHandler", "preloadTask for unity webgl, keep going");
                                if (((Boolean) lazy2.getValue()).booleanValue()) {
                                    BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(preloadTask, 356));
                                }
                            }
                        } else if (((Boolean) lazy2.getValue()).booleanValue() && preloadTask.groupPriority <= GamePkgPreloadHandler.LIZ && MiniGameLaunchInfoPool.LJIIIIZZ(fileDao.metaInfo.appId) == null && !Intrinsics.areEqual("host", StartUpModeHelper.INSTANCE.getStartUpConfigByBySchema(preloadTask.schemaInfo).processMode)) {
                            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(preloadTask, 356));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preloadTaskId:");
                        sb2.append(preloadTask.taskId);
                        sb2.append(" block predefine for: ");
                        sb2.append(fileDao.metaInfo.appId);
                        BdpLogger.i("GamePkgPreloadHandler", StringBuilderCache.release(sb2));
                    }
                }
                Context context = preloadTask.context;
                MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                MiniAppPkgCleaner.clearCacheWhenPreloadSuccess(context, miniAppMetaInfo.appId, miniAppMetaInfo.versionCode);
            }
        };
        if (!z) {
            MiniAppPreloadManager.startPreloadMiniApp(list, extraParams, preloadStateListener);
            return;
        }
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService == null) {
            return;
        }
        iBdpScGameService.preload(list, extraParams, preloadStateListener);
        iBdpScGameService.preDownloadFont();
    }
}
