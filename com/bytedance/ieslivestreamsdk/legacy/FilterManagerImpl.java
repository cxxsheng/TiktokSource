package com.bytedance.ieslivestreamsdk.legacy;

import X.C627050Obs;
import X.C627110Oby;
import X.InterfaceC627350OcM;
import X.InterfaceC631580OjB;
import android.graphics.Bitmap;
import android.os.Handler;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.EffectImageInfo;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.AudioFrameAvailableSink;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.BmfFilterManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IEffectTrack;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class FilterManagerImpl implements IFilterManager {
    public AudioDeviceModule.AudioRenderSink audioDrivePictureSink;
    public final LiveCore liveCore;
    public final C627110Oby pipelineManager;
    public final boolean useLiveCore;

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public final /* synthetic */ void setVideoAnalysisObserver(VideoAnalysisCallback videoAnalysisCallback) {
        IFilterManager.CC.$default$setVideoAnalysisObserver(this, videoAnalysisCallback);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public final /* synthetic */ void setVideoAnalysisSitiCycle(int i) {
        IFilterManager.CC.$default$setVideoAnalysisSitiCycle(this, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public final /* synthetic */ void setVideoAnalysisSitiMaxFrameArea(int i) {
        IFilterManager.CC.$default$setVideoAnalysisSitiMaxFrameArea(this, i);
    }

    private final IFilterManager getFilterManager() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getVideoFilterMgr();
        }
        return null;
    }

    private final AudioDeviceModule getAdm() {
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null) {
            return null;
        }
        return c627050Obs.a;
    }

    private final IAudioFilterManager getIAudioFilterManager() {
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null) {
            return null;
        }
        return c627050Obs.g;
    }

    private final InterfaceC631580OjB getKaraokFilterForAudioEffect() {
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null) {
            return null;
        }
        return c627050Obs.g;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IEffectTrack createEffectTrack() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.createEffectTrack()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.createEffectTrack();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void destroyAudioGraphStickerContext() {
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.destroyAudioGraphStickerContext()");
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.destroyAudioGraphStickerContext();
                return;
            }
            return;
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect == null) {
            return;
        }
        karaokFilterForAudioEffect.stopAudioDrivePicture();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public BmfFilterManager getBmfFilterManager() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getBmfFilterManager()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.getBmfFilterManager();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IFilterManager.ContourDataCallBack getContourDataCallBack() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getContourDataCallBack()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.getContourDataCallBack();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public long getEffectAudioQuirk() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getEffectAudioQuirk()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return 0L;
        }
        return filterManager.getEffectAudioQuirk();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public float getEffectAudioVolume() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getEffectAudioVolume()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return 0.0f;
        }
        return filterManager.getEffectAudioVolume();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public long getEffectNativeHandler() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getEffectNativeHandler()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return 0L;
        }
        return filterManager.getEffectNativeHandler();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getEffectVersion() {
        IFilterManager filterManager;
        String effectVersion;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getEffectVersion()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (effectVersion = filterManager.getEffectVersion()) == null) {
            return "";
        }
        return effectVersion;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int getFaceCount() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getFaceCount()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.getFaceCount();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getFrameCostStatistics() {
        IFilterManager filterManager;
        String frameCostStatistics;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getFrameCostStatistics()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (frameCostStatistics = filterManager.getFrameCostStatistics()) == null) {
            return "";
        }
        return frameCostStatistics;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getVersion() {
        IFilterManager filterManager;
        String version;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getVersion()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (version = filterManager.getVersion()) == null) {
            return "";
        }
        return version;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IVideoEffectProcessor getVideoEffectProcessor() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.getVideoEffectProcessor()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.getVideoEffectProcessor();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isEnable() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.isEnable()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return false;
        }
        return filterManager.isEnable();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isEnableFindContour() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.isEnableFindContour()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return false;
        }
        return filterManager.isEnableFindContour();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isValid() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.isValid()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return false;
        }
        return filterManager.isValid();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String name() {
        IFilterManager filterManager;
        String strName;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.name()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (strName = filterManager.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void releaseContetDetector() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.releaseContetDetector()");
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.releaseContetDetector();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resetFrameCostStatistics() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.resetFrameCostStatistics()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.resetFrameCostStatistics();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int startAudioRecognize() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.startAudioRecognize()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.startAudioRecognize();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int startEffectAudio() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.startEffectAudio()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.startEffectAudio();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int stopAudioRecognize() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.stopAudioRecognize()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.stopAudioRecognize();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int stopEffectAudio() {
        IFilterManager filterManager;
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.stopEffectAudio()");
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.stopEffectAudio();
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int pauseEffect() {
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.pauseEffect()");
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager == null) {
                return -1;
            }
            return filterManager.pauseEffect();
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect != null) {
            karaokFilterForAudioEffect.pauseAudioDrivePicture(true);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resumeEffect() {
        LiveStreamPrinter.INSTANCE.println("FilterManagerImpl.resumeEffect()");
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager == null) {
                return -1;
            }
            return filterManager.resumeEffect();
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect != null) {
            karaokFilterForAudioEffect.pauseAudioDrivePicture(false);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IFilterManager.ISharedNativeObject createSharedNativeObject(int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.createSharedNativeObject(type=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.createSharedNativeObject(i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean detectFaceFromBitMap(Bitmap bitmap) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.detectFaceFromBitMap(resPic=");
        sb.append(bitmap);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return false;
        }
        return filterManager.detectFaceFromBitMap(bitmap);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void enable(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.enable(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.enable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int enableMockFace(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.enableMockFace(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.enableMockFace(z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void forceOutput2DTex(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.forceOutput2DTex(force=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.forceOutput2DTex(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getABDefaultInfoFromEffect(String str) {
        IFilterManager filterManager;
        String aBDefaultInfoFromEffect;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.getABDefaultInfoFromEffect(license=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (aBDefaultInfoFromEffect = filterManager.getABDefaultInfoFromEffect(str)) == null) {
            return "";
        }
        return aBDefaultInfoFromEffect;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public EffectImageInfo getEffectCapturedImagewithKey(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.getEffectCapturedImagewithKey(key=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.getEffectCapturedImagewithKey(str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getEventTrackingData(int i) {
        IFilterManager filterManager;
        String eventTrackingData;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.getEventTrackingData(etType=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null || (eventTrackingData = filterManager.getEventTrackingData(i)) == null) {
            return "";
        }
        return eventTrackingData;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public float getFilterIntensity(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.getFilterIntensity(resPath=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return 0.0f;
        }
        return filterManager.getFilterIntensity(str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int notifyKeyboardHide(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.notifyKeyboardHide(finished=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.notifyKeyboardHide(z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void releaseSharedNativeObject(int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.releaseSharedNativeObject(type=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.releaseSharedNativeObject(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void removeEffectTrack(IEffectTrack iEffectTrack) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.removeEffectTrack(effectTrack=");
        sb.append(iEffectTrack);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.removeEffectTrack(iEffectTrack);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resetEventTrackingData(int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.resetEventTrackingData(etType=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.resetEventTrackingData(i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setAudioRecognizeDict(Map<String, String[]> map) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setAudioRecognizeDict(dict=");
        sb.append(map);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setAudioRecognizeDict(map);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourDataCallBack(IFilterManager.ContourDataCallBack contourDataCallBack) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setContourDataCallBack(callBack=");
        sb.append(contourDataCallBack);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setContourDataCallBack(contourDataCallBack);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourDataSendInterval(int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setContourDataSendInterval(interval=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setContourDataSendInterval(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourInfoIndex(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setContourInfoIndex(interactId=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setContourInfoIndex(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectAudioQuirk(long j) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffectAudioQuirk(quirk=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setEffectAudioQuirk(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectAudioVolume(float f) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffectAudioVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setEffectAudioVolume(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectInfoChangeListener(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffectInfoChangeListener(effectInfoChangeListener=");
        sb.append(iEffectInfoChangeListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setEffectInfoChangeListener(iEffectInfoChangeListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectMsgListener(IFilterManager.EffectMsgListener effectMsgListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffectMsgListener(listener=");
        sb.append(effectMsgListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setEffectMsgListener(effectMsgListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setErrorListener(IFilterManager.ErrorListener errorListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setErrorListener(listener=");
        sb.append(errorListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setErrorListener(errorListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setExpressionDetectListener(IFilterManager.ExpressionDetectListener expressionDetectListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setExpressionDetectListener(listener=");
        sb.append(expressionDetectListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setExpressionDetectListener(expressionDetectListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFaceAttribute(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFaceAttribute(needFaceAttribute=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setFaceAttribute(z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setFaceDetectListener(IFilterManager.FaceDetectListener faceDetectListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFaceDetectListener(listener=");
        sb.append(faceDetectListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setFaceDetectListener(faceDetectListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setFindContourListener(IFilterManager.FindContourListener findContourListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFindContourListener(listener=");
        sb.append(findContourListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setFindContourListener(findContourListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setIProcessorForFilterManager(IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setIProcessorForFilterManager(processor=");
        sb.append(iProcessorForFilterManager);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setIProcessorForFilterManager(iProcessorForFilterManager);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setLicenseToEffect(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setLicenseToEffect(license=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setLicenseToEffect(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setMicrophoneDetectListener(IFilterManager.MicrophoneDetectListener microphoneDetectListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setMicrophoneDetectListener(listener=");
        sb.append(microphoneDetectListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setMicrophoneDetectListener(microphoneDetectListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setMusicNodeFilePath(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setMusicNodeFilePath(filePath=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setMusicNodeFilePath(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderSinkOnlyMixWithRTC(boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setRenderSinkOnlyMixWithRTC(flag=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setRenderSinkOnlyMixWithRTC(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setSEIPayloadListener(IFilterManager.SEIPayloadListener sEIPayloadListener) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setSEIPayloadListener(listener=");
        sb.append(sEIPayloadListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setSEIPayloadListener(sEIPayloadListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setSendContourInfoType(int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setSendContourInfoType(type=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setSendContourInfoType(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateEffAudioTimestampMs(long j) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.updateEffAudioTimestampMs(timestampMs=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.updateEffAudioTimestampMs(j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setEffect(String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffect(resPath=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setEffect(str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodes(String[] strArr, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerAppendNodes(nodes=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerAppendNodes(strArr, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReloadNodes(String[] strArr, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerReloadNodes(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerReloadNodes(strArr, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerRemoveNodes(String[] strArr, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerRemoveNodes(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerRemoveNodes(strArr, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetMode(int i, int i2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerSetMode(mode=");
        sb.append(i);
        sb.append(", orderType=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerSetMode(i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodes(String[] strArr, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerSetNodes(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerSetNodes(strArr, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int enableFindContour(boolean z, String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.enableFindContour(enable=");
        sb.append(z);
        sb.append(", algorithmJson=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.enableFindContour(z, str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processDoubleClickEvent(float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processDoubleClickEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processDoubleClickEvent(f, f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processLongPressEvent(float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processLongPressEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processLongPressEvent(f, f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processRotationEvent(float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processRotationEvent(rotation=");
        sb.append(f);
        sb.append(", factor=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processRotationEvent(f, f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processScaleEvent(float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processScaleEvent(scale=");
        sb.append(f);
        sb.append(", factor=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processScaleEvent(f, f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchEvent(float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processTouchEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processTouchEvent(f, f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setABInfoToEffect(JSONObject jSONObject, String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setABInfoToEffect(json=");
        sb.append(jSONObject);
        sb.append(", license=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setABInfoToEffect(jSONObject, str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffect(String str, String str2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setCustomEffect(renderCacheKey=");
        sb.append(str);
        sb.append(", resPath=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setCustomEffect(str, str2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffectOrientation(String str, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setCustomEffectOrientation(renderCacheKey=");
        sb.append(str);
        sb.append(", rotateType=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setCustomEffectOrientation(str, i);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setEffect(String str, boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setEffect(resPath=");
        sb.append(str);
        sb.append(", forceSticker=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setEffect(str, z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(String str, float f) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFilter(resPath=");
        sb.append(str);
        sb.append(", intensity=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setFilter(str, f);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderCacheInt(String str, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setRenderCacheInt(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setRenderCacheInt(str, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderCacheString(String str, String str2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setRenderCacheString(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setRenderCacheString(str, str2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setLicenseToEffect(String str, boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setLicenseToEffect(license=");
        sb.append(str);
        sb.append(", isV2=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setLicenseToEffect(str, z);
        }
    }

    public FilterManagerImpl(LiveCore liveCore, C627110Oby pipelineManager, boolean z) {
        Intrinsics.checkNotNullParameter(pipelineManager, "pipelineManager");
        this.liveCore = liveCore;
        this.pipelineManager = pipelineManager;
        this.useLiveCore = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void SetAudioFrameAvailableSink(Handler handler, AudioFrameAvailableSink audioFrameAvailableSink, boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.SetAudioFrameAvailableSink(workHandler=");
        sb.append(handler);
        sb.append(", availableSink=");
        sb.append(audioFrameAvailableSink);
        sb.append(", enable_optimize_audio_mic_observer=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.SetAudioFrameAvailableSink(handler, audioFrameAvailableSink, z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerAppendNodesWithTags(nodes=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerAppendNodesWithTags(strArr, i, strArr2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerCheckNodeExclusion(String str, String str2, int[] iArr) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerCheckNodeExclusion(nodePath=");
        sb.append(str);
        sb.append(", nodeTag=");
        sb.append(str2);
        sb.append(", result=");
        sb.append(iArr);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerCheckNodeExclusion(str, str2, iArr);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerReloadNodesWithTags(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerReloadNodesWithTags(strArr, i, strArr2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerSetNodesWithTags(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerSetNodesWithTags(strArr, i, strArr2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerUpdateNode(String str, String str2, float f) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerUpdateNode(nodePath=");
        sb.append(str);
        sb.append(", nodeTag=");
        sb.append(str2);
        sb.append(", nodeValue=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerUpdateNode(str, str2, f);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IAudioStrangeVoice createAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.createAudioStrangeVoice(mAudioRenderSink=");
        sb.append(audioRenderSink);
        sb.append(", mSampleHz=");
        sb.append(i);
        sb.append(", mChannel=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return null;
        }
        return filterManager.createAudioStrangeVoice(audioRenderSink, i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchDownEvent(float f, float f2, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processTouchDownEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(", type=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processTouchDownEvent(f, f2, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchUpEvent(float f, float f2, int i) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processTouchUpEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(", type=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processTouchUpEvent(f, f2, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setBeautify(String str, float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setBeautify(resPath=");
        sb.append(str);
        sb.append(", fSmoothIntensity=");
        sb.append(f);
        sb.append(", fBrightIntensity=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setBeautify(str, f, f2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setReshape(String str, float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setReshape(resPath=");
        sb.append(str);
        sb.append(", eyeIntensity=");
        sb.append(f);
        sb.append(", cheekIntensity=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setReshape(str, f, f2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(String str, float f, boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFilter(resPath=");
        sb.append(str);
        sb.append(", intensity=");
        sb.append(f);
        sb.append(", useV2=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setFilter(str, f, z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setupAudioGraphStickerContext(inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutput=");
        sb.append(z3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.setupAudioGraphStickerContext(z, z2, z3);
                return;
            }
            return;
        }
        setupAudioGraphStickerContext(z, z2, z3, z3, 1.0f, 1.0f);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerExclusionCompare(String str, String str2, String str3, int[] iArr) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerExclusionCompare(newNodePath=");
        sb.append(str);
        sb.append(", oldNodePath=");
        sb.append(str2);
        sb.append(", nodeKey=");
        sb.append(str3);
        sb.append(", result=");
        sb.append(iArr);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerExclusionCompare(str, str2, str3, iArr);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerUpdateMultipleNodes(nodeNum=");
        sb.append(i);
        sb.append(", nodePaths=");
        sb.append(strArr);
        sb.append(", nodeKeys=");
        sb.append(strArr2);
        sb.append(", nodeValues=");
        sb.append(fArr);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerUpdateMultipleNodes(i, strArr, strArr2, fArr);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int sendEffectMsg(int i, int i2, int i3, String str) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.sendEffectMsg(msgType=");
        sb.append(i);
        sb.append(", arg1=");
        sb.append(i2);
        sb.append(", arg2=");
        sb.append(i3);
        sb.append(", arg3=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.sendEffectMsg(i, i2, i3, str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setBeautify(String str, float f, float f2, float f3) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setBeautify(resPath=");
        sb.append(str);
        sb.append(", fSmoothIntensity=");
        sb.append(f);
        sb.append(", fBrightIntensity=");
        sb.append(f2);
        sb.append(", fSharpIntensity=");
        sb.append(f3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setBeautify(str, f, f2, f3);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffectWithUri(String str, String str2, int i, int i2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setCustomEffectWithUri(renderCacheKey=");
        sb.append(str);
        sb.append(", uriString=");
        sb.append(str2);
        sb.append(", requireWidth=");
        sb.append(i);
        sb.append(", requireHeight=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setCustomEffectWithUri(str, str2, i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setDoubleViewRect(double d, double d2, double d3, double d4) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setDoubleViewRect(topLeftX=");
        sb.append(d);
        sb.append(", topLeftY=");
        sb.append(d2);
        sb.append(", width=");
        sb.append(d3);
        sb.append(", height=");
        sb.append(d4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.setDoubleViewRect(d, d2, d3, d4);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setInputText(String str, int i, int i2, String str2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setInputText(input_text=");
        sb.append(str);
        sb.append(", nArg1=");
        sb.append(i);
        sb.append(", nArg2=");
        sb.append(i2);
        sb.append(", cArg3=");
        sb.append(str2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setInputText(str, i, i2, str2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setupAudioGraphStickerContext(inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.setupAudioGraphStickerContext(z, z2, z3, z4);
                return;
            }
            return;
        }
        setupAudioGraphStickerContext(z, z2, z3, z4, 1.0f, 1.0f);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.updateAudioGraphStickerContext(inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.updateAudioGraphStickerContext(z, z2, z3, z4);
                return;
            }
            return;
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect == null) {
            return;
        }
        karaokFilterForAudioEffect.updateAudioDrivePicture(z, z2, z3, z4);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerReplaceNodesWithTags(oldPaths=");
        sb.append(strArr);
        sb.append(", oldPathNum=");
        sb.append(i);
        sb.append(", newPaths=");
        sb.append(strArr2);
        sb.append(", newPathNum=");
        sb.append(i2);
        sb.append(", newTags=");
        sb.append(strArr3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerReplaceNodesWithTags(strArr, i, strArr2, i2, strArr3);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processPanEvent(x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(", dx=");
        sb.append(f3);
        sb.append(", dy=");
        sb.append(f4);
        sb.append(", factor=");
        sb.append(f5);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processPanEvent(f, f2, f3, f4, f5);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(String str, String str2, float f, float f2, float f3) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFilter(leftFilterPath=");
        sb.append(str);
        sb.append(", rightFilterPath=");
        sb.append(str2);
        sb.append(", position=");
        sb.append(f);
        sb.append(", leftIntensity=");
        sb.append(f2);
        sb.append(", rightIntensity=");
        sb.append(f3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setFilter(str, str2, f, f2, f3);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.enableExpressionDetect(enableAgeDetect=");
        sb.append(z);
        sb.append(", enableGenderDetect=");
        sb.append(z2);
        sb.append(", enableEmotionDetect=");
        sb.append(z3);
        sb.append(", enableAttractivenessDetect=");
        sb.append(z4);
        sb.append(", enableHappinessDetect=");
        sb.append(z5);
        sb.append(", enableRenZhongDetect=");
        sb.append(z6);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.enableExpressionDetect(z, z2, z3, z4, z5, z6);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setupAudioGraphStickerContext(inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(", playVolume=");
        sb.append(f);
        sb.append(", publishVolume=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.setupAudioGraphStickerContext(z, z2, z3, z4, f, f2);
                return;
            }
            return;
        }
        if (this.audioDrivePictureSink == null) {
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule adm = getAdm();
            if (adm != null) {
                audioRenderSinkCreateRenderSinkV2 = adm.createRenderSinkV2();
            } else {
                audioRenderSinkCreateRenderSinkV2 = null;
            }
            this.audioDrivePictureSink = audioRenderSinkCreateRenderSinkV2;
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect != null) {
            karaokFilterForAudioEffect.initAudioDrivePicture();
        }
        InterfaceC631580OjB karaokFilterForAudioEffect2 = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect2 == null) {
            return;
        }
        karaokFilterForAudioEffect2.startAudioDrivePicture(this.audioDrivePictureSink, z, z2, z3, z4, f, f2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.updateAudioGraphStickerContext(inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(", playVolume=");
        sb.append(f);
        sb.append(", publishVolume=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            IFilterManager filterManager = getFilterManager();
            if (filterManager != null) {
                filterManager.updateAudioGraphStickerContext(z, z2, z3, z4, f, f2);
                return;
            }
            return;
        }
        InterfaceC631580OjB karaokFilterForAudioEffect = getKaraokFilterForAudioEffect();
        if (karaokFilterForAudioEffect == null) {
            return;
        }
        karaokFilterForAudioEffect.updateAudioDrivePicture(z, z2, z3, z4, f, f2);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(String str, String str2, float f, float f2, float f3, boolean z) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.setFilter(leftFilterPath=");
        sb.append(str);
        sb.append(", rightFilterPath=");
        sb.append(str2);
        sb.append(", position=");
        sb.append(f);
        sb.append(", leftIntensity=");
        sb.append(f2);
        sb.append(", rightIntensity=");
        sb.append(f3);
        sb.append(", useV2=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.setFilter(str, str2, f, f2, f3, z);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerAppendNodesWithTags(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(", inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerAppendNodesWithTags(strArr, i, strArr2, z, z2, z3, z4);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerSetNodesWithTags(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(", inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerSetNodesWithTags(strArr, i, strArr2, z, z2, z3, z4);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.processTouchEventWithTouchType(pointerId=");
        sb.append(j);
        sb.append(", x=");
        sb.append(f);
        sb.append(", y=");
        sb.append(f2);
        sb.append(", force=");
        sb.append(f3);
        sb.append(", majorRadius=");
        sb.append(f4);
        sb.append(", evt=");
        sb.append(i);
        sb.append(", pointerCount=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (filterManager = getFilterManager()) != null) {
            filterManager.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        IFilterManager filterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterManagerImpl.composerAppendNodesWithTags(nodePaths=");
        sb.append(strArr);
        sb.append(", nodeNum=");
        sb.append(i);
        sb.append(", tags=");
        sb.append(strArr2);
        sb.append(", inMic=");
        sb.append(z);
        sb.append(", inMusic=");
        sb.append(z2);
        sb.append(", useOutPlay=");
        sb.append(z3);
        sb.append(", useOutPublish=");
        sb.append(z4);
        sb.append(", playVolume=");
        sb.append(f);
        sb.append(", publishVolume=");
        sb.append(f2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (filterManager = getFilterManager()) == null) {
            return -1;
        }
        return filterManager.composerAppendNodesWithTags(strArr, i, strArr2, z, z2, z3, z4, f, f2);
    }
}
