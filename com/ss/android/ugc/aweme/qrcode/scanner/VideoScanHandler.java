package com.ss.android.ugc.aweme.qrcode.scanner;

import X.AbstractC20719615vj;
import X.C18JC;
import X.C18JD;
import X.C19910512oW;
import X.C21327418Rp;
import X.C2360451HLk;
import X.InterfaceC20720015vn;
import Y.AObjectS205S0200000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.experiment.VideoScannerRecycleMemoryExperiments;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoScanHandler implements InterfaceC20720015vn {
    public static final /* synthetic */ int LJI = 0;
    public final Context LIZ;
    public final IQRCodeScanner LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final List<String> LJFF;

    @Override // X.InterfaceC20720015vn
    public final boolean LIZ(File file, C21327418Rp settings) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(settings, "settings");
        List<String> list = this.LJFF;
        String lowerCase = FilesKt__UtilsKt.getExtension(file).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (list.contains(lowerCase)) {
            return true;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(taskCompletionSource, (TaskCompletionSource<Boolean>) file, (File) 258)).onFailure(new ALambdaS893S0100000_9(taskCompletionSource, (TaskCompletionSource<String>) 294));
        taskCompletionSource.getTask().waitForCompletion();
        Object result = taskCompletionSource.getTask().getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        return ((Boolean) result).booleanValue();
    }

    public VideoScanHandler(Context context, IQRCodeScanner iQRCodeScanner, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = iQRCodeScanner;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((VideoScanHandler$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "VideoScanHandler$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 516));
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mp4", "mov"});
    }

    @Override // X.InterfaceC20719915vm
    public final void LIZIZ(final String filePath, final C21327418Rp settings, Function1<? super AbstractC20719615vj, Unit> listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startVideoScan,useExternalScanner:");
        if (this.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",useVE:");
        sb.append(this.LIZJ);
        sb.append(",scanStrategy:");
        sb.append(settings.LIZ.b.name());
        sb.append(",timeout:");
        sb.append(settings.LIZ.c);
        CrashlyticsWrapper.log(4, "MediaQRCodeScanner", StringBuilderCache.release(sb));
        int i = C19910512oW.LIZ[settings.LIZ.b.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                IExternalService.Companion.asyncSpi(null).execute(new VideoScanHandler$scanImplicitCode$1(listener, filePath, settings, this, settings.LIZ.c));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        final C18JD c18jd = new C18JD(listener, filePath, settings, this, settings.LIZ.c);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startExplicitCodeScan,configure:");
        sb2.append(settings.LIZ.a);
        CrashlyticsWrapper.log(4, "MediaQRCodeScanner", StringBuilderCache.release(sb2));
        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$scanExplicitCode$$inlined$runWithVideoFrame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                final IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                if (execute.configService().shortVideoConfig().isRecording()) {
                    c18jd.invoke(C18JC.LIZ(filePath, "now recording get frame error"));
                } else {
                    IAVInfoService iAVInfoServiceInfoService = execute.abilityService().infoService();
                    final String str = filePath;
                    final Function1 function1 = c18jd;
                    final C21327418Rp c21327418Rp = settings;
                    final VideoScanHandler videoScanHandler = this;
                    final VideoScanHandler videoScanHandler2 = this;
                    final C21327418Rp c21327418Rp2 = settings;
                    final C18JD c18jd2 = c18jd;
                    iAVInfoServiceInfoService.videoInfo(str, true, new IAVInfoService.IGetInfoCallback<int[]>() { // from class: X.18JE
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$scanExplicitCode$$inlined$runWithVideoFrame$1$1$1, kotlin.jvm.functions.Function1] */
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.IGetInfoCallback
                        public final void finish(int[] iArr) {
                            int[] iArr2 = iArr;
                            if (iArr2 == null) {
                                function1.invoke(C18JC.LIZ(str, "get video file info error"));
                                return;
                            }
                            int[] iArr3 = {Math.max(iArr2[3] - c21327418Rp.LIZ.a, 0)};
                            C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
                            c2360451HLk.LIZ("videoScanner, getVideoFrameBitmap start");
                            VideoScanHandler videoScanHandler3 = videoScanHandler;
                            IAbilityService iAbilityServiceAbilityService = execute.abilityService();
                            final String str2 = str;
                            final Function1 function12 = function1;
                            final VideoScanHandler videoScanHandler4 = videoScanHandler;
                            final VideoScanHandler videoScanHandler5 = videoScanHandler2;
                            final C21327418Rp c21327418Rp3 = c21327418Rp2;
                            final C18JD c18jd3 = c18jd2;
                            final ?? r5 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$scanExplicitCode$$inlined$runWithVideoFrame$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                    boolean z2;
                                    Object objCreateFailure;
                                    Bitmap bitmap2 = bitmap;
                                    C2360451HLk c2360451HLk2 = C2360451HLk.LIZIZ;
                                    StringBuilder sb3 = new StringBuilder("videoScanner, getVideoFrameBitmap finish, ret=");
                                    if (bitmap2 == null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    sb3.append(z2);
                                    c2360451HLk2.LIZ(sb3.toString());
                                    if (bitmap2 == null) {
                                        function12.invoke(C18JC.LIZ(str2, "get code frame bitmap error"));
                                    } else {
                                        VideoScanHandler videoScanHandler6 = videoScanHandler4;
                                        String str3 = str2;
                                        try {
                                            float fMin = Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 1.0f;
                                            if (fMin > 0.0f && fMin < 1080.0f) {
                                                float f = 1080 / fMin;
                                                c2360451HLk2.LIZ("videoScanner, scale bitmap");
                                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, (int) (bitmap2.getWidth() * f), (int) (bitmap2.getHeight() * f), true);
                                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                                c2360451HLk2.LIZ("videoScanner, recycle origin bitmap");
                                                bitmap2.recycle();
                                                bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                                            }
                                            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(videoScanHandler6.LIZ).getAbsolutePath();
                                            String str4 = "tmp_" + DigestUtils.md5Hex(str3) + ".png";
                                            BitmapUtils.saveBitmapToSD(bitmap2, absolutePath, str4);
                                            c2360451HLk2.LIZ("videoScanner, recycle final bitmap after storage");
                                            bitmap2.recycle();
                                            File file = new File(absolutePath, str4);
                                            AObjectS205S0200000_44 aObjectS205S0200000_44 = new AObjectS205S0200000_44(file, c18jd3, 2);
                                            ImageScanHandler imageScanHandler = (ImageScanHandler) videoScanHandler5.LJ.getValue();
                                            String absolutePath2 = file.getAbsolutePath();
                                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                            imageScanHandler.LIZIZ(absolutePath2, c21327418Rp3, aObjectS205S0200000_44);
                                            objCreateFailure = Unit.INSTANCE;
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.sca31.VideoScanHandler$scanExplicitCode$$inlined$runWithVideoFrame$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        Function1 function13 = function12;
                                        String str5 = str2;
                                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                                            function13.invoke(C18JC.LIZ(str5, "save frame bitmap file error"));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            videoScanHandler3.getClass();
                            if (((Boolean) VideoScannerRecycleMemoryExperiments.LIZ.getValue()).booleanValue()) {
                                c2360451HLk.LIZ("videoScanner, call ve videoFrameForBitmap");
                                iAbilityServiceAbilityService.infoService().videoFrameForBitmap(str2, ArraysKt___ArraysKt.first(iArr3), 0, 0, false, r5);
                            } else {
                                IAVInfoService.VEFrameAvailableListener vEFrameAvailableListener = new IAVInfoService.VEFrameAvailableListener() { // from class: X.0OkF
                                    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService.VEFrameAvailableListener
                                    public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                                        if (byteBuffer == null) {
                                            r5.invoke(null);
                                            return true;
                                        }
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                        r5.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        return true;
                                    }
                                };
                                c2360451HLk.LIZ("videoScanner, call ve videoFrame");
                                iAbilityServiceAbilityService.infoService().videoFrame(str2, iArr3, vEFrameAvailableListener);
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }).onFailure(new ALambdaS169S1100000_44((Function1) c18jd, (Function1<? super AbstractC20719615vj, Unit>) filePath, (String) 7));
    }
}
