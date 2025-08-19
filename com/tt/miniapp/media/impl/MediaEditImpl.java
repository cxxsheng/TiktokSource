package com.tt.miniapp.media.impl;

import android.media.MediaMetadataRetriever;
import android.util.Size;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditor;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditorListener;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.media.base.MediaEditListener;
import com.tt.miniapp.media.base.MediaEditParams;
import com.tt.miniapp.media.base.MediaEditor;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes30.dex */
public class MediaEditImpl implements MediaEditor {
    public SparseArray<BdpVideoEditor> mRunningEditors = new SparseArray<>();
    public String mWorkSpace;

    public static class TaskIDCreator {
        public static AtomicInteger sID = new AtomicInteger(0);

        public static int createTaskId() {
            return sID.getAndIncrement();
        }
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public int getCurTaskNum() {
        return this.mRunningEditors.size();
    }

    public MediaEditImpl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        sb.append(File.separator);
        sb.append("VideoEdit");
        this.mWorkSpace = StringBuilderCache.release(sb);
        File file = new File(this.mWorkSpace);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    private int getMediaDuration(String str) throws IllegalArgumentException {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.med.im.med53", "gmeddu", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MediaEditImpl", "", e);
            return 0;
        }
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public boolean cancel(int i) {
        BdpVideoEditor bdpVideoEditor = this.mRunningEditors.get(i);
        if (bdpVideoEditor == null) {
            return false;
        }
        bdpVideoEditor.cancel();
        bdpVideoEditor.destroy();
        this.mRunningEditors.remove(i);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel task: ");
            sb.append(i);
            sb.append(" success");
            BdpLogger.d("MediaEditImpl", StringBuilderCache.release(sb));
        }
        return true;
    }

    @Override // com.tt.miniapp.media.base.MediaEditor
    public int edit(MediaEditParams mediaEditParams, final MediaEditListener mediaEditListener) {
        char c;
        final BdpVideoEditor videoEditor = ((BdpVideoService) BdpManager.getInst().getService(BdpVideoService.class)).getVideoEditor(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), this.mWorkSpace);
        if (videoEditor == null) {
            if (mediaEditListener != null) {
                mediaEditListener.onFail(-1000, "getVideoEditor fail");
            }
            return -1000;
        }
        final int iCreateTaskId = TaskIDCreator.createTaskId();
        int size = mediaEditParams.getVideoList().size();
        if (size == 0) {
            if (mediaEditListener != null) {
                mediaEditListener.onFail(-1001, "invalid params,videoPath can not be empty");
            }
            return -1001;
        }
        String[] strArr = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        float[] fArr = new float[size];
        int i = size - 1;
        String[] strArr2 = new String[i];
        for (int i2 = 0; i2 < size; i2++) {
            MediaEditParams.VideoElement videoElement = mediaEditParams.getVideoList().get(i2);
            String str = videoElement.path;
            strArr[i2] = str;
            iArr[i2] = videoElement.startTime;
            iArr2[i2] = videoElement.endTime;
            fArr[i2] = videoElement.speed;
            if (iArr[i2] < 0) {
                iArr[i2] = 0;
            }
            if (iArr2[i2] == -1) {
                iArr2[i2] = getMediaDuration(str);
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoElement: ");
                sb.append(videoElement.toString());
                BdpLogger.d("MediaEditImpl", StringBuilderCache.release(sb));
            }
            if (i2 < i) {
                if (i2 < mediaEditParams.getTransitionList().size()) {
                    strArr2[i2] = mediaEditParams.getTransitionList().get(i2);
                } else {
                    strArr2[i2] = "";
                }
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Transition: ");
                    sb2.append(strArr2[i2]);
                    BdpLogger.d("MediaEditImpl", StringBuilderCache.release(sb2));
                }
            }
        }
        int iInit = videoEditor.init(strArr, iArr, iArr2, strArr2, fArr);
        if (iInit != 0) {
            if (mediaEditListener != null) {
                mediaEditListener.onFail(iInit, "VideoEditor init fail,maybe params invalid,please check");
                return -1001;
            }
            return -1001;
        }
        for (MediaEditParams.AudioElement audioElement : mediaEditParams.getAudioList()) {
            if (audioElement.startTime < 0) {
                audioElement.startTime = 0;
            }
            if (audioElement.endTime == -1) {
                audioElement.endTime = getMediaDuration(audioElement.path);
            }
            if (audioElement.seqInTime < 0) {
                c = 0;
                audioElement.seqInTime = 0;
            } else {
                c = 0;
            }
            if (audioElement.seqOutTime == -1) {
                audioElement.seqOutTime = getMediaDuration(strArr[c]);
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AudioElement: ");
                sb3.append(audioElement);
                BdpLogger.d("MediaEditImpl", StringBuilderCache.release(sb3));
            }
            videoEditor.addAudioTrack(audioElement.path, audioElement.startTime, audioElement.endTime, audioElement.seqInTime, audioElement.seqOutTime);
        }
        videoEditor.prepare();
        Size outputSize = mediaEditParams.getOutputSize();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String outputPath = mediaEditParams.getOutputPath();
        if (!videoEditor.compile(outputPath, outputSize, new BdpVideoEditorListener() { // from class: com.tt.miniapp.media.impl.MediaEditImpl.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditorListener
            public void onCompileDone() {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                MediaEditListener mediaEditListener2 = mediaEditListener;
                if (mediaEditListener2 != null) {
                    mediaEditListener2.onSuccess(outputPath, jCurrentTimeMillis2);
                }
                videoEditor.destroy();
                MediaEditImpl.this.mRunningEditors.remove(iCreateTaskId);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditorListener
            public void onProgress(float f) {
                MediaEditListener mediaEditListener2 = mediaEditListener;
                if (mediaEditListener2 != null) {
                    mediaEditListener2.onProgress(f);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoEditorListener
            public void onCompileError(int i3, int i4, float f, String str2) {
                MediaEditListener mediaEditListener2 = mediaEditListener;
                if (mediaEditListener2 != null) {
                    mediaEditListener2.onFail(i3, str2);
                }
                videoEditor.destroy();
                MediaEditImpl.this.mRunningEditors.remove(iCreateTaskId);
            }
        })) {
            if (mediaEditListener != null) {
                mediaEditListener.onFail(-1004, "VideoEditor compile return fail");
            }
            return -1004;
        }
        this.mRunningEditors.put(iCreateTaskId, videoEditor);
        return iCreateTaskId;
    }
}
