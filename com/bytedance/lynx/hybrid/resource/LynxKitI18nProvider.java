package com.bytedance.lynx.hybrid.resource;

import X.C1562180qe5;
import X.C1562950qfK;
import X.C595820NIj;
import X.InterfaceC1563890qgq;
import X.InterfaceC595830NIk;
import android.os.Bundle;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxKitI18nProvider extends LynxResourceProvider<Bundle, String> {
    public final InterfaceC1563890qgq a;
    public final HybridContext b;

    public LynxKitI18nProvider(InterfaceC1563890qgq interfaceC1563890qgq, HybridContext hybridContext) {
        this.a = interfaceC1563890qgq;
        this.b = hybridContext;
    }

    @Override // com.lynx.tasm.provider.LynxResourceProvider
    public final void request(final LynxResourceRequest<Bundle> lynxResourceRequest, final LynxResourceCallback<String> lynxResourceCallback) {
        if (this.a == null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxKitI18nProvider request ");
            sb.append(lynxResourceRequest.getUrl());
            sb.append(", but resourceService is null");
            C595820NIj.LIZIZ(StringBuilderCache.release(sb), LogLevel.E, null, 4);
            return;
        }
        final String it = lynxResourceRequest.getUrl();
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (!StringsKt__StringsJVMKt.startsWith$default(it, "__", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(it, "__", false, 2, null) && StringsKt__StringsKt.split$default((CharSequence) it, new String[]{"__"}, false, 0, 6, (Object) null).size() == 3) {
            final String string = lynxResourceRequest.getRequestParams().getString("access_key");
            InterfaceC1563890qgq interfaceC1563890qgq = this.a;
            if (interfaceC1563890qgq instanceof IResourceService) {
                IResourceService iResourceService = (IResourceService) interfaceC1563890qgq;
                String string2 = C1562950qfK.LIZIZ(it).toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "makeRelativeUri(_channel).toString()");
                TaskConfig taskConfig = new TaskConfig(0);
                if (string != null) {
                    taskConfig.LJIIZILJ = string;
                }
                taskConfig.LJFF = it;
                taskConfig.LIZLLL = 1;
                iResourceService.loadAsync(string2, taskConfig, new LynxKitI18nProvider$request$$inlined$let$lambda$1(it, string, this, lynxResourceRequest, lynxResourceCallback), new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.LynxKitI18nProvider$request$$inlined$let$lambda$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        LynxResourceCallback lynxResourceCallback2 = lynxResourceCallback;
                        LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, th);
                        if (lynxResourceResponseFailed != null) {
                            lynxResourceCallback2.onResponse(lynxResourceResponseFailed);
                            return Unit.INSTANCE;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
                    }
                });
                return;
            }
            if (!(interfaceC1563890qgq instanceof C1562180qe5)) {
                return;
            }
            C1562180qe5 c1562180qe5 = (C1562180qe5) interfaceC1563890qgq;
            RequestParams requestParams = new RequestParams(Scene.LYNX_I18N);
            if (string != null) {
                requestParams.setAccessKey(string);
            }
            requestParams.setChannel(it);
            requestParams.setBundle("lang.json");
            requestParams.setWaitGeckoUpdate(true);
            requestParams.setDisableCdn(true);
            requestParams.LIZLLL = true;
            HybridContext hybridContext = this.b;
            if (hybridContext != null) {
                requestParams.LIZIZ().put("rl_container_uuid", hybridContext.getContainerId());
            }
            c1562180qe5.LIZIZ("", requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.LynxKitI18nProvider$request$$inlined$let$lambda$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    Response response2 = response;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (response2.isSucceed()) {
                        byte[] bArrProvideBytes = response2.provideBytes();
                        if (bArrProvideBytes != null) {
                            lynxResourceCallback.onResponse(LynxResourceResponse.success(new String(bArrProvideBytes, Charsets.UTF_8)));
                            return Unit.INSTANCE;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("forest load succeeded but bytes null, ");
                        sb2.append(response2.getErrorInfo());
                        objectRef.element = StringBuilderCache.release(sb2);
                    } else {
                        objectRef.element = String.valueOf(response2.getErrorInfo());
                    }
                    LynxResourceCallback lynxResourceCallback2 = lynxResourceCallback;
                    LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, new Throwable((String) objectRef.element));
                    if (lynxResourceResponseFailed != null) {
                        lynxResourceCallback2.onResponse(lynxResourceResponseFailed);
                        return Unit.INSTANCE;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.String>");
                }
            });
        }
    }
}
