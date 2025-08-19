package com.bytedance.minigame.merge.cpapi.impl.handler.extra;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchAppError;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLaunchAppDirectlyApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiLaunchAppDirectlyHandler extends AbsLaunchAppDirectlyApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiLaunchAppDirectlyHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLaunchAppDirectlyApiHandler
    public void handleApi(final AbsLaunchAppDirectlyApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) getContext().getService(LaunchExternalAppService.class);
        String str = paramParser.packageName;
        if (str == null) {
            str = "";
        }
        String str2 = paramParser.scheme;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.scheme");
        launchExternalAppService.launchExternalApp(new LaunchExternalAppParam(str, "", str2, false, null, false), new ExtendOperateListenerWrapper<LaunchAppError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiLaunchAppDirectlyHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.extra.ApiLaunchAppDirectlyHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LaunchAppError.values().length];
                    try {
                        iArr[LaunchAppError.NO_SUCH_APP.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ext15.ApiLaunchAppDirectlyHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
                ApiLaunchAppDirectlyHandler.this.callbackOk();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ApiLaunchAppDirectlyHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((LaunchAppError) r1, (ExtendOperateResult<LaunchAppError>) extendOperateResult);
            }

            public void onBusinessError(LaunchAppError failType, ExtendOperateResult<LaunchAppError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()] == 1) {
                    ApiLaunchAppDirectlyHandler.this.callbackNoSuchApp(paramParser.scheme);
                } else {
                    ApiLaunchAppDirectlyHandler.this.callbackLaunchAppFail(paramParser.scheme);
                }
            }
        });
    }
}
