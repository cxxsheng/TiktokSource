package com.bytedance.minigame.bdp.unitycontainer.launch;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;

/* loaded from: classes4.dex */
public interface LaunchSchedulerListener {

    public enum PrepareMessageType {
        FetchSettings,
        DOWNLOAD_START,
        DOWNLOAD_END,
        UNZIPPING_START,
        UNZIPPING_END,
        LINK_START,
        LINK_END,
        StartingGame
    }

    public enum UCResult {
        Success,
        SetupSuccess,
        SetupFailed,
        UnzipSuccess,
        OpenGameError,
        UnzipFileEmpty,
        MD5Failed,
        UnzipException,
        UnzipCloseException,
        UnzipFileBroken,
        ExternalStorageNotAvailable,
        SoftLinkFailed,
        JsonConfigInvalid,
        JsonConfigLinkInvalid,
        JsonConfigDownloadFailed,
        EngineCodeInvalid,
        PluginNeedsUpdate,
        HardwareNotSupport,
        OSNotSupport,
        AndroidOSBelow21,
        ServiceStartSuccess,
        WebGLPackageInvalid,
        WebGLRuntimeLibsInvalid,
        WebGLRuntimeLibsPrepareFailed,
        WebGLPackageDownloadFailed,
        WebGLPackageUnzipFailed,
        WebGLPackageIndexNotExists,
        OSArchNotSupport,
        CheckLegacyFailed
    }

    /* synthetic */ void onMetaError(BdpAppContext bdpAppContext, String str);

    /* synthetic */ void onMetaInvalid(BdpAppContext bdpAppContext, ErrorCode.META meta);

    /* synthetic */ void onMetaReady(BdpAppContext bdpAppContext, MiniAppFileDao miniAppFileDao);

    /* synthetic */ void onSchemeParsed(BdpAppContext bdpAppContext, String str);
}
