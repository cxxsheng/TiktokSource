package com.ss.android.ugc.aweme.external.ability;

import X.C2268221DjV;
import X.C720260S6z;
import X.InterfaceC1760420vnp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.IImageThumbFetch;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.PhotoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.video.PoiVideoCompileService;
import com.ss.android.ugc.aweme.setting.EnableAndroidRDiskAdapter;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AVInfoServiceImpl implements IAVInfoService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(NitaOptAB.OPEN_ALL));

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final boolean enableAdapterAndroidR() {
        return EnableAndroidRDiskAdapter.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final boolean checkFileExists(String str) {
        return FileUtils.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final Uri getFileUri(String str) {
        return FileAdapterUtils.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final String getMediaFileAbsolutePath(MediaModel mediaModel) {
        return FileAdapterUtils.LJIIJ(mediaModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final boolean isImgType(String str) {
        return FileAdapterUtils.LJIJ(str, true);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final int[] photoInfo(String photoFilePath) {
        Intrinsics.checkNotNullParameter(photoFilePath, "photoFilePath");
        int[] imageWidthHeight = new PhotoService().getImageWidthHeight(photoFilePath);
        Intrinsics.checkNotNullExpressionValue(imageWidthHeight, "getImageWidthHeight(...)");
        return imageWidthHeight;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void audioLegal(String audioFilePath, IAVInfoService.IGetInfoCallback<Integer> iGetInfoCallback) {
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS141S1200000_12(this, (AVInfoServiceImpl) iGetInfoCallback, (IAVInfoService.IGetInfoCallback<Integer>) audioFilePath, (String) 5);
        internalTask.LIZ = new ALambdaS843S0100000_12(iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 78);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void mp3Legal(String mp3FilePath, IAVInfoService.IGetInfoCallback<Integer> iGetInfoCallback) {
        Intrinsics.checkNotNullParameter(mp3FilePath, "mp3FilePath");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS188S1100000_12(mp3FilePath, (String) iGetInfoCallback, (IAVInfoService.IGetInfoCallback<Integer>) 2);
        internalTask.LIZ = new ALambdaS843S0100000_12(iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 79);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void videoCover(AwemeDraft draft, IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS537S0200000_12(draft, (AwemeDraft) iGetInfoCallback, (IAVInfoService.IGetInfoCallback<Bitmap>) 29);
        internalTask.LIZ = new ALambdaS843S0100000_12(iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 80);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void videoInfo(String videoFilePath, IAVInfoService.IGetInfoCallback<IAVProcessService.VideoInfo> callback) {
        IAVProcessService.VideoInfo videoInfoTransformVideoInfo;
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(videoFilePath);
        if (videoFileInfo != null) {
            videoInfoTransformVideoInfo = PoiVideoCompileService.Companion.transformVideoInfo(videoFileInfo);
        } else {
            videoInfoTransformVideoInfo = null;
        }
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS537S0200000_12((IAVInfoService.IGetInfoCallback) callback, (IAVInfoService.IGetInfoCallback<IAVProcessService.VideoInfo>) videoInfoTransformVideoInfo, (IAVProcessService.VideoInfo) 31);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void audioLegal(List<String> audioList, IAVInfoService.IGetInfoCallback<List<Integer>> iGetInfoCallback) {
        Intrinsics.checkNotNullParameter(audioList, "audioList");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS537S0200000_12((List) audioList, (List<String>) iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<Integer>>) 28);
        internalTask.LIZ = new ALambdaS843S0100000_12(iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 77);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void audioLegal(List<? extends MusicModel> audioList, IAVInfoService.IFilterMedia<Integer> filterRule, IAVInfoService.IGetInfoCallback<List<MusicModel>> iGetInfoCallback) {
        Intrinsics.checkNotNullParameter(audioList, "audioList");
        Intrinsics.checkNotNullParameter(filterRule, "filterRule");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS286S0300000_12((List) audioList, (List<? extends MusicModel>) filterRule, (IAVInfoService.IFilterMedia<Integer>) iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 9);
        internalTask.LIZ = new ALambdaS843S0100000_12(iGetInfoCallback, (IAVInfoService.IGetInfoCallback<List<MusicModel>>) 76);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void videoFrame(String videoPath, int[] ptsMs, final IAVInfoService.VEFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(ptsMs, "ptsMs");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1760420vnp interfaceC1760420vnp = new InterfaceC1760420vnp() { // from class: X.0K3a
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                return listener.processFrame(byteBuffer, i, i2, i3);
            }
        };
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS141S1200000_12(videoPath, ptsMs, interfaceC1760420vnp, 6);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void videoInfo(String videoFilePath, boolean z, IAVInfoService.IGetInfoCallback<int[]> callback) {
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        int[] iArr = new int[9];
        if (z) {
            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(videoFilePath);
            if (vEVideoFileInfoLIZIZ != null) {
                iArr[0] = vEVideoFileInfoLIZIZ.width;
                iArr[1] = vEVideoFileInfoLIZIZ.height;
                iArr[2] = vEVideoFileInfoLIZIZ.rotation;
                iArr[3] = vEVideoFileInfoLIZIZ.duration;
                iArr[4] = vEVideoFileInfoLIZIZ.bitrate;
                iArr[5] = vEVideoFileInfoLIZIZ.fps;
                iArr[6] = vEVideoFileInfoLIZIZ.codec;
                iArr[7] = vEVideoFileInfoLIZIZ.keyFrameCount;
                iArr[8] = vEVideoFileInfoLIZIZ.maxDuration;
            }
        } else {
            VEUtils.getVideoFileInfo(videoFilePath);
        }
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS537S0200000_12((IAVInfoService.IGetInfoCallback) callback, (IAVInfoService.IGetInfoCallback<int[]>) iArr, (int[]) 30);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void getThumbnail(final boolean z, final long j, final long j2, final boolean z2, final BitmapFactory.Options options, final IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback) {
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl.getThumbnail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i;
                Bitmap thumbnail;
                if (z) {
                    if (z2) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    IAVInfoService.IGetInfoCallback<Bitmap> iGetInfoCallback2 = iGetInfoCallback;
                    if (iGetInfoCallback2 != null) {
                        IImageThumbFetch.Fetcher fetcherRequestImageThumbFetcher = CapabilityScheduler.requestImageThumbFetcher();
                        if (fetcherRequestImageThumbFetcher != null) {
                            thumbnail = fetcherRequestImageThumbFetcher.getThumbnail((int) j, j2, i, 2, options);
                        } else {
                            thumbnail = null;
                        }
                        iGetInfoCallback2.finish(thumbnail);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void videoFrameForBitmap(final String videoPath, final int i, final int i2, final int i3, final boolean z, final Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl.videoFrameForBitmap.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = VEUtils.getVideoFrame(videoPath, i, i2, i3, z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.abi.AVInfoServiceImpl$videoFrameForBitmap$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Function1<Bitmap, Unit> function1 = callback;
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    function1.invoke(objCreateFailure);
                }
                Function1<Bitmap, Unit> function12 = callback;
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    function12.invoke(null);
                }
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVInfoService
    public final void importLegal(final Context context, final String videoPath, final boolean z, final int i, final int i2, final Function3<? super String, ? super Long, ? super Boolean, Unit> onSuccess, final Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl.importLegal.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                new IVideoLegalCheckerAndToastServiceImpl(context).isVideoLengthOrTypeSupportedAndShowErrToast(videoPath, z, i, i2, onSuccess, onError);
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl.importLegal.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                onError.invoke("", 0L, -10086, "decompress failed");
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ();
    }
}
