package com.tt.miniapp.base.file.handler;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileInfo;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class CommandGetFileInfoHandler {
    public static final CommandGetFileInfoHandler INSTANCE = new CommandGetFileInfoHandler();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GetFileInfoEntity$FileType.values().length];
            try {
                iArr[GetFileInfoEntity$FileType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[GetFileInfoEntity$FileType.DIR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.fil.ha.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final GetFileInfoEntity$FileInfo getLocalFileInfoExtra(byte[] bArr, String str) {
        return new GetFileInfoEntity$FileInfo("", 0L, bArr.length, getFileDigest(bArr, str));
    }

    private final GetFileInfoEntity$FileInfo getLocalFileInfo(PathService pathService, File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
        return new GetFileInfoEntity$FileInfo(pathService.toSchemePath(canonicalPath), file.lastModified(), IOUtils.getFileSize(file), null);
    }

    private final List<GetFileInfoEntity$FileInfo> getLocalDirInfoList(PathService pathService, File file) {
        File[] fileArrListFiles = file.listFiles();
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        for (File item : fileArrListFiles) {
            Intrinsics.checkNotNullExpressionValue(item, "item");
            arrayList.add(getLocalFileInfo(pathService, item));
        }
        return arrayList;
    }

    private final String getFileDigest(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        String hexString = "";
        if (file.length() < 1) {
            return "";
        }
        byte[] bArrObtainBytes = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (Throwable th) {
                th = th;
                TmpBufPool.recycleBytes(null);
                IOUtils.close((Closeable) null);
                throw th;
            }
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            TmpBufPool.recycleBytes(null);
            IOUtils.close((Closeable) null);
            throw th;
        }
        if (messageDigest == null) {
            TmpBufPool.recycleBytes(null);
            IOUtils.close((Closeable) null);
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            bArrObtainBytes = TmpBufPool.obtainBytes(8192);
            while (true) {
                int i = fileInputStream.read(bArrObtainBytes);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArrObtainBytes, 0, i);
            }
            byte[] bArrDigest = messageDigest.digest();
            hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest, bArrDigest.length));
            TmpBufPool.recycleBytes(bArrObtainBytes);
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GetFileInfoHandler", "digester fail for file");
            TmpBufPool.recycleBytes(bArrObtainBytes);
            IOUtils.close(fileInputStream);
            return hexString;
        }
        IOUtils.close(fileInputStream);
        return hexString;
    }

    private final String getFileDigest(byte[] bArr, String str) throws Throwable {
        boolean z;
        ByteArrayInputStream byteArrayInputStream;
        MessageDigest messageDigest;
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        String hexString = "";
        if (z) {
            return "";
        }
        byte[] bArrObtainBytes = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (Throwable th) {
                th = th;
                TmpBufPool.recycleBytes(null);
                IOUtils.close((Closeable) null);
                throw th;
            }
        } catch (Exception e) {
            e = e;
            byteArrayInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            TmpBufPool.recycleBytes(null);
            IOUtils.close((Closeable) null);
            throw th;
        }
        if (messageDigest == null) {
            TmpBufPool.recycleBytes(null);
            IOUtils.close((Closeable) null);
            return null;
        }
        byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            bArrObtainBytes = TmpBufPool.obtainBytes(8192);
            while (true) {
                int i = byteArrayInputStream.read(bArrObtainBytes);
                if (i <= 0) {
                    break;
                }
                messageDigest.update(bArrObtainBytes, 0, i);
            }
            byte[] bArrDigest = messageDigest.digest();
            hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest, bArrDigest.length));
            TmpBufPool.recycleBytes(bArrObtainBytes);
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.ha.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GetFileInfoHandler", "digester fail for file byteArray");
            TmpBufPool.recycleBytes(bArrObtainBytes);
            IOUtils.close(byteArrayInputStream);
            return hexString;
        }
        IOUtils.close(byteArrayInputStream);
        return hexString;
    }

    @JvmStatic
    public static final GetFileInfoEntity$Result handle(BdpAppContext appContext, GetFileInfoEntity$Request request) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str2 = request.filePath;
        if (StringsKt__StringsJVMKt.equals(request.digestAlgorithm, "sha1", true)) {
            str = "SHA1";
        } else {
            str = "MD5";
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str2, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str2)) {
            return new GetFileInfoEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!pathService.isReadable(str2)) {
            return new GetFileInfoEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!PathUtil.isLocalTTFileSchemePath(str2) && !PathUtil.isSdcardFilePath(str2)) {
            AbsPkgSource absPkgSource = (AbsPkgSource) appContext.getService(AbsPkgSource.class);
            byte[] bArrSyncLoadPkgFileDao = absPkgSource.syncLoadPkgFileDao(str2);
            if (bArrSyncLoadPkgFileDao == null) {
                if (absPkgSource.syncCheckDirectoryOfPkg(str2)) {
                    return new GetFileInfoEntity$Result(ResultType.NOT_FILE);
                }
                return new GetFileInfoEntity$Result(ResultType.NO_SUCH_FILE);
            }
            if (WhenMappings.$EnumSwitchMapping$0[request.fileType.ordinal()] == 1) {
                return new GetFileInfoEntity$Result(ResultType.SUCCESS, CollectionsKt__CollectionsJVMKt.listOf(INSTANCE.getLocalFileInfoExtra(bArrSyncLoadPkgFileDao, str)));
            }
            BdpLogger.e("GetFileInfoHandler", "unsupported file type");
            DebugUtil.logOrThrow("GetFileInfoHandler", "unsupported file type");
            return new GetFileInfoEntity$Result(ResultType.FAIL);
        }
        File canonicalFile = new File(pathService.toRealPath(str2)).getCanonicalFile();
        if (!canonicalFile.exists()) {
            return new GetFileInfoEntity$Result(ResultType.NO_SUCH_FILE);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[request.fileType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                BdpLogger.e("GetFileInfoHandler", "unsupported file type");
                DebugUtil.logOrThrow("GetFileInfoHandler", "unsupported file type");
                return new GetFileInfoEntity$Result(ResultType.FAIL);
            }
            if (!canonicalFile.isDirectory()) {
                return new GetFileInfoEntity$Result(ResultType.NOT_DIRECTORY);
            }
            return new GetFileInfoEntity$Result(ResultType.SUCCESS, INSTANCE.getLocalDirInfoList((PathService) appContext.getService(PathService.class), canonicalFile));
        }
        if (!canonicalFile.isFile()) {
            return new GetFileInfoEntity$Result(ResultType.NOT_FILE);
        }
        return new GetFileInfoEntity$Result(ResultType.SUCCESS, CollectionsKt__CollectionsJVMKt.listOf(INSTANCE.getLocalFileInfoExtra((PathService) appContext.getService(PathService.class), canonicalFile, str)));
    }

    private final GetFileInfoEntity$FileInfo getLocalFileInfoExtra(PathService pathService, File file, String str) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
        return new GetFileInfoEntity$FileInfo(pathService.toSchemePath(canonicalPath), file.lastModified(), file.length(), getFileDigest(file, str));
    }
}
