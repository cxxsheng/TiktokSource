package com.ss.android.ugc.aweme.services;

import O.O;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C423330Gc4;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class SDKServiceImpl implements ISDKService {
    private final boolean retrieveMediaMetadata(SplitParams splitParams) {
        if (FileUtils.LIZJ(splitParams.getTargetAudioFile()) && FileUtils.LIZJ(splitParams.getTargetVideoFile())) {
            C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
            new StringBuilder();
            C1G59.LIZJ(c423330Gc4, O.C(splitParams.getTargetAudioFile(), " and ", splitParams.getTargetVideoFile(), " is exists"));
            try {
                int[] iArrLJIIZILJ = FileMetaInfoQueryManager.LJIIZILJ(19, splitParams.getTargetVideoFile());
                splitParams.getCallback().onSuccess(iArrLJIIZILJ[0], iArrLJIIZILJ[1]);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.sdk1", "ret3medmet4", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C423330Gc4.LIZIZ, e);
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(splitParams.getTargetAudioFile()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(splitParams.getTargetVideoFile()));
                    return false;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.sdk1", "ret3medmet4", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C423330Gc4.LIZIZ, e2);
                }
            }
        }
        return false;
    }

    private final int extractAudio(VEUtils.VEVideoFileInfo vEVideoFileInfo, SplitParams splitParams) {
        long[] jArr = new long[1];
        float[] fArr = new float[1];
        String[] strArr = {splitParams.getVideoPath()};
        long j = 0;
        long[] jArr2 = {0};
        if (vEVideoFileInfo != null) {
            j = vEVideoFileInfo.duration;
        }
        jArr[0] = j;
        fArr[0] = 1.0f;
        return VEUtils.detachAudioFromVideos(splitParams.getTargetAudioFile(), strArr, jArr2, jArr, jArr2[0], jArr[0], fArr, 1, 128000, 44100);
    }

    @Override // com.ss.android.ugc.aweme.services.ISDKService
    public void split(final SplitParams splitParams, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(splitParams, "splitParams");
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplitParams ");
        sb.append(splitParams);
        C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb));
        if (retrieveMediaMetadata(splitParams)) {
            return;
        }
        if (z) {
            try {
                C2268221DjV.LIZ().LJJJJLL().initVESDK();
            } catch (VEException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.sdk1", "spl", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VEEditor compile failed, ret = ");
                sb2.append(e.getRetCd());
                sb2.append(", e: ");
                sb2.append(e.getMsgDes());
                String strRelease = StringBuilderCache.release(sb2);
                splitParams.getCallback().onFail(String.valueOf(e.getRetCd()), strRelease);
                C1G59.LJI(C1339120kqJ.LIZIZ, strRelease);
                return;
            }
        }
        final VEEditor vEEditor = new VEEditor(splitParams.getWorkspace());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PublishOpt SDKServiceImpl split editor init path=");
        sb3.append(splitParams.getVideoPath());
        C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb3));
        int i3 = 0;
        int iInit = vEEditor.init(new String[]{splitParams.getVideoPath()}, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
        if (iInit != 0) {
            ISDKService.SplitCallback callback = splitParams.getCallback();
            String strValueOf = String.valueOf(iInit);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VEEditor init Error :");
            sb4.append(iInit);
            callback.onFail(strValueOf, StringBuilderCache.release(sb4));
        }
        int iPrepare = vEEditor.prepare();
        if (iPrepare != 0) {
            ISDKService.SplitCallback callback2 = splitParams.getCallback();
            String strValueOf2 = String.valueOf(iPrepare);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("VEEditor prepare Error :");
            sb5.append(iPrepare);
            callback2.onFail(strValueOf2, StringBuilderCache.release(sb5));
        }
        int duration = vEEditor.getDuration();
        if (duration < splitParams.getMinDuration()) {
            ISDKService.SplitCallback callback3 = splitParams.getCallback();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("video duration is too short. duration=");
            sb6.append(duration);
            sb6.append(", minDuration=");
            sb6.append(splitParams.getMinDuration());
            callback3.onFail("-10001", StringBuilderCache.release(sb6));
        }
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(splitParams.getVideoPath());
        final Ref.IntRef intRef = new Ref.IntRef();
        if (videoFileInfo == null) {
            i = 0;
        } else {
            i = videoFileInfo.width;
        }
        intRef.element = i;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (videoFileInfo == null) {
            i2 = 0;
        } else {
            i2 = videoFileInfo.height;
        }
        intRef2.element = i2;
        String targetAudioFile = splitParams.getTargetAudioFile();
        if (!splitParams.getUseSplitVideo()) {
            FileUtils.LJFF(splitParams.getVideoPath(), splitParams.getTargetVideoFile());
            splitParams.getCallback().onSuccess(intRef.element, intRef2.element);
            return;
        }
        String targetVideoFile = splitParams.getTargetVideoFile();
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setVideoRes(intRef.element, intRef2.element);
        if (videoFileInfo != null) {
            i3 = videoFileInfo.fps;
        }
        builder.setFps(i3);
        vEEditor.compile(targetVideoFile, targetAudioFile, builder.build(), new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.services.SDKServiceImpl.split.1
            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public void onCompileProgress(float f) {
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public void onCompileDone() {
                splitParams.getCallback().onSuccess(intRef.element, intRef2.element);
                vEEditor.destroy();
            }

            @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
            public void onCompileError(int i4, int i5, float f, String str) {
                ISDKService.SplitCallback callback4 = splitParams.getCallback();
                String strValueOf3 = String.valueOf(i4);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("editor.compile is error. error =");
                sb7.append(i4);
                sb7.append(", ext=");
                sb7.append(i5);
                sb7.append(", f=");
                sb7.append(f);
                sb7.append(", msg=");
                sb7.append(str);
                callback4.onFail(strValueOf3, StringBuilderCache.release(sb7));
                vEEditor.destroy();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.ISDKService
    public void splitForDuet(SplitParams splitParams, boolean z) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(splitParams, "splitParams");
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        C1G59.LIZJ(c423330Gc4, "SplitParams " + splitParams);
        if (retrieveMediaMetadata(splitParams)) {
            return;
        }
        if (z) {
            try {
                C2268221DjV.LIZ().LJJJJLL().initVESDK();
            } catch (VEException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.sdk1", "splfodue", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                String str = "VEEditor compile failed, ret = " + e.getRetCd() + ", e: " + e.getMsgDes();
                splitParams.getCallback().onFail(String.valueOf(e.getRetCd()), str);
                C1G59.LJI(C1339120kqJ.LIZIZ, str);
                return;
            }
        }
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(splitParams.getVideoPath());
        int i2 = 0;
        if (videoFileInfo != null) {
            i = videoFileInfo.width;
            i2 = videoFileInfo.height;
        } else {
            i = 0;
        }
        if (!splitParams.getUseSplitVideo()) {
            FileUtils.LJFF(splitParams.getVideoPath(), splitParams.getTargetVideoFile());
            splitParams.getCallback().onSuccess(i, i2);
            return;
        }
        C1G59.LIZJ(c423330Gc4, "splitParams.targetAudioFile is exists " + FileUtils.LIZJ(splitParams.getTargetAudioFile()));
        C1G59.LIZJ(c423330Gc4, "splitParams.targetVideoFile is exists " + FileUtils.LIZJ(splitParams.getTargetVideoFile()));
        int iExtractVideo = VEUtils.extractVideo(splitParams.getVideoPath(), splitParams.getTargetVideoFile());
        int iExtractAudio = extractAudio(videoFileInfo, splitParams);
        C1G59.LIZJ(c423330Gc4, "detachAudioFromVideos " + iExtractAudio);
        if (iExtractVideo == 0 && iExtractAudio == 0) {
            splitParams.getCallback().onSuccess(i, i2);
            return;
        }
        splitParams.getCallback().onFail("extractVideo=" + iExtractVideo + ", detachAudioFromVideos=" + iExtractAudio, "extractVideo or detachAudioFromVideos is fail.extractVideo=" + iExtractVideo + ", detachAudioFromVideos=" + iExtractAudio);
    }
}
