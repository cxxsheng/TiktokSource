package com.bytedance.minigame.merge.cpapi.impl.handler.extra;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchAppConfig;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchAppError;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLaunchAppApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchAppHandler extends AbsLaunchAppApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final void reportLaunchAppEvent(String str) throws JSONException {
        EventReportService eventReportService = (EventReportService) getContext().getService(EventReportService.class);
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getApiName());
            sb.append(":fail ");
            sb.append(str);
            jSONObject.put("error_msg", StringBuilderCache.release(sb));
        }
        eventReportService.reportEvent("micro_app_call_app_button_click", jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchAppHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsLaunchAppApiHandler
    public void handleApi(AbsLaunchAppApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) getContext().getService(LaunchExternalAppService.class);
        LaunchAppConfig launchAppConfig = launchExternalAppService.getLaunchAppConfig();
        if (launchAppConfig != null && !TextUtils.isEmpty(launchAppConfig.appPackage) && !TextUtils.isEmpty(launchAppConfig.appName)) {
            if (!launchExternalAppService.hasPermission()) {
                reportLaunchAppEvent("have no permission");
                callbackPermissionDeny();
                return;
            }
            if (!launchExternalAppService.isSceneValid()) {
                reportLaunchAppEvent("invalid scene");
                callbackInvalidScene();
                return;
            }
            boolean z = true;
            reportLaunchAppEvent(null);
            String str = launchAppConfig.appPackage;
            String str2 = paramParser.appParameter;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String strGenerateLaunchScheme = launchExternalAppService.generateLaunchScheme(str2);
            Boolean bool = paramParser.getApp;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.getApp");
            if (!bool.booleanValue() || !launchExternalAppService.canDownloadWhenAppNotInstall()) {
                z = false;
            }
            String str4 = launchAppConfig.appDownloadUrl;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = launchAppConfig.appName;
            if (str5 != null) {
                str3 = str5;
            }
            launchExternalAppService.launchExternalApp(new LaunchExternalAppParam(str, str3, strGenerateLaunchScheme, z, str4, true), new ExtendOperateListenerWrapper<LaunchAppError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.extra.LaunchAppHandler.handleApi.1

                /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.extra.LaunchAppHandler$handleApi$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[LaunchAppError.values().length];
                        try {
                            iArr[LaunchAppError.USER_CANCEL.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ext15.LaunchAppHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[LaunchAppError.NEED_UPDATE.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ext15.LaunchAppHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onSuccess() {
                    LaunchAppHandler.this.callbackOk();
                }

                {
                    super(LaunchAppHandler.this);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                    onBusinessError((LaunchAppError) r1, (ExtendOperateResult<LaunchAppError>) extendOperateResult);
                }

                public void onBusinessError(LaunchAppError failType, ExtendOperateResult<LaunchAppError> operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    int i = WhenMappings.$EnumSwitchMapping$0[failType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            LaunchAppHandler.this.callbackLaunchFail();
                            return;
                        } else {
                            LaunchAppHandler.this.callbackAppNeedUpdate();
                            return;
                        }
                    }
                    LaunchAppHandler.this.callbackOk();
                }
            });
            return;
        }
        reportLaunchAppEvent("app json config error");
        callbackConfigError();
    }
}
