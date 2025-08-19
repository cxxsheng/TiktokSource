package com.bytedance.minigame.merge.cpapi.impl.handler.rank;

import X.C1C2L;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRankListApiApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.rank.ResultType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetRankListProgramApiHandler extends AbsGetRankListApiApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRankListProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRankListApiApiHandler
    public void handleApi(AbsGetRankListApiApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RankListService rankListService = (RankListService) getContext().getService(RankListService.class);
        String str = paramParser.rankType;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.rankType");
        rankListService.rankListGetList(new C1C2L(str, paramParser.dataType, paramParser.relationType, paramParser.suffix, paramParser.rankTitle, paramParser.zoneId), new RankListDataCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankListProgramApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.rank.GetRankListProgramApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ResultType.values().length];
                    try {
                        iArr[ResultType.USER_NOT_LOGIN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ra.GetRankListProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ResultType.NETWORK_ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ra.GetRankListProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ResultType.REQUEST_DATA_PARAM_INVALID.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ra.GetRankListProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ResultType.RANK_LIST_SHOWING.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.ra.GetRankListProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public void onSuccess(JSONObject jSONObject) {
                GetRankListProgramApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback
            public void onFail(ResultType resultType, String str2) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                int i = WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                GetRankListProgramApiHandler getRankListProgramApiHandler = GetRankListProgramApiHandler.this;
                                getRankListProgramApiHandler.callbackUnknownError(getRankListProgramApiHandler.getApiName());
                                return;
                            } else {
                                GetRankListProgramApiHandler.this.callbackRankListShowing();
                                return;
                            }
                        }
                        GetRankListProgramApiHandler getRankListProgramApiHandler2 = GetRankListProgramApiHandler.this;
                        if (str2 == null) {
                            str2 = "";
                        }
                        getRankListProgramApiHandler2.callbackRequestDataFail(str2);
                        return;
                    }
                    GetRankListProgramApiHandler getRankListProgramApiHandler3 = GetRankListProgramApiHandler.this;
                    getRankListProgramApiHandler3.callbackData(CallbackDataHelper.buildNetworkDisable(getRankListProgramApiHandler3.getApiName()));
                    return;
                }
                GetRankListProgramApiHandler.this.callbackUserNotLogin();
            }
        });
    }
}
