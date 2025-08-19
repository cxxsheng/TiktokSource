package com.ss.android.ugc.aweme.qrcode.scanner;

import X.AbstractC20719615vj;
import X.C21327218Rn;
import X.C21327418Rp;
import X.InterfaceC20720015vn;
import Y.ACallableS431S0100000_44;
import android.content.Context;
import android.graphics.BitmapFactory;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.scanner.ImageScanHandler;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.File;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ImageScanHandler implements InterfaceC20720015vn {
    public final Context LIZ;
    public final IQRCodeScanner LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String[] LJ;
    public final boolean LJFF;

    public final void LIZJ(IQRCodeScanner iQRCodeScanner) {
        if (this.LJFF) {
            Task.call(new ACallableS431S0100000_44(iQRCodeScanner, 8), ThreadPoolHelper.getBackgroundExecutor());
        }
    }

    @Override // X.InterfaceC20720015vn
    public final boolean LIZ(File file, C21327418Rp settings) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(settings, "settings");
        String[] strArr = this.LJ;
        String extension = FilesKt__UtilsKt.getExtension(file);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (ArraysKt___ArraysKt.contains(strArr, lowerCase)) {
            return true;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
        if (options.outWidth != -1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20719915vm
    public final void LIZIZ(final String filePath, final C21327418Rp settings, final Function1<? super AbstractC20719615vj, Unit> listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImageScan,useExternalScanner:");
        if (this.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",useVE:");
        sb.append(this.LIZJ);
        CrashlyticsWrapper.log(4, "MediaQRCodeScanner", StringBuilderCache.release(sb));
        IQRCodeScanner iQRCodeScanner = this.LIZIZ;
        if (iQRCodeScanner != null) {
            iQRCodeScanner.setScanListener(new C21327218Rn(this, filePath, listener, iQRCodeScanner));
            iQRCodeScanner.startPicScan(filePath, settings.LIZIZ, settings.LIZJ.LIZ);
            return;
        }
        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.scanner.ImageScanHandler$scan$$inlined$scanWithScanner$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                final IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Function1 function1 = listener;
                final String str = filePath;
                final ImageScanHandler imageScanHandler = this;
                final C21327418Rp c21327418Rp = settings;
                final String str2 = filePath;
                final ImageScanHandler imageScanHandler2 = this;
                final Function1 function12 = listener;
                execute.asyncServiceWithOutPanel("VEImageScanHandler", new SimpleServiceLoadCallback() { // from class: X.18Ro
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        if (execute.configService().shortVideoConfig().isRecording()) {
                            function1.invoke(C21327618Rr.LIZIZ(0, 12, str, "now Recording create scanner error"));
                            return;
                        }
                        IAVCameraService iAVCameraServiceCameraService = execute.abilityService().cameraService();
                        ImageScanHandler imageScanHandler3 = imageScanHandler;
                        boolean z2 = imageScanHandler3.LIZJ;
                        Context context = imageScanHandler3.LIZ;
                        TokenCert.Companion companion = TokenCert.Companion;
                        TokenCert tokenCertWith = companion.with("bpea-scan_album_image_open_camera");
                        TokenCert tokenCertWith2 = companion.with("bpea-scan_album_image_close_camera");
                        final Function1 function13 = function1;
                        final String str3 = str;
                        final C21327418Rp c21327418Rp2 = c21327418Rp;
                        final String str4 = str2;
                        final ImageScanHandler imageScanHandler4 = imageScanHandler2;
                        final Function1 function14 = function12;
                        iAVCameraServiceCameraService.getScanner(z2, context, null, tokenCertWith, tokenCertWith2, new IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner>() { // from class: X.18Rm
                            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVCameraService.IAVCameraReadyCallback
                            public final void finish(IQRCodeScanner iQRCodeScanner2) {
                                IQRCodeScanner iQRCodeScanner3 = iQRCodeScanner2;
                                if (iQRCodeScanner3 != null) {
                                    iQRCodeScanner3.setScanListener(new C21327218Rn(imageScanHandler4, str4, function14, iQRCodeScanner3));
                                    C21327418Rp c21327418Rp3 = c21327418Rp2;
                                    iQRCodeScanner3.startPicScan(str4, c21327418Rp3.LIZIZ, c21327418Rp3.LIZJ.LIZ);
                                    return;
                                }
                                function13.invoke(C21327618Rr.LIZIZ(0, 12, str3, "create scanner error"));
                            }
                        });
                    }
                });
                return Unit.INSTANCE;
            }
        }).onFailure(new ALambdaS167S1100000_42((Function1) listener, (Function1<? super AbstractC20719615vj, Unit>) filePath, (String) 18));
    }

    public ImageScanHandler(Context context, IQRCodeScanner iQRCodeScanner, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = iQRCodeScanner;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = new String[]{"jpg", "jpeg", "png", "gif", "bmp", LiveAudienceAvatarConfig.V2};
        if (iQRCodeScanner == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJFF = z3;
    }
}
