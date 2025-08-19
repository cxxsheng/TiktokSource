package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.aweme.contextservice.AwemeAbilityService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowDouyinOpenAuthApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowDouyinOpenAuthApiHandler extends AbsShowDouyinOpenAuthApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowDouyinOpenAuthApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowDouyinOpenAuthApiHandler
    public void handleApi(AbsShowDouyinOpenAuthApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (paramParser.scopes.length() == 0) {
            callbackScopesIsEmpty();
            return;
        }
        AwemeAbilityService awemeAbilityService = (AwemeAbilityService) getContext().getService(AwemeAbilityService.class);
        JSONObject jSONObject = paramParser.scopes;
        Intrinsics.checkNotNullExpressionValue(jSONObject, "paramParser.scopes");
        awemeAbilityService.requestOpenAuth(jSONObject, new ExtendDataFetchListenerWrapper<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowDouyinOpenAuthApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AwemeAbilityService.AuthFailType.values().length];
                    try {
                        iArr[AwemeAbilityService.AuthFailType.CANCEL.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeAbilityService.AuthFailType.LOGIN_FAIL.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_TICKET_FAIL.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_SCOPE_INFO_FAIL.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_CODE_FAIL.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeAbilityService.AuthFailType.REQUEST_NO_USAGE_SCOPE.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(ShowDouyinOpenAuthApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onSuccess(AwemeAbilityService.AuthResult data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ShowDouyinOpenAuthApiHandler showDouyinOpenAuthApiHandler = ShowDouyinOpenAuthApiHandler.this;
                AbsShowDouyinOpenAuthApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsShowDouyinOpenAuthApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.ticket(data.getAuthCode());
                callbackParamBuilderCreate.grantPermissions(new JSONArray((Collection) data.getGrantPermissions()));
                showDouyinOpenAuthApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                onBusinessError((AwemeAbilityService.AuthFailType) r1, (ExtendDataFetchResult<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType>) extendDataFetchResult);
            }

            public void onBusinessError(AwemeAbilityService.AuthFailType failType, ExtendDataFetchResult<AwemeAbilityService.AuthResult, AwemeAbilityService.AuthFailType> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                switch (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()]) {
                    case 1:
                        ShowDouyinOpenAuthApiHandler.this.callbackAuthDeny();
                        break;
                    case 2:
                        ShowDouyinOpenAuthApiHandler.this.callbackLoginFail(operateResult.getErrMsg());
                        break;
                    case 3:
                        ShowDouyinOpenAuthApiHandler.this.callbackRequestAuthTicketFail(operateResult.getErrMsg());
                        break;
                    case 4:
                        ShowDouyinOpenAuthApiHandler.this.callbackRequestAuthScopeInfoFail(operateResult.getErrMsg());
                        break;
                    case 5:
                        ShowDouyinOpenAuthApiHandler.this.callbackRequestAuthCodeFail(operateResult.getErrMsg());
                        break;
                    case 6:
                        ShowDouyinOpenAuthApiHandler.this.callbackNoUsageScope();
                        break;
                    default:
                        ShowDouyinOpenAuthApiHandler.this.callbackUnknownError("onFail");
                        break;
                }
            }
        });
    }
}
