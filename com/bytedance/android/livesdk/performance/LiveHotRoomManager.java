package com.bytedance.android.livesdk.performance;

import X.C2359291HGy;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_HOT_RESET_TIME_INTERVAL;
import com.bytedance.android.livesdk.performance.LiveHotRoomManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.HotRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;

/* loaded from: classes16.dex */
public class LiveHotRoomManager implements IHotRoomManager {
    public final Runnable checkResetTimeRunnable = new Runnable() { // from class: X.0Zwb
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveHotRoomManager liveHotRoomManager = this.a;
            if (jCurrentTimeMillis - liveHotRoomManager.mLastHotRoomMessageTime >= liveHotRoomManager.resetInterval && liveHotRoomManager.isHotRoom) {
                liveHotRoomManager.isHotRoom = false;
                liveHotRoomManager.mHotRoomType = 0;
            }
        }
    };
    public boolean isHotRoom;
    public long mCurrentRoomId;
    public int mHotRoomType;
    public long mLastHotRoomMessageTime;
    public long mTotalHotRoomTime;
    public Handler mWorkHandler;
    public HandlerThread mWorkThread;
    public long resetInterval;

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void onEnterRoom() {
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void onExitRoom() {
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void release() {
    }

    public LiveHotRoomManager() {
        register();
    }

    private void register() {
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            ServiceManager.registerService(IHotRoomManager.class, this);
        }
    }

    private void init() {
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LiveHotRoomManagerThread", 0);
            this.mWorkThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mWorkThread.getLooper());
            QmiHandler.setName2(transmitHandler, "LiveHotRoomManager_init_mWorkHandler");
            this.mWorkHandler = transmitHandler;
        }
    }

    private boolean check() {
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (!LiveFlavorUtils.isDouyinOrHuoshan) {
            return false;
        }
        if (this.mWorkHandler == null || (handlerThread2 = this.mWorkThread) == null || !ThreadMethodProxy.isAlive(handlerThread2)) {
            init();
        }
        if (this.resetInterval == 0) {
            this.resetInterval = LIVE_HOT_RESET_TIME_INTERVAL.INSTANCE.getValue().intValue() * 1000;
        }
        if (this.mWorkHandler == null || (handlerThread = this.mWorkThread) == null || !ThreadMethodProxy.isAlive(handlerThread)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void onEnterPlay() {
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            this.mLastHotRoomMessageTime = 0L;
            this.mTotalHotRoomTime = 0L;
            boolean z = false;
            this.isHotRoom = false;
            this.mHotRoomType = 0;
            Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            if (currentRoom != null) {
                this.mCurrentRoomId = currentRoom.getRoomId();
                HotRoomInfo hotRoomInfo = currentRoom.hotRoomInfo;
                if (hotRoomInfo != null) {
                    int i = hotRoomInfo.bitMap;
                    this.mHotRoomType = i;
                    if (i > 0) {
                        z = true;
                    }
                    this.isHotRoom = z;
                    if (z) {
                        this.mLastHotRoomMessageTime = System.currentTimeMillis();
                        notifyHotStatus(this.mCurrentRoomId);
                        monitorHotRoomTransform(true);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void onExitPlay() {
        if (LiveFlavorUtils.isDouyinOrHuoshan) {
            if (this.isHotRoom) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.mLastHotRoomMessageTime;
                if (jCurrentTimeMillis - j < this.resetInterval) {
                    this.mTotalHotRoomTime = (this.mTotalHotRoomTime + jCurrentTimeMillis) - j;
                }
            }
            Handler handler = this.mWorkHandler;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, this.checkResetTimeRunnable);
            }
            this.mWorkHandler = null;
            try {
                HandlerThread handlerThread = this.mWorkThread;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.mWorkThread = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv706", "oexipl", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("HandlerThread", e.getMessage());
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void setHotRoomType(int i) {
        this.mHotRoomType = i;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public int getHotRoomType(long j) {
        if (this.mCurrentRoomId == j) {
            return this.mHotRoomType;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public long getTotalHotRoomTime(long j) {
        if (this.mCurrentRoomId == j) {
            return this.mTotalHotRoomTime;
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public boolean isHotRoom(long j) {
        if (this.mCurrentRoomId == j) {
            return this.isHotRoom;
        }
        return false;
    }

    private void monitorHotRoomTransform(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_transform", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_hotroom_transform", map, Room.class);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHotRoomManager
    public void notifyHotStatus(long j) {
        if (check() && j == this.mCurrentRoomId) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.isHotRoom) {
                this.mTotalHotRoomTime = (this.mTotalHotRoomTime + jCurrentTimeMillis) - this.mLastHotRoomMessageTime;
                this.mLastHotRoomMessageTime = jCurrentTimeMillis;
            } else {
                this.mLastHotRoomMessageTime = jCurrentTimeMillis;
                monitorHotRoomTransform(false);
            }
            this.isHotRoom = true;
            QmiHandler.removeCallbacks2(this.mWorkHandler, this.checkResetTimeRunnable);
            this.mWorkHandler.postDelayed(this.checkResetTimeRunnable, this.resetInterval);
        }
    }
}
