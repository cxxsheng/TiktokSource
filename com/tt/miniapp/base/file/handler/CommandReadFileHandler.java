package com.tt.miniapp.base.file.handler;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.util.ToolUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class CommandReadFileHandler {
    public static final CommandReadFileHandler INSTANCE = new CommandReadFileHandler();

    private final ReadFileEntity$Result buildReadFileResult(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            String strDecodeByteArrayToString = ToolUtils.decodeByteArrayToString(bArr, str);
            if (strDecodeByteArrayToString == null) {
                return new ReadFileEntity$Result(ResultType.FAIL);
            }
            return new ReadFileEntity$Result(ResultType.SUCCESS, strDecodeByteArrayToString);
        }
        return new ReadFileEntity$Result(ResultType.SUCCESS, bArr);
    }

    @JvmStatic
    public static final ReadFileEntity$Result handle(BdpAppContext appContext, ReadFileEntity$Request request) throws Throwable {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) && !PathUtil.isLegalTTFilePath(str)) {
            return new ReadFileEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        File file = new File(pathService.toRealPath(str)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(file, "file");
        if (!pathService.isReadable(file)) {
            return new ReadFileEntity$Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (PathUtil.isLocalTTFileSchemePath(str)) {
            if (!file.exists()) {
                return new ReadFileEntity$Result(ResultType.NO_SUCH_FILE);
            }
            if (!file.isFile()) {
                return new ReadFileEntity$Result(ResultType.NOT_FILE);
            }
            int length = (int) file.length();
            int i = request.position;
            Integer num = request.length;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = length - i;
            }
            if (i >= 0 && i < length) {
                if (iIntValue2 >= 1 && i + iIntValue2 <= length) {
                    byte[] bytes = ToolUtils.readBytes(file.getAbsolutePath(), i, iIntValue2);
                    if (bytes == null) {
                        return new ReadFileEntity$Result(ResultType.FAIL);
                    }
                    return INSTANCE.buildReadFileResult(bytes, request.encoding);
                }
                return new ReadFileEntity$Result(ResultType.PARAM_ERROR, null, "length");
            }
            return new ReadFileEntity$Result(ResultType.PARAM_ERROR, null, "position");
        }
        AbsPkgSource absPkgSource = (AbsPkgSource) appContext.getService(AbsPkgSource.class);
        byte[] bArrSyncLoadPkgFileDao = absPkgSource.syncLoadPkgFileDao(str);
        if (bArrSyncLoadPkgFileDao == null) {
            if (absPkgSource.syncCheckDirectoryOfPkg(str)) {
                return new ReadFileEntity$Result(ResultType.NOT_FILE);
            }
            return new ReadFileEntity$Result(ResultType.NO_SUCH_FILE);
        }
        int length2 = bArrSyncLoadPkgFileDao.length;
        int i2 = request.position;
        Integer num2 = request.length;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = length2 - i2;
        }
        if (i2 >= 0 && i2 < length2) {
            if (iIntValue >= 1 && i2 + iIntValue <= length2) {
                if (iIntValue == length2) {
                    return INSTANCE.buildReadFileResult(bArrSyncLoadPkgFileDao, request.encoding);
                }
                byte[] bArr = new byte[iIntValue];
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrSyncLoadPkgFileDao);
                byteArrayInputStream.skip(i2);
                byteArrayInputStream.read(bArr, 0, iIntValue);
                byteArrayInputStream.close();
                return INSTANCE.buildReadFileResult(bArr, request.encoding);
            }
            return new ReadFileEntity$Result(ResultType.PARAM_ERROR, null, "length");
        }
        return new ReadFileEntity$Result(ResultType.PARAM_ERROR, null, "position");
    }
}
