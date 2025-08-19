package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.audio.IRangeAudio;
import com.ss.bytertc.engine.data.ReturnStatus;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.RTCRoomEventHandler;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class GameRoomImpl extends IGameRoom {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeGameRtcRoom;
    public long mNativeGameRtcRoomEventHandler;
    public NativeRangeAudio mRangeAudio;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mRoom;
    public RTCRoomEventHandler mRtcRoomEventHandler;
    public IRTCRoomEventHandler mRtcRoomHandler;
    public String mUser;

    public IRTCRoomEventHandler getRtcRoomHandler() {
        return this.mRtcRoomHandler;
    }

    public String getmRoom() {
        return this.mRoom;
    }

    public String getmUser() {
        return this.mUser;
    }

    public long getNativeHandle() {
        this.mJniReadLock.lock();
        try {
            return this.mNativeGameRtcRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int leaveRoom() {
        int iNativeLeaveRoom;
        LogUtil.d("GameRoom", "leaveChannel");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, leaveChannel failed.");
                iNativeLeaveRoom = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mRoom = "";
                this.mUser = "";
                iNativeLeaveRoom = NativeGameRTCRoomFunctions.nativeLeaveRoom(j);
            }
            return iNativeLeaveRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public void destroy() {
        LogUtil.d("GameRoom", "Destroy ");
        this.mJniWriteLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, Destroy failed.");
                return;
            }
            this.mNativeGameRtcRoom = 0L;
            NativeRangeAudio nativeRangeAudio = this.mRangeAudio;
            if (nativeRangeAudio instanceof NativeRangeAudio) {
                nativeRangeAudio.destroy();
            }
            this.mJniWriteLock.unlock();
            NativeGameRTCRoomFunctions.nativeDestory(j);
            long j2 = this.mNativeGameRtcRoomEventHandler;
            if (j2 != 0) {
                NativeGameRTCRoomFunctions.nativeReleaseRTCRoomEventHandler(j2);
                this.mNativeGameRtcRoomEventHandler = 0L;
            }
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public IRangeAudio getRangeAudio() {
        LogUtil.d("GameRoom", "getRangeAudio...");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, getRangeAudio failed.");
            } else {
                NativeRangeAudio nativeRangeAudio = this.mRangeAudio;
                if (nativeRangeAudio == null) {
                    long jNativeGetRangeAudio = NativeGameRTCRoomFunctions.nativeGetRangeAudio(j);
                    if (jNativeGetRangeAudio == 0) {
                        LogUtil.e("GameRoom", "getRangeAudio failed");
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

    @Override // com.ss.bytertc.engine.IGameRoom
    public int enableAudioSend(boolean z) {
        int iNativeEnableAudioSend;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioSend. enable : ");
        sb.append(z);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, enableSpeakerphone failed.");
                iNativeEnableAudioSend = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableAudioSend = NativeGameRTCRoomFunctions.nativeEnableAudioSend(j, z);
            }
            return iNativeEnableAudioSend;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int enableMicrophone(boolean z) {
        int iNativeEnableMicrophone;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableMicrophone. enable : ");
        sb.append(z);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, enableMicrophone failed.");
                iNativeEnableMicrophone = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableMicrophone = NativeGameRTCRoomFunctions.nativeEnableMicrophone(j, z);
            }
            return iNativeEnableMicrophone;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int enableSpeakerphone(boolean z) {
        int iNativeEnableSpeakerphone;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSpeakerphone. enable : ");
        sb.append(z);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, enableSpeakerphone failed.");
                iNativeEnableSpeakerphone = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableSpeakerphone = NativeGameRTCRoomFunctions.nativeEnableSpeakerphone(j, z);
            }
            return iNativeEnableSpeakerphone;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int setRemoteRoomAudioPlaybackVolume(int i) {
        int iNativeSetRemoteRoomAudioPlaybackVolume;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteRoomAudioPlaybackVolume volume : ");
        sb.append(i);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, enableSpeakerphone failed.");
                iNativeSetRemoteRoomAudioPlaybackVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteRoomAudioPlaybackVolume = NativeGameRTCRoomFunctions.nativeSetRemoteRoomAudioPlaybackVolume(j, i);
            }
            return iNativeSetRemoteRoomAudioPlaybackVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int updateToken(String str) {
        int iNativeUpdateToken;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateToken. token : ");
        sb.append(str);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, updateToken failed.");
                iNativeUpdateToken = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateToken = NativeGameRTCRoomFunctions.nativeUpdateToken(j, str);
            }
            return iNativeUpdateToken;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int setRTCRoomEventHandler(IRTCRoomEventHandler iRTCRoomEventHandler) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeGameRtcRoom == 0) {
                LogUtil.e("GameRoom", "native room is invalid, setRTCRoomEventHandler failed.");
                return ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            this.mRtcRoomHandler = iRTCRoomEventHandler;
            RTCRoomEventHandler rTCRoomEventHandler = new RTCRoomEventHandler(null, this);
            this.mRtcRoomEventHandler = rTCRoomEventHandler;
            long j = this.mNativeGameRtcRoomEventHandler;
            this.mNativeGameRtcRoomEventHandler = NativeGameRTCRoomFunctions.nativeSetRTCRoomEventHandler(this.mNativeGameRtcRoom, rTCRoomEventHandler);
            if (j != 0) {
                NativeGameRTCRoomFunctions.nativeReleaseRTCRoomEventHandler(j);
            }
            this.mJniReadLock.unlock();
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public GameRoomImpl(String str, long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeGameRtcRoom = j;
        this.mRoom = str;
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int enableAudioReceive(String str, boolean z) {
        int iNativeEnableAudioReceive;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioReceive. enable : ");
        sb.append(z);
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeGameRtcRoom;
            if (j == 0) {
                LogUtil.e("GameRoom", "native rtcroom is invalid, enableSpeakerphone failed.");
                iNativeEnableAudioReceive = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableAudioReceive = NativeGameRTCRoomFunctions.nativeEnableAudioReceive(j, str, z);
            }
            return iNativeEnableAudioReceive;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.IGameRoom
    public int joinRoom(String str, UserInfo userInfo) {
        String uid;
        int iNativeJoinRoom;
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
        LogUtil.d("GameRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (this.mNativeGameRtcRoom == 0) {
                LogUtil.e("GameRoom", "native room is invalid, joinRoom failed.");
                iNativeJoinRoom = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (userInfo == null || str == null) {
                iNativeJoinRoom = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                this.mUser = userInfo.getUid();
                iNativeJoinRoom = NativeGameRTCRoomFunctions.nativeJoinRoom(this.mNativeGameRtcRoom, str, userInfo);
            }
            return iNativeJoinRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
