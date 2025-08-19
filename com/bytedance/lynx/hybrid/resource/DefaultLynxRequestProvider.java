package com.bytedance.lynx.hybrid.resource;

import O.O;
import X.C1562180qe5;
import X.C1562430qeU;
import X.C595820NIj;
import X.InterfaceC1563890qgq;
import X.InterfaceC595830NIk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.provider.ResProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DefaultLynxRequestProvider implements ResProvider {
    @Override // com.lynx.tasm.provider.ResProvider
    public final void request(final LynxResRequest lynxResRequest, final LynxResCallback lynxResCallback) {
        InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(null, null);
        final LynxResResponse lynxResResponse = new LynxResResponse();
        if (interfaceC1563890qgqLIZIZ instanceof IResourceService) {
            String url = lynxResRequest.getUrl();
            Intrinsics.checkExpressionValueIsNotNull(url, "requestParams.url");
            ((IResourceService) interfaceC1563890qgqLIZIZ).loadAsync(url, new TaskConfig(0), new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.DefaultLynxRequestProvider.request.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                    InputStream fileInputStream;
                    ResourceInfo resourceInfo2 = resourceInfo;
                    try {
                        File fileLIZIZ = ResourceInfo.LIZIZ(resourceInfo2);
                        LynxResResponse lynxResResponse2 = lynxResResponse;
                        if (fileLIZIZ.exists()) {
                            fileInputStream = new FileInputStream(fileLIZIZ);
                        } else {
                            fileInputStream = resourceInfo2.LJIIJ;
                            if (fileInputStream == null) {
                                fileInputStream = null;
                            }
                        }
                        lynxResResponse2.setInputStream(fileInputStream);
                        LynxResCallback lynxResCallback2 = lynxResCallback;
                        if (lynxResCallback2 != null) {
                            lynxResCallback2.onSuccess(lynxResResponse);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.DefaultLynxRequestProvider$request$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        C595820NIj.LIZ(LogLevel.E, O.C("request ", lynxResRequest.getUrl(), " failed, ", th.getMessage()), "DefaultLynxRequestProvider");
                        LynxResCallback lynxResCallback3 = lynxResCallback;
                        if (lynxResCallback3 != null) {
                            lynxResCallback3.onFailed(lynxResResponse);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.DefaultLynxRequestProvider.request.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request ");
                    sb.append(lynxResRequest.getUrl());
                    sb.append(" failed, ");
                    sb.append(th.getMessage());
                    C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "DefaultLynxRequestProvider");
                    LynxResCallback lynxResCallback2 = lynxResCallback;
                    if (lynxResCallback2 != null) {
                        lynxResCallback2.onFailed(lynxResResponse);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (interfaceC1563890qgqLIZIZ instanceof C1562180qe5) {
            RequestParams requestParams = new RequestParams(null, 1, null);
            String url2 = lynxResRequest.getUrl();
            Intrinsics.checkExpressionValueIsNotNull(url2, "requestParams.url");
            String strLIZLLL = C1562430qeU.LIZLLL(url2, requestParams);
            if (true ^ Intrinsics.areEqual(strLIZLLL, lynxResRequest.getUrl())) {
                Map<String, Object> mapLIZIZ = requestParams.LIZIZ();
                String url3 = lynxResRequest.getUrl();
                Intrinsics.checkExpressionValueIsNotNull(url3, "requestParams.url");
                mapLIZIZ.put("resource_url", url3);
            }
            ((C1562180qe5) interfaceC1563890qgqLIZIZ).LIZIZ(strLIZLLL, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.DefaultLynxRequestProvider.request.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    InputStream inputStreamProvideInputStream;
                    Response response2 = response;
                    if (response2.isSucceed() && (inputStreamProvideInputStream = response2.provideInputStream()) != null) {
                        lynxResResponse.setInputStream(inputStreamProvideInputStream);
                        LynxResCallback lynxResCallback2 = lynxResCallback;
                        if (lynxResCallback2 != null) {
                            lynxResCallback2.onSuccess(lynxResResponse);
                        }
                    } else {
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request ");
                        sb.append(lynxResRequest.getUrl());
                        sb.append(" failed, ");
                        sb.append(response2.getErrorInfo());
                        C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "DefaultLynxRequestProvider");
                        LynxResCallback lynxResCallback3 = lynxResCallback;
                        if (lynxResCallback3 != null) {
                            lynxResCallback3.onFailed(lynxResResponse);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        lynxResResponse.setStatusCode(-100);
        if (lynxResCallback != null) {
            lynxResCallback.onFailed(lynxResResponse);
        }
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ");
        sb.append(lynxResRequest.getUrl());
        sb.append(" failed, for no resourceLoader found");
        C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "DefaultLynxRequestProvider");
    }
}
