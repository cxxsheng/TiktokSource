package com.bytedance.minigame.merge.cpapi.impl.handler.follow;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.CreateFollowButtonEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateFollowButtonApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ApiCreateFollowButtonHandler extends AbsCreateFollowButtonApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fo.ApiCreateFollowButtonHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.IMAGEERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fo.ApiCreateFollowButtonHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.INTERNALlERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fo.ApiCreateFollowButtonHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCreateFollowButtonHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateFollowButtonApiHandler
    public ApiCallbackData handleApi(AbsCreateFollowButtonApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FollowService followService = (FollowService) getContext().getService(FollowService.class);
        String str = paramParser.type;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
        String str2 = paramParser.image;
        String str3 = paramParser.text;
        JSONObject jSONObject = paramParser.style;
        Intrinsics.checkNotNullExpressionValue(jSONObject, "paramParser.style");
        CreateFollowButtonEntity.Result resultCreateFollowButton = followService.createFollowButton(str, str2, str3, jSONObject);
        int i = WhenMappings.$EnumSwitchMapping$0[resultCreateFollowButton.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return buildFeatureNotSupport();
                }
                return buildInternalError(resultCreateFollowButton.getMsg());
            }
            ApiCallbackData apiCallbackDataBuildImageError = buildImageError(resultCreateFollowButton.getMsg());
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildImageError, "buildImageError(result.msg)");
            return apiCallbackDataBuildImageError;
        }
        AbsCreateFollowButtonApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateFollowButtonApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.buttonId(resultCreateFollowButton.getButtonId());
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
