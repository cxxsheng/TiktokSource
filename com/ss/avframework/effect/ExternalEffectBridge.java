package com.ss.avframework.effect;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class ExternalEffectBridge implements IVideoEffectProcessor {
    public String TAG = "ExternalEffectBridge";
    public int mCallEffectErrorCount;
    public int mNullEffectErrorCount;

    public static native long nativeCreateAudioResample();

    public static native long nativeCreateEffectAudioPlayerFactory(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2, boolean z);

    public static native long nativeGetGLContextMutex();

    public static native void nativeReleaseAudioResample(long j);

    public static native void nativeReleaseEffectAudioPlayerFactory(long j);

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void configEffect(int i, int i2, String str, String str2, boolean z, boolean z2, String str3) {
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public AudioDeviceModule.AudioRenderSink getEffectAudioRender() {
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public synchronized void release() {
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setAlgorithmAB(boolean z) {
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setAssetManager(AssetManager assetManager) {
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setEffectMsgListener(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setResourceFinder(Object obj) {
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public boolean valid() {
        return true;
    }

    public static class ExternalEffectBridgeFilterManager extends ExternalEffectBridge {
        public AudioDeviceModule.AudioRenderSink mAudioRenderSink;
        public SharedNativeObject mAudioResampleNativeObject;
        public SharedNativeObject mEffectAudioPlayerNativeObject;
        public boolean mEnableAlgorithmSyncer;
        public boolean mEnableThreeBuffer;
        public IExternalEffectProcessor.IProcessorForFilterManager mFilter;
        public SharedNativeObject mGlContextMutexNativeObject;

        @Override // com.ss.avframework.effect.ExternalEffectBridge, com.ss.avframework.effect.IVideoEffectProcessor
        public AudioDeviceModule.AudioRenderSink getEffectAudioRender() {
            return this.mAudioRenderSink;
        }

        public long getGLContextMutex() {
            return ExternalEffectBridge.nativeGetGLContextMutex();
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public String getEffectVersion() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                return "";
            }
            return iProcessorForFilterManager.getEffectVersion();
        }

        public Object getEffectWrapper() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager != null) {
                return iProcessorForFilterManager.getEffectWrapperObj();
            }
            return null;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int destroyEffectAudioHandler() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.destroyEffectAudioHandler();
        }

        public IFilterManager.ContourDataCallBack getContourDataCallBack() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return null;
            }
            return iProcessorForFilterManager.getContourDataCallBack();
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public boolean isAudioRecognizeAvailable() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return false;
            }
            return iProcessorForFilterManager.isAudioRecognizeAvailable();
        }

        public boolean isEnableFindContour() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return false;
            }
            return iProcessorForFilterManager.isEnableFindContour();
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int pauseEffect() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.pauseEffect();
        }

        @Override // com.ss.avframework.effect.ExternalEffectBridge, com.ss.avframework.effect.IVideoEffectProcessor
        public synchronized void release() {
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.mAudioRenderSink;
            if (audioRenderSink != null) {
                audioRenderSink.setQuirks(0L);
                this.mAudioRenderSink.setAudioTrack(null);
                this.mAudioRenderSink.release();
                this.mAudioRenderSink = null;
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int resumeEffect() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.resumeEffect();
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int setupEffectAudioHandler() {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.setupEffectAudioHandler();
        }

        public ExternalEffectBridgeFilterManager(AudioDeviceModule audioDeviceModule) {
            AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2 = audioDeviceModule.createRenderSinkV2();
            this.mAudioRenderSink = audioRenderSinkCreateRenderSinkV2;
            audioRenderSinkCreateRenderSinkV2.setQuirks(0L);
        }

        public void setContourDataCallBack(IFilterManager.ContourDataCallBack contourDataCallBack) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForFilterManager.setContourDataCallBack(contourDataCallBack);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setContourInfoIndex(String str) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForFilterManager.setContourInfoIndex(str);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEffectLogLevel(int i) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                return;
            }
            iProcessorForFilterManager.setEffectLogLevel(i);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEnableAlgorithmSyncer(boolean z) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mEnableAlgorithmSyncer = z;
            } else {
                iProcessorForFilterManager.setEnableAlgorithmSyncer(z);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEnableThreeBuffer(boolean z) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mEnableThreeBuffer = z;
            } else {
                iProcessorForFilterManager.setEnableThreeBuffer(z);
            }
        }

        public void setFindContourListener(IFilterManager.FindContourListener findContourListener) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForFilterManager.setFindContourListener(findContourListener);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int effectAudioSetPlaybackDeviceType(int i) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.effectAudioSetPlaybackDeviceType(i);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int setAudioEffectConfig(String str) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return 0;
            }
            return iProcessorForFilterManager.setAudioEffectConfig(str);
        }

        public void setRenderSinkOnlyMixWithRTC(boolean z) {
            if (this.mFilter != null) {
                this.mNullEffectErrorCount++;
                return;
            }
            throw new NullPointerException("setRenderSinkOnlyMixWithRTC");
        }

        public int trackListProcess(VideoFrame videoFrame) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.trackListProcess(videoFrame);
        }

        public void setIProcessorForFilterManager(IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager) {
            this.mFilter = iProcessorForFilterManager;
            if (iProcessorForFilterManager != null) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Using External Effect info ");
                sb.append(this.mFilter.name());
                sb.append(" ");
                sb.append(this.mFilter.getEffectVersion());
                AVLog.iow(str, StringBuilderCache.release(sb));
                setEnableThreeBuffer(this.mEnableThreeBuffer);
                setEnableAlgorithmSyncer(this.mEnableAlgorithmSyncer);
                return;
            }
            this.mNullEffectErrorCount++;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setRenderCacheString(String str, String str2) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForFilterManager.setRenderCacheString(str, str2);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int enableFindContour(boolean z, String str) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.enableFindContour(z, str);
        }

        public void releaseSharedNativeObject(int i, Handler handler) {
            if (i == 0) {
                if (this.mEffectAudioPlayerNativeObject != null) {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            long nativeObject = ExternalEffectBridgeFilterManager.this.mEffectAudioPlayerNativeObject.getNativeObject();
                            ExternalEffectBridgeFilterManager.this.mEffectAudioPlayerNativeObject = null;
                            ExternalEffectBridge.nativeReleaseEffectAudioPlayerFactory(nativeObject);
                        }
                    });
                }
            } else if (i == 1) {
                if (this.mAudioResampleNativeObject != null) {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            long nativeObject = ExternalEffectBridgeFilterManager.this.mAudioResampleNativeObject.getNativeObject();
                            ExternalEffectBridgeFilterManager.this.mAudioResampleNativeObject = null;
                            ExternalEffectBridge.nativeReleaseAudioResample(nativeObject);
                        }
                    });
                }
            } else if (i == 2 && this.mGlContextMutexNativeObject != null) {
                ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ExternalEffectBridgeFilterManager.this.mGlContextMutexNativeObject = null;
                    }
                });
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.composerAppendNodesWithTags(strArr, i, strArr2);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.composerSetNodesWithTags(strArr, i, strArr2);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int sendEffectMsg(int i, int i2, int i3, String str) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.sendEffectMsg(i, i2, i3, str);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int startAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.startAudioRecognize(byteBuffer, i, i2, i3);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.effectAudioProcessData(buffer, i, i2, i3, buffer2);
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.processStrangeVoice(buffer, i, i2, i3, j);
        }

        public IFilterManager.ISharedNativeObject createSharedNativeObject(int i, Handler handler, final AudioDeviceModule audioDeviceModule, IInputAudioStream iInputAudioStream, float f) {
            if (i == 0) {
                if (this.mEffectAudioPlayerNativeObject == null && handler != null && audioDeviceModule != null && iInputAudioStream != null) {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (ExternalEffectBridgeFilterManager.this.mAudioRenderSink == null) {
                                return;
                            }
                            TEBundle parameter = audioDeviceModule.getParameter();
                            long jNativeCreateEffectAudioPlayerFactory = ExternalEffectBridge.nativeCreateEffectAudioPlayerFactory(ExternalEffectBridgeFilterManager.this.mAudioRenderSink, parameter.getInt("adm_audio_player_sample"), parameter.getInt("adm_audio_player_channel"), audioDeviceModule.isAudioSinkStartOpt());
                            if (jNativeCreateEffectAudioPlayerFactory != 0) {
                                ExternalEffectBridgeFilterManager externalEffectBridgeFilterManager = ExternalEffectBridgeFilterManager.this;
                                externalEffectBridgeFilterManager.mEffectAudioPlayerNativeObject = new SharedNativeObject(jNativeCreateEffectAudioPlayerFactory);
                            }
                        }
                    });
                }
                return this.mEffectAudioPlayerNativeObject;
            }
            if (i == 1) {
                if (this.mAudioResampleNativeObject == null && handler != null) {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            long jNativeCreateAudioResample = ExternalEffectBridge.nativeCreateAudioResample();
                            if (jNativeCreateAudioResample != 0) {
                                ExternalEffectBridgeFilterManager externalEffectBridgeFilterManager = ExternalEffectBridgeFilterManager.this;
                                externalEffectBridgeFilterManager.mAudioResampleNativeObject = new SharedNativeObject(jNativeCreateAudioResample);
                            }
                        }
                    });
                }
                return this.mAudioResampleNativeObject;
            }
            if (i == 2) {
                if (this.mGlContextMutexNativeObject == null && handler != null) {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.effect.ExternalEffectBridge.ExternalEffectBridgeFilterManager.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            long jNativeGetGLContextMutex = ExternalEffectBridge.nativeGetGLContextMutex();
                            if (jNativeGetGLContextMutex != 0) {
                                ExternalEffectBridgeFilterManager externalEffectBridgeFilterManager = ExternalEffectBridgeFilterManager.this;
                                externalEffectBridgeFilterManager.mGlContextMutexNativeObject = new SharedNativeObject(jNativeGetGLContextMutex);
                            }
                        }
                    });
                }
                return this.mGlContextMutexNativeObject;
            }
            return null;
        }

        public VideoFrame.IExtraData postExtraDataProcess(int i, long j, int i2, int i3, VideoFrame.IExtraData iExtraData, long j2) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return null;
            }
            return iProcessorForFilterManager.postExtraDataProcess(i, j, i2, i3, iExtraData, j2);
        }

        public int process(VideoFrame videoFrame, int i, int i2, int i3, RoiInfo roiInfo, boolean z, long j, FilterVideoBufferPool.Recycle recycle) {
            IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager = this.mFilter;
            if (iProcessorForFilterManager == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForFilterManager.process(videoFrame, i, i2, i3, roiInfo, z, j, recycle);
        }
    }

    public class SharedNativeObject implements IFilterManager.ISharedNativeObject {
        public long mNativeObject;

        @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.ISharedNativeObject
        public long getNativeObject() {
            return this.mNativeObject;
        }

        public SharedNativeObject(long j) {
            this.mNativeObject = j;
        }
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public String name() {
        return this.TAG;
    }

    public static class ExternalEffectBridgeRenderFilter extends ExternalEffectBridge {
        public IExternalEffectProcessor.IProcessorForRenderFilter mRender;

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int destroyEffectAudioHandler() {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public boolean isAudioRecognizeAvailable() {
            this.mCallEffectErrorCount++;
            return false;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int pauseEffect() {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int resumeEffect() {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int setupEffectAudioHandler() {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public String getEffectVersion() {
            IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter = this.mRender;
            if (iProcessorForRenderFilter == null) {
                return "";
            }
            return iProcessorForRenderFilter.getEffectVersion();
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int effectAudioSetPlaybackDeviceType(int i) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int setAudioEffectConfig(String str) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setContourInfoIndex(String str) {
            this.mCallEffectErrorCount++;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEffectLogLevel(int i) {
            this.mCallEffectErrorCount++;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEnableAlgorithmSyncer(boolean z) {
            this.mCallEffectErrorCount++;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setEnableThreeBuffer(boolean z) {
            this.mCallEffectErrorCount++;
        }

        public void setIProcessorForRenderFilter(IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter) {
            this.mRender = iProcessorForRenderFilter;
            if (iProcessorForRenderFilter != null) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Using External Effect info ");
                sb.append(this.mRender.name());
                sb.append(" ");
                sb.append(this.mRender.getEffectVersion());
                AVLog.iow(str, StringBuilderCache.release(sb));
                return;
            }
            this.mNullEffectErrorCount++;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int enableFindContour(boolean z, String str) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        public void setMixOutput(int i, int i2) {
            IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter = this.mRender;
            if (iProcessorForRenderFilter == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForRenderFilter.setMixOutput(i, i2);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public void setRenderCacheString(String str, String str2) {
            IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter = this.mRender;
            if (iProcessorForRenderFilter == null) {
                this.mNullEffectErrorCount++;
            } else {
                iProcessorForRenderFilter.setRenderCacheString(str, str2);
            }
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int sendEffectMsg(int i, int i2, int i3, String str) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int startAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int effectAudioProcessData(Buffer buffer, int i, int i2, int i3, Buffer buffer2) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        @Override // com.ss.avframework.effect.IVideoEffectProcessor
        public int processStrangeVoice(Buffer buffer, int i, int i2, int i3, long j) {
            this.mCallEffectErrorCount++;
            return 0;
        }

        public int process(VideoFrame videoFrame, int i, int i2, int i3, long j, boolean z) {
            IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter = this.mRender;
            if (iProcessorForRenderFilter == null) {
                this.mNullEffectErrorCount++;
                return -1;
            }
            return iProcessorForRenderFilter.process(videoFrame, i, i2, i3, j, z);
        }
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int getFaceCount() {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public String getFrameCostStatistics() {
        this.mCallEffectErrorCount++;
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void releaseContetDetector() {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int resetFrameCostStatistics() {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int startEffectAudio() {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int stopEffectAudio() {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public long createEffectTrack() {
        this.mCallEffectErrorCount++;
        return 0L;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public long getEffectNativeHandler() {
        this.mCallEffectErrorCount++;
        return 0L;
    }

    public String getErrorCount() {
        return String.format("[%d, %d]", Integer.valueOf(this.mNullEffectErrorCount), Integer.valueOf(this.mCallEffectErrorCount));
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int destroyEffectTrack(long j) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public boolean detectFaceFromBitMap(Bitmap bitmap) {
        this.mCallEffectErrorCount++;
        return false;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int enableMockFace(boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public ByteBuffer getContourInfo(EffectWrapper.AlgorithmResult algorithmResult) {
        this.mCallEffectErrorCount++;
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public String getEffectABInfo(String str) {
        this.mCallEffectErrorCount++;
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public EffectImageInfo getEffectCapturedImagewithKey(String str) {
        this.mCallEffectErrorCount++;
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public String getEventTrackingData(int i) {
        this.mCallEffectErrorCount++;
        return null;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public float getFilterIntensity(String str) {
        this.mCallEffectErrorCount++;
        return 0.0f;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void insertEffectLicense(String str) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int notifyKeyboardHide(boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int resetEventTrackingData(int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setAudioRecognizeDict(Map<String, String[]> map) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffect(String str) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setEffectInfoChangeListener(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffectLicense(String str) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setExpressionDetectListener(IVideoEffectProcessor.ExpressionDetectListener expressionDetectListener) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setFaceAttribute(boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setFaceDetectListener(IVideoEffectProcessor.FaceDetectListener faceDetectListener) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setMicrophoneDetectListener(IVideoEffectProcessor.MicrophoneDetectListener microphoneDetectListener) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setMusicNodeFilePath(String str) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setSendContourInfoType(int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int startEffectTrack(long j) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerAppendNodes(String[] strArr, int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerReloadNodes(String[] strArr, int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerRemoveNodes(String[] strArr, int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerSetMode(int i, int i2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerSetNodes(String[] strArr, int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processDoubleClickEvent(float f, float f2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processLongPressEvent(float f, float f2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processRotationEvent(float f, float f2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processScaleEvent(float f, float f2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processTouchEvent(float f, float f2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setCustomEffect(String str, String str2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setCustomEffectBitmap(String str, Bitmap bitmap) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setCustomEffectOrientation(String str, int i) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffectABInfo(JSONObject jSONObject, String str) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setRenderCacheInt(String str, int i) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int stopEffectTrack(long j, boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffect(String str, boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setFilter(String str, float f) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerCheckNodeExclusion(String str, String str2, int[] iArr) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerUpdateNode(String str, String str2, float f) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processTouchDownEvent(float f, float f2, int i) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processTouchUpEvent(float f, float f2, int i) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setBeautify(String str, float f, float f2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setFilter(String str, float f, boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setReshape(String str, float f, float f2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerExclusionCompare(String str, String str2, String str3, int[] iArr) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void setDoubleViewRect(double d, double d2, double d3, double d4) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffectTrackOutputTexture(long j, int i, int i2, int i3) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setInputText(String str, int i, int i2, String str2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int updateEffectTrackStickerIntensity(long j, String str, String str2, float f) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setBeautify(String str, float f, float f2, float f3) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setEffectTrackStickerPaths(long j, String[] strArr, int[] iArr, int i, String str) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setFilter(String str, String str2, float f, float f2, float f3) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int setFilter(String str, String str2, float f, float f2, float f3, boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        this.mCallEffectErrorCount++;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int process(int i, int i2, int i3, int i4, int i5, long j, boolean z) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int process(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, long j, boolean z, long j2) {
        this.mCallEffectErrorCount++;
        return 0;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor
    public int processV2(int i, int i2, int i3, int i4, int i5, RoiInfo roiInfo, long[] jArr, boolean z, long j) {
        this.mCallEffectErrorCount++;
        return 0;
    }
}
