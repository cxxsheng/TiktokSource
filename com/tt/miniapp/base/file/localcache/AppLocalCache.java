package com.tt.miniapp.base.file.localcache;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadFrequencyController;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorage;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.storage.Storage;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppLocalCache {
    public final String appId;
    public final Context context;
    public final Lazy localCacheCleanTask$delegate;

    public static final class LocalCacheCleanTask {
        public final AppLocalCache localCache;
        public volatile CountDownLatch mCountDownLatch;
        public TaskStatus mStatus;

        public static final class Result {
            public Long cleanTotalSize;
            public Exception error;
            public final TaskStatus resultType;

            public final Long getCleanTotalSize() {
                return this.cleanTotalSize;
            }

            public final Exception getError() {
                return this.error;
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Result(resultType=");
                sb.append(this.resultType);
                sb.append(", cleanTotalSize=");
                sb.append(this.cleanTotalSize);
                sb.append(", error=");
                sb.append(this.error);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final void setCleanTotalSize(Long l) {
                this.cleanTotalSize = l;
            }

            public final void setError(Exception exc) {
                this.error = exc;
            }

            public Result(TaskStatus resultType) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                this.resultType = resultType;
            }
        }

        public final Result execute() {
            long j;
            TaskStatus taskStatus;
            SharedPreferences.Editor editorEdit;
            SharedPreferences.Editor editorRemove;
            SharedPreferences.Editor editorClear;
            SharedPreferences.Editor editorEdit2;
            SharedPreferences.Editor editorRemove2;
            SharedPreferences.Editor editorRemove3;
            AppLocalCache appLocalCache = this.localCache;
            Context context = appLocalCache.context;
            String str = appLocalCache.appId;
            synchronized (this) {
                LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(str);
                TaskStatus taskStatus2 = this.mStatus;
                TaskStatus taskStatus3 = TaskStatus.ABORT;
                if (taskStatus2 == taskStatus3 || (bindLaunchInfo != null && bindLaunchInfo.curStatus().compareTo(LaunchStatus.Env.INSTANCE) >= 0)) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("appId:");
                        sb.append(this.localCache.appId);
                        sb.append(" has launched");
                        BdpLogger.d("LocalCacheCleanTask", StringBuilderCache.release(sb));
                    }
                    this.mStatus = taskStatus3;
                    return new Result(taskStatus3);
                }
                this.mStatus = TaskStatus.EXECUTING;
                try {
                    try {
                        File userDir = this.localCache.getUserDir();
                        if (userDir.exists()) {
                            long fileSize = IOUtils.getFileSize(userDir);
                            IOUtils.delete(userDir);
                            j = fileSize + 0;
                        } else {
                            j = 0;
                        }
                        File deprecatedUserDir = this.localCache.getDeprecatedUserDir();
                        if (deprecatedUserDir.exists()) {
                            long fileSize2 = IOUtils.getFileSize(deprecatedUserDir);
                            IOUtils.delete(deprecatedUserDir);
                            j += fileSize2;
                        }
                        File tempDir = this.localCache.getTempDir();
                        if (tempDir.exists()) {
                            long fileSize3 = IOUtils.getFileSize(tempDir);
                            IOUtils.delete(tempDir);
                            j += fileSize3;
                        }
                        long currentSize = this.localCache.getCpStorage().getCurrentSize();
                        this.localCache.getCpStorage().clear();
                        if (currentSize > 0) {
                            j += currentSize;
                        }
                        SharedPreferences.Editor editorEdit3 = this.localCache.getAppPlatformSession().edit();
                        if (editorEdit3 != null && (editorRemove3 = editorEdit3.remove(str)) != null) {
                            editorRemove3.commit();
                        }
                        SharedPreferences oldPlatformSeesionSp = StorageUtil.getOldPlatformSeesionSp(context);
                        if (oldPlatformSeesionSp != null && (editorEdit2 = oldPlatformSeesionSp.edit()) != null && (editorRemove2 = editorEdit2.remove(str)) != null) {
                            editorRemove2.commit();
                        }
                        SharedPreferences.Editor editorEdit4 = this.localCache.getPermissionConfig().edit();
                        if (editorEdit4 != null && (editorClear = editorEdit4.clear()) != null) {
                            editorClear.commit();
                        }
                        AppLeastUsedRecordDao.INSTANCE.removeAppLastUsedRecord(context, str);
                        SharedPreferences appPreloadTime = this.localCache.getAppPreloadTime();
                        if (appPreloadTime != null && (editorEdit = appPreloadTime.edit()) != null && (editorRemove = editorEdit.remove(str)) != null) {
                            editorRemove.commit();
                        }
                        BdpNetworkManager.Companion.with(context).clean(str);
                        synchronized (this) {
                            taskStatus = TaskStatus.DONE;
                            this.mStatus = taskStatus;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clean app local cache complete ");
                        sb2.append(str);
                        BdpLogger.i("LocalCacheCleanTask", StringBuilderCache.release(sb2));
                        Result result = new Result(taskStatus);
                        result.setCleanTotalSize(Long.valueOf(j));
                        CountDownLatch countDownLatch = this.mCountDownLatch;
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                        return result;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.app56", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        synchronized (this) {
                            TaskStatus taskStatus4 = TaskStatus.FAIL;
                            this.mStatus = taskStatus4;
                            BdpLogger.e("LocalCacheCleanTask", e);
                            Result result2 = new Result(taskStatus4);
                            result2.setError(e);
                            CountDownLatch countDownLatch2 = this.mCountDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                            return result2;
                        }
                    }
                } catch (Throwable th) {
                    CountDownLatch countDownLatch3 = this.mCountDownLatch;
                    if (countDownLatch3 != null) {
                        countDownLatch3.countDown();
                    }
                    throw th;
                }
            }
        }

        public LocalCacheCleanTask(AppLocalCache localCache) {
            Intrinsics.checkNotNullParameter(localCache, "localCache");
            this.localCache = localCache;
            this.mStatus = TaskStatus.IDLE;
        }

        public final void awaitIfNeed(long j) {
            synchronized (this) {
                TaskStatus taskStatus = this.mStatus;
                if (taskStatus == TaskStatus.IDLE) {
                    this.mStatus = TaskStatus.ABORT;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("LocalCacheCleanTask", "abort clean task");
                    }
                    return;
                }
                if (taskStatus == TaskStatus.EXECUTING && this.mCountDownLatch == null) {
                    this.mCountDownLatch = new CountDownLatch(1);
                }
                try {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("LocalCacheCleanTask", "await clean task completed");
                    }
                    CountDownLatch countDownLatch = this.mCountDownLatch;
                    if (countDownLatch != null) {
                        countDownLatch.await(j, TimeUnit.MILLISECONDS);
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.app56", "awa1ifnee", "java/lang/InterruptedException", ProfileManager.VERSION);
                    BdpLogger.e("LocalCacheCleanTask", "await timeout", e);
                }
            }
        }

        private final File getSpFile(Context context, String str) {
            File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParentFile();
            if (parentFile == null) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/shared_prefs/");
            sb.append(str);
            sb.append(".xml");
            return new File(parentFile, StringBuilderCache.release(sb));
        }
    }

    public final SharedPreferences getAppPlatformSession() {
        SharedPreferences platformSessionSp = StorageUtil.getPlatformSessionSp(this.context);
        Intrinsics.checkNotNullExpressionValue(platformSessionSp, "getPlatformSessionSp(context)");
        return platformSessionSp;
    }

    public final SharedPreferences getAppPreloadTime() {
        PreloadFrequencyController preloadFrequencyController = PreloadFrequencyController.INSTANCE;
        Context context = this.context;
        preloadFrequencyController.getClass();
        return PreloadFrequencyController.LIZ(context);
    }

    public final AbsKVStorage getCpStorage() {
        AbsKVStorage storage = Storage.getStorage(this.appId);
        Intrinsics.checkNotNullExpressionValue(storage, "getStorage(appId)");
        return storage;
    }

    public final File getDeprecatedUserDir() {
        return PathUtil.getDeprecatedAppUserDir(this.context, this.appId);
    }

    public final LocalCacheCleanTask getLocalCacheCleanTask() {
        return (LocalCacheCleanTask) this.localCacheCleanTask$delegate.getValue();
    }

    public final File getTempDir() {
        return PathUtil.getAppTempDir(this.context, this.appId);
    }

    public final File getUserDir() {
        return PathUtil.getAppUserDir(this.context, this.appId);
    }

    public final SharedPreferences getPermissionConfig() {
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(this.context, MiniAppAuthStorage.Companion.getSpName(this.appId));
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(con…Storage.getSpName(appId))");
        return sharedPreferences;
    }

    public AppLocalCache(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.context = context;
        this.appId = appId;
        this.localCacheCleanTask$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 505));
    }
}
