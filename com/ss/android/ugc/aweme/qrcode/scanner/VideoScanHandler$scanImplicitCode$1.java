package com.ss.android.ugc.aweme.qrcode.scanner;

import X.AbstractC20719615vj;
import X.C21327418Rp;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes40.dex */
public final class VideoScanHandler$scanImplicitCode$1 extends Lambda implements Function1<IExternalService, Unit> {
    public final /* synthetic */ String $filePath;
    public final /* synthetic */ Function1<AbstractC20719615vj, Unit> $listener;
    public final /* synthetic */ C21327418Rp $settings;
    public final /* synthetic */ int $timeOutMillis;
    public final /* synthetic */ VideoScanHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoScanHandler$scanImplicitCode$1(Function1<? super AbstractC20719615vj, Unit> function1, String str, C21327418Rp c21327418Rp, VideoScanHandler videoScanHandler, int i) {
        super(1);
        this.$listener = function1;
        this.$filePath = str;
        this.$settings = c21327418Rp;
        this.this$0 = videoScanHandler;
        this.$timeOutMillis = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.18J9, java.lang.Runnable] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.services.IExternalService r14) {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.services.IExternalService r14 = (com.ss.android.ugc.aweme.services.IExternalService) r14
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.services.external.IConfigService r0 = r14.configService()
            com.ss.android.ugc.aweme.services.IShortVideoConfig r0 = r0.shortVideoConfig()
            boolean r0 = r0.isRecording()
            if (r0 == 0) goto L25
            kotlin.jvm.functions.Function1<X.15vj, kotlin.Unit> r2 = r13.$listener
            java.lang.String r1 = r13.$filePath
            java.lang.String r0 = "now recording implicit scan failed"
            X.15vk r0 = X.C18JC.LIZ(r1, r0)
            r2.invoke(r0)
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            java.util.concurrent.atomic.AtomicBoolean r8 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 0
            r8.<init>(r0)
            java.util.concurrent.atomic.AtomicBoolean r11 = new java.util.concurrent.atomic.AtomicBoolean
            r11.<init>(r0)
            X.18J9 r10 = new X.18J9
            kotlin.jvm.functions.Function1<X.15vj, kotlin.Unit> r12 = r13.$listener
            java.lang.String r0 = r13.$filePath
            r10.<init>()
            X.12qi r7 = new X.12qi
            com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler r9 = r13.this$0
            r7.<init>()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startImplicitCodeScan,start:"
            r1.append(r0)
            X.18Rp r0 = r13.$settings
            com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure r0 = r0.LIZ
            int r0 = r0.d
            r1.append(r0)
            java.lang.String r0 = ",end:"
            r1.append(r0)
            X.18Rp r0 = r13.$settings
            com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure r0 = r0.LIZ
            int r0 = r0.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6 = 4
            java.lang.String r4 = "MediaQRCodeScanner"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r6, r4, r0)
            com.ss.android.ugc.aweme.qrcode.scanner.ImplicitQRCodeDecoder r1 = com.ss.android.ugc.aweme.qrcode.scanner.ImplicitQRCodeDecoder.LIZ
            com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler r0 = r13.this$0
            android.content.Context r5 = r0.LIZ
            java.lang.String r3 = r13.$filePath
            X.18Rp r2 = r13.$settings
            r1.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "settings"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "invoke implicit decode."
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r6, r4, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.qrcode.scanner.ImplicitQRCodeDecoder.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = (com.bytedance.ies.ugc.aweme.plugin.service.IPluginService) r1
            if (r1 == 0) goto Ld9
            java.lang.String r0 = "com.ss.android.ugc.aweme.qrcode_pluginv2"
            boolean r0 = r1.checkPluginInstalled(r0)
            if (r0 != 0) goto Lbe
            r1 = 5
            java.lang.String r0 = "qr code plugin is not installed"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r4, r0)
            java.lang.String r0 = "plugin is not installed now!"
            X.15vk r0 = X.C18JC.LIZ(r3, r0)
            r7.invoke(r0)
        Lac:
            com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler r0 = r13.this$0
            kotlin.Lazy r0 = r0.LIZLLL
            java.lang.Object r2 = r0.getValue()
            android.os.Handler r2 = (android.os.Handler) r2
            int r0 = r13.$timeOutMillis
            long r0 = (long) r0
            r2.postDelayed(r10, r0)
            goto L22
        Lbe:
            X.18En r1 = new X.18En
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            bolts.Task r2 = bolts.Task.call(r1, r0)
            Y.AContinuationS98S1100000_44 r1 = new Y.AContinuationS98S1100000_44
            r0 = 0
            r1.<init>(r7, r3, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task r0 = r2.continueWith(r1, r0)
            if (r0 != 0) goto Lac
        Ld9:
            java.lang.String r0 = "plugin service is null!"
            X.15vk r0 = X.C18JC.LIZ(r3, r0)
            r7.invoke(r0)
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$scanImplicitCode$1.invoke(java.lang.Object):java.lang.Object");
    }
}
