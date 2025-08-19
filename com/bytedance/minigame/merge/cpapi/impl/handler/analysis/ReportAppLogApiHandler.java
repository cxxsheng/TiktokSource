package com.bytedance.minigame.merge.cpapi.impl.handler.analysis;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.log.AppLogService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAppLogApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ReportAppLogApiHandler extends AbsReportAppLogApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportAppLogApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReportAppLogApiHandler
    public ApiCallbackData handleApi(AbsReportAppLogApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AppLogService appLogService = (AppLogService) getContext().getService(AppLogService.class);
        SandboxAppService sandboxAppService = (SandboxAppService) getContext().getService(SandboxAppService.class);
        MiniProgramAppService miniProgramAppService = (MiniProgramAppService) getContext().getService(MiniProgramAppService.class);
        StringBuilder sb = StringBuilderCache.get();
        if (miniProgramAppService.isGame()) {
            str = "MicroGame_";
        } else {
            str = "MicroApp_";
        }
        sb.append(str);
        sb.append(sandboxAppService.getAppId());
        String strRelease = StringBuilderCache.release(sb);
        String str2 = paramParser.type;
        switch (str2.hashCode()) {
            case 3237038:
                if (str2.equals("info")) {
                    appLogService.logI(strRelease, paramParser.value);
                    break;
                }
                break;
            case 3641990:
                if (str2.equals("warn")) {
                    appLogService.logW(strRelease, paramParser.value);
                    break;
                }
                break;
            case 95458899:
                if (str2.equals("debug")) {
                    appLogService.logD(strRelease, paramParser.value);
                    break;
                }
                break;
            case 96784904:
                if (str2.equals("error")) {
                    appLogService.logE(strRelease, paramParser.value);
                    break;
                }
                break;
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
