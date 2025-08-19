package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.InternalRTCStats;
import com.ss.bytertc.engine.RTSRoomImpl;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.utils.LogUtil;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class RTCRoomEventHandlerRts {
    public RTSRoomImpl mRtcRoom;

    public RTCRoomEventHandlerRts(RTSRoomImpl rTSRoomImpl) {
        this.mRtcRoom = rTSRoomImpl;
    }

    public static ByteBuffer allocateDirectByteBuffer(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    public void onLeaveRoom(InternalRTCStats internalRTCStats) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", "onLeaveRoom...");
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onLeaveRoom(new RTCRoomStats(internalRTCStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onLeaveRoom", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerRts", O.C("onLeaveRoom callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserJoined(UserInfo userInfo) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", O.C("onUserJoined... uid: ", userInfo.getUid(), ", extraInfo: ", userInfo.getExtraInfo()));
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onUserJoined(userInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onUserJoined", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerRts", O.C("onUserJoined callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRoomMessageSendResult(long j, int i) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", "onRoomMessageSendResult...");
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onRoomMessageSendResult(j, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onRoomMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerRts", O.C("onRoomMessageSendResult callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserMessageSendResult(long j, int i) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", "onUserMessageSendResult...");
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onUserMessageSendResult(j, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onUserMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerRts", O.C("onUserMessageSendResult callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserLeave(String str, int i) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", "onUserLeave... uid: " + str + ", reason: " + i);
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onUserLeave(str, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onUserLeave", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerRts", "onUserLeave callback catch exception.\n" + e.getMessage());
        }
    }

    public void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer, long j) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomBinaryMessageReceived, length: ");
        sb.append(byteBuffer.capacity());
        LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb));
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onRoomBinaryMessageReceived(str, byteBuffer.duplicate());
                rtcRoomHandlerRts.onRoomBinaryMessageReceived(j, str, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onRoomBinaryMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRoomBinaryMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb2));
        }
    }

    public void onRoomMessageReceived(String str, String str2, long j) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomMessageReceived: ");
        sb.append(str2);
        LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb));
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onRoomMessageReceived(str, str2);
                rtcRoomHandlerRts.onRoomMessageReceived(j, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "oromerec3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRoomMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb2));
        }
    }

    public void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer, long j) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserBinaryMessageReceived: uid:");
        sb.append(str);
        sb.append("binary message length");
        sb.append(byteBuffer.capacity());
        LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb));
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onUserBinaryMessageReceived(str, byteBuffer.duplicate());
                rtcRoomHandlerRts.onUserBinaryMessageReceived(j, str, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onUserBinaryMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserBinaryMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb2));
        }
    }

    public void onUserMessageReceived(String str, String str2, long j) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserMessageReceived: uid:");
        sb.append(str);
        sb.append("message");
        sb.append(str2);
        LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb));
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onUserMessageReceived(str, str2);
                rtcRoomHandlerRts.onUserMessageReceived(j, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "ousmerec3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb2));
        }
    }

    public void onRoomStateChanged(String str, String str2, int i, String str3) {
        IRTSRoomEventHandler rtcRoomHandlerRts;
        LogUtil.d("RtcRoomEventHandlerRts", "onRoomStateChanged...");
        try {
            RTSRoomImpl rTSRoomImpl = this.mRtcRoom;
            if (rTSRoomImpl != null && (rtcRoomHandlerRts = rTSRoomImpl.getRtcRoomHandlerRts()) != null) {
                rtcRoomHandlerRts.onRoomStateChanged(str, str2, i, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerRts", "onRoomStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerRts", StringBuilderCache.release(sb));
        }
    }
}
