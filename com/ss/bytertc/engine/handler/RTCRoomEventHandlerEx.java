package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.data.AVSyncEvent;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.utils.LogUtil;

/* loaded from: classes8.dex */
public class RTCRoomEventHandlerEx {
    public RTCRoomImpl mRtcRoom;

    public RTCRoomEventHandlerEx(RTCRoomImpl rTCRoomImpl) {
        this.mRtcRoom = rTCRoomImpl;
    }

    public void onAVSyncEvent(StreamKey streamKey, AVSyncEvent aVSyncEvent) {
        LogUtil.d("RtcRoomEventHandlerEx", "onAVSyncEvent...");
        try {
            IRTCRoomEventHandlerEx rtcRoomHandlerEx = this.mRtcRoom.getRtcRoomHandlerEx();
            if (rtcRoomHandlerEx != null) {
                rtcRoomHandlerEx.onAVSyncEvent(streamKey, aVSyncEvent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerEx", "onAVSyncEvent", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerEx", O.C("onAVSyncEvent callback catch exception.\n", e.getMessage()));
        }
    }

    public void onStreamPublishSuccess(String str, StreamIndex streamIndex, boolean z) {
        LogUtil.d("RtcRoomEventHandlerEx", "onStreamPublishSuccess...");
        try {
            IRTCRoomEventHandlerEx rtcRoomHandlerEx = this.mRtcRoom.getRtcRoomHandlerEx();
            if (rtcRoomHandlerEx != null) {
                rtcRoomHandlerEx.onStreamPublishSuccess(str, streamIndex, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerEx", "onStreamPublishSuccess", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerEx", O.C("onStreamPublishSuccess callback catch exception.\n", e.getMessage()));
        }
    }

    public void onStreamStateChanged(StreamKey streamKey, int i, String str) {
        LogUtil.d("RtcRoomEventHandlerEx", "onStreamStateChanged streamIndex: " + streamKey.getStreamIndex());
        try {
            IRTCRoomEventHandlerEx rtcRoomHandlerEx = this.mRtcRoom.getRtcRoomHandlerEx();
            if (rtcRoomHandlerEx != null) {
                rtcRoomHandlerEx.onStreamStateChanged(streamKey, i, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerEx", "onStreamStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerEx", "onStreamStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, int i) {
        LogUtil.d("RtcRoomEventHandlerEx", "onUserPublishStream streamIndex: " + remoteStreamKey.getStreamIndex());
        try {
            IRTCRoomEventHandlerEx rtcRoomHandlerEx = this.mRtcRoom.getRtcRoomHandlerEx();
            if (rtcRoomHandlerEx != null) {
                rtcRoomHandlerEx.onUserPublishStream(remoteStreamKey, z, MediaStreamType.valueOf(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerEx", "onUserPublishStream", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcRoomEventHandlerEx", "onUserPublishStream callback catch exception.\n" + e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:4:0x001b, B:7:0x0029, B:9:0x0031, B:6:0x0023), top: B:14:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUserUnpublishStream(com.ss.bytertc.engine.data.RemoteStreamKey r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onUserUnpublishStream streamIndex: "
            r1.append(r0)
            com.ss.bytertc.engine.data.StreamIndex r0 = r7.getStreamIndex()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "RtcRoomEventHandlerEx"
            com.ss.bytertc.engine.utils.LogUtil.d(r5, r0)
            if (r9 < 0) goto L23
            com.ss.bytertc.engine.type.StreamRemoveReason r0 = com.ss.bytertc.engine.type.StreamRemoveReason.STREAM_REMOVE_REASON_PUBLISH_PRIVILEGE_TOKEN_EXPIRED     // Catch: java.lang.Exception -> L3f
            int r0 = r0.value()     // Catch: java.lang.Exception -> L3f
            if (r9 <= r0) goto L29
        L23:
            java.lang.String r0 = "onUserUnpublishStream callback reason invalid.\n"
            com.ss.bytertc.engine.utils.LogUtil.d(r5, r0)     // Catch: java.lang.Exception -> L3f
            r9 = 0
        L29:
            com.ss.bytertc.engine.RTCRoomImpl r0 = r6.mRtcRoom     // Catch: java.lang.Exception -> L3f
            com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx r2 = r0.getRtcRoomHandlerEx()     // Catch: java.lang.Exception -> L3f
            if (r2 == 0) goto L62
            com.ss.bytertc.engine.type.MediaStreamType r1 = com.ss.bytertc.engine.type.MediaStreamType.valueOf(r8)     // Catch: java.lang.Exception -> L3f
            com.ss.bytertc.engine.type.StreamRemoveReason[] r0 = com.ss.bytertc.engine.type.StreamRemoveReason.values()     // Catch: java.lang.Exception -> L3f
            r0 = r0[r9]     // Catch: java.lang.Exception -> L3f
            r2.onUserUnpublishStream(r7, r1, r0)     // Catch: java.lang.Exception -> L3f
            return
        L3f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.byt.eng.ha.RTCRoomEventHandlerEx"
            java.lang.String r0 = "onUserUnpublishStream"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onUserUnpublishStream callback catch exception.\n"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.bytertc.engine.utils.LogUtil.d(r5, r0)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.handler.RTCRoomEventHandlerEx.onUserUnpublishStream(com.ss.bytertc.engine.data.RemoteStreamKey, int, int):void");
    }

    public void onStreamSubscribed(int i, String str, StreamIndex streamIndex, SubscribeConfig subscribeConfig) {
        LogUtil.d("RtcRoomEventHandlerEx", "onStreamSubscribed...");
        try {
            IRTCRoomEventHandlerEx rtcRoomHandlerEx = this.mRtcRoom.getRtcRoomHandlerEx();
            if (rtcRoomHandlerEx != null) {
                rtcRoomHandlerEx.onStreamSubscribed(i, str, streamIndex, subscribeConfig);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCRoomEventHandlerEx", "onStreamSubscribed", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStreamSubscribed callback catch exception.\n");
            sb.append(e.getMessage());
            LogUtil.d("RtcRoomEventHandlerEx", StringBuilderCache.release(sb));
        }
    }
}
