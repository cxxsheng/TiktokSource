package com.bytedance.minigame.merge.appbase.cpapi.impl.ext.handler.approute;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.approute.contextservice.AppRouterService;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapiext.handler.AbsNavigateToMiniProgramApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NavigateToMiniProgramApiHandler extends AbsNavigateToMiniProgramApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigateToMiniProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapiext.handler.AbsNavigateToMiniProgramApiHandler
    public void handleApi(final AbsNavigateToMiniProgramApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject jSONObject = paramParser.query;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        AppRouterService appRouterService = (AppRouterService) getContext().getService(AppRouterService.class);
        String str = paramParser.appId;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.appId");
        appRouterService.navigateToMiniApp(new NavigateToMiniAppEntity(str, paramParser.startPage, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new SandboxJsonObject(paramParser.extraData).toJson(), paramParser.versionType, paramParser.callFrom, paramParser.location), new ExtendOperateListenerWrapper<NavigateToMiniAppError>() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.ext.handler.approute.NavigateToMiniProgramApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.appbase.cpapi.impl.ext.handler.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[NavigateToMiniAppError.values().length];
                    try {
                        iArr[NavigateToMiniAppError.UN_SUPPORT_ON_GAME.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NavigateToMiniAppError.CANNOT_JUMP_SELF.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NavigateToMiniAppError.NAVIGATE_APP_ID_NOT_IN_JUMP_LIST.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NavigateToMiniAppError.CANCEL.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[NavigateToMiniAppError.UN_SUPPORT_IN_LIVE.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public void onSuccess() {
                NavigateToMiniProgramApiHandler.this.callbackOk();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(NavigateToMiniProgramApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                onBusinessError((NavigateToMiniAppError) r1, (ExtendOperateResult<NavigateToMiniAppError>) extendOperateResult);
            }

            public void onBusinessError(NavigateToMiniAppError failType, ExtendOperateResult<NavigateToMiniAppError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                int i = WhenMappings.$EnumSwitchMapping$0[failType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    NavigateToMiniProgramApiHandler.this.callbackUnknownError("onBusinessError");
                                    return;
                                } else {
                                    NavigateToMiniProgramApiHandler.this.callbackUnSupportInLive();
                                    return;
                                }
                            }
                            NavigateToMiniProgramApiHandler.this.callbackFailCancel();
                            return;
                        }
                        NavigateToMiniProgramApiHandler.this.callbackAppIdNotInJumpList(paramParser.appId);
                        return;
                    }
                    NavigateToMiniProgramApiHandler.this.callbackCannotJumpSelf();
                    return;
                }
                NavigateToMiniProgramApiHandler.this.callbackUnSupportOnGame();
            }
        });
    }
}
