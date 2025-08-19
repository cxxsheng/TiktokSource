package com.tt.miniapp.webbridge.sync.reader;

import X.AbstractC2225601Bwx;
import X.C2225591Bww;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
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
public final class WriteNovelDataApiHandler extends AbstractC2225601Bwx {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteNovelDataApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2225601Bwx
    public ApiCallbackData handleApi(C2225591Bww paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleApi: ");
        sb.append(paramParser);
        BdpLogger.d("WriteNovelDataApiHandler", StringBuilderCache.release(sb));
        if (!((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).isSupportReader()) {
            BdpLogger.e("WriteNovelDataApiHandler", "not support");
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
        Intrinsics.checkNotNullExpressionValue(jSONObject, "paramParser.data");
        JSONObject jSONObject2 = paramParser.LJI;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        NovelDataApiResult novelDataApiResultWriteNovelData = iBdpReaderService.writeNovelData(context, str, str2, str3, str4, jSONObject, jSONObject2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res: ");
        sb2.append(novelDataApiResultWriteNovelData);
        BdpLogger.d("WriteNovelDataApiHandler", StringBuilderCache.release(sb2));
        int code = novelDataApiResultWriteNovelData.getCode();
        if (code != 0) {
            if (code != 1) {
                return buildInternalError(novelDataApiResultWriteNovelData.getErrMsg());
            }
            return buildInternalError("not support");
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
