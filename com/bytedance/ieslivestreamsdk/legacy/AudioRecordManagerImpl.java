package com.bytedance.ieslivestreamsdk.legacy;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;

/* loaded from: classes8.dex */
public final class AudioRecordManagerImpl implements IAudioRecordManager {
    public final LiveCore liveCore;
    public final boolean useLiveCore;

    private final IAudioRecordManager getAudioRecorderMgr() {
        LiveCore liveCore = this.liveCore;
        if (liveCore != null) {
            return liveCore.getAudioRecorderMgr();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void release() {
        IAudioRecordManager audioRecorderMgr;
        LiveStreamPrinter.INSTANCE.println("AudioRecordManagerImpl.release()");
        if (this.useLiveCore && (audioRecorderMgr = getAudioRecorderMgr()) != null) {
            audioRecorderMgr.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void startAudioRecord() {
        IAudioRecordManager audioRecorderMgr;
        LiveStreamPrinter.INSTANCE.println("AudioRecordManagerImpl.startAudioRecord()");
        if (this.useLiveCore && (audioRecorderMgr = getAudioRecorderMgr()) != null) {
            audioRecorderMgr.startAudioRecord();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void setRecordPath(String str) {
        IAudioRecordManager audioRecorderMgr;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRecordManagerImpl.setRecordPath(path=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (audioRecorderMgr = getAudioRecorderMgr()) != null) {
            audioRecorderMgr.setRecordPath(str);
        }
    }

    public AudioRecordManagerImpl(LiveCore liveCore, boolean z) {
        this.liveCore = liveCore;
        this.useLiveCore = z;
    }
}
