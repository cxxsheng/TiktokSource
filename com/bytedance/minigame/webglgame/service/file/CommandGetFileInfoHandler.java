package com.bytedance.minigame.webglgame.service.file;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CommandGetFileInfoHandler {
    public static final CommandGetFileInfoHandler INSTANCE = new CommandGetFileInfoHandler();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GetFileInfoEntity.FileType.values().length];
            try {
                iArr[GetFileInfoEntity.FileType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[GetFileInfoEntity.FileType.DIR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.se.fil.CommandGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final GetFileInfoEntity.FileInfo getLocalFileInfoExtra(byte[] bArr, String str) {
        return new GetFileInfoEntity.FileInfo("", 0L, bArr.length, getFileDigest(bArr, str));
    }

    private final GetFileInfoEntity.FileInfo getLocalFileInfo(PathService pathService, File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
        return new GetFileInfoEntity.FileInfo(pathService.toSchemePath(canonicalPath), file.lastModified() / 1000, IOUtils.getFileSize(file), null);
    }

    private final List<GetFileInfoEntity.FileInfo> getLocalDirInfoList(PathService pathService, File file) {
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

    private final String getFileDigest(byte[] bArr, String str) throws NoSuchAlgorithmException, IOException {
        boolean z;
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        String hexString = "";
        if (z) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byte[] bArr2 = new byte[8192];
            while (true) {
                int i = byteArrayInputStream.read(bArr2, 0, 8192);
                if (i > 0) {
                    messageDigest.update(bArr2, 0, i);
                } else {
                    byteArrayInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest, bArrDigest.length));
                    return hexString;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GetFileInfoHandler", "digester fail for file byteArray");
            return hexString;
        }
    }

    private final String getFileDigest(File file, String str) throws NoSuchAlgorithmException, IOException {
        String hexString = "";
        if (file.length() < 1) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr, 0, 8192);
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    hexString = CharacterUtils.toHexString(Arrays.copyOf(bArrDigest, bArrDigest.length));
                    return hexString;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.fil.com130", "gfidig2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("GetFileInfoHandler", "digester fail for file");
            return hexString;
        }
    }

    @JvmStatic
    public static final GetFileInfoEntity.Result handle(BdpAppContext appContext, GetFileInfoEntity.Request request) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str2 = request.filePath;
        if (Intrinsics.areEqual(request.digestAlgorithm, "sha1")) {
            str = "SHA1";
        } else {
            str = "MD5";
        }
        if (TextUtils.isEmpty(str2)) {
            return new GetFileInfoEntity.Result(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str2)) {
            return new GetFileInfoEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        PathService pathService = (PathService) appContext.getService(PathService.class);
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str2));
        if (finalCanonicalFile == null) {
            return new GetFileInfoEntity.Result(ResultType.FAIL);
        }
        if (!pathService.isReadable(finalCanonicalFile)) {
            return new GetFileInfoEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists()) {
            return new GetFileInfoEntity.Result(ResultType.NO_SUCH_FILE);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[request.fileType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                BdpLogger.e("GetFileInfoHandler", "unsupported file type");
                return new GetFileInfoEntity.Result(ResultType.FAIL);
            }
            if (!finalCanonicalFile.isDirectory()) {
                return new GetFileInfoEntity.Result(ResultType.NOT_DIRECTORY);
            }
            return new GetFileInfoEntity.Result(ResultType.SUCCESS, INSTANCE.getLocalDirInfoList((PathService) appContext.getService(PathService.class), finalCanonicalFile));
        }
        if (!finalCanonicalFile.isFile()) {
            return new GetFileInfoEntity.Result(ResultType.NOT_FILE);
        }
        return new GetFileInfoEntity.Result(ResultType.SUCCESS, CollectionsKt__CollectionsJVMKt.listOf(INSTANCE.getLocalFileInfoExtra((PathService) appContext.getService(PathService.class), finalCanonicalFile, str)));
    }

    private final GetFileInfoEntity.FileInfo getLocalFileInfoExtra(PathService pathService, File file, String str) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
        return new GetFileInfoEntity.FileInfo(pathService.toSchemePath(canonicalPath), file.lastModified() / 1000, file.length(), getFileDigest(file, str));
    }
}
