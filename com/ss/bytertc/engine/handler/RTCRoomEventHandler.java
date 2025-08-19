package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.GameRoomImpl;
import com.ss.bytertc.engine.InternalLocalStreamStats;
import com.ss.bytertc.engine.InternalNetworkQualityInfo;
import com.ss.bytertc.engine.InternalRTCStats;
import com.ss.bytertc.engine.InternalRemoteStreamStats;
import com.ss.bytertc.engine.InternalRoomEventInfo;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncEvent;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.type.ControlMessageSendResult;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomEvent;
import com.ss.bytertc.engine.type.RoomEventInfo;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.SetRoomExtraInfoResult;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.SubtitleErrorCode;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.ss.bytertc.engine.type.SubtitleState;
import com.ss.bytertc.engine.type.UserVisibilityChangeError;
import com.ss.bytertc.engine.utils.LogUtil;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class RTCRoomEventHandler {
    public GameRoomImpl mGameRTCRoom;
    public RTCRoomImpl mRtcRoom;

    public void onPublishPrivilegeTokenWillExpire() {
        LogUtil.d("RtcRoomEventHandler", "onPublishPrivilegeTokenWillExpire");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onPublishPrivilegeTokenWillExpire();
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onPublishPrivilegeTokenWillExpire();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onPublishPrivilegeTokenWillExpire", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onPublishPrivilegeTokenWillExpire callback catch exception.\n", e.getMessage()));
        }
    }

    public void onSubscribePrivilegeTokenWillExpire() {
        LogUtil.d("RtcRoomEventHandler", "onSubscribePrivilegeTokenWillExpire");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onSubscribePrivilegeTokenWillExpire();
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onSubscribePrivilegeTokenWillExpire();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onSubscribePrivilegeTokenWillExpire", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onSubscribePrivilegeTokenWillExpire callback catch exception.\n", e.getMessage()));
        }
    }

    public void onTokenWillExpire() {
        LogUtil.d("RtcRoomEventHandler", "onTokenWillExpire");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onTokenWillExpire();
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onTokenWillExpire();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onTokenWillExpire", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onTokenWillExpire callback catch exception.\n", e.getMessage()));
        }
    }

    public static ByteBuffer allocateDirectByteBuffer(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    public void onForwardStreamEvent(ForwardStreamEventInfo[] forwardStreamEventInfoArr) {
        LogUtil.d("RtcRoomEventHandler", "onForwardStreamEvent");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onForwardStreamEvent(forwardStreamEventInfoArr);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onForwardStreamEvent(forwardStreamEventInfoArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onForwardStreamEvent", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onForwardStreamEvent callback catch exception.\n", e.getMessage()));
        }
    }

    public void onForwardStreamStateChanged(ForwardStreamStateInfo[] forwardStreamStateInfoArr) {
        LogUtil.d("RtcRoomEventHandler", "OnForwardStreamStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onForwardStreamStateChanged(forwardStreamStateInfoArr);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onForwardStreamStateChanged(forwardStreamStateInfoArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onForwardStreamStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onForwardStreamStateChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onStreamAdd(RTCStream rTCStream) {
        LogUtil.d("RtcRoomEventHandler", "onStreamAdd...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onStreamAdd(rTCStream);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onStreamAdd(rTCStream);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onStreamAdd", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onStreamAdd callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAVSyncStateChange(AVSyncState aVSyncState) {
        LogUtil.d("RtcRoomEventHandler", "onAVSyncStateChange: " + aVSyncState);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onAVSyncStateChange(aVSyncState);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onAVSyncStateChange(aVSyncState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onAVSyncStateChange", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onAVSyncStateChange callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLeaveRoom(InternalRTCStats internalRTCStats) {
        LogUtil.d("RtcRoomEventHandler", "onLeaveRoom...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onLeaveRoom(new RTCRoomStats(internalRTCStats));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onLeaveRoom(new RTCRoomStats(internalRTCStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onLeaveRoom", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onLeaveRoom callback catch exception.\n", e.getMessage()));
        }
    }

    public void onLocalStreamStats(InternalLocalStreamStats internalLocalStreamStats) {
        LogUtil.d("RtcRoomEventHandler", "onLocalStreamStats...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onLocalStreamStats(new LocalStreamStats(internalLocalStreamStats));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onLocalStreamStats(new LocalStreamStats(internalLocalStreamStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onLocalStreamStats", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onLocalStreamStats callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteStreamStats(InternalRemoteStreamStats internalRemoteStreamStats) {
        LogUtil.d("RtcRoomEventHandler", "onRemoteStreamStats...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRemoteStreamStats(new RemoteStreamStats(internalRemoteStreamStats));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRemoteStreamStats(new RemoteStreamStats(internalRemoteStreamStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRemoteStreamStats", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onRemoteStreamStats callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRoomStats(InternalRTCStats internalRTCStats) {
        LogUtil.d("RtcRoomEventHandler", "onRtcStats...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomStats(new RTCRoomStats(internalRTCStats));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomStats(new RTCRoomStats(internalRTCStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomStats", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onRtcStats callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRoomWarning(int i) {
        LogUtil.d("RtcRoomEventHandler", "onRoomWarning, warnNum: " + i);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomWarning(i);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomWarning(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomWarning", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onRoomWarning callback catch exception.\n" + e.getMessage());
        }
    }

    public void onSubtitleMessageReceived(SubtitleMessage[] subtitleMessageArr) {
        LogUtil.d("RtcRoomEventHandler", "onSubtitleMessageReceived, subtitles length: " + subtitleMessageArr.length);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onSubtitleMessageReceived(subtitleMessageArr);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onSubtitleMessageReceived(subtitleMessageArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onSubtitleMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onSubtitleMessageReceived callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserJoined(UserInfo userInfo) {
        LogUtil.d("RtcRoomEventHandler", O.C("onUserJoined... uid: ", userInfo.getUid(), ", extraInfo: ", userInfo.getExtraInfo()));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserJoined(userInfo);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserJoined(userInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserJoined", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserJoined callback catch exception.\n", e.getMessage()));
        }
    }

    public RTCRoomEventHandler(RTCRoomImpl rTCRoomImpl, GameRoomImpl gameRoomImpl) {
        this.mRtcRoom = rTCRoomImpl;
        this.mGameRTCRoom = gameRoomImpl;
    }

    public void onControlMessageSendResult(long j, int i) {
        LogUtil.d("RtcRoomEventHandler", "onControlMessageSendResult...");
        try {
            this.mRtcRoom.getRtcRoomHandler().onControlMessageSendResult(j, ControlMessageSendResult.fromId(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onControlMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onControlMessageSendResult callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRoomMessageSendResult(long j, int i) {
        LogUtil.d("RtcRoomEventHandler", "onRoomMessageSendResult...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomMessageSendResult(j, i);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomMessageSendResult(j, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onRoomMessageSendResult callback catch exception.\n", e.getMessage()));
        }
    }

    public void onStreamPublishSuccess(String str, boolean z) {
        LogUtil.d("RtcRoomEventHandler", "onStreamPublishSuccess...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onStreamPublishSuccess(str, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onStreamPublishSuccess(str, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onStreamPublishSuccess", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onStreamPublishSuccess callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserMessageSendResult(long j, int i) {
        LogUtil.d("RtcRoomEventHandler", "onUserMessageSendResult...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserMessageSendResult(j, i);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserMessageSendResult(j, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserMessageSendResult callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioStreamBanned(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        LogUtil.d("RtcRoomEventHandler", O.C("onAudioStreamBanned, user: ", str, ", banned: ", str2));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onAudioStreamBanned(str, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onAudioStreamBanned(str, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onAudioStreamBanned", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onAudioStreamBanned callback catch exception.\n", e.getMessage()));
        }
    }

    public void onSetRoomExtraInfoResult(long j, int i) {
        LogUtil.d("RtcRoomEventHandler", "onSetRoomExtraInfoResult,result:" + i);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onSetRoomExtraInfoResult(j, SetRoomExtraInfoResult.fromId(i));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onSetRoomExtraInfoResult(j, SetRoomExtraInfoResult.fromId(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onSetRoomExtraInfoResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onSetRoomExtraInfoResult callback catch exception.\n" + e.getMessage());
        }
    }

    public void onStreamRemove(RTCStream rTCStream, int i) {
        LogUtil.d("RtcRoomEventHandler", O.C("onStreamRemove...uid: ", rTCStream.userId));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onStreamRemove(rTCStream, StreamRemoveReason.values()[i]);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onStreamRemove(rTCStream, StreamRemoveReason.values()[i]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onStreamRemove", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onStreamRemove callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserLeave(String str, int i) {
        LogUtil.d("RtcRoomEventHandler", "onUserLeave... uid: " + str + ", reason: " + i);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserLeave(str, i);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserLeave(str, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserLeave", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onUserLeave callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserPublishScreen(String str, int i) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishScreen... uid: " + str + ", type: " + i);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishScreen(str, MediaStreamType.valueOf(i));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishScreen(str, MediaStreamType.valueOf(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishScreen", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onUserPublishScreen callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserPublishStream(String str, int i) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishStream... uid: " + str + ", type: " + i);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishStream(str, MediaStreamType.valueOf(i));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishStream(str, MediaStreamType.valueOf(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishStream", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onUserPublishStream callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserVisibilityChanged(boolean z, UserVisibilityChangeError userVisibilityChangeError) {
        LogUtil.d("RtcRoomEventHandler", "onUserVisibilityChanged, currentUserVisibility:" + z + ", errorCode:" + userVisibilityChangeError);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserVisibilityChanged(z, userVisibilityChangeError);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserVisibilityChanged(z, userVisibilityChangeError);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserVisibilityChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcRoomEventHandler", "onUserVisibilityChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onVideoStreamBanned(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        LogUtil.d("RtcRoomEventHandler", O.C("onVideoStreamBanned, user: ", str, ", banned: ", str2));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onVideoStreamBanned(str, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onVideoStreamBanned(str, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onVideoStreamBanned", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onVideoStreamBanned callback catch exception.\n", e.getMessage()));
        }
    }

    public void onNetworkQuality(InternalNetworkQualityInfo internalNetworkQualityInfo, InternalNetworkQualityInfo[] internalNetworkQualityInfoArr) {
        IRTCRoomEventHandler rtcRoomHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Local onNetworkQuality, uid: ");
        sb.append(internalNetworkQualityInfo.uid);
        sb.append(", info: ");
        sb.append(internalNetworkQualityInfo.toString());
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rtcRoomHandler = rTCRoomImpl.getRtcRoomHandler();
            } else {
                GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
                if (gameRoomImpl != null) {
                    rtcRoomHandler = gameRoomImpl.getRtcRoomHandler();
                } else {
                    return;
                }
            }
            if (rtcRoomHandler != null) {
                NetworkQualityStats[] networkQualityStatsArr = new NetworkQualityStats[internalNetworkQualityInfoArr.length];
                for (int i = 0; i < internalNetworkQualityInfoArr.length; i++) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Remote onNetworkQuality, uid: ");
                    sb2.append(internalNetworkQualityInfoArr[i].uid);
                    sb2.append(", info: ");
                    sb2.append(internalNetworkQualityInfoArr[i].toString());
                    LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
                    networkQualityStatsArr[i] = new NetworkQualityStats(internalNetworkQualityInfoArr[i]);
                }
                rtcRoomHandler.onNetworkQuality(new NetworkQualityStats(internalNetworkQualityInfo), networkQualityStatsArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onNetworkQuality", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onNetworkQuality callback catch exception.\n");
            sb3.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb3));
        }
    }

    public void onAVSyncEvent(String str, String str2, AVSyncEvent aVSyncEvent) {
        LogUtil.d("RtcRoomEventHandler", "onAVSyncEvent...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onAVSyncEvent(str, str2, aVSyncEvent);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onAVSyncEvent(str, str2, aVSyncEvent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onAVSyncEvent", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onAVSyncEvent callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserPublishScreenAudio(String str, String str2, boolean z) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishScreenAudio");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishScreenAudio(str, str2, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishScreenAudio(str, str2, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishScreenAudio", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserPublishScreenAudio callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserPublishScreenVideo(String str, String str2, boolean z) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishScreenVideo");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishScreenVideo(str, str2, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishScreenVideo(str, str2, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishScreenVideo", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserPublishScreenVideo callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserPublishStreamAudio(String str, String str2, boolean z) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishStreamAudio");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishStreamAudio(str, str2, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishStreamAudio(str, str2, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishStreamAudio", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserPublishStreamAudio callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserPublishStreamVideo(String str, String str2, boolean z) {
        LogUtil.d("RtcRoomEventHandler", "onUserPublishStreamVideo");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserPublishStreamVideo(str, str2, z);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserPublishStreamVideo(str, str2, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserPublishStreamVideo", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", O.C("onUserPublishStreamVideo callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomBinaryMessageReceived, length: ");
        sb.append(byteBuffer.capacity());
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomBinaryMessageReceived(str, byteBuffer.duplicate());
                this.mRtcRoom.getRtcRoomHandler().onRoomBinaryMessageReceived(j, str, byteBuffer);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomBinaryMessageReceived(str, byteBuffer.duplicate());
                this.mGameRTCRoom.getRtcRoomHandler().onRoomBinaryMessageReceived(j, str, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomBinaryMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRoomBinaryMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onRoomMessageReceived(String str, String str2, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomMessageReceived: ");
        sb.append(str2);
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomMessageReceived(str, str2);
                this.mRtcRoom.getRtcRoomHandler().onRoomMessageReceived(j, str, str2);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomMessageReceived(str, str2);
                this.mGameRTCRoom.getRtcRoomHandler().onRoomMessageReceived(j, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "oromerec3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRoomMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onSubtitleStateChanged(int i, int i2, String str) {
        LogUtil.d("RtcRoomEventHandler", "onSubtitleStateChanged, state: " + i + ", errorCode: " + i2 + ", errorMessage: " + str);
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onSubtitleStateChanged(SubtitleState.fromId(i), SubtitleErrorCode.fromId(i2), str);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onSubtitleStateChanged(SubtitleState.fromId(i), SubtitleErrorCode.fromId(i2), str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onSubtitleStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandler", "onSubtitleStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserBinaryMessageReceived: uid:");
        sb.append(str);
        sb.append("binary message length");
        sb.append(byteBuffer.capacity());
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserBinaryMessageReceived(str, byteBuffer.duplicate());
                this.mRtcRoom.getRtcRoomHandler().onUserBinaryMessageReceived(j, str, byteBuffer);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserBinaryMessageReceived(str, byteBuffer.duplicate());
                this.mGameRTCRoom.getRtcRoomHandler().onUserBinaryMessageReceived(j, str, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserBinaryMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserBinaryMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onUserMessageReceived(String str, String str2, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserMessageReceived: uid:");
        sb.append(str);
        sb.append("message");
        sb.append(str2);
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserMessageReceived(str, str2);
                this.mRtcRoom.getRtcRoomHandler().onUserMessageReceived(j, str, str2);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserMessageReceived(str, str2);
                this.mGameRTCRoom.getRtcRoomHandler().onUserMessageReceived(j, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "ousmerec3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserMessageReceived callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onUserUnpublishScreen(String str, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserUnPublishScreen... uid: ");
        sb.append(str);
        sb.append(", type: ");
        sb.append(i);
        sb.append(", reasen:");
        sb.append(i2);
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserUnpublishScreen(str, MediaStreamType.valueOf(i), StreamRemoveReason.values()[i2]);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserUnpublishScreen(str, MediaStreamType.valueOf(i), StreamRemoveReason.values()[i2]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserUnpublishScreen", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserUnPublishScreen callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onUserUnpublishStream(String str, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserUnPublishStream... uid: ");
        sb.append(str);
        sb.append(", type: ");
        sb.append(i);
        sb.append(", reasen:");
        sb.append(i2);
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onUserUnpublishStream(str, MediaStreamType.valueOf(i), StreamRemoveReason.values()[i2]);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onUserUnpublishStream(str, MediaStreamType.valueOf(i), StreamRemoveReason.values()[i2]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onUserUnpublishStream", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserUnPublishStream callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onAudioPublishStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onAudioPublishStateChanged(str, str2, publishState, publishStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onAudioPublishStateChanged(str, str2, publishState, publishStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onAudioPublishStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioPublishStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onAudioSubscribeStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onAudioSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onAudioSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onAudioSubscribeStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioSubscribeStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onRoomEvent(String str, String str2, int i, InternalRoomEventInfo internalRoomEventInfo) {
        LogUtil.d("RtcRoomEventHandler", "onRoomEvent...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomEvent(str, str2, RoomEvent.valueOf(i), new RoomEventInfo(internalRoomEventInfo));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomEvent(str, str2, RoomEvent.valueOf(i), new RoomEventInfo(internalRoomEventInfo));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomEvent", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRtcStats callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onRoomExtraInfoUpdate(String str, String str2, String str3, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomExtraInfoUpdate , key:");
        sb.append(str);
        sb.append(",value:");
        sb.append(str2);
        LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomExtraInfoUpdate(str, str2, str3, j);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomExtraInfoUpdate(str, str2, str3, j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomExtraInfoUpdate", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRoomExtraInfoUpdate callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcRoomEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onRoomStateChanged(String str, String str2, int i, String str3) {
        LogUtil.d("RtcRoomEventHandler", "onRoomStateChanged...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomStateChanged(str, str2, i, str3);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomStateChanged(str, str2, i, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onRoomStateChangedWithReason(String str, String str2, int i, int i2) {
        LogUtil.d("RtcRoomEventHandler", "onRoomStateChangedWithReason...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onRoomStateChangedWithReason(str, str2, RoomState.valueOf(i), RoomStateChangeReason.valueOf(i2));
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onRoomStateChangedWithReason(str, str2, RoomState.valueOf(i), RoomStateChangeReason.valueOf(i2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onRoomStateChangedWithReason", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onScreenAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onScreenAudioPublishStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onScreenAudioPublishStateChanged(str, str2, publishState, publishStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onScreenAudioPublishStateChanged(str, str2, publishState, publishStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onScreenAudioPublishStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScreenAudioPublishStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onScreenAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onScreenAudioSubscribeStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onScreenAudioSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onScreenAudioSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onScreenAudioSubscribeStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScreenAudioSubscribeStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onScreenVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onScreenVideoPublishStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onScreenVideoPublishStateChanged(str, str2, publishState, publishStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onScreenVideoPublishStateChanged(str, str2, publishState, publishStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onScreenVideoPublishStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScreenVideoPublishStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onScreenVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onScreenVideoSubscribeStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onScreenVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onScreenVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onScreenVideoSubscribeStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScreenVideoSubscribeStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onStreamStateChanged(String str, String str2, int i, String str3) {
        LogUtil.d("RtcRoomEventHandler", "onStreamStateChanged...");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onStreamStateChanged(str, str2, i, str3);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onStreamStateChanged(str, str2, i, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onStreamStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStreamStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onVideoPublishStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onVideoPublishStateChanged(str, str2, publishState, publishStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onVideoPublishStateChanged(str, str2, publishState, publishStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onVideoPublishStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoPublishStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }

    public void onVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        LogUtil.d("RtcRoomEventHandler", "onVideoSubscribeStateChanged");
        try {
            RTCRoomImpl rTCRoomImpl = this.mRtcRoom;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.getRtcRoomHandler().onVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
                return;
            }
            GameRoomImpl gameRoomImpl = this.mGameRTCRoom;
            if (gameRoomImpl != null) {
                gameRoomImpl.getRtcRoomHandler().onVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandler", "onVideoSubscribeStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoSubscribeStateChanged callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandler", StringBuilderCache.release(sb));
        }
    }
}
