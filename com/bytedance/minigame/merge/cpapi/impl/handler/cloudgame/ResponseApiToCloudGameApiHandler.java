package com.bytedance.minigame.merge.cpapi.impl.handler.cloudgame;

import X.AbstractC2300781Euv;
import X.C2300771Euu;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ResponseApiToCloudGameApiHandler extends AbstractC2300781Euv {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResponseApiToCloudGameApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }

    @Override // X.AbstractC2300781Euv
    public void handleApi(C2300771Euu paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!TextUtils.equals(paramParser.LJ, "complete") && paramParser.LJIIIIZZ == null) {
            CloudMiniGameApiService cloudMiniGameApiService = (CloudMiniGameApiService) getContext().getService(CloudMiniGameApiService.class);
            String str = paramParser.LIZ;
            if (str == null) {
                str = "";
            }
            String str2 = paramParser.LIZIZ;
            String str3 = paramParser.LIZJ;
            String str4 = paramParser.LIZLLL;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = paramParser.LJ;
            if (str5 == null) {
                str5 = "";
            }
            cloudMiniGameApiService.callbackResult(str, str2, str3, str4, str5, paramParser.LJFF, paramParser.LJI, paramParser.LJII);
            callbackOk();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("target=");
        sb.append(paramParser.LIZLLL);
        sb.append(", callbackId=");
        sb.append(paramParser.LIZJ);
        BdpLogger.i("ResponseApiToCloudGameApiHandler", StringBuilderCache.release(sb));
        callbackOk();
    }
}
