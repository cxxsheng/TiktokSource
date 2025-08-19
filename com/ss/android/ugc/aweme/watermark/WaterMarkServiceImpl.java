package com.ss.android.ugc.aweme.watermark;

import X.C1395900mJt;
import X.C1395930mJw;
import X.C1395980mK1;
import X.C1FEZ;
import X.C2317371Fga;
import X.C2318841Fix;
import X.C2318861Fiz;
import X.C531120KlX;
import X.C536020KtR;
import X.InterfaceC2318801Fit;
import X.InterfaceC2318881Fj1;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.vesdk.VEWatermarkParam;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public final class WaterMarkServiceImpl implements IWaterMarkService {
    public static volatile WaterMarkServiceImpl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(659));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(531));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(736));

    public static WaterMarkServiceImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (WaterMarkServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new WaterMarkServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final IPhotoProcessService photoProcessService() {
        return (C531120KlX) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final IWaterMarkService.IWatermarkParamBuilderService watermarkParamBuilderService() {
        return (C1395930mJw) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final void cancelWaterMark() {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncServiceWithOutPanel("WaterMarkServiceImpl#cancelWaterMark", new IExternalService.ServiceLoadCallback() { // from class: X.15xa
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                ((C2318831Fiw) this.LIZ.LIZ.getValue()).LIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final synchronized void waterMark(final C536020KtR waterMarkBuilder) {
        Intrinsics.checkNotNullParameter(waterMarkBuilder, "waterMarkBuilder");
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncServiceWithOutPanel("WaterMarkServiceImpl", new IExternalService.ServiceLoadCallback() { // from class: X.15xb
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                ((C2318831Fiw) this.LIZ.LIZ.getValue()).LIZ();
                InterfaceC20731315xc interfaceC20731315xc = waterMarkBuilder.LJI;
                if (interfaceC20731315xc != null) {
                    interfaceC20731315xc.onError(2020824);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                ((C2318831Fiw) this.LIZ.LIZ.getValue()).LIZ();
                InterfaceC20731315xc interfaceC20731315xc = waterMarkBuilder.LJI;
                if (interfaceC20731315xc != null) {
                    interfaceC20731315xc.onError(2020824);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                boolean z;
                Intrinsics.checkNotNullParameter(service, "service");
                final C2318831Fiw c2318831Fiw = (C2318831Fiw) this.LIZ.LIZ.getValue();
                C536020KtR c536020KtR = waterMarkBuilder;
                c2318831Fiw.LJFF = c536020KtR;
                C212727186o.LIZ(c536020KtR.LIZ, "inputPath can't be null");
                C212727186o.LIZ(c2318831Fiw.LJFF.LIZIZ, "outPath can't be null");
                C212727186o.LIZ(c2318831Fiw.LJFF.LIZJ, "author can't be null");
                C212727186o.LIZ(c2318831Fiw.LJFF.LIZLLL, "video can't be null");
                C536020KtR c536020KtR2 = c2318831Fiw.LJFF;
                final boolean z2 = true;
                if (!c536020KtR2.LJ && !c536020KtR2.LJFF) {
                    throw new IllegalArgumentException("watermark invoked with error parameters");
                }
                File file = new File(c2318831Fiw.LJFF.LIZIZ);
                File parentFile = file.getParentFile();
                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                    z = false;
                } else {
                    z = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create output dir failed \noutPath = ");
                sb.append(c2318831Fiw.LJFF.LIZIZ);
                sb.append("\noutPath isExist = ");
                sb.append(file.exists());
                sb.append("\noutPath isfile =  ");
                sb.append(file.isFile());
                sb.append("\noutDir  = ");
                sb.append(parentFile.getPath());
                sb.append("\noutDir.isDirectory() = ");
                sb.append(parentFile.isDirectory());
                sb.append("\noutDir.mkdirs() = ");
                sb.append(parentFile.mkdirs());
                String strRelease = StringBuilderCache.release(sb);
                if (z) {
                    C536020KtR c536020KtR3 = c2318831Fiw.LJFF;
                    final boolean z3 = c536020KtR3.LJ;
                    if (c536020KtR3.LJII || !c536020KtR3.LJFF) {
                        z2 = false;
                    }
                    c2318831Fiw.LIZ = false;
                    c2318831Fiw.LIZIZ = false;
                    Task.call(new Callable() { // from class: X.1Fiv
                        public final /* synthetic */ boolean c = false;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:96:0x0381  */
                        /* JADX WARN: Type inference failed for: r1v13 */
                        /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r1v33 */
                        @Override // java.util.concurrent.Callable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object call() throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 915
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.CallableC2318821Fiv.call():java.lang.Object");
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                    return;
                }
                throw new IllegalArgumentException(String.valueOf(strRelease));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final String[] createWaterMarkImages(String text, String dir, String commonName, String str, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(commonName, "commonName");
        String[] strArrLIZ = C1395900mJt.LIZ(text, dir, commonName, str, z);
        Intrinsics.checkNotNullExpressionValue(strArrLIZ, "createWaterMarkImages(...)");
        return strArrLIZ;
    }

    public final synchronized void LIZIZ(String str, String str2, int[] iArr, VEWatermarkParam vEWatermarkParam, final InterfaceC2318801Fit interfaceC2318801Fit) {
        new C2318841Fix(C1FEZ.LIZJ(str)).LIZ(new C2318861Fiz(str, str2, vEWatermarkParam, C1395980mK1.LIZ(iArr[0], iArr[1]), null), new InterfaceC2318881Fj1() { // from class: X.1Fis
            @Override // X.InterfaceC2318881Fj1
            public final void onSuccess() {
                InterfaceC2318801Fit interfaceC2318801Fit2 = interfaceC2318801Fit;
                if (interfaceC2318801Fit2 != null) {
                    interfaceC2318801Fit2.onResult(0);
                }
            }

            @Override // X.InterfaceC2318881Fj1
            public final void onUpdate(float f) {
                InterfaceC2318801Fit interfaceC2318801Fit2 = interfaceC2318801Fit;
                if (interfaceC2318801Fit2 != null) {
                    interfaceC2318801Fit2.onProgress((int) (f * 100));
                }
            }

            @Override // X.InterfaceC2318881Fj1
            public final void LIZ(int i, int i2, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                InterfaceC2318801Fit interfaceC2318801Fit2 = interfaceC2318801Fit;
                if (interfaceC2318801Fit2 != null) {
                    interfaceC2318801Fit2.onResult(i);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public final synchronized void waterMark(int i, String videoPath, String outVideoPath, int[] videoSize, InterfaceC2318801Fit interfaceC2318801Fit) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outVideoPath, "outVideoPath");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        VEWatermarkParam vEWatermarkParamLIZIZ = C1395980mK1.LIZIZ(i, outVideoPath, C2317371Fga.LJIJI.getCurrentUser(), videoSize, false, "", false);
        if (vEWatermarkParamLIZIZ == null) {
            if (interfaceC2318801Fit != null) {
                interfaceC2318801Fit.onResult(-1);
            }
        } else {
            LIZIZ(videoPath, outVideoPath, videoSize, vEWatermarkParamLIZIZ, interfaceC2318801Fit);
        }
    }
}
