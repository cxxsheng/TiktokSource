package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.IWTNStreamEventHandler;
import com.ss.bytertc.engine.InternalRemoteAudioStats;
import com.ss.bytertc.engine.InternalRemoteVideoStats;
import com.ss.bytertc.engine.WTNStream;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.ss.bytertc.engine.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeWTNStreamEventHandler {
    public WeakReference<WTNStream> mWTNStream;

    public static ByteBuffer allocateDirectByteBuffer(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    public NativeWTNStreamEventHandler(WTNStream wTNStream) {
        this.mWTNStream = new WeakReference<>(wTNStream);
    }

    public void onWTNFirstRemoteAudioFrame(String str) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        LogUtil.d("NativeWTNStreamEventHandler", O.C("onWTNFirstRemoteAudioFrame...streamid: ", str));
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNFirstRemoteAudioFrame(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNFirstRemoteAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", O.C("onWTNFirstRemoteAudioFrame callback catch exception.\n", e.getMessage()));
        }
    }

    public void onWTNFirstRemoteVideoFrameDecoded(String str, VideoFrameInfo videoFrameInfo) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        LogUtil.d("NativeWTNStreamEventHandler", "onWTNFirstRemoteVideoFrameDecoded...streamid: " + str + ", width: " + videoFrameInfo.getWidth() + ", height: " + videoFrameInfo.getHeight());
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNFirstRemoteVideoFrameDecoded(str, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNFirstRemoteVideoFrameDecoded", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", "onWTNFirstRemoteVideoFrameDecoded callback catch exception.\n" + e.getMessage());
        }
    }

    public void onWTNRemoteAudioStats(String str, InternalRemoteAudioStats internalRemoteAudioStats) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWTNRemoteAudioStats, streamid");
        sb.append(str);
        LogUtil.d("NativeWTNStreamEventHandler", StringBuilderCache.release(sb));
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNRemoteAudioStats(str, new RemoteAudioStats(internalRemoteAudioStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNRemoteAudioStats", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWTNRemoteAudioStats callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("NativeWTNStreamEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onWTNRemoteVideoStats(String str, InternalRemoteVideoStats internalRemoteVideoStats) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWTNRemoteVideoStats, streamid");
        sb.append(str);
        LogUtil.d("NativeWTNStreamEventHandler", StringBuilderCache.release(sb));
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNRemoteVideoStats(str, new RemoteVideoStats(internalRemoteVideoStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNRemoteVideoStats", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWTNRemoteVideoStats callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("NativeWTNStreamEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, int i) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNDataMessageReceived(str, byteBuffer, DataMessageSourceType.fromId(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNDataMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", O.C("onWTNDataMessageReceived callback catch exception.\n", e.getMessage()));
        }
    }

    public void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNSEIMessageReceived(str, i, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNSEIMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", O.C("onWTNSEIMessageReceived callback catch exception.\n", e.getMessage()));
        }
    }

    public void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        LogUtil.d("NativeWTNStreamEventHandler", "onWTNRemoteAudioStateChanged state(" + wTNRemoteAudioState + ") reason(" + wTNRemoteAudioStateChangeReason + ") streamId:" + str);
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNRemoteAudioStateChanged(str, wTNRemoteAudioState, wTNRemoteAudioStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNRemoteAudioStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", "onWTNRemoteAudioStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        LogUtil.d("NativeWTNStreamEventHandler", "onWTNRemoteVideoStateChanged state(" + wTNRemoteVideoState + ") reason(" + wTNRemoteVideoStateChangeReason + ") streamId:" + str);
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNRemoteVideoStateChanged(str, wTNRemoteVideoState, wTNRemoteVideoStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNRemoteVideoStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("NativeWTNStreamEventHandler", "onWTNRemoteVideoStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onWTNPlayStateChanged(String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWTNPlayStateChanged state(");
        sb.append(wTNPlayState);
        sb.append(") state(");
        sb.append(wTNPlayState2);
        sb.append(") reason(");
        sb.append(wTNPlayStateChangeReason);
        sb.append(") streamId:");
        sb.append(str);
        LogUtil.d("NativeWTNStreamEventHandler", StringBuilderCache.release(sb));
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNPlayStateChanged(str, wTNPlayState, wTNPlayState2, wTNPlayStateChangeReason, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNPlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWTNPlayStateChanged callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("NativeWTNStreamEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i) {
        IWTNStreamEventHandler wTNStreamEventHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWTNPushStateChanged state(");
        sb.append(wTNPushState);
        sb.append(") state(");
        sb.append(wTNPushState2);
        sb.append(") reason(");
        sb.append(wTNPushStateChangeReason);
        sb.append(") streamId:");
        sb.append(str);
        LogUtil.d("NativeWTNStreamEventHandler", StringBuilderCache.release(sb));
        try {
            WTNStream wTNStream = this.mWTNStream.get();
            if (wTNStream != null && (wTNStreamEventHandler = wTNStream.getWTNStreamEventHandler()) != null) {
                wTNStreamEventHandler.onWTNPushStateChanged(str, wTNPushState, wTNPushState2, wTNPushStateChangeReason, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.NativeWTNStreamEventHandler", "onWTNPushStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWTNPushStateChanged callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("NativeWTNStreamEventHandler", StringBuilderCache.release(sb2));
        }
    }
}
