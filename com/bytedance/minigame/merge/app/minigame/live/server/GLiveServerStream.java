package com.bytedance.minigame.merge.app.minigame.live.server;

import X.C0J9U;
import X.C486640Ivz;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class GLiveServerStream implements ISocketDataHandler, ILivePushStream.LiveStatusListener {
    public ByteBuffer mFakeAudioBuffer;
    public DataPacket.AudioFrame mFakeAudioFrame;
    public DataPacket.VideoFrame mFakeVideoFrame;
    public final IPCServer mIPCServer;
    public boolean mIsPaused;
    public long mLastPauseTime;
    public volatile int mLivingStatus;
    public ILivePushStream.PushParams mPushParams;
    public final GLiveHostServerManager mServerManager;
    public Thread mStubPushThread;
    public final Object mPushVideoLock = new Object();
    public final Object mPushAudioLock = new Object();
    public ByteBuffer pushAudioBuffer = null;
    public ByteBuffer pushVideoBuffer = null;
    public final Object mStubThreadNotifier = new Object();
    public int mFrameNums = 0;
    public long mStartTime = 0;
    public long mTotalLiveTime = 0;

    private void onLiveCoreResumed() {
        this.mIsPaused = false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String str) {
    }

    public ILivePushStream.PushParams getCurrentPushParams() {
        return this.mPushParams;
    }

    private void processLiveResume() {
        this.mStartTime = TimeMeter.currentMillis();
    }

    public boolean isLiving() {
        if (this.mLivingStatus != 0) {
            return true;
        }
        return false;
    }

    private void calculateFps() {
        if (this.mStartTime == 0) {
            return;
        }
        this.mFrameNums++;
    }

    private void processLivePause() {
        this.mTotalLiveTime += TimeMeter.currentMillis() - this.mStartTime;
        this.mStartTime = 0L;
    }

    public void clearStub() {
        Thread thread = this.mStubPushThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.mStubPushThread = null;
        this.mFakeVideoFrame = null;
        this.mFakeAudioBuffer = null;
        this.mFakeAudioFrame = null;
    }

    private synchronized void onLiveCorePaused() {
        this.mIsPaused = true;
        this.mLastPauseTime = SystemClock.uptimeMillis();
        if (this.mStubPushThread == null) {
            TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveServerStream.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    while (true) {
                        try {
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            GLiveServerStream gLiveServerStream = GLiveServerStream.this;
                            if (!gLiveServerStream.mIsPaused) {
                                synchronized (gLiveServerStream.mStubThreadNotifier) {
                                    GLiveServerStream.this.mStubThreadNotifier.wait();
                                }
                            }
                            GLiveServerStream.this.stubPushAudioVideoData();
                            long jUptimeMillis2 = 10 - (SystemClock.uptimeMillis() - jUptimeMillis);
                            if (jUptimeMillis2 > 0) {
                                Thread.sleep(jUptimeMillis2);
                            }
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ser4.GLiveServerStream$4", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            return;
                        }
                    }
                }
            }, "stubPushThread");
            this.mStubPushThread = transmitThread;
            ThreadMethodProxy.start(transmitThread);
        } else {
            synchronized (this.mStubThreadNotifier) {
                this.mStubThreadNotifier.notify();
            }
        }
    }

    public void onLiveStarted() {
        this.mLivingStatus = 1;
        this.mIsPaused = false;
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().setLiveStatusListener(this);
        C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveServerStream.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GLiveServerStream.this.reportLiveStart();
            }
        });
    }

    public void onLiveStopped() {
        if (!isLiving()) {
            return;
        }
        this.mLivingStatus = 0;
        this.mIsPaused = false;
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().stop();
        this.mPushParams = null;
        C0J9U.LIZIZ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveServerStream.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GLiveServerStream.this.reportLiveStop();
                GLiveServerStream.this.clearStub();
            }
        });
    }

    public void reportLiveStart() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            ILivePushStream.PushParams pushParams = this.mPushParams;
            if (pushParams != null) {
                jSONObject.put("pushWidth", pushParams.getWidth());
                jSONObject.put("pushHeight", pushParams.getHeight());
                jSONObject.put("minBitRate", pushParams.getMinBitrate());
                jSONObject.put("defaultBitRate", pushParams.getDefaultBitrate());
                jSONObject.put("maxBitRate", pushParams.getMaxBitrate());
                jSONObject.put("pushFps", pushParams.getFps());
                jSONObject.put("gopSec", pushParams.getGopSec());
                C486640Ivz.LIZ(null, null, "mp_host_live_start", jSONObject, null, null);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ser4.gli", "rlivst", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GLive.server.m.stream", "report live start JSON failed", e);
        }
        this.mStartTime = TimeMeter.currentMillis();
    }

    public void reportLiveStop() throws JSONException {
        int i;
        if (this.mStartTime != 0) {
            this.mTotalLiveTime += TimeMeter.currentMillis() - this.mStartTime;
        }
        long j = this.mTotalLiveTime / 1000;
        if (j > 0) {
            i = (int) (this.mFrameNums / j);
        } else {
            i = -1;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("push_fps", i);
            jSONObject.put("live_duration", this.mTotalLiveTime / 1000);
            C486640Ivz.LIZ(null, null, "mp_host_live_end", null, jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ser4.gli", "rlivsto", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GLive.server.m.stream", "report live end JSON failed", e);
        }
        this.mStartTime = 0L;
        this.mFrameNums = 0;
        this.mTotalLiveTime = 0L;
    }

    public void stubPushAudioVideoData() {
        ByteBuffer byteBuffer = this.pushVideoBuffer;
        ByteBuffer byteBuffer2 = this.mFakeAudioBuffer;
        DataPacket.VideoFrame videoFrame = this.mFakeVideoFrame;
        DataPacket.AudioFrame audioFrame = this.mFakeAudioFrame;
        if (byteBuffer != null && byteBuffer2 != null && videoFrame != null && audioFrame != null) {
            ILivePushStream pushStream = ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream();
            synchronized (this.mPushVideoLock) {
                byteBuffer.position(0);
                pushStream.pushVideoFrame(byteBuffer, videoFrame.width, videoFrame.height, videoFrame.colorFormat, audioFrame.timestamp);
            }
            byteBuffer2.position(0);
            byteBuffer2.limit(byteBuffer2.capacity());
            synchronized (this.mPushAudioLock) {
                pushStream.pushAudioFrame(byteBuffer2, audioFrame.sampleHZ, audioFrame.channel, audioFrame.bitWidth, audioFrame.sampleCount, audioFrame.timestamp);
                audioFrame.timestamp += ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        if (!this.mIPCServer.isForegroundProcess(String.valueOf(dataPacket.pid))) {
            return false;
        }
        byte b = dataPacket.type;
        if (b == 1) {
            pushVideo(IPCUtils.decodeVideoFrame(dataPacket.data));
            return true;
        }
        if (b == 2) {
            pushAudio(IPCUtils.decodeAudioFrame(dataPacket.data));
            return true;
        }
        if (b != 3) {
            return false;
        }
        return callMethod(IPCUtils.decodeMethodFrame(dataPacket.data));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String str) {
        if (this.mIPCServer.isForegroundProcess(str) && isLiving()) {
            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().pause();
            onLiveCorePaused();
            processLivePause();
            AppBrandLogger.d("GLive.server.m.stream", "foreground living client dead, pause live");
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream.LiveStatusListener
    public void onStatusChanged(int i) {
        if (this.mLivingStatus == 1 && i == 0) {
            AppBrandLogger.i("GLive.server.m.stream", "live status changed trigger stop live");
            this.mServerManager.triggerStopLive();
        }
        this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_live_status_changed", Boolean.valueOf(isLiving())));
    }

    public boolean validateVideoFrame(DataPacket.VideoFrame videoFrame) {
        ILivePushStream.PushParams pushParams = this.mPushParams;
        if (pushParams == null || pushParams.getWidth() != videoFrame.width) {
            return false;
        }
        int height = this.mPushParams.getHeight();
        int i = videoFrame.height;
        if (height != i) {
            return false;
        }
        int i2 = videoFrame.colorFormat;
        if (i2 == 1) {
            if (videoFrame.data.length != videoFrame.width * i * 4) {
                return false;
            }
        } else if (i2 != 1 && videoFrame.data.length != ((videoFrame.width * i) * 3) / 2) {
            return false;
        }
        return true;
    }

    private boolean callMethod(JSONObject jSONObject) {
        if (jSONObject != null && isLiving()) {
            String strDecodeMethodName = IPCUtils.decodeMethodName(jSONObject);
            if ("method_process_state_changed".equals(strDecodeMethodName)) {
                Object objDecodeMethodParams = IPCUtils.decodeMethodParams(jSONObject);
                if (objDecodeMethodParams instanceof Integer) {
                    int iIntValue = ((Integer) objDecodeMethodParams).intValue();
                    if (iIntValue != 2) {
                        if (iIntValue == 4) {
                            onLiveCoreResumed();
                            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().resume();
                            processLiveResume();
                            AppBrandLogger.d("GLive.server.m.stream", "method_process_state_changed, resume live");
                        }
                    } else {
                        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().pause();
                        onLiveCorePaused();
                        processLivePause();
                        AppBrandLogger.d("GLive.server.m.stream", "method_process_state_changed, pause live");
                    }
                }
            }
            Boolean boolIsNeedPushVideoFrame = isNeedPushVideoFrame(strDecodeMethodName, String.valueOf(IPCUtils.decodeMethodParams(jSONObject)));
            if (Boolean.TRUE.equals(boolIsNeedPushVideoFrame)) {
                onLiveCoreResumed();
                processLiveResume();
            } else if (Boolean.FALSE.equals(boolIsNeedPushVideoFrame)) {
                onLiveCorePaused();
                processLivePause();
                return false;
            }
        }
        return false;
    }

    private void pushAudio(DataPacket.AudioFrame audioFrame) {
        if (this.mIsPaused) {
            return;
        }
        ArrayList<byte[]> arrayListDecodeAudioData = IPCUtils.decodeAudioData(audioFrame);
        if (this.mFakeAudioFrame == null) {
            this.mFakeAudioFrame = audioFrame;
        }
        this.mFakeAudioFrame.timestamp = audioFrame.timestamp;
        Iterator<byte[]> it = arrayListDecodeAudioData.iterator();
        int i = 0;
        while (it.hasNext()) {
            byte[] next = it.next();
            ByteBuffer byteBuffer = this.pushAudioBuffer;
            if (byteBuffer == null || byteBuffer.capacity() < next.length) {
                this.pushAudioBuffer = ByteBuffer.allocateDirect(next.length);
            }
            if (this.mFakeAudioBuffer == null) {
                this.mFakeAudioBuffer = ByteBuffer.allocateDirect(next.length);
            }
            this.pushAudioBuffer.position(0);
            this.pushAudioBuffer.put(next);
            ILivePushStream pushStream = ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream();
            synchronized (this.mPushAudioLock) {
                int iPushAudioFrame = pushStream.pushAudioFrame(this.pushAudioBuffer, audioFrame.sampleHZ, audioFrame.channel, audioFrame.bitWidth, audioFrame.sampleCount, audioFrame.timestamp - ((100 - i) * 10000));
                if (iPushAudioFrame != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pushAudio failed, error code: ");
                    sb.append(String.valueOf(iPushAudioFrame));
                    AppBrandLogger.e("GLive.server.m.stream", StringBuilderCache.release(sb));
                }
            }
            i++;
        }
    }

    private void pushVideo(DataPacket.VideoFrame videoFrame) {
        if (this.mIsPaused || !validateVideoFrame(videoFrame)) {
            return;
        }
        calculateFps();
        ByteBuffer byteBuffer = this.pushVideoBuffer;
        if (byteBuffer == null || byteBuffer.capacity() < videoFrame.data.length) {
            this.pushVideoBuffer = ByteBuffer.allocateDirect((int) (videoFrame.width * videoFrame.height * 4 * 1.1d));
        }
        if (this.mFakeVideoFrame == null) {
            this.mFakeVideoFrame = videoFrame;
        }
        this.mFakeVideoFrame.timestamp = videoFrame.timestamp;
        try {
            synchronized (this.mPushVideoLock) {
                this.pushVideoBuffer.clear();
                this.pushVideoBuffer.put(videoFrame.data);
                this.pushVideoBuffer.flip();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ser4.gli", "pusvi", "java/lang/Exception", ProfileManager.VERSION);
        }
        ILivePushStream pushStream = ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream();
        synchronized (this.mPushVideoLock) {
            int iPushVideoFrame = pushStream.pushVideoFrame(this.pushVideoBuffer, videoFrame.width, videoFrame.height, videoFrame.colorFormat, videoFrame.timestamp);
            if (iPushVideoFrame != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pushVideo failed, error code: ");
                sb.append(String.valueOf(iPushVideoFrame));
                AppBrandLogger.e("GLive.server.m.stream", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Video TimeStamp: ");
                sb2.append(videoFrame.timestamp);
                AppBrandLogger.e("GLive.server.m.stream", StringBuilderCache.release(sb2));
            }
        }
    }

    public GLiveServerStream(GLiveHostServerManager gLiveHostServerManager, IPCServer iPCServer) {
        this.mServerManager = gLiveHostServerManager;
        this.mIPCServer = iPCServer;
        iPCServer.registerDataHandler(this);
    }

    private Boolean isNeedPushVideoFrame(String str, String str2) {
        if ("method_special_act_jump_start".equals(str)) {
            return Boolean.FALSE;
        }
        if ("method_special_act_jump_ended".equals(str)) {
            return Boolean.TRUE;
        }
        if ("method_special_act".equals(str)) {
            JSONObject json = new SandboxJsonObject(str2).toJson();
            int iOptInt = json.optInt("type");
            if (iOptInt == 2 || iOptInt == 3) {
                int iOptInt2 = json.optInt("state", -1);
                if (1 == iOptInt2) {
                    return Boolean.FALSE;
                }
                if (iOptInt2 == 0) {
                    return Boolean.TRUE;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public void startPushStream(String str, String str2, String str3, String str4, boolean z, ILivePushStream.PushParams pushParams, final IActionCallback iActionCallback) {
        AppBrandLogger.i("GLive.server.m.stream", "start streaming");
        ILivePushStream pushStream = ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream();
        if (this.mLivingStatus != 0) {
            onLiveCoreResumed();
            if (this.mServerManager.getMSpecialAction().onJumpGameFinished(str3)) {
                AppBrandLogger.i("GLive.server.m.stream", "reuse living room from changeGame");
                processLiveResume();
                iActionCallback.onResult(0);
                return;
            } else {
                if (pushStream.isPaused()) {
                    AppBrandLogger.i("GLive.server.m.stream", "reuse living room from launch");
                    pushStream.resume();
                    processLiveResume();
                    iActionCallback.onResult(0);
                    return;
                }
                AppBrandLogger.e("GLive.server.m.stream", "reuse living room failed");
                iActionCallback.onResult(-254);
                return;
            }
        }
        this.mPushParams = pushParams;
        pushStream.startStreaming(str, str2, str3, str4, z, pushParams, new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveServerStream.3
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
            public void onResult(int i) {
                iActionCallback.onResult(i);
            }
        });
        AppBrandLogger.i("GLive.server.m.stream", "start new living room");
    }
}
