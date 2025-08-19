package com.bytedance.minigame.merge.cpapi.impl.handler.rank;

import X.C1C2J;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRankDataApiApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.rank.ResultType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetRankDataProgramApiHandler extends AbsGetRankDataApiApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRankDataProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRankDataApiApiHandler
    public void handleApi(AbsGetRankDataApiApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RankListService rankListService = (RankListService) getContext().getService(RankListService.class);
        String str = paramParser.relationType;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.relationType");
        Integer num = paramParser.dataType;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.dataType");
        int iIntValue = num.intValue();
        String str2 = paramParser.rankType;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.rankType");
        Integer num2 = paramParser.pageNum;
        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.pageNum");
        int iIntValue2 = num2.intValue();
        Integer num3 = paramParser.pageSize;
        Intrinsics.checkNotNullExpressionValue(num3, "paramParser.pageSize");
        rankListService.rankListGetData(new C1C2J(str, iIntValue, str2, iIntValue2, num3.intValue(), paramParser.zoneId), new RankListDataCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankDataProgramApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankDataProgramApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ResultType.values().length];
                    try {
                        iArr[ResultType.USER_NOT_LOGIN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ra.GetRankDataProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ResultType.NETWORK_ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ra.GetRankDataProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ResultType.REQUEST_DATA_PARAM_INVALID.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ra.GetRankDataProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public void onSuccess(JSONObject jSONObject) {
                if (jSONObject != null) {
                    jSONObject.remove("logid");
                }
                GetRankDataProgramApiHandler getRankDataProgramApiHandler = GetRankDataProgramApiHandler.this;
                getRankDataProgramApiHandler.callbackData(ApiCallbackData.Builder.Companion.createOk(getRankDataProgramApiHandler.getApiName(), new SandboxJsonObject(jSONObject)).build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public void onFail(ResultType resultType, String str3) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                int i = WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            GetRankDataProgramApiHandler getRankDataProgramApiHandler = GetRankDataProgramApiHandler.this;
                            getRankDataProgramApiHandler.callbackUnknownError(getRankDataProgramApiHandler.getApiName());
                            return;
                        } else {
                            GetRankDataProgramApiHandler getRankDataProgramApiHandler2 = GetRankDataProgramApiHandler.this;
                            if (str3 == null) {
                                str3 = "";
                            }
                            getRankDataProgramApiHandler2.callbackRequestDataFail(str3);
                            return;
                        }
                    }
                    GetRankDataProgramApiHandler getRankDataProgramApiHandler3 = GetRankDataProgramApiHandler.this;
                    getRankDataProgramApiHandler3.callbackData(CallbackDataHelper.buildNetworkDisable(getRankDataProgramApiHandler3.getApiName()));
                    return;
                }
                GetRankDataProgramApiHandler.this.callbackUserNotLogin();
            }
        });
    }
}
