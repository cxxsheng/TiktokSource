package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.ReturnStatus;
import com.ss.bytertc.engine.handler.IRTSRoomEventHandler;
import com.ss.bytertc.engine.handler.RTCRoomEventHandlerRts;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class RTSRoomImpl extends RTSRoom {
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public long mNativeRtcRoom;
    public long mNativeRtcRoomEventHandlerRts;
    public final ReentrantReadWriteLock mReadWriteLock;
    public String mRoom;
    public RTCRoomEventHandlerRts mRtcRoomEventHandlerRts;
    public IRTSRoomEventHandler mRtcRoomHandlerRts;
    public String mUser;

    public long getNativeHandle() {
        return this.mNativeRtcRoom;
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

    @Override // com.ss.bytertc.engine.RTSRoom
    public void destroy() {
        LogUtil.d("RTSRoom", "Destroy ");
        this.mJniWriteLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, Destroy failed.");
                return;
            }
            this.mNativeRtcRoom = 0L;
            this.mJniWriteLock.unlock();
            NativeRTCRoomFunctions.nativeDestroyRTSRoom(j);
            long j2 = this.mNativeRtcRoomEventHandlerRts;
            if (j2 != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandlerRts(j2);
                this.mNativeRtcRoomEventHandlerRts = 0L;
            }
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int leaveRoom() {
        int iNativeLeaveRTSRoom;
        LogUtil.d("RTSRoom", "leaveChannel");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, leaveChannel failed.");
                iNativeLeaveRTSRoom = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mRoom = "";
                this.mUser = "";
                iNativeLeaveRTSRoom = NativeRTCRoomFunctions.nativeLeaveRTSRoom(j);
            }
            return iNativeLeaveRTSRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendRoomBinaryMessage(byte[] bArr) {
        LogUtil.d("RTSRoom", "SendRoomBinaryMessage ");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, SendRoomBinaryMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRTSRoomBinaryMessage(j, bArr);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public long sendRoomMessage(String str) {
        LogUtil.d("RTSRoom", "SendRoomMessage ");
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, SendRoomMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRTSRoomMessage(j, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int updateToken(String str) {
        int iNativeUpdateRTSToken;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateToken. token : ");
        sb.append(str);
        LogUtil.d("RTSRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, updateToken failed.");
                iNativeUpdateRTSToken = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateRTSToken = NativeRTCRoomFunctions.nativeUpdateRTSToken(j, str);
            }
            return iNativeUpdateRTSToken;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int setRTSRoomEventHandler(IRTSRoomEventHandler iRTSRoomEventHandler) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RTSRoom", "native room is invalid, setRTCRoomEventHandler failed.");
                return ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            this.mRtcRoomHandlerRts = iRTSRoomEventHandler;
            RTCRoomEventHandlerRts rTCRoomEventHandlerRts = new RTCRoomEventHandlerRts(this);
            this.mRtcRoomEventHandlerRts = rTCRoomEventHandlerRts;
            long j = this.mNativeRtcRoomEventHandlerRts;
            this.mNativeRtcRoomEventHandlerRts = NativeRTCRoomFunctions.nativeSetRTCRoomEventHandlerRts(this.mNativeRtcRoom, rTCRoomEventHandlerRts);
            if (j != 0) {
                NativeRTCRoomFunctions.nativeReleaseRTCRoomEventHandlerRts(j);
            }
            this.mJniReadLock.unlock();
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public RTSRoomImpl(String str, long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mNativeRtcRoom = j;
        this.mRoom = str;
    }

    @Override // com.ss.bytertc.engine.RTSRoom
    public int joinRTSRoom(String str, UserInfo userInfo) {
        String uid;
        int iNativeJoinRTSRoom;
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
        LogUtil.d("RTSRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (this.mNativeRtcRoom == 0) {
                LogUtil.e("RTSRoom", "native room is invalid, joinRoom failed.");
                iNativeJoinRTSRoom = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (userInfo == null || str == null) {
                iNativeJoinRTSRoom = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                this.mUser = userInfo.getUid();
                iNativeJoinRTSRoom = NativeRTCRoomFunctions.nativeJoinRTSRoom(this.mNativeRtcRoom, str, userInfo);
            }
            return iNativeJoinRTSRoom;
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
        LogUtil.d("RTSRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, SendUserBinaryMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRTSUserBinaryMessage(j, str, bArr, messageConfig.value());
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
        LogUtil.d("RTSRoom", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeRtcRoom;
            if (j == 0) {
                LogUtil.e("RTSRoom", "native rtcroom is invalid, SendUserMessage failed.");
                this.mJniReadLock.unlock();
                return -1L;
            }
            return NativeRTCRoomFunctions.nativeSendRTSUserMessage(j, str, str2, messageConfig.value());
        } finally {
            this.mJniReadLock.unlock();
        }
    }
}
