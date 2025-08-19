package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.CpApiMonitorHelper;
import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsAsyncApiHandler extends AbsApiHandler {
    public static final Companion Companion = new Companion();
    public ApiInvokeInfo mApiInvokeInfo;

    public static final class Companion {
    }

    public abstract void handleApi(ApiInvokeInfo apiInvokeInfo);

    public void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
    }

    public final void callbackAppInBackground() {
        callbackData(buildAppInBackground());
    }

    public final void callbackAuthDeny() {
        callbackData(buildAuthDeny());
    }

    public final void callbackFailCancel() {
        callbackData(buildFailCancel());
    }

    public final void callbackFeatureNotSupport() {
        callbackData(buildFeatureNotSupport());
    }

    public final void callbackPlatformAuthDeny() {
        callbackData(buildPlatformAuthDeny());
    }

    public final void callbackPrivacyAuthDeny() {
        callbackData(buildPrivacyAuthDeny());
    }

    public final void callbackPrivacyScopeBeyond() {
        callbackData(buildPrivacyScopeBeyond());
    }

    public final void callbackSystemAuthDeny() {
        callbackData(buildSystemAuthDeny());
    }

    public final void callbackHostNotLoginError() {
        callbackData(CallbackDataHelper.buildHostNotLogin(getApiName()));
    }

    public final void callbackHostSecurityControl() {
        callbackData(CallbackDataHelper.buildSecurityControl(getApiName()));
    }

    public final void callbackInvokeTooFrequently() {
        callbackData(CallbackDataHelper.buildInvokeTooFrequently(getApiName()));
    }

    public final void callbackMethodDeprecated() {
        callbackData(CallbackDataHelper.buildMethodDeprecated(getApiName()));
    }

    public final void callbackPlatformNotLoginError() {
        callbackData(CallbackDataHelper.buildPlatformNotLogin(getApiName()));
    }

    public final void callbackCancel() {
        callbackData(ApiCallbackData.Builder.Companion.createCancel(getApiName()).build());
    }

    public final void callbackOk() {
        callbackData(ApiCallbackData.Builder.Companion.createOk(getApiName(), null).build());
    }

    public final void callbackNativeException(Throwable th) {
        callbackData(buildNativeException(th));
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public void setApiInvokeInfo(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        this.mApiInvokeInfo = apiInvokeInfo;
    }

    public final void callbackInternalError(String extraMsg) {
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        callbackData(buildInternalError(extraMsg));
    }

    public final void callbackOk(SandboxJsonObject sandboxJsonObject) {
        callbackData(ApiCallbackData.Builder.Companion.createOk(getApiName(), sandboxJsonObject).build());
    }

    public final void callbackPrivacyAuthFailed(BaseOperateResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isPrivacyScopeBeyondError()) {
            callbackPrivacyScopeBeyond();
        } else if (result.isPrivacyAuthDeny()) {
            callbackPrivacyAuthDeny();
        } else {
            callbackAuthDeny();
        }
    }

    public final void callbackUnknownError(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        callbackData(buildUnknownError(method, new Throwable()));
    }

    public final void callbackData(ApiCallbackData apiCallbackData) {
        IApiRuntime iApiRuntime;
        String apiName;
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        ApiInvokeInfo apiInvokeInfo = this.mApiInvokeInfo;
        Intrinsics.checkNotNull(apiInvokeInfo);
        if (!apiInvokeInfo.triggerAsyncApiCallback(apiCallbackData)) {
            BdpLogger.logOrThrow("AbsAsyncApiHandler", "invoke async Api callback failed，apiInvokeInfo:", this.mApiInvokeInfo);
        }
        onCallbackData(apiCallbackData);
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        String apiName2 = null;
        if ((currentApiRuntime instanceof IApiRuntime) && (iApiRuntime = (IApiRuntime) currentApiRuntime) != null && iApiRuntime.getAppContext() != null) {
            AbsApiHandler.Companion companion = AbsApiHandler.Companion;
            ApiInvokeInfo apiInvokeInfo2 = this.mApiInvokeInfo;
            if (apiInvokeInfo2 == null || (apiName = apiInvokeInfo2.getApiName()) == null) {
                apiName = "";
            }
            if (companion.shouldReportBpea(apiName)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                BdpBpeaService bpeaService = companion.getBpeaService();
                ApiInvokeInfo apiInvokeInfo3 = this.mApiInvokeInfo;
                if (apiInvokeInfo3 != null) {
                    apiName2 = apiInvokeInfo3.getApiName();
                }
                bpeaService.removeJSBInfo(jCurrentTimeMillis, apiName2);
            }
        }
    }

    public final void handleInnerException(Exception e) {
        ApiCallbackData apiCallbackDataBuildUnknownError;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof JsonFieldConstraintException) {
            JsonFieldConstraintException jsonFieldConstraintException = (JsonFieldConstraintException) e;
            JsonFieldConstraint constraint = jsonFieldConstraintException.getConstraint();
            String str = "";
            if (Intrinsics.areEqual(constraint, Constraints.REQUIRED)) {
                AbsApiHandler.Companion companion = AbsApiHandler.Companion;
                String apiName = getApiName();
                String jsonPath = jsonFieldConstraintException.getJsonPath();
                if (jsonPath != null) {
                    str = jsonPath;
                }
                apiCallbackDataBuildUnknownError = companion.buildParamsIsRequired(apiName, str);
            } else if (constraint instanceof Constraints.IntRange) {
                String jsonPath2 = jsonFieldConstraintException.getJsonPath();
                if (jsonPath2 != null) {
                    str = jsonPath2;
                }
                Constraints.IntRange intRange = (Constraints.IntRange) constraint;
                apiCallbackDataBuildUnknownError = buildParamOutOfRange(str, Integer.valueOf(intRange.minValue), Integer.valueOf(intRange.maxValue));
            } else if (constraint instanceof Constraints.ValidValues) {
                AbsApiHandler.Companion companion2 = AbsApiHandler.Companion;
                String apiName2 = getApiName();
                String jsonPath3 = jsonFieldConstraintException.getJsonPath();
                if (jsonPath3 != null) {
                    str = jsonPath3;
                }
                apiCallbackDataBuildUnknownError = companion2.buildParamInvalid(apiName2, str);
            } else {
                AbsApiHandler.Companion companion3 = AbsApiHandler.Companion;
                String apiName3 = getApiName();
                String jsonPath4 = jsonFieldConstraintException.getJsonPath();
                if (jsonPath4 != null) {
                    str = jsonPath4;
                }
                apiCallbackDataBuildUnknownError = companion3.buildParamInvalid(apiName3, str);
            }
        } else {
            apiCallbackDataBuildUnknownError = buildUnknownError(getApiName(), e);
        }
        callbackData(apiCallbackDataBuildUnknownError);
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        BdpAppContext appContext;
        IApiRuntime iApiRuntime;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        String strValueOf = null;
        if ((currentApiRuntime instanceof IApiRuntime) && (iApiRuntime = (IApiRuntime) currentApiRuntime) != null) {
            appContext = iApiRuntime.getAppContext();
        } else {
            appContext = null;
        }
        if (appContext != null) {
            AbsApiHandler.Companion companion = AbsApiHandler.Companion;
            if (companion.shouldReportBpea(apiInvokeInfo.getApiName())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String currentPagePath = companion.getInfoService().getCurrentPagePath(appContext);
                SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
                if (currentPagePath.length() > 0 && schemeInfo != null) {
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(schemeInfo);
                    builder.startPageAndQuery(currentPagePath, MapsKt__MapsKt.emptyMap());
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null) {
                        strValueOf = schemaInfoBuild.toString();
                    }
                } else {
                    strValueOf = String.valueOf(schemeInfo);
                }
                companion.getBpeaService().collectJSBInfo(jCurrentTimeMillis, apiInvokeInfo.getApiName(), strValueOf, false, appContext.getAppInfo().getAppId(), appContext.getAppInfo().getAppName());
            }
        }
        this.mApiInvokeInfo = apiInvokeInfo;
        try {
            handleApi(apiInvokeInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cp.con8.ba.abs88", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            CpApiMonitorHelper.INSTANCE.reportApiException(appContext, apiInvokeInfo.getApiName(), th);
            callbackNativeException(th);
            BdpLogger.logOrThrow("AbsAsyncApiHandler", "handleApi exception api:", getApiName(), th);
        }
        return ApiInvokeResult.ASYNC_HANDLE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAsyncApiHandler(IApiRuntimeBase currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(currentApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void callbackParamExceedLengthLimit(String paramName, int i) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        callbackData(buildParamExceedLengthLimit(paramName, i));
    }

    public final void callbackFail(String errMsg, int i) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), errMsg, i).build());
    }

    public final void callbackFail(String errMsg, int i, String errorType) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), errMsg, i, errorType).build());
    }

    public final void callbackParamOutOfRange(String paramName, Number lowerBound, Number upperBound) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        callbackData(buildParamOutOfRange(paramName, lowerBound, upperBound));
    }

    public final void callbackFail(String errMsg, int i, int i2, String errorType) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), errMsg, i, i2, errorType).build());
    }

    public static /* synthetic */ void callbackFail$default(AbsAsyncApiHandler absAsyncApiHandler, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                str = "";
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            absAsyncApiHandler.callbackFail(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callbackFail");
    }
}
