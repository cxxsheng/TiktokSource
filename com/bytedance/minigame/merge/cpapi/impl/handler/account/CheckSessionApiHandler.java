package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.CheckSessionError;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckSessionApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class CheckSessionApiHandler extends AbsCheckSessionApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final String appId = ((SandboxAppService) getContext().getService(SandboxAppService.class)).getAppId();
        if (!TextUtils.isEmpty(appId) && appId != null) {
            final PlatformService platformService = (PlatformService) getContext().getService(PlatformService.class);
            platformService.checkSession(getContext(), appId, new ExtendOperateListenerWrapper<CheckSessionError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.CheckSessionApiHandler.handleApi.1

                /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.account.CheckSessionApiHandler$handleApi$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[CheckSessionError.values().length];
                        try {
                            iArr[CheckSessionError.SESSION_IS_EMPTY.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ac.CheckSessionApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[CheckSessionError.SESSION_IS_EXPIRED.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ac.CheckSessionApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[CheckSessionError.SESSION_IS_INVALID.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ac.CheckSessionApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onSuccess() {
                    CheckSessionApiHandler checkSessionApiHandler = CheckSessionApiHandler.this;
                    AbsCheckSessionApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCheckSessionApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.session(platformService.getPlatformSession(appId));
                    checkSessionApiHandler.callbackOk(callbackParamBuilderCreate.build());
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                    onBusinessError((CheckSessionError) r1, (ExtendOperateResult<CheckSessionError>) extendOperateResult);
                }

                public void onBusinessError(CheckSessionError failType, ExtendOperateResult<CheckSessionError> operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    int i = WhenMappings.$EnumSwitchMapping$0[failType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                CheckSessionApiHandler.this.callbackUnknownError("onBusinessError");
                                return;
                            } else {
                                CheckSessionApiHandler.this.callbackNoValidSession();
                                return;
                            }
                        }
                        CheckSessionApiHandler.this.callbackIsExpiredSession();
                        return;
                    }
                    CheckSessionApiHandler.this.callbackIsEmptySession();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(CheckSessionApiHandler.this);
                }
            });
        } else {
            callbackInternalError("empty appid");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckSessionApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
