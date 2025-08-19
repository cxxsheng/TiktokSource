package com.ss.bytertc.engine;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.audio.IRangeAudio;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.ReturnStatus;
import com.ss.bytertc.engine.data.SimulcastStreamType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.handler.IRTSRoomEventHandler;
import com.ss.bytertc.engine.handler.RTCRoomEventHandler;
import com.ss.bytertc.engine.handler.RTCRoomEventHandlerEx;
import com.ss.bytertc.engine.handler.RTCRoomEventHandlerRts;
import com.ss.bytertc.engine.type.AudioSelectionPriority;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IPanoramicVideo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class RTCRoomImpl extends RTCRoomEx {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeRtcRoom;
    public long mNativeRtcRoomEventHandler;
    public long mNativeRtcRoomEventHandlerEx;
    public long mNativeRtcRoomEventHandlerRts;
    public NativePanoramicVideo mPanoramicVideo;
    public NativeRangeAudio mRangeAudio;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mRoom;
    public int mRtcRoomCount;
    public RTCRoomEventHandler mRtcRoomEventHandler;
    public RTCRoomEventHandlerEx mRtcRoomEventHandlerEx;
    public RTCRoomEventHandlerRts mRtcRoomEventHandlerRts;
    public IRTCRoomEventHandler mRtcRoomHandler;
    public IRTCRoomEventHandlerEx mRtcRoomHandlerEx;
    public IRTSRoomEventHandler mRtcRoomHandlerRts;
    public NativeSpatialAudio mSpatialAudio;
    public String mUser;

    public long getNativeHandle() {
        return this.mNativeRtcRoom;
    }

    public IRTCRoomEventHandler getRtcRoomHandler() {
        return this.mRtcRoomHandler;
    }

    public IRTCRoomEventHandlerEx getRtcRoomHandlerEx() {
        return this.mRtcRoomHandlerEx;
    }

    public IRTSRoomEventHandler getRtcRoomHandlerRts() {
        return this.mRtcRoomHandlerRts;
    }

    public String getmRoom() {
        return this.mRoom;
    }

    public String getmUser() {
        return this.mUser;
    }

    public void addRtcRoomCount() {
        this.mRtcRoomCount++;
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public String getRoomId() {
        String strNativeGetRoomId;
        LogUtil.d("RtcRoom", "getRoomId");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, getRoomId failed.");
                strNativeGetRoomId = "";
            } else {
                strNativeGetRoomId = NativeRTCRoomFunctions.nativeGetRoomId(j);
            }
            return strNativeGetRoomId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int leaveRoom() {
        int iNativeLeaveRoom;
        LogUtil.d("RtcRoom", "leaveChannel");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, leaveChannel failed.");
                iNativeLeaveRoom = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mRoom = "";
                this.mUser = "";
                iNativeLeaveRoom = NativeRTCRoomFunctions.nativeLeaveRoom(j);
            }
            return iNativeLeaveRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int pauseAllSubscribedStreamAudio() {
        int iNativePauseAllSubscribedStreamAudio;
        LogUtil.d("RtcRoom", "pauseAllSubscribedStreamAudio...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, pauseAllSubscribedStreamAudio failed.");
                iNativePauseAllSubscribedStreamAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePauseAllSubscribedStreamAudio = NativeRTCRoomFunctions.nativePauseAllSubscribedStreamAudio(j);
            }
            return iNativePauseAllSubscribedStreamAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int pauseAllSubscribedStreamVideo() {
        int iNativePauseAllSubscribedStreamVideo;
        LogUtil.d("RtcRoom", "pauseAllSubscribedStreamVideo...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, pauseAllSubscribedStreamVideo failed.");
                iNativePauseAllSubscribedStreamVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePauseAllSubscribedStreamVideo = NativeRTCRoomFunctions.nativePauseAllSubscribedStreamVideo(j);
            }
            return iNativePauseAllSubscribedStreamVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int pauseForwardStreamToAllRooms() {
        int iNativePauseForwardStreamToAllRooms;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, pauseForwardStreamToAllRooms failed.");
                iNativePauseForwardStreamToAllRooms = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePauseForwardStreamToAllRooms = NativeRTCRoomFunctions.nativePauseForwardStreamToAllRooms(j);
            }
            return iNativePauseForwardStreamToAllRooms;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int resumeAllSubscribedStreamAudio() {
        int iNativeResumeAllSubscribedStreamAudio;
        LogUtil.d("RtcRoom", "resumeAllSubscribedStreamAudio...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, resumeAllSubscribedStreamAudio failed.");
                iNativeResumeAllSubscribedStreamAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeResumeAllSubscribedStreamAudio = NativeRTCRoomFunctions.nativeResumeAllSubscribedStreamAudio(j);
            }
            return iNativeResumeAllSubscribedStreamAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int resumeAllSubscribedStreamVideo() {
        int iNativeResumeAllSubscribedStreamVideo;
        LogUtil.d("RtcRoom", "resumeAllSubscribedStreamVideo...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, resumeAllSubscribedStreamVideo failed.");
                iNativeResumeAllSubscribedStreamVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeResumeAllSubscribedStreamVideo = NativeRTCRoomFunctions.nativeResumeAllSubscribedStreamVideo(j);
            }
            return iNativeResumeAllSubscribedStreamVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int resumeForwardStreamToAllRooms() {
        int iNativeResumeForwardStreamToAllRooms;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, resumeForwardStreamToAllRooms failed.");
                iNativeResumeForwardStreamToAllRooms = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeResumeForwardStreamToAllRooms = NativeRTCRoomFunctions.nativeResumeForwardStreamToAllRooms(j);
            }
            return iNativeResumeForwardStreamToAllRooms;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int stopForwardStreamToRooms() {
        int iNativeStopForwardStreamToRooms;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, stopForwardStreamToRooms failed.");
                iNativeStopForwardStreamToRooms = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopForwardStreamToRooms = NativeRTCRoomFunctions.nativeStopForwardStreamToRooms(j);
            }
            return iNativeStopForwardStreamToRooms;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int stopSubtitle() {
        int iNativeStopSubtitle;
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcRoom", "stopSubtitle");
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, stopSubtitle failed.");
                iNativeStopSubtitle = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopSubtitle = NativeRTCRoomFunctions.nativeStopSubtitle(j);
            }
            return iNativeStopSubtitle;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom, com.ss.bytertc.engine.RTSRoom
    public void destroy() {
        LogUtil.d("RtcRoom", "Destroy ");
        this.mJniWriteLock.lock();
        int i = this.mRtcRoomCount - 1;
        this.mRtcRoomCount = i;
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, Destroy failed.");
                return;
            }
            if (i <= 0) {
                this.mNativeRtcRoom = 0L;
            }
            NativeRangeAudio nativeRangeAudio = this.mRangeAudio;
            if (nativeRangeAudio instanceof NativeRangeAudio) {
                nativeRangeAudio.destroy();
            }
            NativeSpatialAudio nativeSpatialAudio = this.mSpatialAudio;
            if (nativeSpatialAudio instanceof NativeSpatialAudio) {
                nativeSpatialAudio.destroy();
            }
            this.mJniWriteLock.unlock();
            NativeRTCRoomFunctions.nativeDestory(j);
            if (this.mRtcRoomCount <= 0) {
                long j2 = this.mNativeRtcRoomEventHandlerEx;
                if (j2 != 0) {
                    NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandlerEx(j2);
                    this.mNativeRtcRoomEventHandlerEx = 0L;
                }
                long j3 = this.mNativeRtcRoomEventHandler;
                if (j3 != 0) {
                    NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandler(j3);
                    this.mNativeRtcRoomEventHandler = 0L;
                }
            }
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public void destroyFinal() {
        LogUtil.d("RtcRoom", "Destroy final");
        this.mJniWriteLock.lock();
        int i = this.mRtcRoomCount;
        this.mRtcRoomCount = 0;
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, Destroy final failed.");
                return;
            }
            this.mNativeRtcRoom = 0L;
            NativeRangeAudio nativeRangeAudio = this.mRangeAudio;
            if (nativeRangeAudio instanceof NativeRangeAudio) {
                nativeRangeAudio.destroy();
            }
            NativeSpatialAudio nativeSpatialAudio = this.mSpatialAudio;
            if (nativeSpatialAudio instanceof NativeSpatialAudio) {
                nativeSpatialAudio.destroy();
            }
            for (int i2 = 0; i2 < i; i2++) {
                NativeRTCRoomFunctions.nativeDestory(j);
            }
            long j2 = this.mNativeRtcRoomEventHandlerEx;
            if (j2 != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandlerEx(j2);
                this.mNativeRtcRoomEventHandlerEx = 0L;
            }
            long j3 = this.mNativeRtcRoomEventHandler;
            if (j3 != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandler(j3);
                this.mNativeRtcRoomEventHandler = 0L;
            }
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public IPanoramicVideo getPanoramicVideo() {
        LogUtil.d("RtcRoom", "getPanoramicVideo...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, getPanoramicVideo failed.");
            } else {
                NativePanoramicVideo nativePanoramicVideo = this.mPanoramicVideo;
                if (nativePanoramicVideo == null) {
                    long jNativeGetPanoramicVideo = NativeRTCRoomFunctions.nativeGetPanoramicVideo(j);
                    if (jNativeGetPanoramicVideo == 0) {
                        LogUtil.e("RtcRoom", "getPanoramicVideo failed");
                    } else {
                        nativePanoramicVideo = new NativePanoramicVideo(jNativeGetPanoramicVideo);
                        this.mPanoramicVideo = nativePanoramicVideo;
                    }
                }
                return nativePanoramicVideo;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public IRangeAudio getRangeAudio() {
        LogUtil.d("RtcRoom", "getRangeAudio...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, getRangeAudio failed.");
            } else {
                NativeRangeAudio nativeRangeAudio = this.mRangeAudio;
                if (nativeRangeAudio == null) {
                    long jNativeGetRangeAudio = NativeRTCRoomFunctions.nativeGetRangeAudio(j);
                    if (jNativeGetRangeAudio == 0) {
                        LogUtil.e("RtcRoom", "getRangeAudio failed");
                    } else {
                        nativeRangeAudio = new NativeRangeAudio(jNativeGetRangeAudio);
                        this.mRangeAudio = nativeRangeAudio;
                    }
                }
                return nativeRangeAudio;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public ISpatialAudio getSpatialAudio() {
        LogUtil.d("RtcRoom", "getSpatialAudio...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, getSpatialAudio failed.");
            } else {
                NativeSpatialAudio nativeSpatialAudio = this.mSpatialAudio;
                if (nativeSpatialAudio == null) {
                    long jNativeGetSpatialAudio = NativeRTCRoomFunctions.nativeGetSpatialAudio(j);
                    if (jNativeGetSpatialAudio == 0) {
                        LogUtil.e("RtcRoom", "getSpatialAudio failed");
                    } else {
                        nativeSpatialAudio = new NativeSpatialAudio(jNativeGetSpatialAudio);
                        this.mSpatialAudio = nativeSpatialAudio;
                    }
                }
                return nativeSpatialAudio;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int setRTSRoomEventHandler(IRTSRoomEventHandler iRTSRoomEventHandler) {
        this.mJniReadLock.lock();
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int enableSubscribeLocalStream(boolean z) {
        int iNativeEnableSubscribeLocalStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSubscribeLocalStream: ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, EnableSubscribeLocalStream failed.");
                iNativeEnableSubscribeLocalStream = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableSubscribeLocalStream = NativeRTCRoomFunctions.nativeEnableSubscribeLocalStream(j, z);
            }
            return iNativeEnableSubscribeLocalStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int publishScreenAudio(boolean z) {
        int iNativePublishScreenAudio;
        LogUtil.d("RtcRoom", "publishScreenAudio");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid,publishScreenAudio failed.\"");
                iNativePublishScreenAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePublishScreenAudio = NativeRTCRoomFunctions.nativePublishScreenAudio(j, z);
            }
            return iNativePublishScreenAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int publishScreenVideo(boolean z) {
        int iNativePublishScreenVideo;
        LogUtil.d("RtcRoom", "publishScreenVideo");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid,publishScreenVideo failed.\"");
                iNativePublishScreenVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePublishScreenVideo = NativeRTCRoomFunctions.nativePublishScreenVideo(j, z);
            }
            return iNativePublishScreenVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int publishStreamAudio(boolean z) {
        int iNativePublishStreamAudio;
        LogUtil.d("RtcRoom", "publishStreamAudio");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid,publishStreamAudio failed.\"");
                iNativePublishStreamAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePublishStreamAudio = NativeRTCRoomFunctions.nativePublishStreamAudio(j, z);
            }
            return iNativePublishStreamAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int publishStreamVideo(boolean z) {
        int iNativePublishStreamVideo;
        LogUtil.d("RtcRoom", "publishStreamVideo");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid,publishStreamVideo failed.\"");
                iNativePublishStreamVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePublishStreamVideo = NativeRTCRoomFunctions.nativePublishStreamVideo(j, z);
            }
            return iNativePublishStreamVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendRoomBinaryMessage(byte[] bArr) {
        LogUtil.d("RtcRoom", "SendRoomBinaryMessage ");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, SendRoomBinaryMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRoomBinaryMessage(j, bArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendRoomMessage(String str) {
        LogUtil.d("RtcRoom", "SendRoomMessage ");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, SendRoomMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRoomMessage(j, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setAudioSelectionConfig(AudioSelectionPriority audioSelectionPriority) {
        int iNativeSetAudioSelectionConfig;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setAudioSelectionConfig failed.");
                iNativeSetAudioSelectionConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioSelectionConfig = NativeRTCRoomFunctions.nativeSetAudioSelectionConfig(j, audioSelectionPriority.value());
            }
            return iNativeSetAudioSelectionConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setMultiDeviceAVSync(String str) {
        int iNativeSetMultiDeviceAVSync;
        LogUtil.d("RtcRoom", "setMultiDeviceAVSync ");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setMultiDeviceAVSync failed.");
                iNativeSetMultiDeviceAVSync = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetMultiDeviceAVSync = NativeRTCRoomFunctions.nativeSetMultiDeviceAVSync(j, str);
            }
            return iNativeSetMultiDeviceAVSync;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setRemoteRoomAudioPlaybackVolume(int i) {
        int iNativeSetRemoteRoomAudioPlaybackVolume;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setRemoteRoomAudioPlaybackVolume failed.");
                iNativeSetRemoteRoomAudioPlaybackVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteRoomAudioPlaybackVolume = NativeRTCRoomFunctions.nativeSetRemoteRoomAudioPlaybackVolume(j, i);
            }
            return iNativeSetRemoteRoomAudioPlaybackVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setRemoteRoomDefaultAudioPlaybackVolume(int i) {
        int iNativeSetRemoteRoomDefaultAudioPlaybackVolume;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setRemoteRoomDefaultAudioPlaybackVolume failed.");
                iNativeSetRemoteRoomDefaultAudioPlaybackVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteRoomDefaultAudioPlaybackVolume = NativeRTCRoomFunctions.nativeSetRemoteRoomDefaultAudioPlaybackVolume(j, i);
            }
            return iNativeSetRemoteRoomDefaultAudioPlaybackVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setUserVisibility(boolean z) {
        int iNativeSetUserVisibility;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibility. enable : ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native engine is invalid, setUserVisibility failed.");
                iNativeSetUserVisibility = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetUserVisibility = NativeRTCRoomFunctions.nativeSetUserVisibility(j, z);
            }
            return iNativeSetUserVisibility;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int startSubtitle(SubtitleConfig subtitleConfig) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcRoom", "startSubtitle");
            long j = this.mNativeRtcRoom;
            if (j != 0 && subtitleConfig != null) {
                iValue = NativeRTCRoomFunctions.nativeStartSubtitle(j, subtitleConfig.mode.value(), subtitleConfig.targetLanguage);
            } else {
                LogUtil.e("RtcRoom", "native rtcroom or config is invalid, startSubtitle failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeAllStreamsAudio(boolean z) {
        int iNativeSubscribeAllStreamsAudio;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeAllStreamsAudio, subscribe:");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native engine is invalid, subscribeAllStreamsAudio failed.");
                iNativeSubscribeAllStreamsAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeAllStreamsAudio = NativeRTCRoomFunctions.nativeSubscribeAllStreamsAudio(j, z);
            }
            return iNativeSubscribeAllStreamsAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeAllStreamsVideo(boolean z) {
        int iNativeSubscribeAllStreamsVideo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeAllStreamsVideo, subscribe:");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native engine is invalid, subscribeAllStreamsVideo failed.");
                iNativeSubscribeAllStreamsVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeAllStreamsVideo = NativeRTCRoomFunctions.nativeSubscribeAllStreamsVideo(j, z);
            }
            return iNativeSubscribeAllStreamsVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int updateToken(String str) {
        int iNativeUpdateToken;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateToken. token : ");
        sb.append(str);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, updateToken failed.");
                iNativeUpdateToken = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateToken = NativeRTCRoomFunctions.nativeUpdateToken(j, str);
            }
            return iNativeUpdateToken;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setRTCRoomEventHandler(IRTCRoomEventHandler iRTCRoomEventHandler) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native room is invalid, setRTCRoomEventHandler failed.");
                return ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            this.mRtcRoomHandler = iRTCRoomEventHandler;
            RTCRoomEventHandler rTCRoomEventHandler = new RTCRoomEventHandler(this, null);
            this.mRtcRoomEventHandler = rTCRoomEventHandler;
            long j = this.mNativeRtcRoomEventHandler;
            this.mNativeRtcRoomEventHandler = NativeRTCRoomFunctions.nativeSetRTCRoomEventHandler(this.mNativeRtcRoom, rTCRoomEventHandler);
            if (j != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandler(j);
            }
            this.mJniReadLock.unlock();
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int setRTCRoomEventHandlerEx(IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native room is invalid, setRTCRoomEventHandler failed.");
                return ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            this.mRtcRoomHandlerEx = iRTCRoomEventHandlerEx;
            RTCRoomEventHandlerEx rTCRoomEventHandlerEx = new RTCRoomEventHandlerEx(this);
            this.mRtcRoomEventHandlerEx = rTCRoomEventHandlerEx;
            long j = this.mNativeRtcRoomEventHandlerEx;
            this.mNativeRtcRoomEventHandlerEx = NativeRTCRoomFunctions.nativeSetRTCRoomEventHandlerEx(this.mNativeRtcRoom, rTCRoomEventHandlerEx);
            if (j != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandlerEx(j);
            }
            this.mJniReadLock.unlock();
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int startForwardStreamToRooms(List<ForwardStreamInfo> list) {
        int iNativeStartForwardStreamToRooms;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, startForwardStreamToRooms failed.");
                iNativeStartForwardStreamToRooms = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (list == null) {
                iNativeStartForwardStreamToRooms = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator<ForwardStreamInfo> it = list.iterator();
                while (it.hasNext()) {
                    linkedList.add(new InternalForwardStreamInfo(it.next()));
                }
                iNativeStartForwardStreamToRooms = NativeRTCRoomFunctions.nativeStartForwardStreamToRooms(this.mNativeRtcRoom, linkedList);
            }
            return iNativeStartForwardStreamToRooms;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int updateForwardStreamToRooms(List<ForwardStreamInfo> list) {
        int iNativeUpdateForwardStreamToRooms;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, updateForwardStreamToRooms failed.");
                iNativeUpdateForwardStreamToRooms = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (list == null) {
                iNativeUpdateForwardStreamToRooms = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator<ForwardStreamInfo> it = list.iterator();
                while (it.hasNext()) {
                    linkedList.add(new InternalForwardStreamInfo(it.next()));
                }
                iNativeUpdateForwardStreamToRooms = NativeRTCRoomFunctions.nativeUpdateForwardStreamToRooms(this.mNativeRtcRoom, linkedList);
            }
            return iNativeUpdateForwardStreamToRooms;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public RTCRoomImpl(String str, long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeRtcRoom = j;
        this.mRoom = str;
        this.mRtcRoomCount = 1;
    }

    public static String getCloudRenderingInfo(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", str);
            jSONObject.put("externalService", "render");
            jSONObject.put("renderMeta", str2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RTCRoomImpl", "getCloudRenderingInfo", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcRoom", O.C("getCloudRenderingInfo catch exception , e : ", e.getMessage()));
            return null;
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int joinRTSRoom(String str, UserInfo userInfo) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinRoom with token: ");
        sb.append(str);
        sb.append(",room");
        sb.append(this.mRoom);
        sb.append(" and uid: ");
        if (userInfo == null) {
            uid = "";
        } else {
            uid = userInfo.getUid();
        }
        sb.append(uid);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        return -1;
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int setRemoteSimulcastStreamType(String str, SimulcastStreamType simulcastStreamType) {
        int iValue;
        LogUtil.d("RtcRoom", "setRemoteSimulcastStreamType");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j != 0 && simulcastStreamType != null) {
                iValue = NativeRTCRoomFunctions.nativeSetRemoteSimulcastStreamType(j, str, simulcastStreamType.value());
            } else {
                LogUtil.e("RtcRoom", "native rtcroom is invalid,setRemoteSimulcastStreamType  failed.\"");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int publishStream(StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        int iNativePublishStreamEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishStream: ");
        sb.append(streamIndex);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, publishStream failed.\"");
                iNativePublishStreamEx = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePublishStreamEx = NativeRTCRoomFunctions.nativePublishStreamEx(j, streamIndex.value(), mediaStreamType.value);
            }
            return iNativePublishStreamEx;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public long setRoomExtraInfo(String str, String str2) {
        this.mJniReadLock.lock();
        if (str == null) {
            this.mJniReadLock.unlock();
            return -2L;
        }
        if (str2 == null) {
            this.mJniReadLock.unlock();
            return -3L;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRoomExtraInfo,key : ");
            sb.append(str);
            sb.append(", value");
            sb.append(str2);
            LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setRoomExtraInfo failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSetRoomExtraInfo(j, str, str2);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int startForwardStreamToRooms(List<ForwardStreamInfo> list, String str) {
        int iNativeStartForwardStreamToRoomsWithRoomGroupId;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, startForwardStreamToRooms WithRoomGroupId failed.");
                iNativeStartForwardStreamToRoomsWithRoomGroupId = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (list == null) {
                iNativeStartForwardStreamToRoomsWithRoomGroupId = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator<ForwardStreamInfo> it = list.iterator();
                while (it.hasNext()) {
                    linkedList.add(new InternalForwardStreamInfo(it.next()));
                }
                iNativeStartForwardStreamToRoomsWithRoomGroupId = NativeRTCRoomFunctions.nativeStartForwardStreamToRoomsWithRoomGroupId(this.mNativeRtcRoom, linkedList, str);
            }
            return iNativeStartForwardStreamToRoomsWithRoomGroupId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeScreenAudio(String str, boolean z) {
        int iNativeSubscribeScreenAudio;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeScreenAudio: userId: ");
        sb.append(str);
        sb.append(", subscribe: ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, subscribeScreenAudio failed.\"");
                iNativeSubscribeScreenAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeScreenAudio = NativeRTCRoomFunctions.nativeSubscribeScreenAudio(j, str, z);
            }
            return iNativeSubscribeScreenAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeScreenVideo(String str, boolean z) {
        int iNativeSubscribeScreenVideo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeScreenVideo: userId: ");
        sb.append(str);
        sb.append(", subscribe: ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, subscribeScreenVideo failed.\"");
                iNativeSubscribeScreenVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeScreenVideo = NativeRTCRoomFunctions.nativeSubscribeScreenVideo(j, str, z);
            }
            return iNativeSubscribeScreenVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeStreamAudio(String str, boolean z) {
        int iNativeSubscribeStreamAudio;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeStreamAudio: userId: ");
        sb.append(str);
        sb.append(", subscribe: ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, subscribeStreamAudio failed.\"");
                iNativeSubscribeStreamAudio = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeStreamAudio = NativeRTCRoomFunctions.nativeSubscribeStreamAudio(j, str, z);
            }
            return iNativeSubscribeStreamAudio;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int subscribeStreamVideo(String str, boolean z) {
        int iNativeSubscribeStreamVideo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeStreamVideo: userId: ");
        sb.append(str);
        sb.append(", subscribe: ");
        sb.append(z);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, subscribeStreamVideo failed.\"");
                iNativeSubscribeStreamVideo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeStreamVideo = NativeRTCRoomFunctions.nativeSubscribeStreamVideo(j, str, z);
            }
            return iNativeSubscribeStreamVideo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int unpublishStream(StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        int iNativeUnpublishStreamEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unpublishStream: ");
        sb.append(streamIndex);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, unpublishStream failed.\"");
                iNativeUnpublishStreamEx = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUnpublishStreamEx = NativeRTCRoomFunctions.nativeUnpublishStreamEx(j, streamIndex.value(), mediaStreamType.value);
            }
            return iNativeUnpublishStreamEx;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int updateForwardStreamToRooms(List<ForwardStreamInfo> list, String str) {
        int iNativeUpdateForwardStreamToRoomsWithRoomGroupId;
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, updateForwardStreamToRooms  WithRoomGroupId failed.");
                iNativeUpdateForwardStreamToRoomsWithRoomGroupId = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (list == null) {
                iNativeUpdateForwardStreamToRoomsWithRoomGroupId = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                LinkedList linkedList = new LinkedList();
                Iterator<ForwardStreamInfo> it = list.iterator();
                while (it.hasNext()) {
                    linkedList.add(new InternalForwardStreamInfo(it.next()));
                }
                iNativeUpdateForwardStreamToRoomsWithRoomGroupId = NativeRTCRoomFunctions.nativeUpdateForwardStreamToRoomsWithRoomGroupId(this.mNativeRtcRoom, linkedList, str);
            }
            return iNativeUpdateForwardStreamToRoomsWithRoomGroupId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public long sendControlBinaryMessage(String str, String str2, byte[] bArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendControlBinaryMessage. type : ");
        sb.append(str);
        sb.append(", action : ");
        sb.append(str2);
        sb.append(", message length:");
        sb.append(bArr.length);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, sendControlBinaryMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendControlBinaryMessage(j, str, str2, bArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendUserBinaryMessage(String str, byte[] bArr, MessageConfig messageConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendUserBinaryMessage. uid : ");
        sb.append(str);
        sb.append(", message length:");
        sb.append(bArr.length);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, SendUserBinaryMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendUserBinaryMessage(j, str, bArr, messageConfig.value());
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendUserMessage(String str, String str2, MessageConfig messageConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendUserMessage. uid : ");
        sb.append(str);
        sb.append(", message");
        sb.append(str2);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, SendUserMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendUserMessage(j, str, str2, messageConfig.value());
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int setRemoteVideoConfig(String str, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig) {
        int iNativeSetRemoteVideoConfigEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoConfig: userId: ");
        sb.append(str);
        sb.append(", streamIndex: ");
        sb.append(streamIndex);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, setRemoteVideoConfig failed.\"");
                iNativeSetRemoteVideoConfigEx = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteVideoConfigEx = NativeRTCRoomFunctions.nativeSetRemoteVideoConfigEx(j, str, streamIndex.value(), remoteVideoConfig.getWidth(), remoteVideoConfig.getHeight(), remoteVideoConfig.getFrameRate());
            }
            return iNativeSetRemoteVideoConfigEx;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int subscribeStream(String str, StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        int iNativeSubscribeStreamEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeStream: userId: ");
        sb.append(str);
        sb.append(", streamIndex: ");
        sb.append(streamIndex);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, subscribeStream failed.\"");
                iNativeSubscribeStreamEx = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSubscribeStreamEx = NativeRTCRoomFunctions.nativeSubscribeStreamEx(j, str, streamIndex.value(), mediaStreamType.value);
            }
            return iNativeSubscribeStreamEx;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoomEx
    public int unsubscribeStream(String str, StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        int iNativeUnsubscribeStreamEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsubscribeStream: userId: ");
        sb.append(str);
        sb.append(", streamIndex: ");
        sb.append(streamIndex);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RtcRoom", "native rtcroom is invalid, unsubscribeStream failed.\"");
                iNativeUnsubscribeStreamEx = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUnsubscribeStreamEx = NativeRTCRoomFunctions.nativeUnsubscribeStreamEx(j, str, streamIndex.value(), mediaStreamType.value);
            }
            return iNativeUnsubscribeStreamEx;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCRoom
    public int joinRoom(String str, UserInfo userInfo, boolean z, RTCRoomConfig rTCRoomConfig) {
        String uid;
        int iNativeJoinRoomWithRoomConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinRoom with token: ");
        sb.append(str);
        sb.append(",room");
        sb.append(this.mRoom);
        sb.append(" and uid: ");
        if (userInfo == null) {
            uid = "";
        } else {
            uid = userInfo.getUid();
        }
        sb.append(uid);
        LogUtil.d("RtcRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RtcRoom", "native room is invalid, joinRoom failed.");
                iNativeJoinRoomWithRoomConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (userInfo == null || str == null) {
                iNativeJoinRoomWithRoomConfig = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                this.mUser = userInfo.getUid();
                iNativeJoinRoomWithRoomConfig = NativeRTCRoomFunctions.nativeJoinRoomWithRoomConfig(this.mNativeRtcRoom, str, userInfo, z, rTCRoomConfig);
            }
            return iNativeJoinRoomWithRoomConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
