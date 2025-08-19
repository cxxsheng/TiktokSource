package com.bytedance.lynx.hybrid.resource;

import X.C1562610qem;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceResponse;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes26.dex */
public final class ExternalJSProvider$loadUseRL$2 extends Lambda implements Function1<ResourceInfo, Unit> {
    public final /* synthetic */ LynxResourceCallback $callback;
    public final /* synthetic */ C1562610qem $initParams;
    public final /* synthetic */ String $url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalJSProvider$loadUseRL$2(C1562610qem c1562610qem, String str, LynxResourceCallback lynxResourceCallback) {
        super(1);
        this.$initParams = c1562610qem;
        this.$url = str;
        this.$callback = lynxResourceCallback;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
        final ResourceInfo resourceInfo2 = resourceInfo;
        C1562610qem c1562610qem = this.$initParams;
        Task.call(new Callable<Unit>() { // from class: X.0qei
            @Override // java.util.concurrent.Callable
            public final Unit call() throws Throwable {
                InputStream inputStreamLIZJ = resourceInfo2.LIZJ();
                if (inputStreamLIZJ != null) {
                    Throwable th = null;
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            ByteStreamsKt.copyTo$default(inputStreamLIZJ, byteArrayOutputStream, 0, 2, null);
                            this.a.$callback.onResponse(LynxResourceResponse.success(byteArrayOutputStream.toByteArray()));
                            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                            C595820NIj.LIZ(LogLevel.I, "get external js resource success", "ExternalJSProvider");
                            CloseableKt.closeFinally(byteArrayOutputStream, null);
                            CloseableKt.closeFinally(inputStreamLIZJ, null);
                        } finally {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.ly.hy.res2.ExternalJSProvider$loadUseRL$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamLIZJ, th);
                            throw th;
                        }
                    }
                } else {
                    LynxResourceCallback lynxResourceCallback = this.a.$callback;
                    LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, new Error("InputStream is null"));
                    if (lynxResourceResponseFailed != null) {
                        lynxResourceCallback.onResponse(lynxResourceResponseFailed);
                        InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                        C595820NIj.LIZ(LogLevel.E, "get external js resource failed: InputStream is null", "ExternalJSProvider");
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
        return Unit.INSTANCE;
    }
}
