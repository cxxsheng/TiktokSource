package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.CpApiMonitorHelper;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsSyncApiHandler extends AbsApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public void setApiInvokeInfo(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
    }

    public final ApiCallbackData buildCancelResult() {
        return ApiCallbackData.Builder.Companion.createCancel(getApiName()).build();
    }

    public final ApiCallbackData buildOkResult(SandboxJsonObject sandboxJsonObject) {
        return ApiCallbackData.Builder.Companion.createOk(getApiName(), sandboxJsonObject).build();
    }

    @Deprecated(message = "use buildOkResult instead")
    public final ApiCallbackData makeOkResult(SandboxJsonObject sandboxJsonObject) {
        return ApiCallbackData.Builder.Companion.createOk(getApiName(), sandboxJsonObject).build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        BdpAppContext appContext;
        ApiCallbackData apiCallbackDataBuildNativeException;
        IApiRuntime iApiRuntime;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        String strValueOf = null;
        if ((currentApiRuntime instanceof IApiRuntime) && (iApiRuntime = (IApiRuntime) currentApiRuntime) != null) {
            appContext = iApiRuntime.getAppContext();
        } else {
            appContext = null;
        }
        AbsApiHandler.Companion companion = AbsApiHandler.Companion;
        boolean zShouldReportBpea = companion.shouldReportBpea(apiInvokeInfo.getApiName());
        if (appContext != null && zShouldReportBpea) {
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
        try {
            apiCallbackDataBuildNativeException = handleApi(apiInvokeInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cp.con8.ba.abs128", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            CpApiMonitorHelper.INSTANCE.reportApiException(appContext, apiInvokeInfo.getApiName(), th);
            BdpLogger.logOrThrow("AbsSyncApiHandler", "handleApi exception api:", getApiName(), th);
            apiCallbackDataBuildNativeException = buildNativeException(th);
        }
        if (appContext != null && zShouldReportBpea) {
            AbsApiHandler.Companion.getBpeaService().removeJSBInfo(System.currentTimeMillis(), apiInvokeInfo.getApiName());
        }
        return new ApiInvokeResult(true, apiCallbackDataBuildNativeException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSyncApiHandler(IApiRuntimeBase currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(currentApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public static /* synthetic */ ApiCallbackData buildOkResult$default(AbsSyncApiHandler absSyncApiHandler, SandboxJsonObject sandboxJsonObject, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                sandboxJsonObject = null;
            }
            return absSyncApiHandler.buildOkResult(sandboxJsonObject);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildOkResult");
    }

    public static /* synthetic */ ApiCallbackData makeOkResult$default(AbsSyncApiHandler absSyncApiHandler, SandboxJsonObject sandboxJsonObject, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                sandboxJsonObject = null;
            }
            return absSyncApiHandler.makeOkResult(sandboxJsonObject);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeOkResult");
    }
}
