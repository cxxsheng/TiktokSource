package com.bytedance.lynx.hybrid.resource;

import X.C1562180qe5;
import X.C1562430qeU;
import X.C1562610qem;
import X.C595820NIj;
import X.InterfaceC1563890qgq;
import X.InterfaceC595830NIk;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.component.DynamicComponentFetcher;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes26.dex */
public final class DefaultDynamicComponentFetcher implements DynamicComponentFetcher {
    public final InterfaceC1563890qgq a;
    public final HybridContext b;

    public DefaultDynamicComponentFetcher(HybridContext hybridContext) {
        this.b = hybridContext;
        this.a = C1562430qeU.LIZIZ(this.b, null);
    }

    /* renamed from: com.bytedance.lynx.hybrid.resource.DefaultDynamicComponentFetcher$loadDynamicComponent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function1<ResourceInfo, Unit> {
        public final /* synthetic */ DynamicComponentFetcher.LoadedHandler $handler;
        public final /* synthetic */ C1562610qem $initParams;
        public final /* synthetic */ String $url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1562610qem c1562610qem, String str, DynamicComponentFetcher.LoadedHandler loadedHandler) {
            super(1);
            this.$initParams = c1562610qem;
            this.$url = str;
            this.$handler = loadedHandler;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
            final ResourceInfo resourceInfo2 = resourceInfo;
            C1562610qem c1562610qem = this.$initParams;
            Task.call(new Callable<Unit>() { // from class: X.0qfB
                @Override // java.util.concurrent.Callable
                public final Unit call() {
                    try {
                        InputStream inputStreamLIZJ = resourceInfo2.LIZJ();
                        if (inputStreamLIZJ != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    ByteStreamsKt.copyTo$default(inputStreamLIZJ, byteArrayOutputStream, 0, 2, null);
                                    this.a.$handler.onComponentLoaded(byteArrayOutputStream.toByteArray(), null);
                                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                                    CloseableKt.closeFinally(inputStreamLIZJ, null);
                                } finally {
                                    th = th;
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.DefaultDynamicComponentFetcher$loadDynamicComponent$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = null;
                                }
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    CloseableKt.closeFinally(inputStreamLIZJ, th);
                                    throw th;
                                }
                            }
                        } else {
                            this.a.$handler.onComponentLoaded(null, new Throwable("ResourceLoader stream empty"));
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.ly.hy.res2.DefaultDynamicComponentFetcher$loadDynamicComponent$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        this.a.$handler.onComponentLoaded(null, th4);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
            return Unit.INSTANCE;
        }
    }

    @Override // com.lynx.tasm.component.DynamicComponentFetcher
    public final void loadDynamicComponent(String str, final DynamicComponentFetcher.LoadedHandler loadedHandler) {
        if (loadedHandler == null) {
            return;
        }
        if (str == null) {
            loadedHandler.onComponentLoaded(null, new Throwable("url is null"));
            return;
        }
        InterfaceC1563890qgq interfaceC1563890qgq = this.a;
        if (interfaceC1563890qgq == null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultDynamicComponentFetcher request ");
            sb.append(str);
            sb.append(", but resourceService is null");
            C595820NIj.LIZIZ(StringBuilderCache.release(sb), LogLevel.E, null, 4);
            return;
        }
        final C1562610qem c1562610qem = (C1562610qem) this.b.LIZLLL;
        if (interfaceC1563890qgq instanceof IResourceService) {
            TaskConfig taskConfig = new TaskConfig(0);
            taskConfig.LJIILIIL = "component";
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("surl");
                if (queryParameter != null) {
                    taskConfig.setCdnUrl(queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("channel");
                if (queryParameter2 != null) {
                    taskConfig.LJFF = queryParameter2;
                }
                String queryParameter3 = uri.getQueryParameter("bundle");
                if (queryParameter3 != null) {
                    taskConfig.LJI = queryParameter3;
                }
                taskConfig.LIZLLL = 1;
                String queryParameter4 = uri.getQueryParameter("dynamic");
                if (queryParameter4 != null) {
                    taskConfig.LIZLLL = Integer.valueOf(Integer.parseInt(queryParameter4));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.def35", "lodycom2", "java/lang/Throwable", ProfileManager.VERSION);
                C595820NIj.LIZJ(th, "DefaultDynamicComponentFetcher parse url error", 4);
            }
            if (c1562610qem != null && c1562610qem.LJII != null) {
                new LinkedHashMap();
            }
            ((IResourceService) this.a).loadAsync(str, taskConfig, new AnonymousClass1(c1562610qem, str, loadedHandler), new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.DefaultDynamicComponentFetcher.loadDynamicComponent.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    loadedHandler.onComponentLoaded(null, th2);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (interfaceC1563890qgq instanceof C1562180qe5) {
            RequestParams requestParams = new RequestParams(Scene.LYNX_COMPONENT);
            requestParams.setWaitGeckoUpdate(true);
            requestParams.LIZLLL = true;
            requestParams.LIZIZ().put("rl_container_uuid", this.b.getContainerId());
            C1562430qeU.LJ(requestParams, this.b);
            final String strLIZLLL = C1562430qeU.LIZLLL(str, requestParams);
            if (!Intrinsics.areEqual(strLIZLLL, str)) {
                requestParams.LIZIZ().put("resource_url", str);
            }
            if (c1562610qem != null && c1562610qem.LJII != null) {
                new LinkedHashMap();
            }
            ((C1562180qe5) this.a).LIZIZ(strLIZLLL, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.lynx.hybrid.resource.DefaultDynamicComponentFetcher.loadDynamicComponent.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                    Response response2 = response;
                    if (response2.isSucceed()) {
                        C1562610qem c1562610qem2 = c1562610qem;
                        byte[] bArrProvideBytes = response2.provideBytes();
                        if (bArrProvideBytes != null) {
                            loadedHandler.onComponentLoaded(bArrProvideBytes, null);
                        } else {
                            loadedHandler.onComponentLoaded(null, new Throwable("load succeeded but empty bytes"));
                        }
                    } else {
                        loadedHandler.onComponentLoaded(null, new Throwable(response2.getErrorInfo().toString()));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
