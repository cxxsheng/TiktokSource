package com.tt.miniapp.webbridge.sync.reader;

import X.AbstractC2225571Bwu;
import X.C2225581Bwv;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.reader.model.NovelDataApiResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReadNovelDataApiHandler extends AbstractC2225571Bwu {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadNovelDataApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2225571Bwu
    public ApiCallbackData handleApi(C2225581Bwv paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi: ");
        sb.append(paramParser);
        BdpLogger.d("ReadNovelDataApiHandler", StringBuilderCache.release(sb));
        if (!((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).isSupportReader()) {
            BdpLogger.e("ReadNovelDataApiHandler", "not support");
            return buildInternalError("not support");
        }
        IBdpReaderService iBdpReaderService = (IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class);
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.cacheType");
        String str2 = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.bookId");
        String str3 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.dataType");
        String str4 = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.key");
        JSONObject jSONObject = paramParser.LJFF;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        NovelDataApiResult novelData = iBdpReaderService.readNovelData(context, str, str2, str3, str4, jSONObject);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res: ");
        sb2.append(novelData);
        BdpLogger.d("ReadNovelDataApiHandler", StringBuilderCache.release(sb2));
        int code = novelData.getCode();
        if (code != 0) {
            if (code != 1) {
                if (code != 4) {
                    return buildInternalError(novelData.getErrMsg());
                }
                return ApiCallbackData.Builder.Companion.createFail(getApiName(), novelData.getErrMsg(), 1, 1, "I").build();
            }
            return buildInternalError("not support");
        }
        return buildOkResult(new SandboxJsonObject(novelData.getData()));
    }
}
