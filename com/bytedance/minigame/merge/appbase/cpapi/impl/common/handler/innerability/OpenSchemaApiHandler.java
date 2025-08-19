package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability;

import android.net.Uri;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.BdpOpenSchemaTimelineManageService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendOperateListenerWrapper;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsOpenSchemaApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OpenSchemaApiHandler extends AbsOpenSchemaApiHandler {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSchemaApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "OpenSchemaApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsOpenSchemaApiHandler
    public void handleApi(AbsOpenSchemaApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zEquals = TextUtils.equals(getApiName(), "openInnerSchema");
        final String str = paramParser.schema;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.schema");
        PermissionService permissionService = (PermissionService) getContext().getService(PermissionService.class);
        if (!zEquals) {
            String str2 = paramParser.schema;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.schema");
            if (!permissionService.isSafeDomain("schema_host", str2)) {
                callbackInvalidDomain(str);
                return;
            }
        }
        RouterService routerService = (RouterService) getContext().getService(RouterService.class);
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        boolean zEquals2 = TextUtils.equals("microapp", host);
        boolean zEquals3 = TextUtils.equals("microgame", host);
        if (!zEquals2 && !zEquals3) {
            if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "game_cashier", true) && (queryParameter = uri.getQueryParameter("container_event_extra_id")) != null) {
                String str3 = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init uuid: ");
                sb.append(queryParameter);
                BdpLogger.i(str3, StringBuilderCache.release(sb));
                ((BdpOpenSchemaTimelineManageService) BdpManager.getInst().getService(BdpOpenSchemaTimelineManageService.class)).addTimelineData(getContext().getAppInfo().getAppId(), queryParameter, "mg_android_open_schema_handle_api", System.currentTimeMillis());
            }
            Boolean bool = paramParser.inCurrentTask;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.inCurrentTask");
            boolean zBooleanValue = bool.booleanValue();
            Boolean bool2 = paramParser.ignoreMultiJump;
            Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.ignoreMultiJump");
            boolean zBooleanValue2 = bool2.booleanValue();
            Boolean bool3 = paramParser.needTurnToPortrait;
            Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.needTurnToPortrait");
            boolean zBooleanValue3 = bool3.booleanValue();
            Boolean bool4 = paramParser.withoutMiddleActivity;
            Intrinsics.checkNotNullExpressionValue(bool4, "paramParser.withoutMiddleActivity");
            boolean zBooleanValue4 = bool4.booleanValue();
            Integer num = paramParser.delayTime;
            Intrinsics.checkNotNullExpressionValue(num, "paramParser.delayTime");
            routerService.openSchema(new RouterService.OpenSchemaEntity(uri, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, false, num.intValue()), new ExtendOperateListenerWrapper<OpenSchemaError>() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.OpenSchemaApiHandler.handleApi.2

                /* renamed from: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.OpenSchemaApiHandler$handleApi$2$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[OpenSchemaError.values().length];
                        try {
                            iArr[OpenSchemaError.HOST_CANNOT_OPEN_SCHEMA.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.cp.im.com.ha.inn3.OpenSchemaApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public void onSuccess() {
                    if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "coinpay", true)) {
                        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                        final OpenSchemaApiHandler openSchemaApiHandler = OpenSchemaApiHandler.this;
                        bdpAwemeService.handlePageEventListenerInMainProcess("waitDouPayStatus", true, new BdpAwemeService.JsEventCallback() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.OpenSchemaApiHandler$handleApi$2$onSuccess$1
                            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                            public final void onReceiveJsEvent(String str4, JSONObject jSONObject) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("eventName=");
                                sb2.append(str4);
                                sb2.append(" data=");
                                sb2.append(jSONObject);
                                BdpLogger.i("OpenSchemaApiHandler", StringBuilderCache.release(sb2));
                                ((JsRuntimeService) openSchemaApiHandler.getContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(openSchemaApiHandler.getCurrentApiRuntime(), "custom_event_waitDouPayStatus", new BdpCpApiInvokeParam(new SandboxJsonObject(jSONObject))).build());
                                ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("waitDouPayStatus", false, null);
                            }
                        });
                    }
                    OpenSchemaApiHandler.this.callbackOk();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(OpenSchemaApiHandler.this);
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendOperateResult extendOperateResult) {
                    onBusinessError((OpenSchemaError) r1, (ExtendOperateResult<OpenSchemaError>) extendOperateResult);
                }

                public void onBusinessError(OpenSchemaError failType, ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    if (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()] == 1) {
                        OpenSchemaApiHandler openSchemaApiHandler = OpenSchemaApiHandler.this;
                        String errMsg = operateResult.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        openSchemaApiHandler.callbackHostCannotOpenSchema(errMsg, str);
                        return;
                    }
                    OpenSchemaApiHandler.this.callbackUnknownError("onBusinessError");
                }
            });
            return;
        }
        if (!zEquals && !permissionService.isSafeDomain("appids", str)) {
            callbackInvalidMiniProgramAppId(paramParser.schema);
            return;
        }
        Boolean bool5 = paramParser.killCurrentProcess;
        Intrinsics.checkNotNullExpressionValue(bool5, "paramParser.killCurrentProcess");
        boolean zBooleanValue5 = bool5.booleanValue();
        Boolean bool6 = paramParser.forceColdBoot;
        Intrinsics.checkNotNullExpressionValue(bool6, "paramParser.forceColdBoot");
        boolean zBooleanValue6 = bool6.booleanValue();
        Integer num2 = paramParser.toolbarStyle;
        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.toolbarStyle");
        routerService.openMiniApp(new RouterService.OpenMiniAppEntity(str, zEquals3, zBooleanValue5, zBooleanValue6, num2.intValue()));
        callbackOk();
    }
}
