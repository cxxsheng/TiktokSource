package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import X.AbstractC2224741BvZ;
import X.C2224481Bv9;
import X.C2224751Bva;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class ApiWriteHandler extends AbstractC2224741BvZ {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.INVALID_FILE_DESCRIPTOR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.BAD_FILE_DESCRIPTOR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final Object parseDataParam(C2224481Bv9 c2224481Bv9) {
        String str = c2224481Bv9.LIZJ;
        if (str != null) {
            return str;
        }
        JSONArray jSONArray = c2224481Bv9.LIZLLL;
        if (jSONArray != null) {
            return ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiWriteHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2224741BvZ
    public ApiCallbackData handleApi(C2224481Bv9 paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object dataParam = parseDataParam(paramParser);
        if (dataParam instanceof byte[]) {
            Long l = paramParser.LJ;
            Intrinsics.checkNotNullExpressionValue(l, "paramParser.offset");
            byte[] bArr = (byte[]) dataParam;
            if (l.longValue() > bArr.length) {
                ApiCallbackData apiCallbackDataBuildInvalidOffset = buildInvalidOffset("offset");
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidOffset, "buildInvalidOffset(\"offset\")");
                return apiCallbackDataBuildInvalidOffset;
            }
            if (paramParser.LJFF != null) {
                long jLongValue = paramParser.LJ.longValue();
                Long l2 = paramParser.LJFF;
                Intrinsics.checkNotNullExpressionValue(l2, "paramParser.length");
                if (jLongValue + l2.longValue() > bArr.length) {
                    ApiCallbackData apiCallbackDataBuildInvalidLength = buildInvalidLength("length");
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidLength, "buildInvalidLength(\"length\")");
                    return apiCallbackDataBuildInvalidLength;
                }
            }
        }
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.fd");
        String str2 = paramParser.LJI;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.encoding");
        Long l3 = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.offset");
        WriteEntity.Result resultWrite = fileService.write(new WriteEntity.Request(str, dataParam, str2, l3.longValue(), paramParser.LJFF));
        int i = WhenMappings.$EnumSwitchMapping$0[resultWrite.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return buildInternalError("operation fail");
                        }
                        Throwable throwable = resultWrite.getThrowable();
                        if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                            return apiCallbackDataBuildInternalError;
                        }
                        return buildInternalError("operation fail");
                    }
                    ApiCallbackData apiCallbackDataBuildBadFileDescriptor = buildBadFileDescriptor();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildBadFileDescriptor, "buildBadFileDescriptor()");
                    return apiCallbackDataBuildBadFileDescriptor;
                }
                ApiCallbackData apiCallbackDataBuildOverSize = buildOverSize();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOverSize, "buildOverSize()");
                return apiCallbackDataBuildOverSize;
            }
            ApiCallbackData apiCallbackDataBuildInvalidFileDescriptor = buildInvalidFileDescriptor();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidFileDescriptor, "buildInvalidFileDescriptor()");
            return apiCallbackDataBuildInvalidFileDescriptor;
        }
        C2224751Bva c2224751Bva = new C2224751Bva();
        c2224751Bva.LIZ.put("bytesWritten", resultWrite.getBytesWritten());
        return buildOkResult(c2224751Bva.LIZ);
    }
}
