package com.bytedance.lynx.hybrid.resource;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceRequest;
import com.lynx.tasm.provider.LynxResourceResponse;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* loaded from: classes26.dex */
public final class LynxKitI18nProvider$request$$inlined$let$lambda$1 extends Lambda implements Function1<ResourceInfo, Unit> {
    public final /* synthetic */ String $_channel$inlined;
    public final /* synthetic */ String $ack$inlined;
    public final /* synthetic */ LynxResourceCallback $callback$inlined;
    public final /* synthetic */ LynxResourceRequest $request$inlined;
    public final /* synthetic */ LynxKitI18nProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxKitI18nProvider$request$$inlined$let$lambda$1(String str, String str2, LynxKitI18nProvider lynxKitI18nProvider, LynxResourceRequest lynxResourceRequest, LynxResourceCallback lynxResourceCallback) {
        super(1);
        this.$_channel$inlined = str;
        this.$ack$inlined = str2;
        this.this$0 = lynxKitI18nProvider;
        this.$request$inlined = lynxResourceRequest;
        this.$callback$inlined = lynxResourceCallback;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
        final ResourceInfo resourceInfo2 = resourceInfo;
        Task.call(new Callable<Unit>() { // from class: X.0qfW
            @Override // java.util.concurrent.Callable
            public final Unit call() throws Throwable {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(resourceInfo2.getFilePath());
                sb.append(File.separator);
                sb.append("/lang.json");
                File file = new File(StringBuilderCache.release(sb));
                Throwable th = null;
                if (!file.exists()) {
                    return null;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream, byteArrayOutputStream, 0, 2, null);
                        this.a.$callback$inlined.onResponse(LynxResourceResponse.success(byteArrayOutputStream.toString(Charsets.UTF_8.name())));
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.LynxKitI18nProvider$request$$inlined$let$lambda$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                CloseableKt.closeFinally(byteArrayOutputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = null;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        CatcherTrace.reportThrowable(th5, "c.b.ly.hy.res2.LynxKitI18nProvider$request$$inlined$let$lambda$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            th = th6;
                            th = th5;
                            CloseableKt.closeFinally(fileInputStream, th);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }
}
