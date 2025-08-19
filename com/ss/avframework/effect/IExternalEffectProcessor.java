package com.ss.avframework.effect;

import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IExternalEffectProcessor {

    public interface IProcessorForFilterManager {

        /* renamed from: com.ss.avframework.effect.IExternalEffectProcessor$IProcessorForFilterManager$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static int $default$effectAudioProcessData(IProcessorForFilterManager iProcessorForFilterManager, Buffer buffer, int i, int i2, int i3, Buffer buffer2) {
                return 0;
            }

            public static Object $default$getEffectWrapperObj(IProcessorForFilterManager iProcessorForFilterManager) {
                return null;
            }
        }

        int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

        int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

        int destroyEffectAudioHandler();

        int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2);

        int effectAudioProcessData(ByteBuffer byteBuffer, int i, int i2, int i3);

        int effectAudioSetPlaybackDeviceType(int i);

        int enableFindContour(boolean z, String str);

        IFilterManager.ContourDataCallBack getContourDataCallBack();

        String getEffectVersion();

        Object getEffectWrapperObj();

        boolean isAudioRecognizeAvailable();

        boolean isEnableFindContour();

        String name();

        int pauseEffect();

        VideoFrame.IExtraData postExtraDataProcess(int i, long j, int i2, int i3, VideoFrame.IExtraData iExtraData, long j2);

        int process(VideoFrame videoFrame, int i, int i2, int i3, RoiInfo roiInfo, boolean z, long j, FilterVideoBufferPool.Recycle recycle);

        int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j);

        int resumeEffect();

        int sendEffectMsg(int i, int i2, int i3, String str);

        int setAudioEffectConfig(String str);

        void setContourDataCallBack(IFilterManager.ContourDataCallBack contourDataCallBack);

        void setContourInfoIndex(String str);

        void setEffectLogLevel(int i);

        void setEnableAlgorithmSyncer(boolean z);

        void setEnableThreeBuffer(boolean z);

        void setFindContourListener(IFilterManager.FindContourListener findContourListener);

        void setRenderCacheString(String str, String str2);

        void setRenderSinkOnlyMixWithRTC(boolean z);

        int setupEffectAudioHandler();

        int startAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3);

        int trackListProcess(VideoFrame videoFrame);
    }

    public interface IProcessorForRenderFilter {
        String getEffectVersion();

        String name();

        int process(VideoFrame videoFrame, int i, int i2, int i3, long j, boolean z);

        void setMixOutput(int i, int i2);

        void setRenderCacheString(String str, String str2);
    }
}
