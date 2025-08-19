package com.ss.android.ugc.aweme.external.ability;

import X.C1395900mJt;
import X.C21448618q1;
import X.C2268221DjV;
import X.C523270KXi;
import X.C527120Kf5;
import X.C531120KlX;
import X.C753540TaP;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.services.video.PoiVideoCompileService;
import com.ss.bduploader.BDExternalFileReader;
import com.ss.bduploader.BDUploadUtil;
import com.ss.bduploader.BDVideoUploader;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS66S2100000_12;
import kotlin.jvm.internal.ALambdaS75S2100000_35;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class AVProcessServiceImpl implements IAVProcessService {
    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final String getBDUploadSDKConfigDir() {
        return C2268221DjV.LIZ().LIZ().getFileProvider().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void initBDUploadSDKConfigDir() {
        BDUploadUtil.setSDKConfigDir(C2268221DjV.LIZ().LIZ().getFileProvider().LIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final String getVideoFirstFramePath(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return ImVideoCompileService.Companion.getInstance().getVideoFirstFrameImagePath(videoPath);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void addWaterMark(Bitmap bitmap, final IAVProcessService.IProcessCallback<Bitmap> iProcessCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        new C531120KlX().photoAddWaterMarker(bitmap, new IPhotoProcessService.IPhotoServiceListener() { // from class: X.0JhL
            @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
            public final void onSaved(int i, PhotoContext photoContext) {
            }

            @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
            public final void onWaterMakerAdded(Bitmap bitmap2) {
                IAVProcessService.IProcessCallback<Bitmap> iProcessCallback2 = iProcessCallback;
                if (iProcessCallback2 != null) {
                    iProcessCallback2.finish(bitmap2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void compileVideo(IAVProcessService.CompileParam compileParam, IAVProcessService.CompiledCallBack compiledCallBack, Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4) {
        Intrinsics.checkNotNullParameter(compileParam, "compileParam");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS286S0300000_12(compileParam, (IAVProcessService.CompileParam) function4, (Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit>) compiledCallBack, (IAVProcessService.CompiledCallBack) 10);
        internalTask.LIZ = new ALambdaS843S0100000_12(compiledCallBack, 81);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void muteVideo(String inputPath, String outputPath, IAVProcessService.IProcessCallback<Integer> iProcessCallback) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS66S2100000_12((IAVProcessService.IProcessCallback) iProcessCallback, (IAVProcessService.IProcessCallback<Integer>) inputPath, outputPath, (String) 1);
        internalTask.LIZ = new ALambdaS843S0100000_12(iProcessCallback, (IAVProcessService.IProcessCallback<Integer>) 83);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void remuxVideo(String filePath, String mOutPath, IAVProcessService.IProcessCallback<Integer> iProcessCallback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(mOutPath, "mOutPath");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS75S2100000_35(filePath, mOutPath, (String) iProcessCallback, (IAVProcessService.IProcessCallback<Integer>) 2);
        internalTask.LIZ = new ALambdaS843S0100000_12(iProcessCallback, (IAVProcessService.IProcessCallback<Integer>) 84);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void savePhoto(String imagePath, String savePath, boolean z, final IAVProcessService.IProcessCallback<Boolean> iProcessCallback) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        if (z) {
            new C531120KlX().photoAddStoryWaterMarker(imagePath, savePath, new IPhotoProcessService.IPhotoServiceListener() { // from class: X.0JhK
                @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
                public final void onWaterMakerAdded(Bitmap bitmap) {
                }

                @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
                public final void onSaved(int i, PhotoContext photoContext) {
                    boolean z2;
                    IAVProcessService.IProcessCallback<Boolean> iProcessCallback2 = iProcessCallback;
                    if (iProcessCallback2 != null) {
                        if (i == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        iProcessCallback2.finish(Boolean.valueOf(z2));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void compressPhoto(String photoPath, Integer num, Integer num2, IAVProcessService.IProcessCallback<String> iProcessCallback) {
        PhotoContext photoContextLIZ;
        String str;
        Intrinsics.checkNotNullParameter(photoPath, "photoPath");
        if (num != null && num2 != null) {
            photoContextLIZ = C527120Kf5.LIZ(photoPath, new C523270KXi(), num.intValue(), num2.intValue());
        } else {
            photoContextLIZ = C527120Kf5.LIZ(photoPath, new C523270KXi(), 1080, 1920);
        }
        if (iProcessCallback != null) {
            if (photoContextLIZ != null) {
                str = photoContextLIZ.mPhotoLocalPath;
            } else {
                str = null;
            }
            iProcessCallback.finish(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void getImVideoFirstFramePath(String srcVideoPath, String outCoverPath, int i, int i2, Function1<? super Boolean, Unit> callBack) throws JSONException {
        Intrinsics.checkNotNullParameter(srcVideoPath, "srcVideoPath");
        Intrinsics.checkNotNullParameter(outCoverPath, "outCoverPath");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ImVideoCompileService.Companion.getInstance().getImVideoFirstFramePath(srcVideoPath, outCoverPath, i, i2, callBack);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void createWaterMarkImages(String text, String dir, String commonName, String str, boolean z, IAVProcessService.IProcessCallback<String[]> iProcessCallback) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(commonName, "commonName");
        if (iProcessCallback != null) {
            String[] strArrLIZ = C1395900mJt.LIZ(text, dir, commonName, str, z);
            Intrinsics.checkNotNullExpressionValue(strArrLIZ, "createWaterMarkImages(...)");
            iProcessCallback.finish(strArrLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService
    public final void compileVideo(final String videoFilePath, final String outputPath, final String workSpace, final String compileWithUploadPath, final IAVProcessService.CompileEncodeSettings compileEncodeSettings, final CancellationSignal cancellationSignal, final Object obj, final IAVProcessService.ICommentCompileListener listener) {
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        Intrinsics.checkNotNullParameter(compileWithUploadPath, "compileWithUploadPath");
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVProcessServiceImpl.compileVideo.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final C753540TaP c753540TaP;
                IAVProcessService.ICompileListenerEncoder iCompileListenerEncoder = null;
                if (obj instanceof BDVideoUploader) {
                    c753540TaP = new C753540TaP(compileWithUploadPath);
                    BDVideoUploader bdUploader = (BDVideoUploader) obj;
                    final IAVProcessService.ICommentCompileListener listener2 = listener;
                    Intrinsics.checkNotNullParameter(bdUploader, "bdUploader");
                    Intrinsics.checkNotNullParameter(listener2, "listener");
                    c753540TaP.LIZIZ = bdUploader;
                    final C21448618q1 c21448618q1 = new C21448618q1(c753540TaP.LIZ, String.valueOf(System.currentTimeMillis()), true);
                    c753540TaP.LIZJ = c21448618q1;
                    final String str = c753540TaP.LIZ;
                    bdUploader.setExternFileReader(new BDExternalFileReader() { // from class: X.0TaL
                        @Override // com.ss.bduploader.BDExternalFileReader
                        public final void cancel() {
                        }

                        @Override // com.ss.bduploader.BDExternalFileReader
                        public final long getValue(int i) {
                            int headerSize;
                            if (i == 0) {
                                if (c21448618q1.LJFF()) {
                                    return new File(str).length();
                                }
                                return -1L;
                            }
                            if (i == 2) {
                                try {
                                    headerSize = c21448618q1.getHeaderSize();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poicomment.CompileWithUploadHelper$setExternFileReader$1", "gva", "java/lang/Exception", ProfileManager.VERSION);
                                    c753540TaP.LIZ(listener2, C753540TaP.LIZIZ(c21448618q1, -23303));
                                    headerSize = -1;
                                }
                                return headerSize;
                            }
                            return -1L;
                        }

                        @Override // com.ss.bduploader.BDExternalFileReader
                        public final long getCrc32ByOffset(long j, int i) {
                            return c21448618q1.LIZJ(j, i);
                        }

                        @Override // com.ss.bduploader.BDExternalFileReader
                        public final int readSlice(int i, byte[] bArr, int i2) {
                            try {
                                return c21448618q1.LIZIZ(i, i2, bArr);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poicomment.CompileWithUploadHelper$setExternFileReader$1", "readSlice", "java/lang/Exception", ProfileManager.VERSION);
                                c753540TaP.LIZ(listener2, C753540TaP.LIZIZ(c21448618q1, -1));
                                return -1;
                            }
                        }

                        @Override // com.ss.bduploader.BDExternalFileReader
                        public final int readSliceByOffset(long j, byte[] bArr, int i, int i2) {
                            try {
                                return c21448618q1.LJIIJ(i, j, bArr, i2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poicomment.CompileWithUploadHelper$setExternFileReader$1", "readSliceByOffset", "java/lang/Exception", ProfileManager.VERSION);
                                c753540TaP.LIZ(listener2, C753540TaP.LIZIZ(c21448618q1, -23301));
                                return -1;
                            }
                        }
                    });
                } else {
                    c753540TaP = null;
                }
                PoiVideoCompileService companion = PoiVideoCompileService.Companion.getInstance();
                String str2 = videoFilePath;
                String str3 = outputPath;
                String str4 = workSpace;
                IAVProcessService.CompileEncodeSettings compileEncodeSettings2 = compileEncodeSettings;
                CancellationSignal cancellationSignal2 = cancellationSignal;
                if (c753540TaP != null) {
                    final IAVProcessService.ICommentCompileListener listener3 = listener;
                    Intrinsics.checkNotNullParameter(listener3, "listener");
                    iCompileListenerEncoder = new IAVProcessService.ICompileListenerEncoder() { // from class: X.0TaM
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICompileListenerEncoder
                        public final void onCannel() {
                            C21448618q1 c21448618q12 = c753540TaP.LIZJ;
                            if (c21448618q12 != null) {
                                c21448618q12.cancelUpload();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICompileListenerEncoder
                        public final void onEncoderDataAvailable(Object exporter, byte[] bArr, long j, int i, boolean z) {
                            int i2;
                            Intrinsics.checkNotNullParameter(exporter, "exporter");
                            try {
                                C21448618q1 c21448618q12 = c753540TaP.LIZJ;
                                if (c21448618q12 != null) {
                                    c21448618q12.LJII(bArr, j, i, z);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poicomment.CompileWithUploadHelper$getEncodeListener$1", "onEncoderDataAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                c753540TaP.getClass();
                                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                                long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), 2147483647L);
                                if ((e.getCause() instanceof IOException) && (TextUtils.equals(e.getMessage(), "write failed: ENOSPC (No space left on device)") || jMin < 100)) {
                                    i2 = 100101;
                                } else {
                                    i2 = 1001;
                                }
                                C753540TaP c753540TaP2 = c753540TaP;
                                IAVProcessService.ICommentCompileListener iCommentCompileListener = listener3;
                                C21448618q1 c21448618q13 = c753540TaP2.LIZJ;
                                if (c21448618q13 != null) {
                                    c21448618q13.LJ(false);
                                }
                                if (exporter instanceof INLEExporter) {
                                    ((INLEExporter) exporter).LJJZZIII();
                                }
                                File file = new File(c753540TaP2.LIZ);
                                if (file.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                }
                                ((Boolean) InfiniPublishExpOptExperiments$MixedMaterialsHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue();
                                IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(iCommentCompileListener, false, i2, "uploading while compile error", null, 0, 0.0f, 56, null);
                            }
                        }
                    };
                }
                companion.compileVideo(str2, str3, str4, compileEncodeSettings2, cancellationSignal2, iCompileListenerEncoder, listener);
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ = new ALambdaS843S0100000_12(listener, 82);
        internalTask.LIZ();
    }
}
