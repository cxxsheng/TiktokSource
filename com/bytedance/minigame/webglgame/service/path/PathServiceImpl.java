package com.bytedance.minigame.webglgame.service.path;

import X.C483530Iqy;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PathServiceImpl extends PathService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean getUserDirStrategy() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isSchemaFile(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextInstallDir() {
        return UnityWebGLGamePathUtil.INSTANCE.getCurrentContextInstallDir(getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextTempDir() {
        return UnityWebGLGamePathUtil.INSTANCE.getCurrentContextTempDir(getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public void preHot() {
        UnityWebGLGamePathUtil unityWebGLGamePathUtil = UnityWebGLGamePathUtil.INSTANCE;
        unityWebGLGamePathUtil.getDirPath(getAppContext(), DirType.DIR_TEMP);
        unityWebGLGamePathUtil.getDirPath(getAppContext(), DirType.DIR_USER);
        unityWebGLGamePathUtil.getDirPath(getAppContext(), DirType.DIR_PKG);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextUserDir() {
        String appId = getAppContext().getAppInfo().getAppId();
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        Intrinsics.checkNotNull(appId);
        webGLUserDirTransferManager.getClass();
        if (WebGLUserDirTransferManager.LIZIZ(appId) && WebGLUserDirTransferManager.LIZJ(appId)) {
            C483530Iqy c483530Iqy = C483530Iqy.LIZ;
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            File file = new File(c483530Iqy.LIZIZ(appContext, com.tt.miniapp.base.path.DirType.DIR_USER));
            C483530Iqy.LIZ(file);
            return file;
        }
        return UnityWebGLGamePathUtil.INSTANCE.getCurrentContextUserDir(getAppContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isDirCodeRootPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return UnityWebGLGamePathUtil.INSTANCE.isDirCodeRootPath(getAppContext(), schemePath);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isParentDirExists(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return UnityWebGLGamePathUtil.INSTANCE.isParentDirExits(getAppContext(), filePath);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        return UnityWebGLGamePathUtil.isReadable(getAppContext(), localFile);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(File localFile) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        return UnityWebGLGamePathUtil.INSTANCE.isWriteable(getAppContext(), localFile);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toRealPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return UnityWebGLGamePathUtil.toRealPath(getAppContext(), schemePath);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toSchemePath(String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        return UnityWebGLGamePathUtil.INSTANCE.toSchemePath(getAppContext(), absolutePath);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isReadable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isWritable(new File(toRealPath(schemePath)));
    }
}
