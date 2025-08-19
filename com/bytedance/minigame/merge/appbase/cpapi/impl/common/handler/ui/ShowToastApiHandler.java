package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.ui;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowToastApiHandler;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ShowToastApiHandler extends AbsShowToastApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowToastApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsShowToastApiHandler
    public void handleApi(AbsShowToastApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((FeedDirectPlayCardService) getContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay() && getContext().getCurrentActivity() == null) {
            callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "feed game not visible", 21000).build());
            return;
        }
        Integer num = paramParser.duration;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.duration");
        if (num.intValue() <= 0) {
            iIntValue = 1500;
        } else {
            Integer num2 = paramParser.duration;
            Intrinsics.checkNotNullExpressionValue(num2, "paramParser.duration");
            iIntValue = num2.intValue();
        }
        BasicUiService basicUiService = (BasicUiService) getContext().getService(BasicUiService.class);
        String string = apiInvokeInfo.getJsonParams().toString();
        String str = paramParser.title;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.title");
        basicUiService.showToast(string, str, iIntValue, paramParser.icon);
        callbackOk();
    }
}
