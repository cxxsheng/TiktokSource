package com.bytedance.minigame.merge.cpapi.impl.handler.ui.canvas;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.CanvasService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsMeasureTextApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class CanvasMeasureTxtAPiHandler extends AbsMeasureTextApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasMeasureTxtAPiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsMeasureTextApiHandler
    public ApiCallbackData handleApi(AbsMeasureTextApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CanvasService canvasService = (CanvasService) getContext().getService(CanvasService.class);
        Integer num = paramParser.fontSize;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.fontSize");
        int iIntValue = num.intValue();
        JSONArray jSONArray = paramParser.font;
        String str = paramParser.text;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.text");
        return buildOkResult(new SandboxJsonObject(canvasService.measureText(iIntValue, jSONArray, str)));
    }
}
