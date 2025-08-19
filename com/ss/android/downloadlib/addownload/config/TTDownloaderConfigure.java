package com.ss.android.downloadlib.addownload.config;

import com.ss.android.download.api.config.DownLoadBottomLibraryConfig;
import com.ss.android.download.api.config.DownloadBpeaCertFactory;
import com.ss.android.download.api.config.DownloadClearSpaceListener;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.DownloadProgressHandleFactory;
import com.ss.android.download.api.config.DownloadPushFactory;
import com.ss.android.download.api.config.DownloadSettings;
import com.ss.android.download.api.config.DownloadTLogger;
import com.ss.android.download.api.config.DownloadTaskQueueHandleFactory;
import com.ss.android.download.api.config.DownloadUIFactory;
import com.ss.android.download.api.config.DownloadUserEventLogger;
import com.ss.android.download.api.config.IApkUpdateHandler;
import com.ss.android.download.api.config.ICleanManager;
import com.ss.android.download.api.config.IDownloaderMonitor;
import com.ss.android.download.api.config.IEncryptor;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadlib.utils.TTSlardarMonitor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public final class TTDownloaderConfigure {
    public static final Companion Companion = new Companion();
    public final IApkUpdateHandler apkUpdateManager;
    public final AppInfo appUserInfo;
    public final DownLoadBottomLibraryConfig bottomLibraryConfig;
    public final ICleanManager cleanManger;
    public final IAdDownloadActionProvider downloadActionFactory;
    public final DownloadBpeaCertFactory downloadBpeaCertFactory;
    public final IAdDownloadCheckerProvider downloadCheckerFactory;
    public final DownloadClearSpaceListener downloadClearSpaceListener;
    public final DownloadProgressHandleFactory downloadProgressHandleFactory;
    public final DownloadPushFactory downloadPushFactory;
    public final DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory;
    public final DownloadUserEventLogger downloadUserEventLogger;
    public final IEncryptor encryptor;
    public final DownloadEventLogger eventListener;
    public final IDownloaderMonitor monitor;
    public final DownloadNetworkFactory networkFactory;
    public final DownloadPermissionChecker permissionChecker;
    public final DownloadSettings settings;
    public final DownloadTLogger tLogger;
    public final DownloadUIFactory uiFactory;

    @JvmStatic
    public static final TTDownloaderConfigure build(Function1<? super Builder, Unit> function1) {
        return Companion.build(function1);
    }

    public static final class Builder {
        public IApkUpdateHandler apkUpdateManager;
        public AppInfo appInfo;
        public DownLoadBottomLibraryConfig bottomLibraryConfig;
        public ICleanManager cleanManger;
        public IAdDownloadActionProvider downloadActionFactory;
        public DownloadBpeaCertFactory downloadBpeaCertFactory;
        public IAdDownloadCheckerProvider downloadCheckerFactory;
        public DownloadClearSpaceListener downloadClearSpaceListener;
        public DownloadProgressHandleFactory downloadProgressHandleFactory;
        public DownloadPushFactory downloadPushFactory;
        public DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory;
        public DownloadUserEventLogger downloadUserEventLogger;
        public IEncryptor encryptor;
        public DownloadEventLogger eventListener;
        public IDownloaderMonitor monitor = TTSlardarMonitor.getInstance();
        public DownloadNetworkFactory networkFactory;
        public DownloadPermissionChecker permissionChecker;
        public DownloadSettings settings;
        public DownloadTLogger tLogger;
        public DownloadUIFactory uiFactory;

        public final IApkUpdateHandler getApkUpdateManager() {
            return this.apkUpdateManager;
        }

        public final AppInfo getAppInfo() {
            return this.appInfo;
        }

        public final DownLoadBottomLibraryConfig getBottomLibraryConfig() {
            return this.bottomLibraryConfig;
        }

        public final ICleanManager getCleanManger() {
            return this.cleanManger;
        }

        public final IAdDownloadActionProvider getDownloadActionFactory() {
            return this.downloadActionFactory;
        }

        public final DownloadBpeaCertFactory getDownloadBpeaCertFactory() {
            return this.downloadBpeaCertFactory;
        }

        public final IAdDownloadCheckerProvider getDownloadCheckerFactory() {
            return this.downloadCheckerFactory;
        }

        public final DownloadClearSpaceListener getDownloadClearSpaceListener() {
            return this.downloadClearSpaceListener;
        }

        public final DownloadProgressHandleFactory getDownloadProgressHandleFactory() {
            return this.downloadProgressHandleFactory;
        }

        public final DownloadPushFactory getDownloadPushFactory() {
            return this.downloadPushFactory;
        }

        public final DownloadTaskQueueHandleFactory getDownloadTaskQueueHandleFactory() {
            return this.downloadTaskQueueHandleFactory;
        }

        public final DownloadUserEventLogger getDownloadUserEventLogger() {
            return this.downloadUserEventLogger;
        }

        public final IEncryptor getEncryptor() {
            return this.encryptor;
        }

        public final DownloadEventLogger getEventListener() {
            return this.eventListener;
        }

        public final IDownloaderMonitor getMonitor() {
            return this.monitor;
        }

        public final DownloadNetworkFactory getNetworkFactory() {
            return this.networkFactory;
        }

        public final DownloadPermissionChecker getPermissionChecker() {
            return this.permissionChecker;
        }

        public final DownloadSettings getSettings() {
            return this.settings;
        }

        public final DownloadTLogger getTLogger() {
            return this.tLogger;
        }

        public final DownloadUIFactory getUiFactory() {
            return this.uiFactory;
        }

        public final TTDownloaderConfigure build() {
            return new TTDownloaderConfigure(this);
        }

        public final void setApkUpdateManager(IApkUpdateHandler iApkUpdateHandler) {
            this.apkUpdateManager = iApkUpdateHandler;
        }

        public final void setAppInfo(AppInfo appInfo) {
            this.appInfo = appInfo;
        }

        public final void setBottomLibraryConfig(DownLoadBottomLibraryConfig downLoadBottomLibraryConfig) {
            this.bottomLibraryConfig = downLoadBottomLibraryConfig;
        }

        public final void setCleanManger(ICleanManager iCleanManager) {
            this.cleanManger = iCleanManager;
        }

        public final void setDownloadActionFactory(IAdDownloadActionProvider iAdDownloadActionProvider) {
            this.downloadActionFactory = iAdDownloadActionProvider;
        }

        public final void setDownloadBpeaCertFactory(DownloadBpeaCertFactory downloadBpeaCertFactory) {
            this.downloadBpeaCertFactory = downloadBpeaCertFactory;
        }

        public final void setDownloadCheckerFactory(IAdDownloadCheckerProvider iAdDownloadCheckerProvider) {
            this.downloadCheckerFactory = iAdDownloadCheckerProvider;
        }

        public final void setDownloadClearSpaceListener(DownloadClearSpaceListener downloadClearSpaceListener) {
            this.downloadClearSpaceListener = downloadClearSpaceListener;
        }

        public final void setDownloadProgressHandleFactory(DownloadProgressHandleFactory downloadProgressHandleFactory) {
            this.downloadProgressHandleFactory = downloadProgressHandleFactory;
        }

        public final void setDownloadPushFactory(DownloadPushFactory downloadPushFactory) {
            this.downloadPushFactory = downloadPushFactory;
        }

        public final void setDownloadTaskQueueHandleFactory(DownloadTaskQueueHandleFactory downloadTaskQueueHandleFactory) {
            this.downloadTaskQueueHandleFactory = downloadTaskQueueHandleFactory;
        }

        public final void setDownloadUserEventLogger(DownloadUserEventLogger downloadUserEventLogger) {
            this.downloadUserEventLogger = downloadUserEventLogger;
        }

        public final void setEncryptor(IEncryptor iEncryptor) {
            this.encryptor = iEncryptor;
        }

        public final void setEventListener(DownloadEventLogger downloadEventLogger) {
            this.eventListener = downloadEventLogger;
        }

        public final void setMonitor(IDownloaderMonitor iDownloaderMonitor) {
            this.monitor = iDownloaderMonitor;
        }

        public final void setNetworkFactory(DownloadNetworkFactory downloadNetworkFactory) {
            this.networkFactory = downloadNetworkFactory;
        }

        public final void setPermissionChecker(DownloadPermissionChecker downloadPermissionChecker) {
            this.permissionChecker = downloadPermissionChecker;
        }

        public final void setSettings(DownloadSettings downloadSettings) {
            this.settings = downloadSettings;
        }

        public final void setTLogger(DownloadTLogger downloadTLogger) {
            this.tLogger = downloadTLogger;
        }

        public final void setUiFactory(DownloadUIFactory downloadUIFactory) {
            this.uiFactory = downloadUIFactory;
        }
    }

    public final IApkUpdateHandler getApkUpdateManager() {
        return this.apkUpdateManager;
    }

    public final AppInfo getAppUserInfo() {
        return this.appUserInfo;
    }

    public final DownLoadBottomLibraryConfig getBottomLibraryConfig() {
        return this.bottomLibraryConfig;
    }

    public final ICleanManager getCleanManger() {
        return this.cleanManger;
    }

    public final IAdDownloadActionProvider getDownloadActionFactory() {
        return this.downloadActionFactory;
    }

    public final DownloadBpeaCertFactory getDownloadBpeaCertFactory() {
        return this.downloadBpeaCertFactory;
    }

    public final IAdDownloadCheckerProvider getDownloadCheckerFactory() {
        return this.downloadCheckerFactory;
    }

    public final DownloadClearSpaceListener getDownloadClearSpaceListener() {
        return this.downloadClearSpaceListener;
    }

    public final DownloadProgressHandleFactory getDownloadProgressHandleFactory() {
        return this.downloadProgressHandleFactory;
    }

    public final DownloadPushFactory getDownloadPushFactory() {
        return this.downloadPushFactory;
    }

    public final DownloadTaskQueueHandleFactory getDownloadTaskQueueHandleFactory() {
        return this.downloadTaskQueueHandleFactory;
    }

    public final DownloadUserEventLogger getDownloadUserEventLogger() {
        return this.downloadUserEventLogger;
    }

    public final IEncryptor getEncryptor() {
        return this.encryptor;
    }

    public final DownloadEventLogger getEventListener() {
        return this.eventListener;
    }

    public final IDownloaderMonitor getMonitor() {
        return this.monitor;
    }

    public final DownloadNetworkFactory getNetworkFactory() {
        return this.networkFactory;
    }

    public final DownloadPermissionChecker getPermissionChecker() {
        return this.permissionChecker;
    }

    public final DownloadSettings getSettings() {
        return this.settings;
    }

    public final DownloadTLogger getTLogger() {
        return this.tLogger;
    }

    public final DownloadUIFactory getUiFactory() {
        return this.uiFactory;
    }

    public static final class Companion {
        @JvmStatic
        public final TTDownloaderConfigure build(Function1<? super Builder, Unit> function1) {
            Builder builder = new Builder();
            function1.invoke(builder);
            return builder.build();
        }
    }

    public TTDownloaderConfigure(Builder builder) {
        this.apkUpdateManager = builder.getApkUpdateManager();
        this.permissionChecker = builder.getPermissionChecker();
        this.eventListener = builder.getEventListener();
        this.uiFactory = builder.getUiFactory();
        this.networkFactory = builder.getNetworkFactory();
        this.settings = builder.getSettings();
        this.tLogger = builder.getTLogger();
        this.monitor = builder.getMonitor();
        this.appUserInfo = builder.getAppInfo();
        this.encryptor = builder.getEncryptor();
        this.downloadActionFactory = builder.getDownloadActionFactory();
        this.bottomLibraryConfig = builder.getBottomLibraryConfig();
        this.downloadCheckerFactory = builder.getDownloadCheckerFactory();
        this.downloadPushFactory = builder.getDownloadPushFactory();
        this.cleanManger = builder.getCleanManger();
        this.downloadClearSpaceListener = builder.getDownloadClearSpaceListener();
        this.downloadBpeaCertFactory = builder.getDownloadBpeaCertFactory();
        this.downloadProgressHandleFactory = builder.getDownloadProgressHandleFactory();
        this.downloadTaskQueueHandleFactory = builder.getDownloadTaskQueueHandleFactory();
        this.downloadUserEventLogger = builder.getDownloadUserEventLogger();
    }
}
