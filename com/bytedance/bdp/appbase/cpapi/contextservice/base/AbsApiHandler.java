package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsApiHandler {
    public final ApiInfoEntity apiInfoEntity;
    public final String apiName;
    public final IApiRuntimeBase currentApiRuntime;
    public static final Companion Companion = new Companion();
    public static final Lazy<BdpBpeaService> bpeaService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(198));
    public static final Lazy<JSONObject> bpeaReportConfig$delegate = LazyKt__LazyJVMKt.lazy((AbsApiHandler$Companion$bpeaReportConfig$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler$Companion$bpeaReportConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bpea_report_config");
        }
    });
    public static final Lazy<Boolean> bpeaReportEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(196));
    public static final Lazy<List<String>> bpeaReportIgnoredList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(197));
    public static final Lazy<BdpVersionInfoService> infoService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(199));

    @JvmStatic
    public static final ApiCallbackData buildParamInvalid(String str, String str2) {
        return Companion.buildParamInvalid(str, str2);
    }

    @JvmStatic
    public static final ApiCallbackData buildParamTypeInvalid(String str, String str2, String str3) {
        return Companion.buildParamTypeInvalid(str, str2, str3);
    }

    @JvmStatic
    public static final ApiCallbackData buildParamsIsRequired(String str, String str2) {
        return Companion.buildParamsIsRequired(str, str2);
    }

    @JvmStatic
    public static final String internalErrorExtraInfo(String str) {
        return Companion.internalErrorExtraInfo(str);
    }

    @JvmStatic
    public static final String nativeExceptionExtraInfo(Throwable th) {
        return Companion.nativeExceptionExtraInfo(th);
    }

    @JvmStatic
    public static final String unknownErrorExtraInfo(String str, Throwable th) {
        return Companion.unknownErrorExtraInfo(str, th);
    }

    public abstract ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo);

    public void preHandleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
    }

    public abstract void setApiInvokeInfo(ApiInvokeInfo apiInvokeInfo);

    public final ApiInfoEntity getApiInfoEntity() {
        return this.apiInfoEntity;
    }

    public final String getApiName() {
        return this.apiName;
    }

    public final IApiRuntimeBase getCurrentApiRuntime() {
        return this.currentApiRuntime;
    }

    public static final class Companion {
        public final JSONObject getBpeaReportConfig() {
            return AbsApiHandler.bpeaReportConfig$delegate.getValue();
        }

        public final BdpBpeaService getBpeaService() {
            BdpBpeaService value = AbsApiHandler.bpeaService$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-bpeaService>(...)");
            return value;
        }

        public final BdpVersionInfoService getInfoService() {
            BdpVersionInfoService value = AbsApiHandler.infoService$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-infoService>(...)");
            return value;
        }

        @JvmStatic
        public final String nativeExceptionExtraInfo(Throwable th) {
            return CallbackDataHelper.nativeExceptionExtraInfo(th);
        }

        @JvmStatic
        public final String internalErrorExtraInfo(String errorInfo) {
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            return CallbackDataHelper.internalErrorExtraInfo(errorInfo);
        }

        public final boolean shouldReportBpea(String apiName) {
            Intrinsics.checkNotNullParameter(apiName, "apiName");
            if (AbsApiHandler.bpeaReportEnable$delegate.getValue().booleanValue() && !AbsApiHandler.bpeaReportIgnoredList$delegate.getValue().contains(apiName) && getBpeaService().supportBpea()) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final String unknownErrorExtraInfo(String method, Throwable throwable) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return CallbackDataHelper.unknownErrorExtraInfo(method, throwable);
        }

        @JvmStatic
        public final ApiCallbackData buildParamInvalid(String apiName, String paramName) {
            Intrinsics.checkNotNullParameter(apiName, "apiName");
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(paramName);
            sb.append(" is invalid");
            return companion.createFail(apiName, StringBuilderCache.release(sb), 20000, 99, "D").build();
        }

        @JvmStatic
        public final ApiCallbackData buildParamsIsRequired(String apiName, String paramName) {
            Intrinsics.checkNotNullParameter(apiName, "apiName");
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params ");
            sb.append(paramName);
            sb.append(" is required");
            return companion.createFail(apiName, StringBuilderCache.release(sb), 20000, 99, "D").build();
        }

        @JvmStatic
        public final ApiCallbackData buildParamTypeInvalid(String apiName, String paramName, String exceptedClassType) {
            Intrinsics.checkNotNullParameter(apiName, "apiName");
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            Intrinsics.checkNotNullParameter(exceptedClassType, "exceptedClassType");
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params ");
            sb.append(paramName);
            sb.append(" type is not ");
            sb.append(exceptedClassType);
            sb.append(" type");
            return companion.createFail(apiName, StringBuilderCache.release(sb), 20000, 99, "D").build();
        }
    }

    public final ApiCallbackData buildAppInBackground() {
        return CallbackDataHelper.buildAppInBackground(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildAuthDeny() {
        return CallbackDataHelper.buildAuthDeny(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildFailCancel() {
        return CallbackDataHelper.buildFailCancel(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildFeatureNotSupport() {
        return CallbackDataHelper.buildFeatureNotSupport(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildPrivacyAuthDeny() {
        return CallbackDataHelper.buildPrivacyAuthDeny(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildPrivacyScopeBeyond() {
        return CallbackDataHelper.buildPrivacyScopeBeyond(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildSystemAuthDeny() {
        return CallbackDataHelper.buildSystemAuthDeny(this.apiInfoEntity.getApi());
    }

    public final ApiCallbackData buildPlatformAuthDeny() {
        return ApiCallbackData.Builder.Companion.createFail(this.apiInfoEntity.getApi(), "platform auth deny", 10101, 83, "D").build();
    }

    public final ApiCallbackData buildCommonError(BaseOperateResult operateResult) {
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        return CallbackDataHelper.buildCommonErrorResult(this.apiInfoEntity.getApi(), operateResult);
    }

    public final ApiCallbackData buildInternalError(String errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return CallbackDataHelper.buildInternalError(this.apiInfoEntity.getApi(), errorInfo);
    }

    public final ApiCallbackData buildNativeException(Throwable th) {
        return CallbackDataHelper.buildNativeException(this.apiInfoEntity.getApi(), th);
    }

    public AbsApiHandler(IApiRuntimeBase currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.currentApiRuntime = currentApiRuntime;
        this.apiInfoEntity = apiInfoEntity;
        this.apiName = apiInfoEntity.getApi();
    }

    public final ApiCallbackData buildUnknownError(String method, Throwable throwable) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return CallbackDataHelper.buildUnknownError(this.apiInfoEntity.getApi(), method, throwable);
    }

    public final ApiCallbackData buildParamExceedLengthLimit(String paramName, int i) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
        String api = this.apiInfoEntity.getApi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append(paramName);
        sb.append(" is exceed maximum length limit ");
        sb.append(i);
        return companion.createFail(api, StringBuilderCache.release(sb), 20000, 99, "D").build();
    }

    public final ApiCallbackData buildParamOutOfRange(String paramName, Number lowerBound, Number upperBound) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
        String api = this.apiInfoEntity.getApi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append(paramName);
        sb.append(" is not within expected range ");
        sb.append(lowerBound);
        sb.append(" to ");
        sb.append(upperBound);
        return companion.createFail(api, StringBuilderCache.release(sb), 20000, 99, "D").build();
    }

    public static /* synthetic */ ApiCallbackData buildUnknownError$default(AbsApiHandler absApiHandler, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                th = new Throwable();
            }
            return absApiHandler.buildUnknownError(str, th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildUnknownError");
    }
}
