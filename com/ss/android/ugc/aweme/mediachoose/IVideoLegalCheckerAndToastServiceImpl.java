package com.ss.android.ugc.aweme.mediachoose;

import X.C2268221DjV;
import Y.ACallableS392S0100000_4;
import android.content.Context;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.vesdk.VEUtils;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IVideoLegalCheckerAndToastServiceImpl implements IVideoLegalCheckerAndToastService {
    public final Context LIZ;
    public final Lazy LIZIZ;

    public IVideoLegalCheckerAndToastServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(289));
    }

    public final MediaModel LIZIZ(String str) {
        this.LIZIZ.getValue();
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str);
        String strLJIILLIIL = null;
        if (videoFileInfo == null) {
            return null;
        }
        MediaModel mediaModel = new MediaModel(-1L);
        mediaModel.setFileLocalUriPath(str);
        mediaModel.setWidth(videoFileInfo.width);
        mediaModel.setHeight(videoFileInfo.height);
        mediaModel.setDuration(videoFileInfo.duration);
        try {
            strLJIILLIIL = FileMetaInfoQueryManager.LJIILLIIL(15, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.med6.ivi", "gvitybpat", "java/lang/Exception", ProfileManager.VERSION);
        }
        mediaModel.setMimeType(strLJIILLIIL);
        return mediaModel;
    }

    @Override // com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService
    public final boolean isVideoLengthOrTypeSupportedAndShowErrToast(String videoPath, boolean z) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return isVideoLengthOrTypeSupportedAndShowErrToast(videoPath, z, null);
    }

    @Override // com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService
    public final boolean isVideoLengthOrTypeSupportedAndShowErrToast(String videoPath, boolean z, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        MediaModel mediaModelLIZIZ = LIZIZ(videoPath);
        if (mediaModelLIZIZ == null) {
            return false;
        }
        return LIZ(this, mediaModelLIZIZ, 0, function1, 12);
    }

    @Override // com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService
    public final void isVideoLengthOrTypeSupportedAndShowErrToast(String videoPath, boolean z, int i, Function0<Unit> onSucess) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(onSucess, "onSucess");
        MediaModel mediaModelLIZIZ = LIZIZ(videoPath);
        if (mediaModelLIZIZ != null) {
            String str = ShortVideoConfig.LJJIIZI;
            int i2 = (int) 0;
            if (i <= 0) {
                i = 600000;
            }
            C2268221DjV.LIZ().LJJLIIIIJ().LJIIJ(this.LIZ, mediaModelLIZIZ, i2, i, new ALambdaS485S0200000_12(onSucess, (Function0<Unit>) null, (Function1<? super List<FastShareTarget>, Unit>) 154));
        }
    }

    public static boolean LIZ(IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl, MediaModel mediaModel, int i, Function1 function1, int i2) {
        long j;
        int i3 = i;
        boolean zBooleanValue = false;
        if ((i2 & 4) != 0) {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            j = 1000;
        } else {
            j = 0;
        }
        iVideoLegalCheckerAndToastServiceImpl.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        String str = ShortVideoConfig.LJJIIZI;
        int i4 = (int) 0;
        if (i3 <= 0) {
            i3 = 600000;
        }
        C2268221DjV.LIZ().LJJLIIIIJ().LJIIJ(iVideoLegalCheckerAndToastServiceImpl.LIZ, mediaModel, i4, i3, new ALambdaS485S0200000_12(taskCompletionSource, (TaskCompletionSource<Boolean>) function1, (Function1<? super Integer, Unit>) 153));
        try {
            taskCompletionSource.getTask().waitForCompletion(j, TimeUnit.MILLISECONDS);
            Boolean bool = (Boolean) taskCompletionSource.getTask().getResult();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
                return zBooleanValue;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.med6.ivi", "isonevilegbmedmod", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService
    public final boolean isVideoLengthOrTypeSupportedAndShowErrToast(String videoPath, boolean z, int i, int i2, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        MediaModel mediaModelLIZIZ = LIZIZ(videoPath);
        if (mediaModelLIZIZ != null) {
            return LIZ(this, mediaModelLIZIZ, i, function1, 8);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mediachoose.IVideoLegalCheckerAndToastService
    public final void isVideoLengthOrTypeSupportedAndShowErrToast(final String videoPath, boolean z, final int i, final int i2, final Function3<? super String, ? super Long, ? super Boolean, Unit> onSuccess, final Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Task.callInBackground(new Callable() { // from class: X.0K3Y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    MediaModel mediaModelLIZIZ = this.a.LIZIZ(videoPath);
                    IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl = this.a;
                    int i3 = i2;
                    int i4 = i;
                    final Function4<String, Long, Integer, String, Unit> function4 = onError;
                    Function3<String, Long, Boolean, Unit> function3 = onSuccess;
                    if (mediaModelLIZIZ == null) {
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl$isVideoLengthOrTypeSupportedAndShowErrToast$4$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                function4.invoke("", 0L, -9, "path is null");
                                return Unit.INSTANCE;
                            }
                        };
                        iVideoLegalCheckerAndToastServiceImpl.getClass();
                        Task.call(new ACallableS392S0100000_4(function0, 25), Task.UI_THREAD_EXECUTOR);
                    } else {
                        C2268221DjV.LIZ().LJJLIIIIJ().LJIIJ(iVideoLegalCheckerAndToastServiceImpl.LIZ, mediaModelLIZIZ, i3, i4, new ALambdaS90S0400000_12(iVideoLegalCheckerAndToastServiceImpl, (IVideoLegalCheckerAndToastServiceImpl) function3, (Function3<? super String, ? super Long, ? super Boolean, Unit>) mediaModelLIZIZ, (MediaModel) function4, (Function4<? super String, ? super Long, ? super Integer, ? super String, Unit>) 7));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.med6.IVideoLegalCheckerAndToastServiceImpl$isVideoLengthOrTypeSupportedAndShowErrToast$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl2 = this.a;
                    final Function4<String, Long, Integer, String, Unit> function42 = onError;
                    Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl$isVideoLengthOrTypeSupportedAndShowErrToast$4$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            Function4<String, Long, Integer, String, Unit> function43 = function42;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            function43.invoke("", 0L, -20000, message);
                            return Unit.INSTANCE;
                        }
                    };
                    iVideoLegalCheckerAndToastServiceImpl2.getClass();
                    Task.call(new ACallableS392S0100000_4(function02, 25), Task.UI_THREAD_EXECUTOR);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
