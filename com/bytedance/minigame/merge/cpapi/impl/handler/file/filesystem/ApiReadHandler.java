package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import X.AbstractC2224761Bvb;
import X.C2224771Bvc;
import X.C2224781Bvd;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiReadHandler extends AbstractC2224761Bvb {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.INVALID_FILE_DESCRIPTOR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.BAD_FILE_DESCRIPTOR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiReadHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2224761Bvb
    public ApiCallbackData handleApi(C2224771Bvc paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Long l = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.length");
        if (l.longValue() < 0) {
            ApiCallbackData apiCallbackDataBuildInvalidLength = buildInvalidLength("length");
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidLength, "buildInvalidLength(\"length\")");
            return apiCallbackDataBuildInvalidLength;
        }
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.fd");
        Long l2 = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.offset");
        long jLongValue = l2.longValue();
        Long l3 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.length");
        ReadEntity.Result result = fileService.read(new ReadEntity.Request(str, jLongValue, l3.longValue(), paramParser.LJ));
        int i = WhenMappings.$EnumSwitchMapping$0[result.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return buildInternalError("operation fail");
                    }
                    Throwable throwable = result.getThrowable();
                    if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                        return apiCallbackDataBuildInternalError;
                    }
                    return buildInternalError("operation fail");
                }
                ApiCallbackData apiCallbackDataBuildBadFileDescriptor = buildBadFileDescriptor();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildBadFileDescriptor, "buildBadFileDescriptor()");
                return apiCallbackDataBuildBadFileDescriptor;
            }
            ApiCallbackData apiCallbackDataBuildInvalidFileDescriptor = buildInvalidFileDescriptor();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidFileDescriptor, "buildInvalidFileDescriptor()");
            return apiCallbackDataBuildInvalidFileDescriptor;
        }
        C2224781Bvd c2224781Bvd = new C2224781Bvd();
        c2224781Bvd.LIZ.put("bytesRead", result.getBytesRead());
        byte[] arrayBuffer = result.getArrayBuffer();
        if (arrayBuffer == null) {
            arrayBuffer = new byte[0];
        }
        c2224781Bvd.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer(arrayBuffer, "arrayBuffer"));
        return buildOkResult(c2224781Bvd.LIZ);
    }
}
