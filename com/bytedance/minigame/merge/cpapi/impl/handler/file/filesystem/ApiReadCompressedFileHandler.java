package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import X.AbstractC2224911Bvq;
import X.C2224921Bvr;
import X.C2224931Bvs;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadCompressedFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class ApiReadCompressedFileHandler extends AbstractC2224911Bvq {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadCompressedFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadCompressedFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadCompressedFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadCompressedFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadCompressedFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiReadCompressedFileHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2224911Bvq
    public ApiCallbackData handleApi(C2224921Bvr paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        ReadCompressedFileEntity.Result compressedFile = fileService.readCompressedFile(new ReadCompressedFileEntity.Request(str, paramParser.LIZJ));
        int i = WhenMappings.$EnumSwitchMapping$0[compressedFile.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ApiCallbackData apiCallbackDataBuildDecompressFail = buildDecompressFail();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildDecompressFail, "buildDecompressFail()");
                            return apiCallbackDataBuildDecompressFail;
                        }
                        ApiCallbackData apiCallbackDataBuildDecompressFail2 = buildDecompressFail();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildDecompressFail2, "{\n                    bu…sFail()\n                }");
                        return apiCallbackDataBuildDecompressFail2;
                    }
                    ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "buildPermissionDenied()");
                    return apiCallbackDataBuildPermissionDenied;
                }
                ApiCallbackData apiCallbackDataBuildIsDirectory = buildIsDirectory();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildIsDirectory, "buildIsDirectory()");
                return apiCallbackDataBuildIsDirectory;
            }
            ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.LIZIZ));
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "buildNoSuchFile(FileApiU…ty(paramParser.filePath))");
            return apiCallbackDataBuildNoSuchFile;
        }
        C2224931Bvs c2224931Bvs = new C2224931Bvs();
        byte[] data = compressedFile.getData();
        if (data == null) {
            data = new byte[0];
        }
        c2224931Bvs.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer(data));
        return buildOkResult(c2224931Bvs.LIZ);
    }
}
