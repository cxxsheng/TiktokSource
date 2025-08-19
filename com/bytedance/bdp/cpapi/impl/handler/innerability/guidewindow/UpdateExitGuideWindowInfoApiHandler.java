package com.bytedance.bdp.cpapi.impl.handler.innerability.guidewindow;

import X.C1C0G;
import X.C1C0H;
import X.C1C0L;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.guide.RevisitGuideConstant;
import com.tt.miniapp.guide.RevisitGuideService;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS269S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class UpdateExitGuideWindowInfoApiHandler extends C1C0H {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateExitGuideWindowInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C1C0H
    public final ApiCallbackData LIZ(final C1C0G paramParser, final ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RevisitGuideService revisitGuideService = (RevisitGuideService) this.LIZ.getService(RevisitGuideService.class);
        String str = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.windowType");
        String str2 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.imageUrl");
        String str3 = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.title");
        String str4 = paramParser.LJFF;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.subTitle");
        revisitGuideService.updateWindowInfo(str, str2, str3, str4, new ALambdaS269S0300000_47(apiInvokeInfo, this, paramParser, 7), new Function4<RevisitGuideConstant.UpdateWindowError, String, String, String, Unit>() { // from class: com.bytedance.bdp.cpapi.impl.handler.innerability.guidewindow.UpdateExitGuideWindowInfoApiHandler$handleApi$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(RevisitGuideConstant.UpdateWindowError updateWindowError, String str5, String str6, String str7) {
                RevisitGuideConstant.UpdateWindowError error = updateWindowError;
                String extraErrMsg = str6;
                String extraErrCode = str7;
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(extraErrMsg, "extraErrMsg");
                Intrinsics.checkNotNullParameter(extraErrCode, "extraErrCode");
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.getCurrentApiRuntime();
                C1C0L c1c0l = new C1C0L();
                c1c0l.LIZ.put("taskId", paramParser.LIZIZ);
                c1c0l.LIZ.put("logId", str5);
                c1c0l.LIZ.put("result", Boolean.FALSE);
                c1c0l.LIZ.put("errorCode", Integer.valueOf(error.getErrCode()));
                c1c0l.LIZ.put("errorType", error.getErrType());
                c1c0l.LIZ.put("errNo", Integer.valueOf(error.getErrNo()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(error.getErrMsg());
                sb.append(extraErrCode);
                sb.append(' ');
                sb.append(extraErrMsg);
                c1c0l.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString());
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onUpdateExitGuideWindowInfoResult", new BdpCpApiInvokeParam(c1c0l.LIZ)).build());
                return Unit.INSTANCE;
            }
        });
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
