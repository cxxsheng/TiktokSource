package com.bytedance.lynx.hybrid;

import X.C1562180qe5;
import X.C1562430qeU;
import X.InterfaceC1563890qgq;
import X.RunnableC1563280qfr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XResourceTemplateProvider extends AbsTemplateProvider {
    public static void LIZIZ(final String str, final AbsTemplateProvider.Callback callback) {
        if (callback != null) {
            ThreadUtils.LIZLLL(new Runnable() { // from class: X.0qfv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    callback.onFailed(str);
                }
            });
        }
    }

    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String str, final AbsTemplateProvider.Callback callback) {
        InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(null, null);
        if (!(interfaceC1563890qgqLIZIZ instanceof IResourceService)) {
            if (interfaceC1563890qgqLIZIZ instanceof C1562180qe5) {
                RequestParams requestParams = new RequestParams(Scene.LYNX_TEMPLATE);
                requestParams.LIZLLL = true;
                String strLIZLLL = C1562430qeU.LIZLLL(str, requestParams);
                if (true ^ Intrinsics.areEqual(strLIZLLL, str)) {
                    requestParams.LIZIZ().put("resource_url", str);
                }
                ((C1562180qe5) interfaceC1563890qgqLIZIZ).LIZIZ(strLIZLLL, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.lynx.hybrid.XResourceTemplateProvider.loadTemplate.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                        Response response2 = response;
                        byte[] bArrProvideBytes = response2.provideBytes();
                        if (response2.isSucceed() && bArrProvideBytes != null) {
                            XResourceTemplateProvider xResourceTemplateProvider = XResourceTemplateProvider.this;
                            AbsTemplateProvider.Callback callback2 = callback;
                            xResourceTemplateProvider.getClass();
                            if (callback2 != null) {
                                ThreadUtils.LIZLLL(new RunnableC1563280qfr(callback2, bArrProvideBytes));
                            }
                        } else {
                            XResourceTemplateProvider xResourceTemplateProvider2 = XResourceTemplateProvider.this;
                            AbsTemplateProvider.Callback callback3 = callback;
                            String string = response2.getErrorInfo().toString();
                            xResourceTemplateProvider2.getClass();
                            XResourceTemplateProvider.LIZIZ(string, callback3);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            LIZIZ("ResourceLoader Not Found!", callback);
            return;
        }
        ((IResourceService) interfaceC1563890qgqLIZIZ).loadAsync(str, new TaskConfig(0), new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.lynx.hybrid.XResourceTemplateProvider.loadTemplate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                File fileLIZIZ;
                InputStream fileInputStream;
                ByteArrayOutputStream byteArrayOutputStream;
                ResourceInfo resourceInfo2 = resourceInfo;
                try {
                    fileLIZIZ = ResourceInfo.LIZIZ(resourceInfo2);
                    Throwable th = null;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ly.hy.XResourceTemplateProvider$loadTemplate$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    XResourceTemplateProvider xResourceTemplateProvider = XResourceTemplateProvider.this;
                    AbsTemplateProvider.Callback callback2 = callback;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stream write error, ");
                    sb.append(th2.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    xResourceTemplateProvider.getClass();
                    XResourceTemplateProvider.LIZIZ(strRelease, callback2);
                }
                try {
                    if (fileLIZIZ.exists()) {
                        fileInputStream = new FileInputStream(fileLIZIZ);
                    } else {
                        fileInputStream = resourceInfo2.LJIIJ;
                        if (fileInputStream == null) {
                            XResourceTemplateProvider xResourceTemplateProvider2 = XResourceTemplateProvider.this;
                            AbsTemplateProvider.Callback callback3 = callback;
                            xResourceTemplateProvider2.getClass();
                            XResourceTemplateProvider.LIZIZ("file not found", callback3);
                        }
                        return Unit.INSTANCE;
                    }
                    ByteStreamsKt.copyTo$default(fileInputStream, byteArrayOutputStream, 0, 2, null);
                    XResourceTemplateProvider xResourceTemplateProvider3 = XResourceTemplateProvider.this;
                    AbsTemplateProvider.Callback callback4 = callback;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkExpressionValueIsNotNull(byteArray, "ous.toByteArray()");
                    xResourceTemplateProvider3.getClass();
                    if (callback4 != null) {
                        ThreadUtils.LIZLLL(new RunnableC1563280qfr(callback4, byteArray));
                    }
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    return Unit.INSTANCE;
                } finally {
                }
                byteArrayOutputStream = new ByteArrayOutputStream();
            }
        }, new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.XResourceTemplateProvider.loadTemplate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                XResourceTemplateProvider xResourceTemplateProvider = XResourceTemplateProvider.this;
                AbsTemplateProvider.Callback callback2 = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("template load error, ");
                sb.append(th.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                xResourceTemplateProvider.getClass();
                XResourceTemplateProvider.LIZIZ(strRelease, callback2);
                return Unit.INSTANCE;
            }
        });
    }
}
