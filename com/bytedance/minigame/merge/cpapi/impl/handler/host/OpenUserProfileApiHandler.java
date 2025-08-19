package com.bytedance.minigame.merge.cpapi.impl.handler.host;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenUserProfileApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OpenUserProfileApiHandler extends AbsOpenUserProfileApiHandler {
    public final IApiRuntime sandboxAppApiRuntime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenUserProfileApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.sandboxAppApiRuntime = sandboxAppApiRuntime;
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOpenUserProfileApiHandler
    public void handleApi(AbsOpenUserProfileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String appId = this.sandboxAppApiRuntime.getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        HostRelatedService hostRelatedService = (HostRelatedService) getContext().getService(HostRelatedService.class);
        String str = paramParser.openid;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.openid");
        hostRelatedService.openUserProfile(str, new ExtendOperateListenerWrapper<HostRelatedService.OpenUserProfileError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenUserProfileApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.host.OpenUserProfileApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[HostRelatedService.OpenUserProfileError.values().length];
                    try {
                        iArr[HostRelatedService.OpenUserProfileError.BAD_OPEN_ID.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.hos.OpenUserProfileApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
                OpenUserProfileApiHandler.this.callbackOk();
            }

            {
                super(OpenUserProfileApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((HostRelatedService.OpenUserProfileError) r1, (ExtendOperateResult<HostRelatedService.OpenUserProfileError>) extendOperateResult);
            }

            public void onBusinessError(HostRelatedService.OpenUserProfileError failType, ExtendOperateResult<HostRelatedService.OpenUserProfileError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()] == 1) {
                    OpenUserProfileApiHandler.this.callbackBadOpenId();
                } else {
                    OpenUserProfileApiHandler.this.callbackUnknownError("onBusinessError unknown biz error");
                }
            }
        }, appId);
    }
}
